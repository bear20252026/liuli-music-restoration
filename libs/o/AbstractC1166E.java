package o;

import java.util.Map;
import p.A0;
import p.AbstractC1244d;
import p.B0;
import p.C0;
import p.C1251g0;
import p.InterfaceC1233B;
import p.L0;

/* renamed from: o.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1166E {

    /* renamed from: a, reason: collision with root package name */
    public static final B0 f12815a;

    /* renamed from: b, reason: collision with root package name */
    public static final C1251g0 f12816b;

    /* renamed from: c, reason: collision with root package name */
    public static final C1251g0 f12817c;

    /* renamed from: d, reason: collision with root package name */
    public static final C1251g0 f12818d;

    static {
        C1189c c1189c = C1189c.f12894u;
        C1189c c1189c2 = C1189c.f12895v;
        B0 b02 = C0.f13182a;
        f12815a = new B0(c1189c, c1189c2);
        f12816b = AbstractC1244d.q(0.0f, 400.0f, null, 5);
        Map map = L0.f13250a;
        f12817c = AbstractC1244d.q(0.0f, 400.0f, new T0.h(m4.l.a(1, 1)), 1);
        f12818d = AbstractC1244d.q(0.0f, 400.0f, new T0.j(q0.c.d(1, 1)), 1);
    }

    public static C1171J a(InterfaceC1233B interfaceC1233B, Z.f fVar, int i5) {
        if ((i5 & 1) != 0) {
            Map map = L0.f13250a;
            interfaceC1233B = AbstractC1244d.q(0.0f, 400.0f, new T0.j(q0.c.d(1, 1)), 1);
        }
        int i6 = i5 & 2;
        Z.f fVar2 = Z.b.f7919y;
        if (i6 != 0) {
            fVar = fVar2;
        }
        return new C1171J(new a0(null, null, new C1209w(C3.l.a(fVar, Z.b.f7917w) ? Z.b.f7909o : C3.l.a(fVar, fVar2) ? Z.b.f7915u : Z.b.f7912r, new C2.H(5, C1189c.f12897x), interfaceC1233B, true), null, false, null, 59));
    }

    public static C1171J b(A0 a02, int i5) {
        InterfaceC1233B interfaceC1233B = a02;
        if ((i5 & 1) != 0) {
            interfaceC1233B = AbstractC1244d.q(0.0f, 400.0f, null, 5);
        }
        return new C1171J(new a0(new C1173L(0.0f, interfaceC1233B), null, null, null, false, null, 62));
    }

    public static C1172K c(A0 a02, int i5) {
        InterfaceC1233B interfaceC1233B = a02;
        if ((i5 & 1) != 0) {
            interfaceC1233B = AbstractC1244d.q(0.0f, 400.0f, null, 5);
        }
        return new C1172K(new a0(new C1173L(0.0f, interfaceC1233B), null, null, null, false, null, 62));
    }

    public static C1171J d(A0 a02, float f5, int i5) {
        if ((i5 & 2) != 0) {
            f5 = 0.0f;
        }
        return new C1171J(new a0(null, null, null, new C1178Q(f5, g0.X.f9651b, a02), false, null, 55));
    }

    public static C1172K e(A0 a02, float f5, int i5) {
        if ((i5 & 2) != 0) {
            f5 = 0.0f;
        }
        return new C1172K(new a0(null, null, null, new C1178Q(f5, g0.X.f9651b, a02), false, null, 55));
    }

    public static C1172K f(A0 a02, Z.f fVar, int i5) {
        InterfaceC1233B interfaceC1233B = a02;
        if ((i5 & 1) != 0) {
            Map map = L0.f13250a;
            interfaceC1233B = AbstractC1244d.q(0.0f, 400.0f, new T0.j(q0.c.d(1, 1)), 1);
        }
        int i6 = i5 & 2;
        Z.f fVar2 = Z.b.f7919y;
        if (i6 != 0) {
            fVar = fVar2;
        }
        return new C1172K(new a0(null, null, new C1209w(C3.l.a(fVar, Z.b.f7917w) ? Z.b.f7909o : C3.l.a(fVar, fVar2) ? Z.b.f7915u : Z.b.f7912r, new C2.H(6, C1189c.f12898y), interfaceC1233B, true), null, false, null, 59));
    }

    public static C1171J g(B3.c cVar) {
        Map map = L0.f13250a;
        return new C1171J(new a0(null, new C1185Y(new C2.H(8, cVar), AbstractC1244d.q(0.0f, 400.0f, new T0.h(m4.l.a(1, 1)), 1)), null, null, false, null, 61));
    }

    public static C1172K h(B3.c cVar) {
        Map map = L0.f13250a;
        return new C1172K(new a0(null, new C1185Y(new C2.H(10, cVar), AbstractC1244d.q(0.0f, 400.0f, new T0.h(m4.l.a(1, 1)), 1)), null, null, false, null, 61));
    }
}
