package i1;

import android.view.accessibility.AccessibilityNodeInfo;

/* renamed from: i1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0818c {
    public static Object a(int i5, float f5, float f6, float f7) {
        return new AccessibilityNodeInfo.RangeInfo(i5, f5, f6, f7);
    }

    public static CharSequence b(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getStateDescription();
    }

    public static void c(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
        accessibilityNodeInfo.setStateDescription(charSequence);
    }
}
