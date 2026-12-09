package w2;

import Q1.I;
import u1.C1529p;
import u1.C1530q;
import u1.M;

/* loaded from: classes.dex */
public final class t implements InterfaceC1677h {

    /* renamed from: a, reason: collision with root package name */
    public final x1.r f16446a;

    /* renamed from: b, reason: collision with root package name */
    public final Q1.A f16447b;

    /* renamed from: c, reason: collision with root package name */
    public final String f16448c;

    /* renamed from: d, reason: collision with root package name */
    public final int f16449d;

    /* renamed from: e, reason: collision with root package name */
    public I f16450e;

    /* renamed from: f, reason: collision with root package name */
    public String f16451f;

    /* renamed from: g, reason: collision with root package name */
    public int f16452g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f16453h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f16454i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f16455j;

    /* renamed from: k, reason: collision with root package name */
    public long f16456k;

    /* renamed from: l, reason: collision with root package name */
    public int f16457l;

    /* renamed from: m, reason: collision with root package name */
    public long f16458m;

    /* JADX WARN: Type inference failed for: r0v1, types: [Q1.A, java.lang.Object] */
    public t(String str, int i5) {
        x1.r rVar = new x1.r(4);
        this.f16446a = rVar;
        rVar.f16706a[0] = -1;
        this.f16447b = new Object();
        this.f16458m = -9223372036854775807L;
        this.f16448c = str;
        this.f16449d = i5;
    }

    @Override // w2.InterfaceC1677h
    public final void a() {
        this.f16452g = 0;
        this.f16453h = 0;
        this.f16455j = false;
        this.f16458m = -9223372036854775807L;
    }

    @Override // w2.InterfaceC1677h
    public final void c(x1.r rVar) {
        x1.c.j(this.f16450e);
        while (rVar.a() > 0) {
            int i5 = this.f16452g;
            x1.r rVar2 = this.f16446a;
            if (i5 == 0) {
                byte[] bArr = rVar.f16706a;
                int i6 = rVar.f16707b;
                int i7 = rVar.f16708c;
                while (true) {
                    if (i6 >= i7) {
                        rVar.G(i7);
                        break;
                    }
                    byte b5 = bArr[i6];
                    boolean z4 = (b5 & 255) == 255;
                    boolean z5 = this.f16455j && (b5 & 224) == 224;
                    this.f16455j = z4;
                    if (z5) {
                        rVar.G(i6 + 1);
                        this.f16455j = false;
                        rVar2.f16706a[1] = bArr[i6];
                        this.f16453h = 2;
                        this.f16452g = 1;
                        break;
                    }
                    i6++;
                }
            } else if (i5 == 1) {
                int min = Math.min(rVar.a(), 4 - this.f16453h);
                rVar.e(rVar2.f16706a, this.f16453h, min);
                int i8 = this.f16453h + min;
                this.f16453h = i8;
                if (i8 >= 4) {
                    rVar2.G(0);
                    int g5 = rVar2.g();
                    Q1.A a5 = this.f16447b;
                    if (a5.a(g5)) {
                        this.f16457l = a5.f6513b;
                        if (!this.f16454i) {
                            this.f16456k = (a5.f6517f * 1000000) / a5.f6514c;
                            C1529p c1529p = new C1529p();
                            c1529p.f15394a = this.f16451f;
                            c1529p.f15406m = M.i((String) a5.f6518g);
                            c1529p.f15407n = 4096;
                            c1529p.f15386A = a5.f6515d;
                            c1529p.f15387B = a5.f6514c;
                            c1529p.f15397d = this.f16448c;
                            c1529p.f15399f = this.f16449d;
                            this.f16450e.d(new C1530q(c1529p));
                            this.f16454i = true;
                        }
                        rVar2.G(0);
                        this.f16450e.c(rVar2, 4, 0);
                        this.f16452g = 2;
                    } else {
                        this.f16453h = 0;
                        this.f16452g = 1;
                    }
                }
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException();
                }
                int min2 = Math.min(rVar.a(), this.f16457l - this.f16453h);
                this.f16450e.c(rVar, min2, 0);
                int i9 = this.f16453h + min2;
                this.f16453h = i9;
                if (i9 >= this.f16457l) {
                    x1.c.i(this.f16458m != -9223372036854775807L);
                    this.f16450e.b(this.f16458m, 1, this.f16457l, 0, null);
                    this.f16458m += this.f16456k;
                    this.f16453h = 0;
                    this.f16452g = 0;
                }
            }
        }
    }

    @Override // w2.InterfaceC1677h
    public final void d(boolean z4) {
    }

    @Override // w2.InterfaceC1677h
    public final void e(Q1.q qVar, C1668G c1668g) {
        c1668g.a();
        c1668g.b();
        this.f16451f = c1668g.f16220e;
        c1668g.b();
        this.f16450e = qVar.z(c1668g.f16219d, 1);
    }

    @Override // w2.InterfaceC1677h
    public final void f(long j5, int i5) {
        this.f16458m = j5;
    }
}
