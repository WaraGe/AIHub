package com.ukbuild.testreceiver;

import android.app.Instrumentation;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityNodeInfo;

// Runs only in the isolated emulator fixture. Never return editor text in logs.
public final class PasteCheck extends Instrumentation {
    private String mode;
    @Override public void onCreate(Bundle args) {
        mode=args==null?"whitespace":args.getString("mode","whitespace");
        super.onCreate(args);
        start();
    }

    private boolean reply(AccessibilityNodeInfo node) {
        return node != null && "com.ukbuild.aihub".contentEquals(String.valueOf(node.getPackageName()))
                && "android.widget.EditText".contentEquals(String.valueOf(node.getClassName()))
                && node.getText() != null && ("range".equals(mode) ? "Unsaved99".contentEquals(node.getText()) : node.getText().toString().contains("ChatGPT40."));
    }

    private AccessibilityNodeInfo find(AccessibilityNodeInfo node) {
        if (node == null) return null;
        if (reply(node)) return node;
        for (int i=0; i<node.getChildCount(); i++) {
            AccessibilityNodeInfo found=find(node.getChild(i));
            if (found != null) return found;
        }
        return null;
    }

    // A newly connected service may see the IME or no focused node yet.
    // Wait for the editor, never for a preferred selection.
    private AccessibilityNodeInfo awaitEditor(android.app.UiAutomation ui) {
        long deadline=SystemClock.uptimeMillis()+4500;
        do {
            AccessibilityNodeInfo edit=ui.findFocus(AccessibilityNodeInfo.FOCUS_INPUT);
            if (!reply(edit)) edit=find(ui.getRootInActiveWindow());
            if (edit==null) {
                for (android.view.accessibility.AccessibilityWindowInfo window:ui.getWindows()) {
                    if (window.getType()!=android.view.accessibility.AccessibilityWindowInfo.TYPE_APPLICATION) continue;
                    edit=find(window.getRoot());
                    if (edit!=null) break;
                }
            }
            if (edit!=null && edit.refresh() && reply(edit)) return edit;
            SystemClock.sleep(200);
        } while (SystemClock.uptimeMillis()<deadline);
        return null;
    }

