package G;

import A2.C0032v;
import B2.C0042f;
import C.AbstractC0073f0;
import C.C0081j0;
import C.C0098s0;
import C.R0;
import C.S0;
import H0.C0200a;
import H0.C0202c;
import H0.C0205f;
import N.C0346d;
import N.C0357i0;
import android.view.ActionMode;
import f0.C0699c;
import java.util.ArrayList;
import o0.InterfaceC1213a;
import p3.AbstractC1307o;
import z0.C1805S;
import z0.C1820h;
import z0.InterfaceC1811c0;
import z0.L0;

/* loaded from: classes.dex */
public final class P {

    /* renamed from: a, reason: collision with root package name */
    public final S0 f2554a;

    /* renamed from: b, reason: collision with root package name */
    public N0.s f2555b = AbstractC0073f0.f871c;

    /* renamed from: c, reason: collision with root package name */
    public B3.c f2556c = D.f2517r;

    /* renamed from: d, reason: collision with root package name */
    public C0081j0 f2557d;

    /* renamed from: e, reason: collision with root package name */
    public final C0357i0 f2558e;

    /* renamed from: f, reason: collision with root package name */
    public C0188q f2559f;

    /* renamed from: g, reason: collision with root package name */
    public InterfaceC1811c0 f2560g;

    /* renamed from: h, reason: collision with root package name */
    public L0 f2561h;

    /* renamed from: i, reason: collision with root package name */
    public InterfaceC1213a f2562i;

    /* renamed from: j, reason: collision with root package name */
    public e0.o f2563j;

    /* renamed from: k, reason: collision with root package name */
    public final C0357i0 f2564k;

    /* renamed from: l, reason: collision with root package name */
    public final C0357i0 f2565l;

    /* renamed from: m, reason: collision with root package name */
    public long f2566m;

    /* renamed from: n, reason: collision with root package name */
    public Integer f2567n;

    /* renamed from: o, reason: collision with root package name */
    public long f2568o;

    /* renamed from: p, reason: collision with root package name */
    public final C0357i0 f2569p;

    /* renamed from: q, reason: collision with root package name */
    public final C0357i0 f2570q;

    /* renamed from: r, reason: collision with root package name */
    public int f2571r;

    /* renamed from: s, reason: collision with root package name */
    public N0.y f2572s;

    /* renamed from: t, reason: collision with root package name */
    public C0042f f2573t;

    /* renamed from: u, reason: collision with root package name */
    public final N f2574u;

    /* renamed from: v, reason: collision with root package name */
    public final C0032v f2575v;

    public P(S0 s02) {
        this.f2554a = s02;
        N0.y yVar = new N0.y((String) null, 0L, 7);
        N.V v4 = N.V.f5595s;
        this.f2558e = C0346d.Q(yVar, v4);
        this.f2559f = N0.F.f5841a;
        Boolean bool = Boolean.TRUE;
        this.f2564k = C0346d.Q(bool, v4);
        this.f2565l = C0346d.Q(bool, v4);
        this.f2566m = 0L;
        this.f2568o = 0L;
        this.f2569p = C0346d.Q(null, v4);
        this.f2570q = C0346d.Q(null, v4);
        this.f2571r = -1;
        this.f2572s = new N0.y((String) null, 0L, 7);
        this.f2574u = new N(this, 1);
        this.f2575v = new C0032v(this);
    }

    public static final void a(P p4, C0699c c0699c) {
        p4.f2570q.setValue(c0699c);
    }

