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

    private AccessibilityNodeInfo find(AccessibilityNodeInfo node) {
        if (node == null) return null;
        if ("com.ukbuild.aihub".contentEquals(String.valueOf(node.getPackageName()))
                && node.isEditable() && node.getText() != null
                && node.getText().toString().contains("ChatGPT40.")) return node;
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
            AccessibilityNodeInfo edit=find(getUiAutomation().getRootInActiveWindow());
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
