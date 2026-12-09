package p;

import C.C0074g;
import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import N.U0;
import e4.AbstractC0691c;
import java.util.Map;

/* renamed from: p.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1250g {

    /* renamed from: a, reason: collision with root package name */
    public static final C1251g0 f13391a = AbstractC1244d.q(0.0f, 0.0f, null, 7);

    /* renamed from: b, reason: collision with root package name */
    public static final C1251g0 f13392b;

    static {
        Map map = L0.f13250a;
        f13392b = AbstractC1244d.q(0.0f, 0.0f, new T0.e(0.1f), 3);
        AbstractC0691c.i(0.5f, 0.5f);
        e3.d.r(0.5f, 0.5f);
    }

    public static final U0 a(float f5, InterfaceC1233B interfaceC1233B, String str, C0372q c0372q, int i5, int i6) {
        if ((i6 & 2) != 0) {
            interfaceC1233B = f13392b;
        }
        InterfaceC1233B interfaceC1233B2 = interfaceC1233B;
        if ((i6 & 4) != 0) {
            str = "DpAnimation";
        }
        return c(new T0.e(f5), C0.f13184c, interfaceC1233B2, null, str, null, c0372q, ((i5 << 3) & 896) | ((i5 << 6) & 57344), 8);
    }

    public static final U0 b(float f5, InterfaceC1233B interfaceC1233B, String str, C0372q c0372q, int i5, int i6) {
        InterfaceC1233B interfaceC1233B2;
        int i7 = i6 & 2;
        C1251g0 c1251g0 = f13391a;
        InterfaceC1233B interfaceC1233B3 = i7 != 0 ? c1251g0 : interfaceC1233B;
        String str2 = (i6 & 8) != 0 ? "FloatAnimation" : str;
        if (interfaceC1233B3 == c1251g0) {
            c0372q.X(1125598679);
            boolean d5 = c0372q.d(0.01f);
            Object N4 = c0372q.N();
            if (d5 || N4 == C0364m.f5651a) {
                N4 = AbstractC1244d.q(0.0f, 0.0f, Float.valueOf(0.01f), 3);
                c0372q.h0(N4);
            }
            c0372q.q(false);
            interfaceC1233B2 = (C1251g0) N4;
        } else {
            c0372q.X(1125708605);
            c0372q.q(false);
            interfaceC1233B2 = interfaceC1233B3;
        }
        return c(Float.valueOf(f5), C0.f13182a, interfaceC1233B2, Float.valueOf(0.01f), str2, null, c0372q, (i5 << 3) & 57344, 0);
    }

    public static final U0 c(Object obj, B0 b02, InterfaceC1260l interfaceC1260l, Float f5, String str, B3.c cVar, C0372q c0372q, int i5, int i6) {
        InterfaceC1260l interfaceC1260l2 = interfaceC1260l;
        Object obj2 = C0364m.f5651a;
        Float f6 = (i6 & 8) != 0 ? null : f5;
        Object N4 = c0372q.N();
        if (N4 == obj2) {
            N4 = C0346d.Q(null, N.V.f5595s);
            c0372q.h0(N4);
        }
        InterfaceC0341a0 interfaceC0341a0 = (InterfaceC0341a0) N4;
        Object N5 = c0372q.N();
        if (N5 == obj2) {
            N5 = new C1242c(obj, b02, f6);
            c0372q.h0(N5);
        }
        C1242c c1242c = (C1242c) N5;
        InterfaceC0341a0 U4 = C0346d.U(cVar, c0372q);
        if (f6 != null && (interfaceC1260l2 instanceof C1251g0)) {
            C1251g0 c1251g0 = (C1251g0) interfaceC1260l2;
            if (!C3.l.a(c1251g0.f13395c, f6)) {
                interfaceC1260l2 = new C1251g0(c1251g0.f13393a, c1251g0.f13394b, f6);
            }
        }
        InterfaceC0341a0 U5 = C0346d.U(interfaceC1260l2, c0372q);
        Object N6 = c0372q.N();
        if (N6 == obj2) {
            N6 = q0.c.a(-1, 6, null);
            c0372q.h0(N6);
        }
        P3.k kVar = (P3.k) N6;
        boolean i7 = c0372q.i(kVar) | ((((i5 & 14) ^ 6) > 4 && c0372q.i(obj)) || (i5 & 6) == 4);
        Object N7 = c0372q.N();
        if (i7 || N7 == obj2) {
            N7 = new C0074g(kVar, 8, obj);
            c0372q.h0(N7);
        }
        C0346d.g((B3.a) N7, c0372q);
        boolean i8 = c0372q.i(kVar) | c0372q.i(c1242c) | c0372q.g(U5) | c0372q.g(U4);
        Object N8 = c0372q.N();
        if (i8 || N8 == obj2) {
            N8 = new C1248f(kVar, c1242c, U5, U4, null);
            c0372q.h0(N8);
        }
        C0346d.e((B3.e) N8, c0372q, kVar);
        U0 u02 = (U0) interfaceC0341a0.getValue();
        return u02 == null ? c1242c.f13331c : u02;
    }
}
