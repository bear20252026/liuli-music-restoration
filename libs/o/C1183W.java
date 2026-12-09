package o;

import N.C0346d;
import N.C0357i0;
import N3.AbstractC0419y;
import p.C0;
import p.C1242c;
import p.InterfaceC1260l;
import p3.C1315w;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;

/* renamed from: o.W, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1183W extends AbstractC1177P {

    /* renamed from: A, reason: collision with root package name */
    public InterfaceC1260l f12868A;

    /* renamed from: B, reason: collision with root package name */
    public Z.c f12869B;

    /* renamed from: C, reason: collision with root package name */
    public B3.e f12870C;

    /* renamed from: D, reason: collision with root package name */
    public long f12871D;

    /* renamed from: E, reason: collision with root package name */
    public long f12872E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f12873F;

    /* renamed from: G, reason: collision with root package name */
    public final C0357i0 f12874G;

    public C1183W(InterfaceC1260l interfaceC1260l, B3.e eVar) {
        Z.g gVar = Z.b.f7908n;
        this.f12868A = interfaceC1260l;
        this.f12869B = gVar;
        this.f12870C = eVar;
        this.f12871D = androidx.compose.animation.b.f8249a;
        this.f12872E = J2.a.t(0, 0, 15);
        this.f12874G = C0346d.Q(null, N.V.f5595s);
    }

    @Override // Z.n
    public final void H0() {
        this.f12871D = androidx.compose.animation.b.f8249a;
        this.f12873F = false;
    }

    @Override // Z.n
    public final void J0() {
        this.f12874G.setValue(null);
    }

    @Override // y0.InterfaceC1769w
    public final InterfaceC1617K e(InterfaceC1618L interfaceC1618L, InterfaceC1615I interfaceC1615I, long j5) {
        InterfaceC1615I interfaceC1615I2;
        long j6;
        AbstractC1624S b5;
        long K4;
        if (interfaceC1618L.x()) {
            this.f12872E = j5;
            this.f12873F = true;
            b5 = interfaceC1615I.b(j5);
        } else {
            if (this.f12873F) {
                j6 = this.f12872E;
                interfaceC1615I2 = interfaceC1615I;
            } else {
                interfaceC1615I2 = interfaceC1615I;
                j6 = j5;
            }
            b5 = interfaceC1615I2.b(j6);
        }
        AbstractC1624S abstractC1624S = b5;
        long d5 = q0.c.d(abstractC1624S.f16034n, abstractC1624S.f16035o);
        if (interfaceC1618L.x()) {
            this.f12871D = d5;
            K4 = d5;
        } else {
            long j7 = T0.j.a(this.f12871D, androidx.compose.animation.b.f8249a) ^ true ? this.f12871D : d5;
            C0357i0 c0357i0 = this.f12874G;
            C1180T c1180t = (C1180T) c0357i0.getValue();
            if (c1180t != null) {
                C1242c c1242c = c1180t.f12856a;
                boolean z4 = (T0.j.a(j7, ((T0.j) c1242c.d()).f7204a) || ((Boolean) c1242c.f13332d.getValue()).booleanValue()) ? false : true;
                if (!T0.j.a(j7, ((T0.j) c1242c.f13333e.getValue()).f7204a) || z4) {
                    c1180t.f12857b = ((T0.j) c1242c.d()).f7204a;
                    AbstractC0419y.s(D0(), null, null, new C1181U(c1180t, j7, this, null), 3);
                }
            } else {
                c1180t = new C1180T(new C1242c(new T0.j(j7), C0.f13189h, new T0.j(q0.c.d(1, 1)), 8), j7);
            }
            c0357i0.setValue(c1180t);
            K4 = J2.a.K(j5, ((T0.j) c1180t.f12856a.d()).f7204a);
        }
        int i5 = (int) (K4 >> 32);
        int i6 = (int) (K4 & 4294967295L);
        return interfaceC1618L.l(i5, i6, C1315w.f13648n, new C1182V(this, d5, i5, i6, interfaceC1618L, abstractC1624S));
    }
}