    @Override public void onStart() {
        Bundle result=new Bundle();
        String requestedMode=mode; String stage="editor";
        try {
            // The IME can become the active window while the dialog owns input focus.
            android.app.UiAutomation ui=getUiAutomation();
            android.accessibilityservice.AccessibilityServiceInfo info=ui.getServiceInfo();
            info.flags |= android.accessibilityservice.AccessibilityServiceInfo.FLAG_RETRIEVE_INTERACTIVE_WINDOWS;
            ui.setServiceInfo(info);
            if ("trace".equals(mode)) {
                // Only test-fixture event types, window IDs and offsets, never text.
                StringBuffer events=new StringBuffer();
                ui.setOnAccessibilityEventListener(e->{
                    if (!"com.ukbuild.aihub".equals(String.valueOf(e.getPackageName()))) return;
                    if (events.length()>512) return;
                    int kind=e.getEventType();
                    if (kind==android.view.accessibility.AccessibilityEvent.TYPE_VIEW_TEXT_SELECTION_CHANGED)
                        events.append(" S"+e.getWindowId()+"("+e.getFromIndex()+","+e.getToIndex()+")");
                    else if (kind==android.view.accessibility.AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED)
                        events.append(" W"+e.getWindowId());
                });
                mode="range";
                AccessibilityNodeInfo before=awaitEditor(ui);
                stage="before-no-editor";
                if (before==null) return;
                stage="before-"+before.getTextSelectionStart()+"-"+before.getTextSelectionEnd();
                if (!reply(before)||before.getTextSelectionStart()!=2||before.getTextSelectionEnd()!=7) return;
                int oldWindow=before.getWindowId();
                result.putInt("oldWindow",oldWindow);
                stage="resize";
                try (java.io.InputStream in=new android.os.ParcelFileDescriptor.AutoCloseInputStream(
                        ui.executeShellCommand("wm size 1200x1840"))) {
                    while(in.read()!=-1){}
                } catch(java.io.IOException failure){return;}
                long until=SystemClock.uptimeMillis()+3500;
                while(SystemClock.uptimeMillis()<until){
                    SystemClock.sleep(100);
                    AccessibilityNodeInfo probe=ui.findFocus(AccessibilityNodeInfo.FOCUS_INPUT);
                    if(reply(probe)&&probe.refresh()&&reply(probe)){
                        result.putInt("newWindow",probe.getWindowId());
                        result.putString("firstRange",probe.getTextSelectionStart()+"-"+probe.getTextSelectionEnd());
                        break;
                    }
                }
                SystemClock.sleep(1200);
                AccessibilityNodeInfo after=awaitEditor(ui);
                result.putString("events",events.toString());
                stage="after";
                if (!reply(after)||!after.refresh()||!reply(after)) return;
                result.putInt("settledWindow",after.getWindowId());
                stage="observed-"+after.getTextSelectionStart()+"-"+after.getTextSelectionEnd();
                if(after.getTextSelectionStart()==2&&after.getTextSelectionEnd()==7) stage="verified";
                return;
            }
            AccessibilityNodeInfo edit=awaitEditor(ui);
            if (edit==null) return;
            if ("range".equals(mode)) {
                // Observe without focusing or changing selection after recreation.
                stage="range-"+edit.getTextSelectionStart()+"-"+edit.getTextSelectionEnd();
                if (edit.refresh() && reply(edit) && edit.getTextSelectionStart()==2
                        && edit.getTextSelectionEnd()==7) stage="verified";
                return;
            }
            stage="focus";
            if (!edit.isFocused()) edit.performAction(AccessibilityNodeInfo.ACTION_FOCUS);
            SystemClock.sleep(300);
            if (!edit.refresh() || !edit.isFocused()) return;
            String before=edit.getText().toString();
            int length=before.length();
            stage="selection";
            Bundle range=new Bundle();
            range.putInt(AccessibilityNodeInfo.ACTION_ARGUMENT_SELECTION_START_INT,0);
            range.putInt(AccessibilityNodeInfo.ACTION_ARGUMENT_SELECTION_END_INT,length);
            edit.performAction(AccessibilityNodeInfo.ACTION_SET_SELECTION,range);
            SystemClock.sleep(250);
            if (!edit.refresh() || edit.getTextSelectionStart()!=0 || edit.getTextSelectionEnd()!=length) return;
            String expected;
            if ("draft".equals(mode)) {
                stage="draft";
                expected="Unsaved99";
                Bundle change=new Bundle();
                change.putCharSequence(AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE,expected);
                if (!edit.performAction(AccessibilityNodeInfo.ACTION_SET_TEXT,change)) return;
            } else {
                stage="paste";
                expected="oversize".equals(mode)?before:"\u3000\u00a0";
                if (!edit.performAction(AccessibilityNodeInfo.ACTION_PASTE)) return;
            }
            SystemClock.sleep(300);
            stage="content";
            if (!edit.refresh() || !expected.equals(String.valueOf(edit.getText()))) return;
            if ("draft".equals(mode)) {
                stage="set-range";
                range.putInt(AccessibilityNodeInfo.ACTION_ARGUMENT_SELECTION_START_INT,2);
                range.putInt(AccessibilityNodeInfo.ACTION_ARGUMENT_SELECTION_END_INT,7);
                if (!edit.performAction(AccessibilityNodeInfo.ACTION_SET_SELECTION,range)) return;
                SystemClock.sleep(250);
                if (!edit.refresh() || edit.getTextSelectionStart()!=2 || edit.getTextSelectionEnd()!=7) return;
            }
            stage="verified";
        } finally {
            result.putString(requestedMode,stage);
            finish("verified".equals(stage)?-1:0,result);
        }
    }
}
