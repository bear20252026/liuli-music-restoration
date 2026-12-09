package w2;

import Q1.I;
import java.util.Collections;
import java.util.List;
import u1.C1529p;
import u1.C1530q;
import u1.M;

/* renamed from: w2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1676g implements InterfaceC1677h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16292a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f16293b;

    /* renamed from: c, reason: collision with root package name */
    public long f16294c;

    /* renamed from: d, reason: collision with root package name */
    public int f16295d;

    /* renamed from: e, reason: collision with root package name */
    public int f16296e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f16297f;

    /* renamed from: g, reason: collision with root package name */
    public Object f16298g;

    public C1676g(List list) {
        this.f16292a = 0;
        this.f16297f = list;
        this.f16298g = new I[list.size()];
        this.f16294c = -9223372036854775807L;
    }

    @Override // w2.InterfaceC1677h
    public final void a() {
        switch (this.f16292a) {
            case 0:
                this.f16293b = false;
                this.f16294c = -9223372036854775807L;
                return;
            default:
                this.f16293b = false;
                this.f16294c = -9223372036854775807L;
                return;
        }
    }

    @Override // w2.InterfaceC1677h
    public final void c(x1.r rVar) {
        boolean z4;
        boolean z5;
        switch (this.f16292a) {
            case 0:
                if (this.f16293b) {
                    if (this.f16295d == 2) {
                        if (rVar.a() == 0) {
                            z5 = false;
                        } else {
                            if (rVar.u() != 32) {
                                this.f16293b = false;
                            }
                            this.f16295d--;
                            z5 = this.f16293b;
                        }
                        if (!z5) {
                            return;
                        }
                    }
                    if (this.f16295d == 1) {
                        if (rVar.a() == 0) {
                            z4 = false;
                        } else {
                            if (rVar.u() != 0) {
                                this.f16293b = false;
                            }
                            this.f16295d--;
                            z4 = this.f16293b;
                        }
                        if (!z4) {
                            return;
                        }
                    }
                    int i5 = rVar.f16707b;
                    int a5 = rVar.a();
                    for (I i6 : (I[]) this.f16298g) {
                        rVar.G(i5);
                        i6.c(rVar, a5, 0);
                    }
                    this.f16296e += a5;
                    return;
                }
                return;
            default:
                x1.c.j((I) this.f16298g);
                if (this.f16293b) {
                    int a6 = rVar.a();
                    int i7 = this.f16296e;
                    if (i7 < 10) {
                        int min = Math.min(a6, 10 - i7);
                        byte[] bArr = rVar.f16706a;
                        int i8 = rVar.f16707b;
                        x1.r rVar2 = (x1.r) this.f16297f;
                        System.arraycopy(bArr, i8, rVar2.f16706a, this.f16296e, min);
                        if (this.f16296e + min == 10) {
                            rVar2.G(0);
                            if (73 != rVar2.u() || 68 != rVar2.u() || 51 != rVar2.u()) {
                                x1.c.x("Id3Reader", "Discarding invalid ID3 tag");
                                this.f16293b = false;
                                return;
                            } else {
                                rVar2.H(3);
                                this.f16295d = rVar2.t() + 10;
                            }
                        }
                    }
                    int min2 = Math.min(a6, this.f16295d - this.f16296e);
                    ((I) this.f16298g).c(rVar, min2, 0);
                    this.f16296e += min2;
                    return;
                }
                return;
        }
    }

    @Override // w2.InterfaceC1677h
    public final void d(boolean z4) {
        int i5;
        switch (this.f16292a) {
            case 0:
                if (this.f16293b) {
                    x1.c.i(this.f16294c != -9223372036854775807L);
                    for (I i6 : (I[]) this.f16298g) {
                        i6.b(this.f16294c, 1, this.f16296e, 0, null);
                    }
                    this.f16293b = false;
                    return;
                }
                return;
            default:
                x1.c.j((I) this.f16298g);
                if (this.f16293b && (i5 = this.f16295d) != 0 && this.f16296e == i5) {
                    x1.c.i(this.f16294c != -9223372036854775807L);
                    ((I) this.f16298g).b(this.f16294c, 1, this.f16295d, 0, null);
                    this.f16293b = false;
                    return;
                }
                return;
        }
    }

    @Override // w2.InterfaceC1677h
    public final void e(Q1.q qVar, C1668G c1668g) {
        switch (this.f16292a) {
            case 0:
                int i5 = 0;
                while (true) {
                    I[] iArr = (I[]) this.f16298g;
                    if (i5 >= iArr.length) {
                        return;
                    }
                    C1667F c1667f = (C1667F) ((List) this.f16297f).get(i5);
                    c1668g.a();
                    c1668g.b();
                    I z4 = qVar.z(c1668g.f16219d, 3);
                    C1529p c1529p = new C1529p();
                    c1668g.b();
                    c1529p.f15394a = c1668g.f16220e;
                    c1529p.f15406m = M.i("application/dvbsubs");
                    c1529p.f15409p = Collections.singletonList(c1667f.f16215b);
                    c1529p.f15397d = c1667f.f16214a;
                    z4.d(new C1530q(c1529p));
                    iArr[i5] = z4;
                    i5++;
                }
            default:
                c1668g.a();
                c1668g.b();
                I z5 = qVar.z(c1668g.f16219d, 5);
                this.f16298g = z5;
                C1529p c1529p2 = new C1529p();
                c1668g.b();
                c1529p2.f15394a = c1668g.f16220e;
                c1529p2.f15406m = M.i("application/id3");
                z5.d(new C1530q(c1529p2));
                return;
        }
    }

    @Override // w2.InterfaceC1677h
    public final void f(long j5, int i5) {
        switch (this.f16292a) {
            case 0:
                if ((i5 & 4) == 0) {
                    return;
                }
                this.f16293b = true;
                this.f16294c = j5;
                this.f16296e = 0;
                this.f16295d = 2;
                return;
            default:
                if ((i5 & 4) == 0) {
                    return;
                }
                this.f16293b = true;
                this.f16294c = j5;
                this.f16295d = 0;
                this.f16296e = 0;
                return;
        }
    }

    public C1676g() {
        this.f16292a = 1;
        this.f16297f = new x1.r(10);
        this.f16294c = -9223372036854775807L;
    }
}
