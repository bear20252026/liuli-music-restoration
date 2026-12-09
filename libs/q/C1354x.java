package q;

import N3.AbstractC0419y;
import android.view.KeyEvent;
import e0.InterfaceC0660c;
import java.util.Iterator;
import java.util.LinkedHashMap;
import p3.AbstractC1291E;
import p3.C1305m;
import q0.C1357a;
import s0.AbstractC1480o;
import s0.C1465B;
import s0.C1473h;
import s0.EnumC1474i;
import y0.AbstractC1760m;
import y0.InterfaceC1759l;

/* renamed from: q.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1354x extends AbstractC1760m implements y0.j0, q0.d, InterfaceC0660c, y0.l0, y0.o0 {

    /* renamed from: T, reason: collision with root package name */
    public static final r0 f13909T = new r0(2);

    /* renamed from: C, reason: collision with root package name */
    public u.l f13910C;

    /* renamed from: D, reason: collision with root package name */
    public InterfaceC1328c0 f13911D;

    /* renamed from: E, reason: collision with root package name */
    public String f13912E;

    /* renamed from: F, reason: collision with root package name */
    public F0.f f13913F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f13914G;
    public B3.a H;

    /* renamed from: J, reason: collision with root package name */
    public final K f13915J;

    /* renamed from: K, reason: collision with root package name */
    public C1465B f13916K;

    /* renamed from: L, reason: collision with root package name */
    public InterfaceC1759l f13917L;

    /* renamed from: M, reason: collision with root package name */
    public u.n f13918M;

    /* renamed from: N, reason: collision with root package name */
    public u.i f13919N;

    /* renamed from: Q, reason: collision with root package name */
    public u.l f13922Q;

    /* renamed from: R, reason: collision with root package name */
    public boolean f13923R;

    /* renamed from: S, reason: collision with root package name */
    public final r0 f13924S;
    public final G I = new Z.n();

    /* renamed from: O, reason: collision with root package name */
    public final LinkedHashMap f13920O = new LinkedHashMap();

    /* renamed from: P, reason: collision with root package name */
    public long f13921P = 0;

    /* JADX WARN: Type inference failed for: r2v1, types: [Z.n, q.G] */
    public C1354x(u.l lVar, InterfaceC1328c0 interfaceC1328c0, boolean z4, String str, F0.f fVar, B3.a aVar) {
        this.f13910C = lVar;
        this.f13911D = interfaceC1328c0;
        this.f13912E = str;
        this.f13913F = fVar;
        this.f13914G = z4;
        this.H = aVar;
        this.f13915J = new K(lVar);
        u.l lVar2 = this.f13910C;
        this.f13922Q = lVar2;
        this.f13923R = lVar2 == null && this.f13911D != null;
        this.f13924S = f13909T;
    }

    @Override // y0.l0
    public final void C(F0.i iVar) {
        F0.f fVar = this.f13913F;
        if (fVar != null) {
            F0.s.f(iVar, fVar.f2122a);
        }
        String str = this.f13912E;
        C1305m c1305m = new C1305m(1, this);
        I3.d[] dVarArr = F0.s.f2218a;
        iVar.e(F0.h.f2128b, new F0.a(str, c1305m));
        if (this.f13914G) {
            this.f13915J.C(iVar);
        } else {
            iVar.e(F0.p.f2197i, o3.z.f13166a);
        }
        S0(iVar);
    }

    @Override // Z.n
    public final boolean E0() {
        return false;
    }

    @Override // Z.n
    public final void H0() {
        if (!this.f13923R) {
            U0();
        }
        if (this.f13914G) {
            P0(this.I);
            P0(this.f13915J);
        }
    }

    @Override // Z.n
    public final void I0() {
        T0();
        if (this.f13922Q == null) {
            this.f13910C = null;
        }
        InterfaceC1759l interfaceC1759l = this.f13917L;
        if (interfaceC1759l != null) {
            Q0(interfaceC1759l);
        }
        this.f13917L = null;
    }

    public void S0(F0.i iVar) {
    }

    public final void T0() {
        u.l lVar = this.f13910C;
        LinkedHashMap linkedHashMap = this.f13920O;
        if (lVar != null) {
            u.n nVar = this.f13918M;
            if (nVar != null) {
                lVar.b(new u.m(nVar));
            }
            u.i iVar = this.f13919N;
            if (iVar != null) {
                lVar.b(new u.j(iVar));
            }
            Iterator it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                lVar.b(new u.m((u.n) it.next()));
            }
        }
        this.f13918M = null;
        this.f13919N = null;
        linkedHashMap.clear();
    }

    @Override // e0.InterfaceC0660c
    public final void U(e0.r rVar) {
        if (rVar.a()) {
            U0();
        }
        if (this.f13914G) {
            this.f13915J.U(rVar);
        }
    }

    public final void U0() {
        InterfaceC1328c0 interfaceC1328c0;
        if (this.f13917L == null && (interfaceC1328c0 = this.f13911D) != null) {
            if (this.f13910C == null) {
                this.f13910C = new u.l();
            }
            this.f13915J.S0(this.f13910C);
            u.l lVar = this.f13910C;
            C3.l.c(lVar);
            InterfaceC1759l b5 = interfaceC1328c0.b(lVar);
            P0(b5);
            this.f13917L = b5;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0076, code lost:
    
        if (r3.f13917L == null) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V0(u.l r4, q.InterfaceC1328c0 r5, boolean r6, java.lang.String r7, F0.f r8, B3.a r9) {
        /*
            r3 = this;
            u.l r0 = r3.f13922Q
            boolean r0 = C3.l.a(r0, r4)
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L13
            r3.T0()
            r3.f13922Q = r4
            r3.f13910C = r4
            r4 = r2
            goto L14
        L13:
            r4 = r1
        L14:
            q.c0 r0 = r3.f13911D
            boolean r0 = C3.l.a(r0, r5)
            if (r0 != 0) goto L1f
            r3.f13911D = r5
            r4 = r2
        L1f:
            boolean r5 = r3.f13914G
            q.K r0 = r3.f13915J
            if (r5 == r6) goto L3e
            q.G r5 = r3.I
            if (r6 == 0) goto L30
            r3.P0(r5)
            r3.P0(r0)
            goto L39
        L30:
            r3.Q0(r5)
            r3.Q0(r0)
            r3.T0()
        L39:
            y0.AbstractC1753f.o(r3)
            r3.f13914G = r6
        L3e:
            java.lang.String r5 = r3.f13912E
            boolean r5 = C3.l.a(r5, r7)
            if (r5 != 0) goto L4b
            r3.f13912E = r7
            y0.AbstractC1753f.o(r3)
        L4b:
            F0.f r5 = r3.f13913F
            boolean r5 = C3.l.a(r5, r8)
            if (r5 != 0) goto L58
            r3.f13913F = r8
            y0.AbstractC1753f.o(r3)
        L58:
            r3.H = r9
            boolean r5 = r3.f13923R
            u.l r6 = r3.f13922Q
            if (r6 != 0) goto L66
            q.c0 r7 = r3.f13911D
            if (r7 == 0) goto L66
            r7 = r2
            goto L67
        L66:
            r7 = r1
        L67:
            if (r5 == r7) goto L79
            if (r6 != 0) goto L70
            q.c0 r5 = r3.f13911D
            if (r5 == 0) goto L70
            r1 = r2
        L70:
            r3.f13923R = r1
            if (r1 != 0) goto L79
            y0.l r5 = r3.f13917L
            if (r5 != 0) goto L79
            goto L7a
        L79:
            r2 = r4
        L7a:
            if (r2 == 0) goto L8f
            y0.l r4 = r3.f13917L
            if (r4 != 0) goto L84
            boolean r5 = r3.f13923R
            if (r5 != 0) goto L8f
        L84:
            if (r4 == 0) goto L89
            r3.Q0(r4)
        L89:
            r4 = 0
            r3.f13917L = r4
            r3.U0()
        L8f:
            u.l r4 = r3.f13910C
            r0.S0(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q.C1354x.V0(u.l, q.c0, boolean, java.lang.String, F0.f, B3.a):void");
    }

    @Override // q0.d
    public final boolean X(KeyEvent keyEvent) {
        int B4;
        U0();
        boolean z4 = this.f13914G;
        LinkedHashMap linkedHashMap = this.f13920O;
        if (z4) {
            int i5 = AbstractC1355y.f13927b;
            if (AbstractC1291E.p(q0.c.M(keyEvent), 2) && ((B4 = (int) (q0.c.B(keyEvent) >> 32)) == 23 || B4 == 66 || B4 == 160)) {
                if (linkedHashMap.containsKey(new C1357a(e3.d.o(keyEvent.getKeyCode())))) {
                    return false;
                }
                u.n nVar = new u.n(this.f13921P);
                linkedHashMap.put(new C1357a(e3.d.o(keyEvent.getKeyCode())), nVar);
                if (this.f13910C != null) {
                    AbstractC0419y.s(D0(), null, null, new C1331e(this, nVar, null), 3);
                }
                return true;
            }
        }
        if (!this.f13914G) {
            return false;
        }
        int i6 = AbstractC1355y.f13927b;
        if (!AbstractC1291E.p(q0.c.M(keyEvent), 1)) {
            return false;
        }
        int B5 = (int) (q0.c.B(keyEvent) >> 32);
        if (B5 != 23 && B5 != 66 && B5 != 160) {
            return false;
        }
        u.n nVar2 = (u.n) linkedHashMap.remove(new C1357a(e3.d.o(keyEvent.getKeyCode())));
        if (nVar2 != null && this.f13910C != null) {
            AbstractC0419y.s(D0(), null, null, new C1333f(this, nVar2, null), 3);
        }
        this.H.a();
        return true;
    }

    @Override // y0.j0
    public final void Z(C1473h c1473h, EnumC1474i enumC1474i, long j5) {
        long j6 = ((j5 >> 33) << 32) | (((j5 << 32) >> 33) & 4294967295L);
        this.f13921P = e3.d.r((int) (j6 >> 32), (int) (j6 & 4294967295L));
        U0();
        if (this.f13914G && enumC1474i == EnumC1474i.f14627o) {
            int i5 = c1473h.f14625c;
            if (AbstractC1480o.d(i5, 4)) {
                AbstractC0419y.s(D0(), null, null, new C1335g(this, null), 3);
            } else if (AbstractC1480o.d(i5, 5)) {
                AbstractC0419y.s(D0(), null, null, new C1337h(this, null), 3);
            }
        }
        if (this.f13916K == null) {
            C1339i c1339i = new C1339i(this, null);
            C1473h c1473h2 = s0.v.f14666a;
            C1465B c1465b = new C1465B(null, null, null, c1339i);
            P0(c1465b);
            this.f13916K = c1465b;
        }
        C1465B c1465b2 = this.f13916K;
        if (c1465b2 != null) {
            c1465b2.Z(c1473h, enumC1474i, j5);
        }
    }

    @Override // y0.j0
    public final void k0() {
        u.i iVar;
        u.l lVar = this.f13910C;
        if (lVar != null && (iVar = this.f13919N) != null) {
            lVar.b(new u.j(iVar));
        }
        this.f13919N = null;
        C1465B c1465b = this.f13916K;
        if (c1465b != null) {
            c1465b.k0();
        }
    }

    @Override // q0.d
    public final boolean o(KeyEvent keyEvent) {
        return false;
    }

    @Override // y0.l0
    public final boolean q0() {
        return true;
    }

    @Override // y0.o0
    public final Object v() {
        return this.f13924S;
    }
}
