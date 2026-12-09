package O1;

import D1.C0131p;
import D1.G;
import D1.M;
import F1.C0167v;

/* loaded from: classes.dex */
public final /* synthetic */ class w implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0167v f6329n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f6330o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f6331p;

    public /* synthetic */ w(C0167v c0167v, Object obj, long j5) {
        this.f6329n = c0167v;
        this.f6330o = obj;
        this.f6331p = j5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0167v c0167v = this.f6329n;
        c0167v.getClass();
        int i5 = x1.y.f16720a;
        M m2 = c0167v.f2476b.f1342a;
        E1.f fVar = m2.f1392q;
        E1.a Z4 = fVar.Z();
        Object obj = this.f6330o;
        fVar.a0(Z4, 26, new G(Z4, obj, this.f6331p));
        if (m2.f1359N == obj) {
            m2.f1386k.f(26, new C0131p(1));
        }
    }
}
