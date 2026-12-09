package u1;

import c3.AbstractC0582K;
import c3.C0580I;

/* loaded from: classes.dex */
public final class o0 {

    /* renamed from: b, reason: collision with root package name */
    public static final o0 f15383b;

    /* renamed from: c, reason: collision with root package name */
    public static final String f15384c;

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0582K f15385a;

    static {
        C0580I c0580i = AbstractC0582K.f8806o;
        f15383b = new o0(c3.f0.f8859r);
        int i5 = x1.y.f16720a;
        f15384c = Integer.toString(0, 36);
    }

    public o0(c3.f0 f0Var) {
        this.f15385a = AbstractC0582K.k(f0Var);
    }

    public final AbstractC0582K a() {
        return this.f15385a;
    }

    public final boolean b(int i5) {
        int i6 = 0;
        while (true) {
            AbstractC0582K abstractC0582K = this.f15385a;
            if (i6 >= abstractC0582K.size()) {
                return false;
            }
            n0 n0Var = (n0) abstractC0582K.get(i6);
            if (n0Var.d() && n0Var.c() == i5) {
                return true;
            }
            i6++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o0.class != obj.getClass()) {
            return false;
        }
        return this.f15385a.equals(((o0) obj).f15385a);
    }

    public final int hashCode() {
        return this.f15385a.hashCode();
    }
}
