package z2;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import java.util.List;

/* renamed from: z2.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1863E implements T, x1.k, K0, g3.o {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f17808n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f17809o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f17810p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f17811q;

    public /* synthetic */ C1863E(Object obj, Object obj2, Object obj3, int i5) {
        this.f17808n = i5;
        this.f17809o = obj;
        this.f17810p = obj2;
        this.f17811q = obj3;
    }

    @Override // z2.K0
    public void a(C1912s0 c1912s0) {
        Bundle bundle = (Bundle) this.f17811q;
        L0 l02 = (L0) this.f17809o;
        if (bundle == null) {
            l02.getClass();
            Bundle bundle2 = Bundle.EMPTY;
        }
        g3.t m2 = l02.f17852g.m(c1912s0);
        ResultReceiver resultReceiver = (ResultReceiver) this.f17810p;
        if (resultReceiver != null) {
            m2.a(new D1.A(m2, 19, resultReceiver), g3.p.f9775n);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, g3.w] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, g3.w] */
    @Override // g3.o
    public g3.w apply(Object obj) {
        int i5 = 9;
        Object obj2 = this.f17810p;
        Object obj3 = this.f17811q;
        Object obj4 = this.f17809o;
        switch (this.f17808n) {
            case 3:
                B0 b02 = (B0) obj4;
                Handler handler = b02.f17752l;
                C1912s0 c1912s0 = (C1912s0) obj2;
                D1.A a5 = new D1.A(b02, c1912s0, new D1.b0(b02, (R0) obj3, (C1914t0) obj, 13));
                z1 z1Var = new z1(0);
                int i6 = x1.y.f16720a;
                ?? obj5 = new Object();
                x1.y.I(handler, new D1.b0(obj5, a5, z1Var, i5));
                return obj5;
            default:
                List list = (List) obj;
                B0 b03 = (B0) obj4;
                Handler handler2 = b03.f17752l;
                C1912s0 c1912s02 = (C1912s0) obj2;
                D1.A a6 = new D1.A(b03, c1912s02, new RunnableC1884e(b03, (g1) obj3, c1912s02, list, 5));
                z1 z1Var2 = new z1(0);
                int i7 = x1.y.f16720a;
                ?? obj6 = new Object();
                x1.y.I(handler2, new D1.b0(obj6, a6, z1Var2, i5));
                return obj6;
        }
    }

    @Override // z2.T
    public void d(InterfaceC1906p interfaceC1906p, int i5) {
        V v4 = (V) this.f17809o;
        v4.getClass();
        interfaceC1906p.J0(v4.f17914c, i5, ((v1) this.f17810p).b(), (Bundle) this.f17811q);
    }

    @Override // x1.k
    public void invoke(Object obj) {
        ((u1.V) obj).j(((Integer) this.f17811q).intValue(), ((n1) ((B0.b) this.f17809o).f340a).f18175c.f18304a, ((n1) ((B0.b) this.f17810p).f340a).f18175c.f18304a);
    }

    public /* synthetic */ C1863E(L0 l02, v1 v1Var, Bundle bundle, ResultReceiver resultReceiver) {
        this.f17808n = 2;
        this.f17809o = l02;
        this.f17811q = bundle;
        this.f17810p = resultReceiver;
    }
}
