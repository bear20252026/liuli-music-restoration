package F1;

import c3.AbstractC0576E;
import c3.AbstractC0586O;
import c3.u0;
import java.util.Set;

/* renamed from: F1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0151e {

    /* renamed from: d, reason: collision with root package name */
    public static final C0151e f2419d;

    /* renamed from: a, reason: collision with root package name */
    public final int f2420a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2421b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC0586O f2422c;

    /* JADX WARN: Type inference failed for: r1v1, types: [c3.E, c3.N] */
    static {
        C0151e c0151e;
        if (x1.y.f16720a >= 33) {
            ?? abstractC0576E = new AbstractC0576E(4);
            for (int i5 = 1; i5 <= 10; i5++) {
                abstractC0576E.a(Integer.valueOf(x1.y.p(i5)));
            }
            c0151e = new C0151e(2, abstractC0576E.i());
        } else {
            c0151e = new C0151e(2, 10);
        }
        f2419d = c0151e;
    }

    public C0151e(int i5, Set set) {
        this.f2420a = i5;
        AbstractC0586O k5 = AbstractC0586O.k(set);
        this.f2422c = k5;
        u0 it = k5.iterator();
        int i6 = 0;
        while (it.hasNext()) {
            i6 = Math.max(i6, Integer.bitCount(((Integer) it.next()).intValue()));
        }
        this.f2421b = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0151e)) {
            return false;
        }
        C0151e c0151e = (C0151e) obj;
        return this.f2420a == c0151e.f2420a && this.f2421b == c0151e.f2421b && x1.y.a(this.f2422c, c0151e.f2422c);
    }

    public final int hashCode() {
        int i5 = ((this.f2420a * 31) + this.f2421b) * 31;
        AbstractC0586O abstractC0586O = this.f2422c;
        return i5 + (abstractC0586O == null ? 0 : abstractC0586O.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.f2420a + ", maxChannelCount=" + this.f2421b + ", channelMasks=" + this.f2422c + "]";
    }

    public C0151e(int i5, int i6) {
        this.f2420a = i5;
        this.f2421b = i6;
        this.f2422c = null;
    }
}
