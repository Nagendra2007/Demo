package com.example.accessibilitydemo;

import android.accessibilityservice.AccessibilityService;
import android.os.Bundle;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

public class DemoService extends AccessibilityService {
    private static final String MARKER = "DemoUsername123";
    @Override public void onAccessibilityEvent(AccessibilityEvent event) {
        if (event.getEventType() != AccessibilityEvent.TYPE_VIEW_FOCUSED ||
            !"com.android.chrome".contentEquals(event.getPackageName() == null ? "" : event.getPackageName())) return;
        AccessibilityNodeInfo node = event.getSource();
        if (node == null || !node.isEditable() || node.isPassword() || !node.isEnabled()) return;
        boolean matches = same(node.getHintText()) || same(node.getContentDescription());
        if (!matches) return;
        CharSequence current = node.getText();
        if (current != null && current.length() > 0 && !node.isShowingHintText() && !same(current)) return;
        Bundle args = new Bundle();
        args.putCharSequence(AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE, "Hello World");
        node.performAction(AccessibilityNodeInfo.ACTION_SET_TEXT, args);
    }
    private boolean same(CharSequence value) { return value != null && MARKER.contentEquals(value); }
    @Override public void onInterrupt() {}
}
