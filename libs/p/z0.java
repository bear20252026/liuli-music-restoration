package p;

import B2.C0055t;
import N.C0346d;
import N.C0364m;
import N.C0372q;
import java.io.Serializable;
import o.C1212z;
import p3.AbstractC1291E;

/* loaded from: classes.dex */
public abstract class z0 {

    /* renamed from: a, reason: collision with root package name */
    public static final o3.g f13560a = AbstractC1291E.t(o3.h.f13143o, w0.f13552o);

    public static final q0 a(v0 v0Var, B0 b02, String str, C0372q c0372q, int i5, int i6) {
        p0 p0Var;
        if ((i6 & 2) != 0) {
            str = "DeferredAnimation";
        }
        int i7 = (i5 & 14) ^ 6;
        boolean z4 = true;
        boolean z5 = (i7 > 4 && c0372q.g(v0Var)) || (i5 & 6) == 4;
        Object N4 = c0372q.N();
        Object obj = C0364m.f5651a;
        if (z5 || N4 == obj) {
            N4 = new q0(v0Var, b02, str);
            c0372q.h0(N4);
        }
        q0 q0Var = (q0) N4;
        if ((i7 <= 4 || !c0372q.g(v0Var)) && (i5 & 6) != 4) {
            z4 = false;
        }
        boolean i8 = c0372q.i(q0Var) | z4;
        Object N5 = c0372q.N();
        if (i8 || N5 == obj) {
            N5 = new C0055t(v0Var, 28, q0Var);
            c0372q.h0(N5);
        }
        C0346d.c(q0Var, (B3.c) N5, c0372q);
        if (v0Var.g() && (p0Var = (p0) q0Var.f13482b.getValue()) != null) {
            B3.c cVar = p0Var.f13475p;
            v0 v0Var2 = q0Var.f13483c;
            p0Var.f13473n.f(cVar.invoke(v0Var2.f().a()), p0Var.f13475p.invoke(v0Var2.f().c()), (InterfaceC1233B) p0Var.f13474o.invoke(v0Var2.f()));
        }
        return q0Var;
    }

    public static final t0 b(v0 v0Var, Object obj, Object obj2, InterfaceC1233B interfaceC1233B, B0 b02, C0372q c0372q, int i5) {
        boolean g5 = c0372q.g(v0Var);
        Object N4 = c0372q.N();
        Object obj3 = C0364m.f5651a;
        if (g5 || N4 == obj3) {
            r rVar = (r) b02.f13180a.invoke(obj2);
            rVar.d();
            N4 = new t0(v0Var, obj, rVar, b02);
            c0372q.h0(N4);
        }
        t0 t0Var = (t0) N4;
        if (v0Var.g()) {
            t0Var.f(obj, obj2, interfaceC1233B);
        } else {
            t0Var.h(obj2, interfaceC1233B);
        }
        boolean g6 = c0372q.g(v0Var) | c0372q.g(t0Var);
        Object N5 = c0372q.N();
        if (g6 || N5 == obj3) {
            N5 = new C0055t(v0Var, 29, t0Var);
            c0372q.h0(N5);
        }
        C0346d.c(t0Var, (B3.c) N5, c0372q);
        return t0Var;
    }

    public static final v0 c(Serializable serializable, String str, C0372q c0372q, int i5) {
        Object N4 = c0372q.N();
        N.V v4 = C0364m.f5651a;
        if (N4 == v4) {
            N4 = new v0(new M(serializable), null, str);
            c0372q.h0(N4);
        }
        v0 v0Var = (v0) N4;
        v0Var.a(serializable, c0372q, (i5 & 8) | 48 | (i5 & 14));
        Object N5 = c0372q.N();
        if (N5 == v4) {
            N5 = new C1212z(v0Var, 2);
            c0372q.h0(N5);
        }
        C0346d.c(v0Var, (B3.c) N5, c0372q);
        return v0Var;
    }
}
