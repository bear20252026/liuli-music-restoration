package z2;

import android.os.Bundle;

/* renamed from: z2.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1889g0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String f18047e;

    /* renamed from: f, reason: collision with root package name */
    public static final String f18048f;

    /* renamed from: g, reason: collision with root package name */
    public static final String f18049g;

    /* renamed from: h, reason: collision with root package name */
    public static final String f18050h;

    /* renamed from: a, reason: collision with root package name */
    public final Bundle f18051a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f18052b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f18053c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f18054d;

    static {
        int i5 = x1.y.f16720a;
        f18047e = Integer.toString(0, 36);
        f18048f = Integer.toString(1, 36);
        f18049g = Integer.toString(2, 36);
        f18050h = Integer.toString(3, 36);
    }

    public C1889g0(Bundle bundle, boolean z4, boolean z5, boolean z6) {
        this.f18051a = new Bundle(bundle);
        this.f18052b = z4;
        this.f18053c = z5;
        this.f18054d = z6;
    }

    public static C1889g0 a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(f18047e);
        boolean z4 = bundle.getBoolean(f18048f, false);
        boolean z5 = bundle.getBoolean(f18049g, false);
        boolean z6 = bundle.getBoolean(f18050h, false);
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        return new C1889g0(bundle2, z4, z5, z6);
    }
}
