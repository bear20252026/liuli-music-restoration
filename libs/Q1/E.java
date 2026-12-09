package Q1;

import u1.C1529p;
import u1.C1530q;
import u1.M;

/* loaded from: classes.dex */
public final class E implements o {

    /* renamed from: a, reason: collision with root package name */
    public final int f6524a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6525b;

    /* renamed from: c, reason: collision with root package name */
    public final String f6526c;

    /* renamed from: d, reason: collision with root package name */
    public int f6527d;

    /* renamed from: e, reason: collision with root package name */
    public int f6528e;

    /* renamed from: f, reason: collision with root package name */
    public q f6529f;

    /* renamed from: g, reason: collision with root package name */
    public I f6530g;

    public E(int i5, int i6, String str) {
        this.f6524a = i5;
        this.f6525b = i6;
        this.f6526c = str;
    }

    @Override // Q1.o
    public final void a() {
    }

    @Override // Q1.o
    public final void d(long j5, long j6) {
        if (j5 == 0 || this.f6528e == 1) {
            this.f6528e = 1;
            this.f6527d = 0;
        }
    }

    @Override // Q1.o
    public final boolean e(p pVar) {
        int i5 = this.f6525b;
        int i6 = this.f6524a;
        x1.c.i((i6 == -1 || i5 == -1) ? false : true);
        x1.r rVar = new x1.r(i5);
        ((C0439k) pVar).i(rVar.f16706a, 0, i5, false);
        return rVar.A() == i6;
    }

    @Override // Q1.o
    public final int i(p pVar, s sVar) {
        int i5 = this.f6528e;
        if (i5 != 1) {
            if (i5 == 2) {
                return -1;
            }
            throw new IllegalStateException();
        }
        I i6 = this.f6530g;
        i6.getClass();
        int a5 = i6.a(pVar, 1024, true);
        if (a5 == -1) {
            this.f6528e = 2;
            this.f6530g.b(0L, 1, this.f6527d, 0, null);
            this.f6527d = 0;
        } else {
            this.f6527d += a5;
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [Q1.C, java.lang.Object] */
    @Override // Q1.o
    public final void m(q qVar) {
        this.f6529f = qVar;
        I z4 = qVar.z(1024, 4);
        this.f6530g = z4;
        C1529p c1529p = new C1529p();
        c1529p.f15406m = M.i(this.f6526c);
        z4.d(new C1530q(c1529p));
        this.f6529f.k();
        this.f6529f.K(new Object());
        this.f6528e = 1;
    }
}
