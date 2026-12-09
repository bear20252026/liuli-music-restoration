package s;

import C.C0093p0;
import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import android.view.KeyEvent;
import e0.InterfaceC0667j;
import f0.C0699c;
import h1.C0792h;
import java.util.List;
import p.C1272x;
import p3.AbstractC1291E;
import p3.C1305m;
import q0.C1357a;
import r.C1370d;
import s0.AbstractC1480o;
import s0.C1473h;
import s0.EnumC1474i;
import s3.InterfaceC1488d;
import y0.AbstractC1753f;

/* renamed from: s.x0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1459x0 extends AbstractC1412Q implements y0.a0, e0.m, q0.d, y0.l0 {

    /* renamed from: K, reason: collision with root package name */
    public q.u0 f14564K;

    /* renamed from: L, reason: collision with root package name */
    public Z f14565L;

    /* renamed from: M, reason: collision with root package name */
    public final B2.C f14566M;

    /* renamed from: N, reason: collision with root package name */
    public final C1428h0 f14567N;

    /* renamed from: O, reason: collision with root package name */
    public final C1439n f14568O;

    /* renamed from: P, reason: collision with root package name */
    public final F0 f14569P;

    /* renamed from: Q, reason: collision with root package name */
    public final C1442o0 f14570Q;

    /* renamed from: R, reason: collision with root package name */
    public final C1435l f14571R;

    /* renamed from: S, reason: collision with root package name */
    public C1413a f14572S;

    /* renamed from: T, reason: collision with root package name */
    public C0093p0 f14573T;

    /* renamed from: U, reason: collision with root package name */
    public C1457w0 f14574U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [y0.m, s.x0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v10, types: [y0.l, z.i, Z.n] */
    /* JADX WARN: Type inference failed for: r1v5, types: [y0.l, s.h0, Z.n] */
    /* JADX WARN: Type inference failed for: r2v3, types: [s.Z] */
    public C1459x0(q.u0 u0Var, InterfaceC1421e interfaceC1421e, Z z4, EnumC1418c0 enumC1418c0, InterfaceC1461y0 interfaceC1461y0, u.l lVar, boolean z5, boolean z6) {
        super(C1423f.f14448s, z5, lVar, enumC1418c0);
        C1432j0 c1432j0 = androidx.compose.foundation.gestures.a.f8318a;
        this.f14564K = u0Var;
        this.f14565L = z4;
        B2.C c5 = new B2.C(16);
        this.f14566M = c5;
        ?? nVar = new Z.n();
        nVar.f14472A = z5;
        P0(nVar);
        this.f14567N = nVar;
        C1439n c1439n = new C1439n(new C1272x(new C0792h(androidx.compose.foundation.gestures.a.f8320c)));
        this.f14568O = c1439n;
        q.u0 u0Var2 = this.f14564K;
        ?? r22 = this.f14565L;
        F0 f02 = new F0(interfaceC1461y0, u0Var2, r22 == 0 ? c1439n : r22, enumC1418c0, z6, c5);
        this.f14569P = f02;
        C1442o0 c1442o0 = new C1442o0(f02, z5);
        this.f14570Q = c1442o0;
        C1435l c1435l = new C1435l(enumC1418c0, f02, z6, interfaceC1421e);
        P0(c1435l);
        this.f14571R = c1435l;
        P0(new r0.f(c1442o0, c5));
        P0(new Z.n());
        ?? nVar2 = new Z.n();
        nVar2.f17292A = c1435l;
        P0(nVar2);
        P0(new q.N(new C1370d(1, (Object) this)));
    }

    @Override // y0.l0
    public final void C(F0.i iVar) {
        if (this.f14346E && (this.f14573T == null || this.f14574U == null)) {
            this.f14573T = new C0093p0(10, this);
            this.f14574U = new C1457w0(this, null);
        }
        C0093p0 c0093p0 = this.f14573T;
        if (c0093p0 != null) {
            I3.d[] dVarArr = F0.s.f2218a;
            iVar.e(F0.h.f2130d, new F0.a(null, c0093p0));
        }
        C1457w0 c1457w0 = this.f14574U;
        if (c1457w0 != null) {
            I3.d[] dVarArr2 = F0.s.f2218a;
            iVar.e(F0.h.f2131e, c1457w0);
        }
    }

    @Override // Z.n
    public final boolean E0() {
        return false;
    }

    @Override // Z.n
    public final void H0() {
        AbstractC1753f.q(this, new C1305m(6, this));
        this.f14572S = C1413a.f14390a;
    }

    @Override // y0.a0
    public final void M() {
        AbstractC1753f.q(this, new C1305m(6, this));
    }

    @Override // s.AbstractC1412Q
    public final Object W0(C1410O c1410o, InterfaceC1488d interfaceC1488d) {
        q.n0 n0Var = q.n0.f13844o;
        F0 f02 = this.f14569P;
        Object e5 = f02.e(n0Var, new C1444p0(c1410o, f02, null), interfaceC1488d);
        return e5 == t3.a.f14864n ? e5 : o3.z.f13166a;
    }

    @Override // q0.d
    public final boolean X(KeyEvent keyEvent) {
        long r5;
        if (!this.f14346E) {
            return false;
        }
        if ((!C1357a.a(q0.c.B(keyEvent), C1357a.f13942l) && !C1357a.a(e3.d.o(keyEvent.getKeyCode()), C1357a.f13941k)) || !AbstractC1291E.p(q0.c.M(keyEvent), 2) || keyEvent.isCtrlPressed()) {
            return false;
        }
        boolean z4 = this.f14569P.f14257d == EnumC1418c0.f14418n;
        C1435l c1435l = this.f14571R;
        if (z4) {
            int i5 = (int) (c1435l.I & 4294967295L);
            r5 = e3.d.r(0.0f, C1357a.a(e3.d.o(keyEvent.getKeyCode()), C1357a.f13941k) ? i5 : -i5);
        } else {
            int i6 = (int) (c1435l.I >> 32);
            r5 = e3.d.r(C1357a.a(e3.d.o(keyEvent.getKeyCode()), C1357a.f13941k) ? i6 : -i6, 0.0f);
        }
        AbstractC0419y.s(D0(), null, null, new C1449s0(this, r5, null), 3);
        return true;
    }

    @Override // s.AbstractC1412Q
    public final void X0(long j5) {
    }

    @Override // s.AbstractC1412Q
    public final void Y0(long j5) {
        InterfaceC0417w interfaceC0417w = (InterfaceC0417w) ((B3.a) this.f14566M.f451p).a();
        if (interfaceC0417w == null) {
            throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        }
        AbstractC0419y.s(interfaceC0417w, null, null, new C1446q0(this, j5, null), 3);
    }

    @Override // s.AbstractC1412Q, y0.j0
    public final void Z(C1473h c1473h, EnumC1474i enumC1474i, long j5) {
        long j6;
        List list = c1473h.f14623a;
        int size = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                break;
            }
            if (((Boolean) this.f14345D.invoke((s0.q) list.get(i5))).booleanValue()) {
                super.Z(c1473h, enumC1474i, j5);
                break;
            }
            i5++;
        }
        if (enumC1474i == EnumC1474i.f14627o && AbstractC1480o.d(c1473h.f14625c, 6)) {
            List list2 = c1473h.f14623a;
            int size2 = list2.size();
            for (int i6 = 0; i6 < size2; i6++) {
                if (!(!((s0.q) list2.get(i6)).b())) {
                    return;
                }
            }
            C3.l.c(this.f14572S);
            T0.b bVar = AbstractC1753f.t(this).f16951D;
            C0699c c0699c = new C0699c(0L);
            int size3 = list2.size();
            int i7 = 0;
            while (true) {
                j6 = c0699c.f9515a;
                if (i7 >= size3) {
                    break;
                }
                c0699c = new C0699c(C0699c.h(j6, ((s0.q) list2.get(i7)).f14647j));
                i7++;
            }
            AbstractC0419y.s(D0(), null, null, new C1453u0(this, C0699c.i(-bVar.B(64), j6), null), 3);
            int size4 = list2.size();
            for (int i8 = 0; i8 < size4; i8++) {
                ((s0.q) list2.get(i8)).a();
            }
        }
    }

    @Override // s.AbstractC1412Q
    public final boolean Z0() {
        F0 f02 = this.f14569P;
        if (!f02.f14254a.b()) {
            q.u0 u0Var = f02.f14255b;
            if (!(u0Var != null ? u0Var.b() : false)) {
                return false;
            }
        }
        return true;
    }

    @Override // e0.m
    public final void b0(InterfaceC0667j interfaceC0667j) {
        interfaceC0667j.b(false);
    }

    @Override // q0.d
    public final boolean o(KeyEvent keyEvent) {
        return false;
    }
}
