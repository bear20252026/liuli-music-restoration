package J;

import N.C0351f0;
import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import f0.C0699c;
import f0.C0702f;
import f1.AbstractC0703a;
import g0.C0743u;
import h1.C0792h;
import i0.C0814g;
import i0.InterfaceC0811d;
import j3.C0853D;
import java.util.ArrayList;
import m.C1007l;
import p.A0;
import p.AbstractC1232A;
import p.AbstractC1244d;
import p.C1242c;
import p3.AbstractC1306n;
import s.C1415b;
import s0.AbstractC1480o;
import s0.C1472g;
import u.C1509a;
import u.C1510b;
import x.C1682C;

/* loaded from: classes.dex */
public final class E {

    /* renamed from: a, reason: collision with root package name */
    public boolean f3252a;

    /* renamed from: b, reason: collision with root package name */
    public Object f3253b;

    /* renamed from: c, reason: collision with root package name */
    public Object f3254c = AbstractC1244d.a(0.0f);

    /* renamed from: d, reason: collision with root package name */
    public Object f3255d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public Object f3256e;

    public E(B3.a aVar, boolean z4) {
        this.f3252a = z4;
        this.f3253b = aVar;
    }

    public void a(InterfaceC0811d interfaceC0811d, float f5, long j5) {
        float floatValue = ((Number) ((C1242c) this.f3254c).d()).floatValue();
        if (floatValue > 0.0f) {
            long c5 = C0743u.c(floatValue, j5);
            if (!this.f3252a) {
                interfaceC0811d.R(c5, f5, (r19 & 4) != 0 ? interfaceC0811d.Y() : 0L, 1.0f, (r19 & 16) != 0 ? C0814g.f9978a : null, null, 3);
                return;
            }
            float d5 = C0702f.d(interfaceC0811d.d());
            float b5 = C0702f.b(interfaceC0811d.d());
            B2.C H = interfaceC0811d.H();
            long P4 = H.P();
            H.I().n();
            try {
                ((B2.C) ((C0792h) H.f450o).f9926o).I().i(0.0f, 0.0f, d5, b5, 1);
                interfaceC0811d.R(c5, f5, (r19 & 4) != 0 ? interfaceC0811d.Y() : 0L, 1.0f, (r19 & 16) != 0 ? C0814g.f9978a : null, null, 3);
            } finally {
                AbstractC0703a.o(H, P4);
            }
        }
    }

    public int b() {
        return ((C0351f0) this.f3253b).j();
    }

    public int c() {
        return ((C0351f0) this.f3254c).j();
    }

