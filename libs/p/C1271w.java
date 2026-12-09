package p;

import h1.C0792h;
import o.AbstractC1176O;
import o.AbstractC1188b;
import o.C1174M;
import o.C1175N;

/* renamed from: p.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1271w implements InterfaceC1252h {

    /* renamed from: a, reason: collision with root package name */
    public final D2.a f13544a;

    /* renamed from: b, reason: collision with root package name */
    public final B0 f13545b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f13546c;

    /* renamed from: d, reason: collision with root package name */
    public final r f13547d;

    /* renamed from: e, reason: collision with root package name */
    public final r f13548e;

    /* renamed from: f, reason: collision with root package name */
    public final r f13549f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f13550g;

    /* renamed from: h, reason: collision with root package name */
    public final long f13551h;

    public C1271w(C1272x c1272x, B0 b02, Object obj, r rVar) {
        D2.a aVar = new D2.a(c1272x.f13553a);
        this.f13544a = aVar;
        this.f13545b = b02;
        this.f13546c = obj;
        r rVar2 = (r) b02.f13180a.invoke(obj);
        this.f13547d = rVar2;
        this.f13548e = AbstractC1244d.k(rVar);
        this.f13550g = b02.f13181b.invoke(aVar.y(rVar2, rVar));
        if (((r) aVar.f1762q) == null) {
            aVar.f1762q = rVar2.c();
        }
        r rVar3 = (r) aVar.f1762q;
        if (rVar3 == null) {
            C3.l.j("velocityVector");
            throw null;
        }
        int b5 = rVar3.b();
        long j5 = 0;
        for (int i5 = 0; i5 < b5; i5++) {
            rVar2.getClass();
            j5 = Math.max(j5, ((long) (Math.exp(((C1175N) ((C0792h) aVar.f1760o).f9926o).b(rVar.a(i5)) / (AbstractC1176O.f12851a - 1.0d)) * 1000.0d)) * 1000000);
        }
        this.f13551h = j5;
        r k5 = AbstractC1244d.k(this.f13544a.z(j5, this.f13547d, rVar));
        this.f13549f = k5;
        int b6 = k5.b();
        for (int i6 = 0; i6 < b6; i6++) {
            r rVar4 = this.f13549f;
            float a5 = rVar4.a(i6);
            this.f13544a.getClass();
            this.f13544a.getClass();
            rVar4.e(m4.d.p(a5, -0.0f, 0.0f), i6);
        }
    }

    @Override // p.InterfaceC1252h
    public final boolean b() {
        return false;
    }

    @Override // p.InterfaceC1252h
    public final Object c(long j5) {
        if (h(j5)) {
            return this.f13550g;
        }
        B3.c cVar = this.f13545b.f13181b;
        D2.a aVar = this.f13544a;
        r rVar = (r) aVar.f1761p;
        r rVar2 = this.f13547d;
        if (rVar == null) {
            aVar.f1761p = rVar2.c();
        }
        r rVar3 = (r) aVar.f1761p;
        String str = "valueVector";
        if (rVar3 == null) {
            C3.l.j("valueVector");
            throw null;
        }
        int b5 = rVar3.b();
        int i5 = 0;
        while (i5 < b5) {
            r rVar4 = (r) aVar.f1761p;
            if (rVar4 == null) {
                C3.l.j(str);
                throw null;
            }
            float a5 = rVar2.a(i5);
            long j6 = j5 / 1000000;
            C1174M a6 = ((C1175N) ((C0792h) aVar.f1760o).f9926o).a(this.f13548e.a(i5));
            String str2 = str;
            long j7 = a6.f12848c;
            rVar4.e((Math.signum(a6.f12846a) * a6.f12847b * AbstractC1188b.a(j7 > 0 ? ((float) j6) / ((float) j7) : 1.0f).f12880a) + a5, i5);
            i5++;
            str = str2;
        }
        String str3 = str;
        r rVar5 = (r) aVar.f1761p;
        if (rVar5 != null) {
            return cVar.invoke(rVar5);
        }
        C3.l.j(str3);
        throw null;
    }

    @Override // p.InterfaceC1252h
    public final long d() {
        return this.f13551h;
    }

    @Override // p.InterfaceC1252h
    public final B0 e() {
        return this.f13545b;
    }

    @Override // p.InterfaceC1252h
    public final Object f() {
        return this.f13550g;
    }

    @Override // p.InterfaceC1252h
    public final r g(long j5) {
        if (h(j5)) {
            return this.f13549f;
        }
        return this.f13544a.z(j5, this.f13547d, this.f13548e);
    }
}
