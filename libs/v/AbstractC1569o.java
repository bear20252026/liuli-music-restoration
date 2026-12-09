package v;

import N.C0346d;
import N.C0372q;
import N.C0374r0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import f1.AbstractC0703a;
import java.util.HashMap;
import w0.AbstractC1623Q;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* renamed from: v.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1569o {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f15692a = c(true);

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f15693b = c(false);

    /* renamed from: c, reason: collision with root package name */
    public static final C1568n f15694c = C1568n.f15689b;

    public static final void a(Z.o oVar, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(-211209833);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(oVar) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i6 & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            int i7 = c0372q.f5679P;
            Z.o d5 = Z.a.d(c0372q, oVar);
            InterfaceC0365m0 n5 = c0372q.n();
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n = C1756i.f17171b;
            if (!(c0372q.f5680a instanceof InterfaceC0348e)) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n);
            } else {
                c0372q.k0();
            }
            C0346d.Y(C1756i.f17174e, c0372q, f15694c);
            C0346d.Y(C1756i.f17173d, c0372q, n5);
            C0346d.Y(C1756i.f17172c, c0372q, d5);
            C1755h c1755h = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i7))) {
                AbstractC0703a.l(i7, c0372q, i7, c1755h);
            }
            c0372q.q(true);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C.S(i5, 7, oVar);
        }
    }

    public static final void b(AbstractC1623Q abstractC1623Q, AbstractC1624S abstractC1624S, InterfaceC1615I interfaceC1615I, T0.k kVar, int i5, int i6, Z.c cVar) {
        Z.c cVar2;
        Object h5 = interfaceC1615I.h();
        C1566l c1566l = h5 instanceof C1566l ? (C1566l) h5 : null;
        AbstractC1623Q.e(abstractC1623Q, abstractC1624S, ((c1566l == null || (cVar2 = c1566l.f15683A) == null) ? cVar : cVar2).a(q0.c.d(abstractC1624S.f16034n, abstractC1624S.f16035o), q0.c.d(i5, i6), kVar));
    }

    public static final HashMap c(boolean z4) {
        HashMap hashMap = new HashMap(9);
        d(hashMap, z4, Z.b.f7908n);
        d(hashMap, z4, Z.b.f7909o);
        d(hashMap, z4, Z.b.f7910p);
        d(hashMap, z4, Z.b.f7911q);
        d(hashMap, z4, Z.b.f7912r);
        d(hashMap, z4, Z.b.f7913s);
        d(hashMap, z4, Z.b.f7914t);
        d(hashMap, z4, Z.b.f7915u);
        d(hashMap, z4, Z.b.f7916v);
        return hashMap;
    }

    public static final void d(HashMap hashMap, boolean z4, Z.g gVar) {
        hashMap.put(gVar, new C1571q(gVar, z4));
    }

    public static final InterfaceC1616J e(Z.c cVar, boolean z4) {
        InterfaceC1616J interfaceC1616J = (InterfaceC1616J) (z4 ? f15692a : f15693b).get(cVar);
        return interfaceC1616J == null ? new C1571q(cVar, z4) : interfaceC1616J;
    }
}