    public void d(u.k kVar, InterfaceC0417w interfaceC0417w) {
        boolean z4 = kVar instanceof u.i;
        ArrayList arrayList = (ArrayList) this.f3255d;
        if (z4) {
            arrayList.add(kVar);
        } else if (kVar instanceof u.j) {
            arrayList.remove(((u.j) kVar).f14886a);
        } else if (kVar instanceof u.f) {
            arrayList.add(kVar);
        } else if (kVar instanceof u.g) {
            arrayList.remove(((u.g) kVar).f14882a);
        } else if (kVar instanceof C1510b) {
            arrayList.add(kVar);
        } else if (kVar instanceof u.c) {
            arrayList.remove(((u.c) kVar).f14875a);
        } else if (!(kVar instanceof C1509a)) {
            return;
        } else {
            arrayList.remove(((C1509a) kVar).f14874a);
        }
        u.k kVar2 = (u.k) AbstractC1306n.u0(arrayList);
        if (C3.l.a((u.k) this.f3256e, kVar2)) {
            return;
        }
        if (kVar2 != null) {
            h hVar = (h) ((B3.a) this.f3253b).a();
            float f5 = z4 ? hVar.f3290c : kVar instanceof u.f ? hVar.f3289b : kVar instanceof C1510b ? hVar.f3288a : 0.0f;
            A0 a02 = v.f3334a;
            boolean z5 = kVar2 instanceof u.i;
            A0 a03 = v.f3334a;
            if (!z5) {
                if (kVar2 instanceof u.f) {
                    a03 = new A0(45, AbstractC1232A.f13176b, 2);
                } else if (kVar2 instanceof C1510b) {
                    a03 = new A0(45, AbstractC1232A.f13176b, 2);
                }
            }
            AbstractC0419y.s(interfaceC0417w, null, null, new C(this, f5, a03, null), 3);
        } else {
            u.k kVar3 = (u.k) this.f3256e;
            A0 a04 = v.f3334a;
            boolean z6 = kVar3 instanceof u.i;
            A0 a05 = v.f3334a;
            if (!z6 && !(kVar3 instanceof u.f) && (kVar3 instanceof C1510b)) {
                a05 = new A0(150, AbstractC1232A.f13176b, 2);
            }
            AbstractC0419y.s(interfaceC0417w, null, null, new D(this, a05, null), 3);
        }
        this.f3256e = kVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int e(C0853D c0853d, s0.u uVar, boolean z4) {
        Object[] objArr;
        B2.C c5;
        int i5;
        y0.r rVar = (y0.r) this.f3256e;
        if (this.f3252a) {
            return 0;
        }
        try {
            this.f3252a = true;
            C0853D t4 = ((C0792h) this.f3255d).t(c0853d, uVar);
            C1007l c1007l = (C1007l) t4.f10393n;
            int e5 = c1007l.e();
            for (int i6 = 0; i6 < e5; i6++) {
                s0.q qVar = (s0.q) c1007l.f(i6);
                if (!qVar.f14641d && !qVar.f14645h) {
                }
                objArr = false;
                break;
            }
            objArr = true;
            int e6 = c1007l.e();
            int i7 = 0;
            while (true) {
                c5 = (B2.C) this.f3254c;
                if (i7 >= e6) {
                    break;
                }
                s0.q qVar2 = (s0.q) c1007l.f(i7);
                if (objArr != false || AbstractC1480o.a(qVar2)) {
                    ((y0.D) this.f3253b).w(qVar2.f14640c, (y0.r) this.f3256e, AbstractC1480o.e(qVar2.f14646i, 1), true);
                    if (!rVar.isEmpty()) {
                        c5.y(qVar2.f14638a, rVar, AbstractC1480o.a(qVar2));
                        rVar.clear();
                    }
                }
                i7++;
            }
            ((C1415b) c5.f451p).d();
            boolean D4 = c5.D(t4, z4);
            int e7 = c1007l.e();
            int i8 = 0;
            while (true) {
                if (i8 >= e7) {
                    i5 = 0;
                    break;
                }
                s0.q qVar3 = (s0.q) c1007l.f(i8);
                if ((!C0699c.b(AbstractC1480o.h(qVar3, true), 0L)) && qVar3.b()) {
                    i5 = 2;
                    break;
                }
                i8++;
            }
            int i9 = (D4 ? 1 : 0) | i5;
            this.f3252a = false;
            return i9;
        } catch (Throwable th) {
            this.f3252a = false;
            throw th;
        }
    }

    public void f() {
        if (this.f3252a) {
            return;
        }
        C1007l c1007l = (C1007l) ((C0792h) this.f3255d).f9926o;
        int i5 = c1007l.f11576q;
        Object[] objArr = c1007l.f11575p;
        int i6 = 0;
        for (int i7 = 0; i7 < i5; i7++) {
            objArr[i7] = null;
        }
        c1007l.f11576q = 0;
        c1007l.f11573n = false;
        B2.C c5 = (B2.C) this.f3254c;
        P.d dVar = ((C1415b) c5.f451p).f14401a;
        int i8 = dVar.f6367p;
        if (i8 > 0) {
            Object[] objArr2 = dVar.f6365n;
            do {
                ((C1472g) objArr2[i6]).f();
                i6++;
            } while (i6 < i8);
        }
        ((C1415b) c5.f451p).f14401a.g();
    }

    public void g(int i5, int i6) {
        if (i5 >= 0.0f) {
            ((C0351f0) this.f3253b).k(i5);
            ((C1682C) this.f3256e).a(i5);
            ((C0351f0) this.f3254c).k(i6);
        } else {
            throw new IllegalArgumentException(("Index should be non-negative (" + i5 + ')').toString());
        }
    }
}
