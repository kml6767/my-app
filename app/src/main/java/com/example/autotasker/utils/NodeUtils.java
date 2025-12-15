package com.example.autotasker.utils;

import android.view.accessibility.AccessibilityNodeInfo;
import java.util.List;

public class NodeUtils {

    public static AccessibilityNodeInfo findByText(
            AccessibilityNodeInfo root, String text) {

        List<AccessibilityNodeInfo> nodes =
                root.findAccessibilityNodeInfosByText(text);

        return nodes.isEmpty() ? null : nodes.get(0);
    }
}
