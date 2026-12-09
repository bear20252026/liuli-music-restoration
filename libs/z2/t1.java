package z2;

import c3.AbstractC0576E;
import c3.AbstractC0582K;
import c3.C0579H;
import c3.C0580I;
import java.util.Arrays;
import java.util.List;
import u1.C1515b;

/* loaded from: classes.dex */
public final class t1 extends u1.g0 {

    /* renamed from: g, reason: collision with root package name */
    public static final t1 f18242g;

    /* renamed from: h, reason: collision with root package name */
    public static final Object f18243h;

    /* renamed from: e, reason: collision with root package name */
    public final AbstractC0582K f18244e;

    /* renamed from: f, reason: collision with root package name */
    public final s1 f18245f;

    static {
        C0580I c0580i = AbstractC0582K.f8806o;
        f18242g = new t1(c3.f0.f8859r, null);
        f18243h = new Object();
    }

    public t1(AbstractC0582K abstractC0582K, s1 s1Var) {
        this.f18244e = abstractC0582K;
        this.f18245f = s1Var;
    }

    @Override // u1.g0
    public final int b(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // u1.g0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t1)) {
            return false;
        }
        t1 t1Var = (t1) obj;
        return m4.d.y(this.f18244e, t1Var.f18244e) && m4.d.y(this.f18245f, t1Var.f18245f);
    }

    @Override // u1.g0
    public final u1.d0 g(int i5, u1.d0 d0Var, boolean z4) {
        s1 v4 = v(i5);
        Long valueOf = Long.valueOf(v4.f18236b);
        long F4 = x1.y.F(v4.f18237c);
        d0Var.getClass();
        d0Var.j(valueOf, null, i5, F4, 0L, C1515b.f15146g, false);
        return d0Var;
    }

    @Override // u1.g0
    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18244e, this.f18245f});
    }

    @Override // u1.g0
    public final int i() {
        return p();
    }

    @Override // u1.g0
    public final Object m(int i5) {
        throw new UnsupportedOperationException();
    }

    @Override // u1.g0
    public final u1.f0 n(int i5, u1.f0 f0Var, long j5) {
        s1 v4 = v(i5);
        f0Var.b(f18243h, v4.f18235a, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, true, false, null, 0L, x1.y.F(v4.f18237c), i5, i5, 0L);
        return f0Var;
    }

    @Override // u1.g0
    public final int p() {
        return this.f18244e.size() + (this.f18245f == null ? 0 : 1);
    }

    public final boolean r(u1.G g5) {
        s1 s1Var = this.f18245f;
        if (s1Var != null && g5.equals(s1Var.f18235a)) {
            return true;
        }
        int i5 = 0;
        while (true) {
            AbstractC0582K abstractC0582K = this.f18244e;
            if (i5 >= abstractC0582K.size()) {
                return false;
            }
            if (g5.equals(((s1) abstractC0582K.get(i5)).f18235a)) {
                return true;
            }
            i5++;
        }
    }

    public final t1 s(int i5, u1.G g5, long j5) {
        AbstractC0582K abstractC0582K = this.f18244e;
        int size = abstractC0582K.size();
        s1 s1Var = this.f18245f;
        x1.c.d(i5 < size || (i5 == abstractC0582K.size() && s1Var != null));
        if (i5 == abstractC0582K.size()) {
            return new t1(abstractC0582K, new s1(g5, -1L, j5));
        }
        long j6 = ((s1) abstractC0582K.get(i5)).f18236b;
        C0579H c0579h = new C0579H();
        c0579h.e(abstractC0582K.subList(0, i5));
        c0579h.c(new s1(g5, j6, j5));
        c0579h.e(abstractC0582K.subList(i5 + 1, abstractC0582K.size()));
        return new t1(c0579h.h(), s1Var);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [c3.H, c3.E] */
    public final t1 t(int i5, List list) {
        ?? abstractC0576E = new AbstractC0576E(4);
        AbstractC0582K abstractC0582K = this.f18244e;
        abstractC0576E.d(abstractC0582K.subList(0, i5));
        for (int i6 = 0; i6 < list.size(); i6++) {
            abstractC0576E.a(new s1((u1.G) list.get(i6), -1L, -9223372036854775807L));
        }
        abstractC0576E.d(abstractC0582K.subList(i5, abstractC0582K.size()));
        return new t1(abstractC0576E.h(), this.f18245f);
    }

    public final long u(int i5) {
        if (i5 >= 0) {
            AbstractC0582K abstractC0582K = this.f18244e;
            if (i5 < abstractC0582K.size()) {
                return ((s1) abstractC0582K.get(i5)).f18236b;
            }
        }
        return -1L;
    }

    public final s1 v(int i5) {
        s1 s1Var;
        AbstractC0582K abstractC0582K = this.f18244e;
        return (i5 != abstractC0582K.size() || (s1Var = this.f18245f) == null) ? (s1) abstractC0582K.get(i5) : s1Var;
    }
}
