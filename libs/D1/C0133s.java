package D1;

import android.os.Looper;
import c3.AbstractC0582K;
import e4.AbstractC0691c;
import java.util.List;
import java.util.Objects;
import z2.C1875b;
import z2.C1925z;
import z2.InterfaceC1885e0;
import z2.InterfaceC1921x;
import z2.z1;

/* renamed from: D1.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0133s implements x1.k, InterfaceC1885e0 {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f1716n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f1717o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f1718p;

    public /* synthetic */ C0133s(int i5, int i6, Object obj) {
        this.f1716n = i6;
        this.f1718p = obj;
        this.f1717o = i5;
    }

    @Override // z2.InterfaceC1885e0
    public void g(z2.V v4) {
        if (v4.K0()) {
            c3.f0 f0Var = v4.f17927p;
            List list = (List) this.f1718p;
            v4.f17926o = AbstractC0582K.k(list);
            c3.f0 a5 = C1875b.a(list, v4.f17928q, v4.f17931t);
            v4.f17927p = a5;
            boolean z4 = !Objects.equals(a5, f0Var);
            C1925z c1925z = v4.f17912a;
            c1925z.getClass();
            x1.c.i(Looper.myLooper() == c1925z.f18318e.getLooper());
            InterfaceC1921x interfaceC1921x = c1925z.f18317d;
            interfaceC1921x.getClass();
            g3.t v5 = AbstractC0691c.v(new z1(-6));
            if (z4) {
                interfaceC1921x.i();
            }
            v5.a(new h0(v4, v5, this.f1717o, 6), g3.p.f9775n);
        }
    }

    @Override // x1.k
    public void invoke(Object obj) {
        u1.V v4 = (u1.V) obj;
        switch (this.f1716n) {
            case 0:
                v4.z(((n0) this.f1718p).f1656a, this.f1717o);
                return;
            default:
                v4.C(this.f1717o, (u1.G) this.f1718p);
                return;
        }
    }

    public /* synthetic */ C0133s(int i5, c3.f0 f0Var) {
        this.f1716n = 2;
        this.f1717o = i5;
        this.f1718p = f0Var;
    }
}
