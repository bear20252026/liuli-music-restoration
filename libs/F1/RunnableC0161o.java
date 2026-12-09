package F1;

import D1.C0121f;
import D1.C0131p;

/* renamed from: F1.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0161o implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f2452n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0167v f2453o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0121f f2454p;

    public /* synthetic */ RunnableC0161o(C0167v c0167v, C0121f c0121f, int i5) {
        this.f2452n = i5;
        this.f2453o = c0167v;
        this.f2454p = c0121f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2452n) {
            case 0:
                C0167v c0167v = this.f2453o;
                c0167v.getClass();
                int i5 = x1.y.f16720a;
                D1.M m2 = c0167v.f2476b.f1342a;
                m2.getClass();
                E1.f fVar = m2.f1392q;
                E1.a Z4 = fVar.Z();
                fVar.a0(Z4, 1007, new E1.d(Z4, this.f2454p, 26));
                return;
            default:
                C0167v c0167v2 = this.f2453o;
                C0121f c0121f = this.f2454p;
                c0167v2.getClass();
                synchronized (c0121f) {
                }
                D1.J j5 = c0167v2.f2476b;
                int i6 = x1.y.f16720a;
                E1.f fVar2 = j5.f1342a.f1392q;
                fVar2.a0(fVar2.e((K1.A) fVar2.f1925q.f344e), 1013, new C0131p(23));
                return;
        }
    }
}
