package U1;

import Q1.E;
import Q1.o;
import Q1.p;
import Q1.q;
import Q1.s;

/* loaded from: classes.dex */
public final class a implements o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7249a;

    /* renamed from: b, reason: collision with root package name */
    public final E f7250b;

    public a(int i5) {
        this.f7249a = i5;
        switch (i5) {
            case 1:
                this.f7250b = new E(35152, 2, "image/png");
                return;
            default:
                this.f7250b = new E(16973, 2, "image/bmp");
                return;
        }
    }

    private final void c() {
    }

    private final void g() {
    }

    @Override // Q1.o
    public final void a() {
        int i5 = this.f7249a;
    }

    @Override // Q1.o
    public final void d(long j5, long j6) {
        switch (this.f7249a) {
            case 0:
                this.f7250b.d(j5, j6);
                return;
            default:
                this.f7250b.d(j5, j6);
                return;
        }
    }

    @Override // Q1.o
    public final boolean e(p pVar) {
        switch (this.f7249a) {
            case 0:
                return this.f7250b.e(pVar);
            default:
                return this.f7250b.e(pVar);
        }
    }

    @Override // Q1.o
    public final int i(p pVar, s sVar) {
        switch (this.f7249a) {
            case 0:
                return this.f7250b.i(pVar, sVar);
            default:
                return this.f7250b.i(pVar, sVar);
        }
    }

    @Override // Q1.o
    public final void m(q qVar) {
        switch (this.f7249a) {
            case 0:
                this.f7250b.m(qVar);
                return;
            default:
                this.f7250b.m(qVar);
                return;
        }
    }
}
