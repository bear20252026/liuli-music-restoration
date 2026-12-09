package z2;

import android.os.Looper;

/* renamed from: z2.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1882d0 implements InterfaceC1885e0, A0 {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ u1.T f18028n;

    public /* synthetic */ C1882d0(u1.T t4) {
        this.f18028n = t4;
    }

    @Override // z2.A0
    public void a(InterfaceC1910r0 interfaceC1910r0, int i5) {
        interfaceC1910r0.i(i5, this.f18028n);
    }

    @Override // z2.InterfaceC1885e0
    public void g(V v4) {
        boolean z4;
        if (v4.K0()) {
            u1.T t4 = v4.f17930s;
            u1.T t5 = this.f18028n;
            if (x1.y.a(t4, t5)) {
                return;
            }
            v4.f17930s = t5;
            u1.T t6 = v4.f17931t;
            v4.f17931t = V.Q0(v4.f17929r, t5);
            if (!r1.equals(t6)) {
                c3.f0 f0Var = v4.f17927p;
                c3.f0 a5 = C1875b.a(v4.f17926o, v4.f17928q, v4.f17931t);
                v4.f17927p = a5;
                z4 = !a5.equals(f0Var);
                v4.f17919h.f(13, new C1862D(v4, 16));
            } else {
                z4 = false;
            }
            if (z4) {
                C1925z c1925z = v4.f17912a;
                c1925z.getClass();
                x1.c.i(Looper.myLooper() == c1925z.f18318e.getLooper());
                c1925z.f18317d.i();
            }
        }
    }
}
