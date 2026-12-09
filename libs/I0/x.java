package I0;

import android.text.Layout;

/* loaded from: classes.dex */
public abstract class x {

    /* renamed from: a, reason: collision with root package name */
    public static final Layout.Alignment f3079a;

    /* renamed from: b, reason: collision with root package name */
    public static final Layout.Alignment f3080b;

    static {
        Layout.Alignment[] values = Layout.Alignment.values();
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        Layout.Alignment alignment2 = alignment;
        for (Layout.Alignment alignment3 : values) {
            if (C3.l.a(alignment3.name(), "ALIGN_LEFT")) {
                alignment = alignment3;
            } else if (C3.l.a(alignment3.name(), "ALIGN_RIGHT")) {
                alignment2 = alignment3;
            }
        }
        f3079a = alignment;
        f3080b = alignment2;
    }
}
