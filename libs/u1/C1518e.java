package u1;

import android.media.AudioAttributes;
import android.os.Bundle;

/* renamed from: u1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1518e {

    /* renamed from: g, reason: collision with root package name */
    public static final C1518e f15174g = new C1518e(0, 0, 1, 1, 0);

    /* renamed from: h, reason: collision with root package name */
    public static final String f15175h;

    /* renamed from: i, reason: collision with root package name */
    public static final String f15176i;

    /* renamed from: j, reason: collision with root package name */
    public static final String f15177j;

    /* renamed from: k, reason: collision with root package name */
    public static final String f15178k;

    /* renamed from: l, reason: collision with root package name */
    public static final String f15179l;

    /* renamed from: a, reason: collision with root package name */
    public final int f15180a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15181b;

    /* renamed from: c, reason: collision with root package name */
    public final int f15182c;

    /* renamed from: d, reason: collision with root package name */
    public final int f15183d;

    /* renamed from: e, reason: collision with root package name */
    public final int f15184e;

    /* renamed from: f, reason: collision with root package name */
    public S f15185f;

    static {
        int i5 = x1.y.f16720a;
        f15175h = Integer.toString(0, 36);
        f15176i = Integer.toString(1, 36);
        f15177j = Integer.toString(2, 36);
        f15178k = Integer.toString(3, 36);
        f15179l = Integer.toString(4, 36);
    }

    public C1518e(int i5, int i6, int i7, int i8, int i9) {
        this.f15180a = i5;
        this.f15181b = i6;
        this.f15182c = i7;
        this.f15183d = i8;
        this.f15184e = i9;
    }

    public static C1518e a(Bundle bundle) {
        String str = f15175h;
        int i5 = bundle.containsKey(str) ? bundle.getInt(str) : 0;
        String str2 = f15176i;
        int i6 = bundle.containsKey(str2) ? bundle.getInt(str2) : 0;
        String str3 = f15177j;
        int i7 = bundle.containsKey(str3) ? bundle.getInt(str3) : 1;
        String str4 = f15178k;
        int i8 = bundle.containsKey(str4) ? bundle.getInt(str4) : 1;
        String str5 = f15179l;
        return new C1518e(i5, i6, i7, i8, bundle.containsKey(str5) ? bundle.getInt(str5) : 0);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [u1.S, java.lang.Object] */
    public final S b() {
        if (this.f15185f == null) {
            ?? obj = new Object();
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.f15180a).setFlags(this.f15181b).setUsage(this.f15182c);
            int i5 = x1.y.f16720a;
            if (i5 >= 29) {
                AbstractC1516c.a(usage, this.f15183d);
            }
            if (i5 >= 32) {
                AbstractC1517d.a(usage, this.f15184e);
            }
            obj.f15096a = usage.build();
            this.f15185f = obj;
        }
        return this.f15185f;
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(f15175h, this.f15180a);
        bundle.putInt(f15176i, this.f15181b);
        bundle.putInt(f15177j, this.f15182c);
        bundle.putInt(f15178k, this.f15183d);
        bundle.putInt(f15179l, this.f15184e);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1518e.class != obj.getClass()) {
            return false;
        }
        C1518e c1518e = (C1518e) obj;
        return this.f15180a == c1518e.f15180a && this.f15181b == c1518e.f15181b && this.f15182c == c1518e.f15182c && this.f15183d == c1518e.f15183d && this.f15184e == c1518e.f15184e;
    }

    public final int hashCode() {
        return ((((((((527 + this.f15180a) * 31) + this.f15181b) * 31) + this.f15182c) * 31) + this.f15183d) * 31) + this.f15184e;
    }
}
