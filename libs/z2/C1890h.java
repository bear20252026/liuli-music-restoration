package z2;

import android.os.Bundle;

/* renamed from: z2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1890h {

    /* renamed from: f, reason: collision with root package name */
    public static final String f18055f;

    /* renamed from: g, reason: collision with root package name */
    public static final String f18056g;

    /* renamed from: h, reason: collision with root package name */
    public static final String f18057h;

    /* renamed from: i, reason: collision with root package name */
    public static final String f18058i;

    /* renamed from: j, reason: collision with root package name */
    public static final String f18059j;

    /* renamed from: a, reason: collision with root package name */
    public final int f18060a;

    /* renamed from: b, reason: collision with root package name */
    public final int f18061b;

    /* renamed from: c, reason: collision with root package name */
    public final String f18062c;

    /* renamed from: d, reason: collision with root package name */
    public final int f18063d;

    /* renamed from: e, reason: collision with root package name */
    public final Bundle f18064e;

    static {
        int i5 = x1.y.f16720a;
        f18055f = Integer.toString(0, 36);
        f18056g = Integer.toString(1, 36);
        f18057h = Integer.toString(2, 36);
        f18058i = Integer.toString(3, 36);
        f18059j = Integer.toString(4, 36);
    }

    public C1890h(String str, int i5, Bundle bundle) {
        this(1004001300, 6, str, i5, new Bundle(bundle));
    }

    public static C1890h a(Bundle bundle) {
        int i5 = bundle.getInt(f18055f, 0);
        int i6 = bundle.getInt(f18059j, 0);
        String string = bundle.getString(f18056g);
        string.getClass();
        String str = f18057h;
        x1.c.d(bundle.containsKey(str));
        int i7 = bundle.getInt(str);
        Bundle bundle2 = bundle.getBundle(f18058i);
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        return new C1890h(i5, i6, string, i7, bundle2);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f18055f, this.f18060a);
        bundle.putString(f18056g, this.f18062c);
        bundle.putInt(f18057h, this.f18063d);
        bundle.putBundle(f18058i, this.f18064e);
        bundle.putInt(f18059j, this.f18061b);
        return bundle;
    }

    public C1890h(int i5, int i6, String str, int i7, Bundle bundle) {
        this.f18060a = i5;
        this.f18061b = i6;
        this.f18062c = str;
        this.f18063d = i7;
        this.f18064e = bundle;
    }
}
