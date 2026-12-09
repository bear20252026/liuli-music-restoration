package D1;

import K1.C0316w;
import android.util.Pair;

/* loaded from: classes.dex */
public final /* synthetic */ class f0 implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f1566n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ E.v f1567o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Pair f1568p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ K1.r f1569q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C0316w f1570r;

    public /* synthetic */ f0(E.v vVar, Pair pair, K1.r rVar, C0316w c0316w, int i5) {
        this.f1566n = i5;
        this.f1567o = vVar;
        this.f1568p = pair;
        this.f1569q = rVar;
        this.f1570r = c0316w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1566n) {
            case 0:
                E1.f fVar = ((m0) this.f1567o.f1835p).f1648h;
                Pair pair = this.f1568p;
                fVar.i(((Integer) pair.first).intValue(), (K1.A) pair.second, this.f1569q, this.f1570r);
                return;
            case 1:
                E1.f fVar2 = ((m0) this.f1567o.f1835p).f1648h;
                Pair pair2 = this.f1568p;
                fVar2.F(((Integer) pair2.first).intValue(), (K1.A) pair2.second, this.f1569q, this.f1570r);
                return;
            default:
                E1.f fVar3 = ((m0) this.f1567o.f1835p).f1648h;
                Pair pair3 = this.f1568p;
                fVar3.I(((Integer) pair3.first).intValue(), (K1.A) pair3.second, this.f1569q, this.f1570r);
                return;
        }
    }
}