    public static final void b(P p4, C.V v4) {
        p4.f2569p.setValue(v4);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r10v1 B2.f, still in use, count: 2, list:
          (r10v1 B2.f) from 0x008c: MOVE (r20v0 B2.f) = (r10v1 B2.f)
          (r10v1 B2.f) from 0x0067: MOVE (r20v2 B2.f) = (r10v1 B2.f)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:80)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:56)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:447)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public static final long c(G.P r21, N0.y r22, long r23, boolean r25, boolean r26, G.C0188q r27, boolean r28) {
        /*
            Method dump skipped, instructions count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: G.P.c(G.P, N0.y, long, boolean, boolean, G.q, boolean):long");
    }

    public static N0.y e(C0205f c0205f, long j5) {
        return new N0.y(c0205f, j5, (H0.I) null);
    }

    public final void d(boolean z4) {
        if (H0.I.b(l().f5907b)) {
            return;
        }
        InterfaceC1811c0 interfaceC1811c0 = this.f2560g;
        if (interfaceC1811c0 != null) {
            ((C1820h) interfaceC1811c0).b(m4.l.z(l()));
        }
        if (z4) {
            int d5 = H0.I.d(l().f5907b);
            this.f2556c.invoke(e(l().f5906a, J2.a.w(d5, d5)));
            r(C.W.f824n);
        }
    }

    public final void f() {
        if (H0.I.b(l().f5907b)) {
            return;
        }
        InterfaceC1811c0 interfaceC1811c0 = this.f2560g;
        if (interfaceC1811c0 != null) {
            ((C1820h) interfaceC1811c0).b(m4.l.z(l()));
        }
        C0205f C4 = m4.l.C(l(), l().f5906a.f2873a.length());
        C0205f B4 = m4.l.B(l(), l().f5906a.f2873a.length());
        C0202c c0202c = new C0202c(C4);
        c0202c.b(B4);
        C0205f c5 = c0202c.c();
        int e5 = H0.I.e(l().f5907b);
        this.f2556c.invoke(e(c5, J2.a.w(e5, e5)));
        r(C.W.f824n);
        S0 s02 = this.f2554a;
        if (s02 != null) {
            s02.f811f = true;
        }
    }

    public final void g(C0699c c0699c) {
        if (!H0.I.b(l().f5907b)) {
            C0081j0 c0081j0 = this.f2557d;
            R0 d5 = c0081j0 != null ? c0081j0.d() : null;
            int d6 = (c0699c == null || d5 == null) ? H0.I.d(l().f5907b) : this.f2555b.a(d5.b(c0699c.f9515a, true));
            this.f2556c.invoke(N0.y.a(l(), null, J2.a.w(d6, d6), 5));
        }
        r((c0699c == null || l().f5906a.f2873a.length() <= 0) ? C.W.f824n : C.W.f826p);
        u(false);
    }

    public final void h(boolean z4) {
        e0.o oVar;
        C0081j0 c0081j0 = this.f2557d;
        if (c0081j0 != null && !c0081j0.b() && (oVar = this.f2563j) != null) {
            oVar.b();
        }
        this.f2572s = l();
        u(z4);
        r(C.W.f825o);
    }

    public final C0699c i() {
        return (C0699c) this.f2570q.getValue();
    }

    public final boolean j() {
        return ((Boolean) this.f2565l.getValue()).booleanValue();
    }

    public final long k(boolean z4) {
        R0 d5;
        H0.G g5;
        long j5;
        C0098s0 c0098s0;
        C0081j0 c0081j0 = this.f2557d;
        if (c0081j0 == null || (d5 = c0081j0.d()) == null || (g5 = d5.f800a) == null) {
            return 9205357640488583168L;
        }
        C0081j0 c0081j02 = this.f2557d;
        C0205f c0205f = (c0081j02 == null || (c0098s0 = c0081j02.f915a) == null) ? null : c0098s0.f1017a;
        if (c0205f == null) {
            return 9205357640488583168L;
        }
        if (!C3.l.a(c0205f.f2873a, g5.f2836a.f2826a.f2873a)) {
            return 9205357640488583168L;
        }
        N0.y l5 = l();
        if (z4) {
            long j6 = l5.f5907b;
            int i5 = H0.I.f2847c;
            j5 = j6 >> 32;
        } else {
            long j7 = l5.f5907b;
            int i6 = H0.I.f2847c;
            j5 = j7 & 4294967295L;
        }
        int b5 = this.f2555b.b((int) j5);
        boolean f5 = H0.I.f(l().f5907b);
        int e5 = g5.e(b5);
        H0.n nVar = g5.f2837b;
        if (e5 >= nVar.f2901f) {
            return 9205357640488583168L;
        }
        boolean z5 = g5.a(((!z4 || f5) && (z4 || !f5)) ? Math.max(b5 + (-1), 0) : b5) == g5.i(b5);
        nVar.j(b5);
        int length = ((C0205f) nVar.f2896a.f2907o).f2873a.length();
        ArrayList arrayList = nVar.f2903h;
        H0.q qVar = (H0.q) arrayList.get(b5 == length ? AbstractC1307o.V(arrayList) : q0.c.s(b5, arrayList));
        C0200a c0200a = qVar.f2911a;
        int b6 = qVar.b(b5);
        I0.z zVar = c0200a.f2858d;
        float h5 = z5 ? zVar.h(b6, false) : zVar.i(b6, false);
        long j8 = g5.f2838c;
        return e3.d.r(m4.d.p(h5, 0.0f, (int) (j8 >> 32)), m4.d.p(nVar.b(e5), 0.0f, (int) (j8 & 4294967295L)));
    }

    public final N0.y l() {
        return (N0.y) this.f2558e.getValue();
    }

    public final void m() {
        L0 l02 = this.f2561h;
        if ((l02 != null ? ((C1805S) l02).f17449d : 0) != 1 || l02 == null) {
            return;
        }
        C1805S c1805s = (C1805S) l02;
        c1805s.f17449d = 2;
        ActionMode actionMode = c1805s.f17447b;
        if (actionMode != null) {
            actionMode.finish();
        }
        c1805s.f17447b = null;
    }

    public final void n() {
        C0205f a5;
        InterfaceC1811c0 interfaceC1811c0 = this.f2560g;
        if (interfaceC1811c0 == null || (a5 = ((C1820h) interfaceC1811c0).a()) == null) {
            return;
        }
        C0202c c0202c = new C0202c(m4.l.C(l(), l().f5906a.f2873a.length()));
        c0202c.b(a5);
        C0205f c5 = c0202c.c();
        C0205f B4 = m4.l.B(l(), l().f5906a.f2873a.length());
        C0202c c0202c2 = new C0202c(c5);
        c0202c2.b(B4);
        C0205f c6 = c0202c2.c();
        int length = a5.f2873a.length() + H0.I.e(l().f5907b);
        this.f2556c.invoke(e(c6, J2.a.w(length, length)));
        r(C.W.f824n);
        S0 s02 = this.f2554a;
        if (s02 != null) {
            s02.f811f = true;
        }
    }

    public final void o() {
        N0.y e5 = e(l().f5906a, J2.a.w(0, l().f5906a.f2873a.length()));
        this.f2556c.invoke(e5);
        this.f2572s = N0.y.a(this.f2572s, null, e5.f5907b, 5);
        h(true);
    }

    public final void p(boolean z4) {
        this.f2564k.setValue(Boolean.valueOf(z4));
    }

    public final void q(boolean z4) {
        this.f2565l.setValue(Boolean.valueOf(z4));
    }

    public final void r(C.W w4) {
        C0081j0 c0081j0 = this.f2557d;
        if (c0081j0 != null) {
            if (c0081j0.a() == w4) {
                c0081j0 = null;
            }
            if (c0081j0 != null) {
                c0081j0.f925k.setValue(w4);
            }
        }
    }

    public final void s(N0.y yVar) {
        this.f2558e.setValue(yVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t() {
        /*
            Method dump skipped, instructions count: 441
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: G.P.t():void");
    }

    public final void u(boolean z4) {
        C0081j0 c0081j0 = this.f2557d;
        if (c0081j0 != null) {
            c0081j0.f926l.setValue(Boolean.valueOf(z4));
        }
        if (z4) {
            t();
        } else {
            m();
        }
    }
}
