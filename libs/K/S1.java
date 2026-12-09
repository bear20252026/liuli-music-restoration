package K;

import C.C0064b;
import N3.AbstractC0419y;
import p.C1242c;
import p3.C1315w;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import y0.InterfaceC1769w;

/* loaded from: classes.dex */
public final class S1 extends Z.n implements InterfaceC1769w {

    /* renamed from: A, reason: collision with root package name */
    public u.l f3782A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f3783B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f3784C;

    /* renamed from: D, reason: collision with root package name */
    public C1242c f3785D;

    /* renamed from: E, reason: collision with root package name */
    public C1242c f3786E;

    /* renamed from: F, reason: collision with root package name */
    public float f3787F;

    /* renamed from: G, reason: collision with root package name */
    public float f3788G;

    @Override // Z.n
    public final boolean E0() {
        return false;
    }

    @Override // Z.n
    public final void H0() {
        AbstractC0419y.s(D0(), null, null, new R1(this, null), 3);
    }

    @Override // y0.InterfaceC1769w
    public final InterfaceC1617K e(InterfaceC1618L interfaceC1618L, InterfaceC1615I interfaceC1615I, long j5) {
        boolean z4 = false;
        float B4 = interfaceC1618L.B(this.f3784C ? M.l.f5150a : ((interfaceC1615I.c(T0.a.h(j5)) != 0 && interfaceC1615I.e0(T0.a.g(j5)) != 0) || this.f3783B) ? androidx.compose.material3.a.f8418a : androidx.compose.material3.a.f8419b);
        C1242c c1242c = this.f3786E;
        int floatValue = (int) (c1242c != null ? ((Number) c1242c.d()).floatValue() : B4);
        if (floatValue >= 0 && floatValue >= 0) {
            z4 = true;
        }
        if (!z4) {
            m4.d.Q("width(" + floatValue + ") and height(" + floatValue + ") must be >= 0");
            throw null;
        }
        AbstractC1624S b5 = interfaceC1615I.b(J2.a.O(floatValue, floatValue, floatValue, floatValue));
        float B5 = interfaceC1618L.B((androidx.compose.material3.a.f8421d - interfaceC1618L.z0(B4)) / 2.0f);
        float B6 = interfaceC1618L.B((androidx.compose.material3.a.f8420c - androidx.compose.material3.a.f8418a) - androidx.compose.material3.a.f8422e);
        boolean z5 = this.f3784C;
        if (z5 && this.f3783B) {
            B5 = B6 - interfaceC1618L.B(M.l.f5154e);
        } else if (z5 && !this.f3783B) {
            B5 = interfaceC1618L.B(M.l.f5154e);
        } else if (this.f3783B) {
            B5 = B6;
        }
        C1242c c1242c2 = this.f3786E;
        Float f5 = c1242c2 != null ? (Float) c1242c2.f13333e.getValue() : null;
        if (f5 == null || f5.floatValue() != B4) {
            AbstractC0419y.s(D0(), null, null, new P1(this, B4, null), 3);
        }
        C1242c c1242c3 = this.f3785D;
        Float f6 = c1242c3 != null ? (Float) c1242c3.f13333e.getValue() : null;
        if (f6 == null || f6.floatValue() != B5) {
            AbstractC0419y.s(D0(), null, null, new Q1(this, B5, null), 3);
        }
        if (Float.isNaN(this.f3788G) && Float.isNaN(this.f3787F)) {
            this.f3788G = B4;
            this.f3787F = B5;
        }
        return interfaceC1618L.l(floatValue, floatValue, C1315w.f13648n, new C0064b(b5, this, B5));
    }
}
