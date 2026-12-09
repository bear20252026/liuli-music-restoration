package y0;

import java.util.LinkedHashMap;
import w0.C1614H;
import w0.InterfaceC1615I;
import w0.InterfaceC1617K;
import w0.InterfaceC1650t;

/* loaded from: classes.dex */
public abstract class N extends M implements InterfaceC1615I {

    /* renamed from: A, reason: collision with root package name */
    public LinkedHashMap f17065A;

    /* renamed from: C, reason: collision with root package name */
    public InterfaceC1617K f17067C;

    /* renamed from: y, reason: collision with root package name */
    public final Y f17069y;

    /* renamed from: z, reason: collision with root package name */
    public long f17070z = 0;

    /* renamed from: B, reason: collision with root package name */
    public final C1614H f17066B = new C1614H(this);

    /* renamed from: D, reason: collision with root package name */
    public final LinkedHashMap f17068D = new LinkedHashMap();

    public N(Y y2) {
        this.f17069y = y2;
    }

    public static final void L0(N n5, InterfaceC1617K interfaceC1617K) {
        o3.z zVar;
        LinkedHashMap linkedHashMap;
        if (interfaceC1617K != null) {
            n5.getClass();
            n5.n0(q0.c.d(interfaceC1617K.l(), interfaceC1617K.d()));
            zVar = o3.z.f13166a;
        } else {
            zVar = null;
        }
        if (zVar == null) {
            n5.n0(0L);
        }
        if (!C3.l.a(n5.f17067C, interfaceC1617K) && interfaceC1617K != null && ((((linkedHashMap = n5.f17065A) != null && !linkedHashMap.isEmpty()) || (!interfaceC1617K.m().isEmpty())) && !C3.l.a(interfaceC1617K.m(), n5.f17065A))) {
            I i5 = n5.f17069y.f17128y.f16955J.f17055s;
            C3.l.c(i5);
            i5.f16997D.g();
            LinkedHashMap linkedHashMap2 = n5.f17065A;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                n5.f17065A = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(interfaceC1617K.m());
        }
        n5.f17067C = interfaceC1617K;
    }

    @Override // y0.M
    public final InterfaceC1650t D0() {
        return this.f17066B;
    }

    @Override // y0.M
    public final boolean E0() {
        return this.f17067C != null;
    }

    @Override // y0.M
    public final D F0() {
        return this.f17069y.f17128y;
    }

    @Override // y0.M
    public final InterfaceC1617K G0() {
        InterfaceC1617K interfaceC1617K = this.f17067C;
        if (interfaceC1617K != null) {
            return interfaceC1617K;
        }
        throw new IllegalStateException("LookaheadDelegate has not been measured yet when measureResult is requested.".toString());
    }

    @Override // y0.M
    public final M H0() {
        Y y2 = this.f17069y.f17112B;
        if (y2 != null) {
            return y2.V0();
        }
        return null;
    }

    @Override // y0.M
    public final long I0() {
        return this.f17070z;
    }

    @Override // y0.M
    public final void K0() {
        k0(this.f17070z, 0.0f, null);
    }

    public void M0() {
        G0().n();
    }

    public final void N0(long j5) {
        if (!T0.h.a(this.f17070z, j5)) {
            this.f17070z = j5;
            Y y2 = this.f17069y;
            I i5 = y2.f17128y.f16955J.f17055s;
            if (i5 != null) {
                i5.v0();
            }
            M.J0(y2);
        }
        if (this.f17061u) {
            return;
        }
        u0(new i0(G0(), this));
    }

    public final long O0(N n5, boolean z4) {
        long j5 = 0;
        N n6 = this;
        while (!n6.equals(n5)) {
            if (!n6.f17059s || !z4) {
                j5 = T0.h.c(j5, n6.f17070z);
            }
            Y y2 = n6.f17069y.f17112B;
            C3.l.c(y2);
            n6 = y2.V0();
            C3.l.c(n6);
        }
        return j5;
    }

    @Override // T0.b
    public final float a() {
        return this.f17069y.a();
    }

    @Override // w0.InterfaceC1647q
    public final T0.k getLayoutDirection() {
        return this.f17069y.f17128y.f16952E;
    }

    @Override // w0.AbstractC1624S, w0.InterfaceC1615I
    public final Object h() {
        return this.f17069y.h();
    }

    @Override // w0.AbstractC1624S
    public final void k0(long j5, float f5, B3.c cVar) {
        N0(j5);
        if (this.f17060t) {
            return;
        }
        M0();
    }

    @Override // T0.b
    public final float r() {
        return this.f17069y.r();
    }

    @Override // y0.M, w0.InterfaceC1647q
    public final boolean x() {
        return true;
    }

    @Override // y0.M
    public final M x0() {
        Y y2 = this.f17069y.f17111A;
        if (y2 != null) {
            return y2.V0();
        }
        return null;
    }
}
