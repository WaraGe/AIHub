package com.ukbuild.testreceiver;

import android.app.Instrumentation;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityNodeInfo;

// Runs only in the isolated emulator fixture. Never return editor text in logs.
public final class PasteCheck extends Instrumentation {
    @Override public void onCreate(Bundle args) {
        super.onCreate(args);
        start();
    }

    private boolean reply(AccessibilityNodeInfo node) {
        return node != null && "com.ukbuild.aihub".contentEquals(String.valueOf(node.getPackageName()))
                && "android.widget.EditText".contentEquals(String.valueOf(node.getClassName()))
                && node.getText() != null && node.getText().toString().contains("ChatGPT40.");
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

    @Override public void onStart() {
        Bundle result=new Bundle();
        String stage="editor";
        try {
            // The IME can become the active window while the dialog owns input focus.
            android.app.UiAutomation ui=getUiAutomation();
            android.accessibilityservice.AccessibilityServiceInfo info=ui.getServiceInfo();
            info.flags |= android.accessibilityservice.AccessibilityServiceInfo.FLAG_RETRIEVE_INTERACTIVE_WINDOWS;
            ui.setServiceInfo(info);
            AccessibilityNodeInfo edit=null;
            long deadline=SystemClock.uptimeMillis()+4500;
            do {
                AccessibilityNodeInfo focused=ui.findFocus(AccessibilityNodeInfo.FOCUS_INPUT);
                if (reply(focused)) { edit=focused; break; }
                AccessibilityNodeInfo root=ui.getRootInActiveWindow();
                edit=find(root);
                if (edit!=null) break;
                stage=root==null?"no-root":"editor";
                SystemClock.sleep(200);
            } while (SystemClock.uptimeMillis()<deadline);
            if (edit==null) return;
            stage="focus";
            if (!edit.isFocused()) edit.performAction(AccessibilityNodeInfo.ACTION_FOCUS);
            SystemClock.sleep(300);
            if (!edit.refresh() || !edit.isFocused()) return;
            int length=edit.getText().length();
            stage="selection";
            Bundle range=new Bundle();
            range.putInt(AccessibilityNodeInfo.ACTION_ARGUMENT_SELECTION_START_INT,0);
            range.putInt(AccessibilityNodeInfo.ACTION_ARGUMENT_SELECTION_END_INT,length);
            edit.performAction(AccessibilityNodeInfo.ACTION_SET_SELECTION,range);
            SystemClock.sleep(250);
            if (!edit.refresh() || edit.getTextSelectionStart()!=0 || edit.getTextSelectionEnd()!=length) return;
            stage="paste";
            if (!edit.performAction(AccessibilityNodeInfo.ACTION_PASTE)) return;
            SystemClock.sleep(300);
            stage="content";
            if (edit.refresh() && "\u3000\u00a0".equals(String.valueOf(edit.getText()))) stage="verified";
        } finally {
            result.putString("whitespace",stage);
            finish("verified".equals(stage)?-1:0,result);
        }
    }
}
