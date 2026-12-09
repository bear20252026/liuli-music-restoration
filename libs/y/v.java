package y;

import C.S;
import G.C0182k;
import N.C0372q;
import N.C0374r0;
import w.C1603j;
import x.InterfaceC1680A;
import x.InterfaceC1725z;

/* loaded from: classes.dex */
public final class v implements InterfaceC1725z {

    /* renamed from: a, reason: collision with root package name */
    public final D f16908a;

    /* renamed from: b, reason: collision with root package name */
    public final e4.l f16909b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1680A f16910c;

    public v(C1739d c1739d, u uVar, C0182k c0182k) {
        this.f16908a = c1739d;
        this.f16909b = uVar;
        this.f16910c = c0182k;
    }

    @Override // x.InterfaceC1725z
    public final int a() {
        return this.f16909b.C().f2630o;
    }

    @Override // x.InterfaceC1725z
    public final Object b(int i5) {
        Object b5 = this.f16910c.b(i5);
        return b5 == null ? this.f16909b.D(i5) : b5;
    }

    @Override // x.InterfaceC1725z
    public final int c(Object obj) {
        return this.f16910c.c(obj);
    }

    @Override // x.InterfaceC1725z
    public final void e(int i5, Object obj, C0372q c0372q, int i6) {
        int i7;
        c0372q.Z(-1201380429);
        if ((i6 & 6) == 0) {
            i7 = (c0372q.e(i5) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= c0372q.i(obj) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= c0372q.g(this) ? 256 : 128;
        }
        if ((i7 & 147) == 146 && c0372q.D()) {
            c0372q.S();
        } else {
            e3.g.g(obj, i5, this.f16908a.f16818z, V.f.b(1142237095, new S(i5, 10, this), c0372q), c0372q, ((i7 >> 3) & 14) | 3072 | ((i7 << 3) & 112));
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C1603j(this, i5, obj, i6, 1);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        return C3.l.a(this.f16909b, ((v) obj).f16909b);
    }

    public final int hashCode() {
        return this.f16909b.hashCode();
    }
}
