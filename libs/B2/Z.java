package B2;

import android.os.Bundle;

/* loaded from: classes.dex */
public abstract class Z {

    /* renamed from: a, reason: collision with root package name */
    public static final T f552a;

    /* renamed from: b, reason: collision with root package name */
    public static final S f553b;

    /* renamed from: c, reason: collision with root package name */
    public static final T f554c;

    /* renamed from: d, reason: collision with root package name */
    public static final S f555d;

    /* renamed from: e, reason: collision with root package name */
    public static final T f556e;

    /* renamed from: f, reason: collision with root package name */
    public static final S f557f;

    /* renamed from: g, reason: collision with root package name */
    public static final T f558g;

    /* renamed from: h, reason: collision with root package name */
    public static final S f559h;

    /* renamed from: i, reason: collision with root package name */
    public static final T f560i;

    /* renamed from: j, reason: collision with root package name */
    public static final S f561j;

    static {
        boolean z4 = false;
        f552a = new T(2, z4);
        boolean z5 = true;
        f553b = new S(2, z5);
        f554c = new T(3, z4);
        f555d = new S(3, z5);
        f556e = new T(1, z4);
        f557f = new S(1, z5);
        f558g = new T(0, z4);
        f559h = new S(0, z5);
        f560i = new T(4, z5);
        f561j = new S(4, z5);
    }

    public Z(boolean z4) {
    }

    public abstract Object a(String str, Bundle bundle);

    public abstract String b();

    public Object c(Object obj, String str) {
        return d(str);
    }

    public abstract Object d(String str);

    public abstract void e(Bundle bundle, String str, Object obj);

    public String f(Object obj) {
        return String.valueOf(obj);
    }

    public boolean g(Object obj, Object obj2) {
        return C3.l.a(obj, obj2);
    }

    public final String toString() {
        return b();
    }
}
