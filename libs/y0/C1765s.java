package y0;

import j3.C0853D;
import w0.AbstractC1624S;
import w0.C1646p;
import w0.InterfaceC1616J;

/* renamed from: y0.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1765s extends N {
    @Override // y0.N
    public final void M0() {
        I i5 = this.f17069y.f17128y.f16955J.f17055s;
        C3.l.c(i5);
        i5.D0();
    }

    @Override // w0.InterfaceC1615I
    public final int a0(int i5) {
        C0853D r5 = this.f17069y.f17128y.r();
        InterfaceC1616J x4 = r5.x();
        D d5 = (D) r5.f10393n;
        return x4.g((Y) d5.I.f5731d, d5.l(), i5);
    }

    @Override // w0.InterfaceC1615I
    public final AbstractC1624S b(long j5) {
        p0(j5);
        Y y2 = this.f17069y;
        P.d v4 = y2.f17128y.v();
        int i5 = v4.f6367p;
        if (i5 > 0) {
            Object[] objArr = v4.f6365n;
            int i6 = 0;
            do {
                I i7 = ((D) objArr[i6]).f16955J.f17055s;
                C3.l.c(i7);
                i7.f17006v = 3;
                i6++;
            } while (i6 < i5);
        }
        D d5 = y2.f17128y;
        N.L0(this, d5.f16949B.b(this, d5.l(), j5));
        return this;
    }

    @Override // w0.InterfaceC1615I
    public final int c(int i5) {
        C0853D r5 = this.f17069y.f17128y.r();
        InterfaceC1616J x4 = r5.x();
        D d5 = (D) r5.f10393n;
        return x4.a((Y) d5.I.f5731d, d5.l(), i5);
    }

    @Override // w0.InterfaceC1615I
    public final int e0(int i5) {
        C0853D r5 = this.f17069y.f17128y.r();
        InterfaceC1616J x4 = r5.x();
        D d5 = (D) r5.f10393n;
        return x4.d((Y) d5.I.f5731d, d5.l(), i5);
    }

    @Override // w0.InterfaceC1615I
    public final int g0(int i5) {
        C0853D r5 = this.f17069y.f17128y.r();
        InterfaceC1616J x4 = r5.x();
        D d5 = (D) r5.f10393n;
        return x4.h((Y) d5.I.f5731d, d5.l(), i5);
    }

    @Override // y0.M
    public final int q0(C1646p c1646p) {
        I i5 = this.f17069y.f17128y.f16955J.f17055s;
        C3.l.c(i5);
        K k5 = i5.f17002K;
        int i6 = k5.f17039c;
        E e5 = i5.f16997D;
        if (i6 == 2) {
            e5.f16983f = true;
            if (e5.f16979b) {
                k5.f17044h = true;
                k5.f17045i = true;
            }
        } else {
            e5.f16984g = true;
        }
        N n5 = i5.n().f17202Z;
        if (n5 != null) {
            n5.f17061u = true;
        }
        i5.v();
        N n6 = i5.n().f17202Z;
        if (n6 != null) {
            n6.f17061u = false;
        }
        Integer num = (Integer) e5.f16986i.get(c1646p);
        int intValue = num != null ? num.intValue() : Integer.MIN_VALUE;
        this.f17068D.put(c1646p, Integer.valueOf(intValue));
        return intValue;
    }
}
