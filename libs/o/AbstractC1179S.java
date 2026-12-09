package o;

import B2.b0;
import N.C0364m;
import N.C0372q;
import N.U0;
import g0.C0743u;
import h0.AbstractC0760c;
import p.A0;
import p.AbstractC1244d;
import p.AbstractC1250g;
import p.B0;
import p.C0;
import p.C1251g0;
import p.InterfaceC1233B;

/* renamed from: o.S, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1179S {

    /* renamed from: a, reason: collision with root package name */
    public static final C1251g0 f12855a = AbstractC1244d.q(0.0f, 0.0f, null, 7);

    public static final U0 a(long j5, A0 a02, String str, C0372q c0372q, int i5, int i6) {
        InterfaceC1233B interfaceC1233B = a02;
        if ((i6 & 2) != 0) {
            interfaceC1233B = f12855a;
        }
        InterfaceC1233B interfaceC1233B2 = interfaceC1233B;
        if ((i6 & 4) != 0) {
            str = "ColorAnimation";
        }
        String str2 = str;
        boolean g5 = c0372q.g(C0743u.g(j5));
        Object N4 = c0372q.N();
        if (g5 || N4 == C0364m.f5651a) {
            AbstractC0760c g6 = C0743u.g(j5);
            C1189c c1189c = C1189c.f12892s;
            b0 b0Var = new b0(24, g6);
            B0 b02 = C0.f13182a;
            B0 b03 = new B0(c1189c, b0Var);
            c0372q.h0(b03);
            N4 = b03;
        }
        return AbstractC1250g.c(new C0743u(j5), (B0) N4, interfaceC1233B2, null, str2, null, c0372q, ((i5 << 3) & 896) | ((i5 << 6) & 57344), 8);
    }
}
