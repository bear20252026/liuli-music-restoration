package F1;

import c3.AbstractC0582K;
import c3.AbstractC0614r;

/* renamed from: F1.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0165t implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f2468n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f2469o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f2470p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ long f2471q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f2472r;

    public /* synthetic */ RunnableC0165t(Object obj, int i5, long j5, long j6, int i6) {
        this.f2468n = i6;
        this.f2472r = obj;
        this.f2469o = i5;
        this.f2470p = j5;
        this.f2471q = j6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f2472r;
        switch (this.f2468n) {
            case 0:
                C0167v c0167v = (C0167v) obj;
                c0167v.getClass();
                int i5 = x1.y.f16720a;
                E1.f fVar = c0167v.f2476b.f1342a.f1392q;
                E1.a Z4 = fVar.Z();
                fVar.a0(Z4, 1011, new E1.d(Z4, this.f2469o, this.f2470p, this.f2471q));
                return;
            default:
                E1.f fVar2 = ((N1.b) obj).f5914b;
                B0.b bVar = fVar2.f1925q;
                E1.a e5 = fVar2.e(((AbstractC0582K) bVar.f341b).isEmpty() ? null : (K1.A) AbstractC0614r.m((AbstractC0582K) bVar.f341b));
                fVar2.a0(e5, 1006, new E1.e(e5, this.f2469o, this.f2470p, this.f2471q));
                return;
        }
    }
}
