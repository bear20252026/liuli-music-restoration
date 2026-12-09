package D1;

import G.C0182k;
import K1.C0316w;
import android.util.Pair;
import java.io.IOException;

/* loaded from: classes.dex */
public final /* synthetic */ class i0 implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f1600n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ K1.r f1601o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0316w f1602p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ IOException f1603q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ boolean f1604r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f1605s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f1606t;

    public /* synthetic */ i0(Object obj, Object obj2, K1.r rVar, C0316w c0316w, IOException iOException, boolean z4, int i5) {
        this.f1600n = i5;
        this.f1605s = obj;
        this.f1606t = obj2;
        this.f1601o = rVar;
        this.f1602p = c0316w;
        this.f1603q = iOException;
        this.f1604r = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1600n) {
            case 0:
                E1.f fVar = ((m0) ((E.v) this.f1605s).f1835p).f1648h;
                Pair pair = (Pair) this.f1606t;
                fVar.T(((Integer) pair.first).intValue(), (K1.A) pair.second, this.f1601o, this.f1602p, this.f1603q, this.f1604r);
                return;
            default:
                C0182k c0182k = (C0182k) this.f1605s;
                ((K1.E) this.f1606t).T(c0182k.f2630o, (K1.A) c0182k.f2631p, this.f1601o, this.f1602p, this.f1603q, this.f1604r);
                return;
        }
    }
}
