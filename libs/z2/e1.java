package z2;

import android.os.Bundle;
import java.util.Objects;

/* loaded from: classes.dex */
public final class e1 implements InterfaceC1910r0 {

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC1902n f18038n;

    public e1(InterfaceC1902n interfaceC1902n) {
        this.f18038n = interfaceC1902n;
    }

    @Override // z2.InterfaceC1910r0
    public final void a(int i5, z1 z1Var) {
        this.f18038n.h1(i5, z1Var.b());
    }

    @Override // z2.InterfaceC1910r0
    public final void b() {
        this.f18038n.q(0);
    }

    @Override // z2.InterfaceC1910r0
    public final void c(int i5) {
        this.f18038n.c(i5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0063, code lost:
    
        if (r2 != 4) goto L26;
     */
    @Override // z2.InterfaceC1910r0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(int r8, z2.C1915u r9) {
        /*
            r7 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = z2.C1915u.f18246g
            int r2 = r9.f18252a
            r0.putInt(r1, r2)
            java.lang.String r1 = z2.C1915u.f18247h
            long r2 = r9.f18253b
            r0.putLong(r1, r2)
            z2.g0 r1 = r9.f18256e
            if (r1 == 0) goto L3d
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r3 = z2.C1889g0.f18047e
            android.os.Bundle r4 = r1.f18051a
            r2.putBundle(r3, r4)
            java.lang.String r3 = z2.C1889g0.f18048f
            boolean r4 = r1.f18052b
            r2.putBoolean(r3, r4)
            java.lang.String r3 = z2.C1889g0.f18049g
            boolean r4 = r1.f18053c
            r2.putBoolean(r3, r4)
            java.lang.String r3 = z2.C1889g0.f18050h
            boolean r1 = r1.f18054d
            r2.putBoolean(r3, r1)
            java.lang.String r1 = z2.C1915u.f18248i
            r0.putBundle(r1, r2)
        L3d:
            z2.x1 r1 = r9.f18257f
            if (r1 == 0) goto L4a
            android.os.Bundle r1 = r1.b()
            java.lang.String r2 = z2.C1915u.f18251l
            r0.putBundle(r2, r1)
        L4a:
            java.lang.String r1 = z2.C1915u.f18250k
            int r2 = r9.f18255d
            r0.putInt(r1, r2)
            java.lang.Object r9 = r9.f18254c
            if (r9 != 0) goto L56
            goto L99
        L56:
            r1 = 1
            if (r2 == r1) goto L9f
            java.lang.String r1 = z2.C1915u.f18249j
            r3 = 2
            r4 = 0
            if (r2 == r3) goto L90
            r3 = 3
            if (r2 == r3) goto L66
            r9 = 4
            if (r2 == r9) goto L9f
            goto L99
        L66:
            u1.g r2 = new u1.g
            c3.K r9 = (c3.AbstractC0582K) r9
            c3.H r3 = c3.AbstractC0582K.j()
            r5 = r4
        L6f:
            int r6 = r9.size()
            if (r5 >= r6) goto L85
            java.lang.Object r6 = r9.get(r5)
            u1.G r6 = (u1.G) r6
            android.os.Bundle r6 = r6.b(r4)
            r3.a(r6)
            int r5 = r5 + 1
            goto L6f
        L85:
            c3.f0 r9 = r3.h()
            r2.<init>(r9)
            r0.putBinder(r1, r2)
            goto L99
        L90:
            u1.G r9 = (u1.G) r9
            android.os.Bundle r9 = r9.b(r4)
            r0.putBundle(r1, r9)
        L99:
            z2.n r9 = r7.f18038n
            r9.u(r8, r0)
            return
        L9f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: z2.e1.d(int, z2.u):void");
    }

    @Override // z2.InterfaceC1910r0
    public final void e(int i5, n1 n1Var, u1.T t4, boolean z4, boolean z5, int i6) {
        Bundle t5;
        x1.c.i(i6 != 0);
        boolean z6 = z4 || !t4.a(17);
        boolean z7 = z5 || !t4.a(30);
        InterfaceC1902n interfaceC1902n = this.f18038n;
        if (i6 < 2) {
            interfaceC1902n.W0(i5, n1Var.q(t4, z4, true).t(i6), z6);
            return;
        }
        n1 q5 = n1Var.q(t4, z4, z5);
        if (interfaceC1902n instanceof BinderC1887f0) {
            t5 = new Bundle();
            t5.putBinder(n1.f18167l0, new m1(q5));
        } else {
            t5 = q5.t(i6);
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean(l1.f18119d, z6);
        bundle.putBoolean(l1.f18120e, z7);
        interfaceC1902n.d1(i5, t5, bundle);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != e1.class) {
            return false;
        }
        return x1.y.a(this.f18038n.asBinder(), ((e1) obj).f18038n.asBinder());
    }

    @Override // z2.InterfaceC1910r0
    public final void f(int i5, y1 y1Var, boolean z4, boolean z5, int i6) {
        this.f18038n.V0(i5, y1Var.a(z4, z5).c(i6));
    }

    public final int hashCode() {
        return Objects.hash(this.f18038n.asBinder());
    }

    @Override // z2.InterfaceC1910r0
    public final void i(int i5, u1.T t4) {
        this.f18038n.P0(i5, t4.f());
    }
}
