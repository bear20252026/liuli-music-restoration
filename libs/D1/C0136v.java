package D1;

import android.os.Bundle;
import android.os.Looper;
import v.AbstractC1557c;
import z2.C1925z;
import z2.InterfaceC1885e0;
import z2.InterfaceC1921x;
import z2.r1;
import z2.v1;

/* renamed from: D1.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0136v implements x1.k, InterfaceC1885e0, x1.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f1736n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f1737o;

    public /* synthetic */ C0136v(int i5, int i6) {
        this.f1736n = i6;
        this.f1737o = i5;
    }

    @Override // x1.e
    public void b(Object obj) {
        r1 r1Var = (r1) obj;
        switch (this.f1736n) {
            case 4:
                r1Var.I(this.f1737o);
                return;
            case AbstractC1557c.f15657f /* 5 */:
                r1Var.g0(this.f1737o);
                return;
            case AbstractC1557c.f15655d /* 6 */:
                r1Var.g(this.f1737o);
                return;
            default:
                r1Var.y0(this.f1737o);
                return;
        }
    }

    @Override // z2.InterfaceC1885e0
    public void g(z2.V v4) {
        if (v4.K0()) {
            C1925z c1925z = v4.f17912a;
            c1925z.getClass();
            x1.c.i(Looper.myLooper() == c1925z.f18318e.getLooper());
            c1925z.f18317d.getClass();
            g3.t e5 = InterfaceC1921x.e();
            e5.a(new h0(v4, e5, this.f1737o, 6), g3.p.f9775n);
        }
    }

    @Override // x1.k
    public void invoke(Object obj) {
        switch (this.f1736n) {
            case 0:
                ((u1.V) obj).a(this.f1737o);
                return;
            case 1:
                E1.j jVar = (E1.j) obj;
                jVar.getClass();
                int i5 = this.f1737o;
                if (i5 == 1) {
                    jVar.f1967u = true;
                }
                jVar.f1957k = i5;
                return;
            default:
                ((u1.V) obj).a(this.f1737o);
                return;
        }
    }

    public /* synthetic */ C0136v(int i5, v1 v1Var, Bundle bundle) {
        this.f1736n = 3;
        this.f1737o = i5;
    }

    public /* synthetic */ C0136v(E1.a aVar, int i5, u1.W w4, u1.W w5) {
        this.f1736n = 1;
        this.f1737o = i5;
    }
}
