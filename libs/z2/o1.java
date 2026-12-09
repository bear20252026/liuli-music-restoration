package z2;

import f1.AbstractC0703a;

/* loaded from: classes.dex */
public final /* synthetic */ class o1 implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f18200n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ p1 f18201o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f18202p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f18203q;

    public /* synthetic */ o1(p1 p1Var, int i5, int i6, int i7) {
        this.f18200n = i7;
        this.f18201o = p1Var;
        this.f18202p = i5;
        this.f18203q = i6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18200n) {
            case 0:
                r1 r1Var = this.f18201o.f18212g;
                if (r1Var.M0(25) || r1Var.M0(33)) {
                    boolean M02 = r1Var.M0(33);
                    int i5 = this.f18202p;
                    if (M02) {
                        r1Var.d0(i5, this.f18203q);
                        return;
                    } else {
                        r1Var.y0(i5);
                        return;
                    }
                }
                return;
            default:
                r1 r1Var2 = this.f18201o.f18212g;
                if (r1Var2.M0(26) || r1Var2.M0(34)) {
                    int i6 = this.f18202p;
                    int i7 = this.f18203q;
                    if (i6 == -100) {
                        if (r1Var2.M0(34)) {
                            r1Var2.Z(i7, true);
                            return;
                        } else {
                            r1Var2.e0(true);
                            return;
                        }
                    }
                    if (i6 == -1) {
                        if (r1Var2.M0(34)) {
                            r1Var2.I(i7);
                            return;
                        } else {
                            r1Var2.b0();
                            return;
                        }
                    }
                    if (i6 == 1) {
                        if (r1Var2.M0(34)) {
                            r1Var2.g0(i7);
                            return;
                        } else {
                            r1Var2.s0();
                            return;
                        }
                    }
                    if (i6 == 100) {
                        if (r1Var2.M0(34)) {
                            r1Var2.Z(i7, false);
                            return;
                        } else {
                            r1Var2.e0(false);
                            return;
                        }
                    }
                    if (i6 != 101) {
                        AbstractC0703a.q("onAdjustVolume: Ignoring unknown direction: ", i6, "VolumeProviderCompat");
                        return;
                    } else if (r1Var2.M0(34)) {
                        r1Var2.Z(i7, !r1Var2.i1());
                        return;
                    } else {
                        r1Var2.e0(!r1Var2.i1());
                        return;
                    }
                }
                return;
        }
    }
}
