package D1;

import android.util.Pair;

/* loaded from: classes.dex */
public final /* synthetic */ class g0 implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f1576n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ E.v f1577o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Pair f1578p;

    public /* synthetic */ g0(E.v vVar, Pair pair, int i5) {
        this.f1576n = i5;
        this.f1577o = vVar;
        this.f1578p = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1576n) {
            case 0:
                E1.f fVar = ((m0) this.f1577o.f1835p).f1648h;
                Pair pair = this.f1578p;
                fVar.S(((Integer) pair.first).intValue(), (K1.A) pair.second);
                return;
            case 1:
                E1.f fVar2 = ((m0) this.f1577o.f1835p).f1648h;
                Pair pair2 = this.f1578p;
                fVar2.D(((Integer) pair2.first).intValue(), (K1.A) pair2.second);
                return;
            case 2:
                E1.f fVar3 = ((m0) this.f1577o.f1835p).f1648h;
                Pair pair3 = this.f1578p;
                fVar3.O(((Integer) pair3.first).intValue(), (K1.A) pair3.second);
                return;
            default:
                E1.f fVar4 = ((m0) this.f1577o.f1835p).f1648h;
                Pair pair4 = this.f1578p;
                fVar4.w(((Integer) pair4.first).intValue(), (K1.A) pair4.second);
                return;
        }
    }
}
