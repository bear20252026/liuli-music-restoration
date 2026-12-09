package O1;

import D1.C0121f;
import D1.G;
import D1.J;
import D1.M;
import F1.C0167v;
import K1.A;

/* loaded from: classes.dex */
public final /* synthetic */ class x implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f6332n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0167v f6333o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0121f f6334p;

    public /* synthetic */ x(C0167v c0167v, C0121f c0121f, int i5) {
        this.f6332n = i5;
        this.f6333o = c0167v;
        this.f6334p = c0121f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6332n) {
            case 0:
                C0167v c0167v = this.f6333o;
                c0167v.getClass();
                int i5 = x1.y.f16720a;
                M m2 = c0167v.f2476b.f1342a;
                m2.getClass();
                E1.f fVar = m2.f1392q;
                E1.a Z4 = fVar.Z();
                fVar.a0(Z4, 1015, new E1.d(Z4, this.f6334p, 0));
                return;
            default:
                C0167v c0167v2 = this.f6333o;
                C0121f c0121f = this.f6334p;
                c0167v2.getClass();
                synchronized (c0121f) {
                }
                J j5 = c0167v2.f2476b;
                int i6 = x1.y.f16720a;
                E1.f fVar2 = j5.f1342a.f1392q;
                E1.a e5 = fVar2.e((A) fVar2.f1925q.f344e);
                fVar2.a0(e5, 1020, new G(e5, c0121f));
                return;
        }
    }
}
