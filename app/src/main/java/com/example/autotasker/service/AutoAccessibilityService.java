package com.example.autotasker.service;

import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

public class AutoAccessibilityService extends AccessibilityService {

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {

        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) return;

        // Example: Auto click "Login" button
        for (AccessibilityNodeInfo node :
                root.findAccessibilityNodeInfosByText("Login")) {

            if (node.isClickable()) {
                node.performAction(AccessibilityNodeInfo.ACTION_CLICK);
                break;
            }
        }

        // Example: Autofill
        for (AccessibilityNodeInfo node :
                root.findAccessibilityNodeInfosByViewId("com.target.app:id/username")) {

            if (node.isEditable()) {
                Bundle args = new Bundle();
                args.putCharSequence(
                        AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE,
                        "testuser"
                );
                node.performAction(
                        AccessibilityNodeInfo.ACTION_SET_TEXT, args);
            }
        }
    }

    @Override
    public void onInterrupt() {}
}
