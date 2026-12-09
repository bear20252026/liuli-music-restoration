package O1;

import D1.C0131p;
import F1.C0167v;
import K1.A;

/* loaded from: classes.dex */
public final /* synthetic */ class v implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f6327n = 0;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0167v f6328o;

    public /* synthetic */ v(C0167v c0167v, int i5, long j5) {
        this.f6328o = c0167v;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0167v c0167v = this.f6328o;
        int i5 = this.f6327n;
        c0167v.getClass();
        switch (i5) {
            case 0:
                int i6 = x1.y.f16720a;
                E1.f fVar = c0167v.f2476b.f1342a.f1392q;
                fVar.a0(fVar.e((A) fVar.f1925q.f344e), 1018, new C0131p(16));
                return;
            default:
                int i7 = x1.y.f16720a;
                E1.f fVar2 = c0167v.f2476b.f1342a.f1392q;
                fVar2.a0(fVar2.e((A) fVar2.f1925q.f344e), 1021, new C0131p(22));
                return;
        }
    }

    public /* synthetic */ v(C0167v c0167v, long j5, int i5) {
        this.f6328o = c0167v;
    }
}
