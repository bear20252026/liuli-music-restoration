package T1;

import Q1.C0439k;
import Q1.E;
import Q1.o;
import Q1.p;
import Q1.q;
import Q1.s;
import x1.r;

/* loaded from: classes.dex */
public final class a implements o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7214a;

    /* renamed from: b, reason: collision with root package name */
    public final r f7215b;

    /* renamed from: c, reason: collision with root package name */
    public final E f7216c;

    public a(int i5) {
        this.f7214a = i5;
        switch (i5) {
            case 1:
                this.f7215b = new r(4);
                this.f7216c = new E(-1, -1, "image/heif");
                return;
            case 2:
                this.f7215b = new r(4);
                this.f7216c = new E(-1, -1, "image/webp");
                return;
            default:
                this.f7215b = new r(4);
                this.f7216c = new E(-1, -1, "image/avif");
                return;
        }
    }

    private final void c() {
    }

    private final void g() {
    }

    private final void h() {
    }

    @Override // Q1.o
    public final void a() {
        int i5 = this.f7214a;
    }

    @Override // Q1.o
    public final void d(long j5, long j6) {
        switch (this.f7214a) {
            case 0:
                this.f7216c.d(j5, j6);
                return;
            case 1:
                this.f7216c.d(j5, j6);
                return;
            default:
                this.f7216c.d(j5, j6);
                return;
        }
    }

    @Override // Q1.o
    public final boolean e(p pVar) {
        switch (this.f7214a) {
            case 0:
                C0439k c0439k = (C0439k) pVar;
                c0439k.k(4, false);
                r rVar = this.f7215b;
                rVar.D(4);
                c0439k.i(rVar.f16706a, 0, 4, false);
                if (rVar.w() != 1718909296) {
                    return false;
                }
                rVar.D(4);
                c0439k.i(rVar.f16706a, 0, 4, false);
                return rVar.w() == ((long) 1635150182);
            case 1:
                C0439k c0439k2 = (C0439k) pVar;
                c0439k2.k(4, false);
                r rVar2 = this.f7215b;
                rVar2.D(4);
                c0439k2.i(rVar2.f16706a, 0, 4, false);
                if (rVar2.w() != 1718909296) {
                    return false;
                }
                rVar2.D(4);
                c0439k2.i(rVar2.f16706a, 0, 4, false);
                return rVar2.w() == ((long) 1751476579);
            default:
                r rVar3 = this.f7215b;
                rVar3.D(4);
                C0439k c0439k3 = (C0439k) pVar;
                c0439k3.i(rVar3.f16706a, 0, 4, false);
                if (rVar3.w() != 1380533830) {
                    return false;
                }
                c0439k3.k(4, false);
                rVar3.D(4);
                c0439k3.i(rVar3.f16706a, 0, 4, false);
                return rVar3.w() == 1464156752;
        }
    }

    @Override // Q1.o
    public final int i(p pVar, s sVar) {
        switch (this.f7214a) {
            case 0:
                return this.f7216c.i(pVar, sVar);
            case 1:
                return this.f7216c.i(pVar, sVar);
            default:
                return this.f7216c.i(pVar, sVar);
        }
    }

    @Override // Q1.o
    public final void m(q qVar) {
        switch (this.f7214a) {
            case 0:
                this.f7216c.m(qVar);
                return;
            case 1:
                this.f7216c.m(qVar);
                return;
            default:
                this.f7216c.m(qVar);
                return;
        }
    }
}
