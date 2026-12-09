package s0;

import N.U;
import N3.AbstractC0419y;
import N3.C0403h;
import N3.EnumC0418x;
import N3.InterfaceC0401f;
import N3.m0;
import java.util.ArrayList;
import java.util.List;
import r.C1370d;
import s3.C1495k;
import s3.InterfaceC1488d;
import y0.AbstractC1753f;
import y0.j0;

/* renamed from: s0.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1465B extends Z.n implements T0.b, j0 {

    /* renamed from: A, reason: collision with root package name */
    public Object f14593A;

    /* renamed from: B, reason: collision with root package name */
    public Object f14594B;

    /* renamed from: C, reason: collision with root package name */
    public Object[] f14595C;

    /* renamed from: D, reason: collision with root package name */
    public B3.e f14596D;

    /* renamed from: E, reason: collision with root package name */
    public m0 f14597E;
    public C1473h I;

    /* renamed from: F, reason: collision with root package name */
    public C1473h f14598F = v.f14666a;

    /* renamed from: G, reason: collision with root package name */
    public final P.d f14599G = new P.d(new z[16]);
    public final P.d H = new P.d(new z[16]);

    /* renamed from: J, reason: collision with root package name */
    public long f14600J = 0;

    public C1465B(Object obj, Object obj2, Object[] objArr, B3.e eVar) {
        this.f14593A = obj;
        this.f14594B = obj2;
        this.f14595C = objArr;
        this.f14596D = eVar;
    }

    @Override // Z.n
    public final void I0() {
        R0();
    }

    public final Object P0(B3.e eVar, InterfaceC1488d interfaceC1488d) {
        C0403h c0403h = new C0403h(1, e4.l.F(interfaceC1488d));
        c0403h.t();
        z zVar = new z(this, c0403h);
        synchronized (this.f14599G) {
            this.f14599G.b(zVar);
            new C1495k(t3.a.f14864n, e4.l.F(e4.l.v(eVar, zVar, zVar))).resumeWith(o3.z.f13166a);
        }
        c0403h.w(new C1370d(3, zVar));
        return c0403h.s();
    }

    public final void Q0(C1473h c1473h, EnumC1474i enumC1474i) {
        InterfaceC0401f interfaceC0401f;
        InterfaceC0401f interfaceC0401f2;
        synchronized (this.f14599G) {
            P.d dVar = this.H;
            dVar.c(dVar.f6367p, this.f14599G);
        }
        try {
            int ordinal = enumC1474i.ordinal();
            if (ordinal != 0) {
                if (ordinal == 1) {
                    P.d dVar2 = this.H;
                    int i5 = dVar2.f6367p;
                    if (i5 > 0) {
                        int i6 = i5 - 1;
                        Object[] objArr = dVar2.f6365n;
                        do {
                            z zVar = (z) objArr[i6];
                            if (enumC1474i == zVar.f14680q && (interfaceC0401f2 = zVar.f14679p) != null) {
                                zVar.f14679p = null;
                                interfaceC0401f2.resumeWith(c1473h);
                            }
                            i6--;
                        } while (i6 >= 0);
                    }
                } else if (ordinal != 2) {
                }
            }
            P.d dVar3 = this.H;
            int i7 = dVar3.f6367p;
            if (i7 > 0) {
                Object[] objArr2 = dVar3.f6365n;
                int i8 = 0;
                do {
                    z zVar2 = (z) objArr2[i8];
                    if (enumC1474i == zVar2.f14680q && (interfaceC0401f = zVar2.f14679p) != null) {
                        zVar2.f14679p = null;
                        interfaceC0401f.resumeWith(c1473h);
                    }
                    i8++;
                } while (i8 < i7);
            }
        } finally {
            this.H.g();
        }
    }

    public final void R0() {
        m0 m0Var = this.f14597E;
        if (m0Var != null) {
            m0Var.y(new U("Pointer input was reset", 4));
            this.f14597E = null;
        }
    }

    @Override // y0.j0
    public final void Z(C1473h c1473h, EnumC1474i enumC1474i, long j5) {
        this.f14600J = j5;
        if (enumC1474i == EnumC1474i.f14626n) {
            this.f14598F = c1473h;
        }
        if (this.f14597E == null) {
            this.f14597E = AbstractC0419y.s(D0(), null, EnumC0418x.f6109q, new C1464A(this, null), 1);
        }
        Q0(c1473h, enumC1474i);
        List list = c1473h.f14623a;
        int size = list.size();
        boolean z4 = false;
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                z4 = true;
                break;
            } else if (!AbstractC1480o.c((q) list.get(i5))) {
                break;
            } else {
                i5++;
            }
        }
        if (!(!z4)) {
            c1473h = null;
        }
        this.I = c1473h;
    }

    @Override // T0.b
    public final float a() {
        return AbstractC1753f.t(this).f16951D.a();
    }

    @Override // y0.j0
    public final void i0() {
        R0();
    }

    @Override // y0.j0
    public final void k0() {
        C1473h c1473h = this.I;
        if (c1473h == null) {
            return;
        }
        List list = c1473h.f14623a;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (!(!((q) list.get(i5)).f14641d)) {
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                for (int i6 = 0; i6 < size2; i6++) {
                    q qVar = (q) list.get(i6);
                    long j5 = qVar.f14638a;
                    boolean z4 = qVar.f14641d;
                    long j6 = qVar.f14639b;
                    long j7 = qVar.f14640c;
                    arrayList.add(new q(j5, j6, j7, false, qVar.f14642e, j6, j7, z4, z4, 1, 0L));
                }
                C1473h c1473h2 = new C1473h(arrayList, null);
                this.f14598F = c1473h2;
                Q0(c1473h2, EnumC1474i.f14626n);
                Q0(c1473h2, EnumC1474i.f14627o);
                Q0(c1473h2, EnumC1474i.f14628p);
                this.I = null;
                return;
            }
        }
    }

    @Override // y0.j0
    public final void n() {
        R0();
    }

    @Override // T0.b
    public final float r() {
        return AbstractC1753f.t(this).f16951D.r();
    }
}
