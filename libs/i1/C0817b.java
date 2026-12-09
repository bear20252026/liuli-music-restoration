package i1;

import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;

/* renamed from: i1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0817b {

    /* renamed from: c, reason: collision with root package name */
    public static final C0817b f9986c;

    /* renamed from: d, reason: collision with root package name */
    public static final C0817b f9987d;

    /* renamed from: e, reason: collision with root package name */
    public static final C0817b f9988e;

    /* renamed from: f, reason: collision with root package name */
    public static final C0817b f9989f;

    /* renamed from: g, reason: collision with root package name */
    public static final C0817b f9990g;

    /* renamed from: h, reason: collision with root package name */
    public static final C0817b f9991h;

    /* renamed from: i, reason: collision with root package name */
    public static final C0817b f9992i;

    /* renamed from: j, reason: collision with root package name */
    public static final C0817b f9993j;

    /* renamed from: a, reason: collision with root package name */
    public final Object f9994a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9995b;

    static {
        new C0817b(null, 1, null, null);
        new C0817b(null, 2, null, null);
        new C0817b(null, 4, null, null);
        new C0817b(null, 8, null, null);
        new C0817b(null, 16, null, null);
        new C0817b(null, 32, null, null);
        f9986c = new C0817b(null, 64, null, null);
        f9987d = new C0817b(null, 128, null, null);
        new C0817b(null, 256, null, AbstractC0824i.class);
        new C0817b(null, 512, null, AbstractC0824i.class);
        new C0817b(null, 1024, null, AbstractC0825j.class);
        new C0817b(null, 2048, null, AbstractC0825j.class);
        f9988e = new C0817b(null, 4096, null, null);
        f9989f = new C0817b(null, 8192, null, null);
        new C0817b(null, 16384, null, null);
        new C0817b(null, 32768, null, null);
        new C0817b(null, 65536, null, null);
        new C0817b(null, 131072, null, AbstractC0829n.class);
        new C0817b(null, 262144, null, null);
        new C0817b(null, 524288, null, null);
        new C0817b(null, 1048576, null, null);
        new C0817b(null, 2097152, null, AbstractC0830o.class);
        int i5 = Build.VERSION.SDK_INT;
        new C0817b(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null);
        new C0817b(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, AbstractC0827l.class);
        f9990g = new C0817b(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null);
        f9991h = new C0817b(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null);
        f9992i = new C0817b(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null);
        f9993j = new C0817b(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null);
        new C0817b(i5 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null);
        new C0817b(i5 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null);
        new C0817b(i5 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null);
        new C0817b(i5 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null);
        new C0817b(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null);
        new C0817b(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, AbstractC0828m.class);
        new C0817b(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, null, AbstractC0826k.class);
        new C0817b(i5 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null);
        new C0817b(i5 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null);
        new C0817b(i5 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null);
        new C0817b(i5 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null);
        new C0817b(i5 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.ALT, null, null);
        new C0817b(i5 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.CTRL, null, null);
        new C0817b(i5 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.FUNCTION, null, null);
        new C0817b(i5 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.KEYCODE_0, null, null);
        new C0817b(i5 >= 34 ? AbstractC0820e.a() : null, R.id.KEYCODE_3D_MODE, null, null);
    }

    public C0817b(CharSequence charSequence, int i5) {
        this(null, i5, charSequence, null);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C0817b)) {
            return false;
        }
        Object obj2 = ((C0817b) obj).f9994a;
        Object obj3 = this.f9994a;
        return obj3 == null ? obj2 == null : obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.f9994a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
        String c5 = C0822g.c(this.f9995b);
        if (c5.equals("ACTION_UNKNOWN")) {
            Object obj = this.f9994a;
            if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                c5 = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
            }
        }
        sb.append(c5);
        return sb.toString();
    }

    public C0817b(Object obj, int i5, CharSequence charSequence, Class cls) {
        this.f9995b = i5;
        if (obj == null) {
            this.f9994a = new AccessibilityNodeInfo.AccessibilityAction(i5, charSequence);
        } else {
            this.f9994a = obj;
        }
    }
}
