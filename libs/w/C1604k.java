package w;

import C.S;
import G.C0182k;
import N.C0372q;
import N.C0374r0;
import x.C1706g;
import x.InterfaceC1680A;
import x.InterfaceC1718s;
import x.InterfaceC1725z;

/* renamed from: w.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1604k implements InterfaceC1725z {

    /* renamed from: a, reason: collision with root package name */
    public final x f15870a;

    /* renamed from: b, reason: collision with root package name */
    public final C1602i f15871b;

    /* renamed from: c, reason: collision with root package name */
    public final C1597d f15872c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC1680A f15873d;

    public C1604k(x xVar, C1602i c1602i, C1597d c1597d, C0182k c0182k) {
        this.f15870a = xVar;
        this.f15871b = c1602i;
        this.f15872c = c1597d;
        this.f15873d = c0182k;
    }

    @Override // x.InterfaceC1725z
    public final int a() {
        return this.f15871b.C().f2630o;
    }

    @Override // x.InterfaceC1725z
    public final Object b(int i5) {
        Object b5 = this.f15873d.b(i5);
        return b5 == null ? this.f15871b.D(i5) : b5;
    }

    @Override // x.InterfaceC1725z
    public final int c(Object obj) {
        return this.f15873d.c(obj);
    }

    @Override // x.InterfaceC1725z
    public final Object d(int i5) {
        C1706g l5 = this.f15871b.f15864a.l(i5);
        return ((InterfaceC1718s) l5.f16593c).a().invoke(Integer.valueOf(i5 - l5.f16591a));
    }

    @Override // x.InterfaceC1725z
    public final void e(int i5, Object obj, C0372q c0372q, int i6) {
        int i7;
        c0372q.Z(-462424778);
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
            e3.g.g(obj, i5, this.f15870a.f15987r, V.f.b(-824725566, new S(i5, 8, this), c0372q), c0372q, ((i7 >> 3) & 14) | 3072 | ((i7 << 3) & 112));
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C1603j(this, i5, obj, i6, 0);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1604k)) {
            return false;
        }
        return C3.l.a(this.f15871b, ((C1604k) obj).f15871b);
    }

    public final int hashCode() {
        return this.f15871b.hashCode();
    }
}
