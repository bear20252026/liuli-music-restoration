package C;

import N.C0364m;
import N.C0372q;

/* loaded from: classes.dex */
public final class B0 extends C3.m implements B3.f {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0081j0 f668o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ G.P f669p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ N0.y f670q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ boolean f671r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ boolean f672s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ N0.s f673t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ S0 f674u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ B3.c f675v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ int f676w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B0(C0081j0 c0081j0, G.P p4, N0.y yVar, boolean z4, boolean z5, N0.s sVar, S0 s02, C0107z c0107z, int i5) {
        super(3);
        this.f668o = c0081j0;
        this.f669p = p4;
        this.f670q = yVar;
        this.f671r = z4;
        this.f672s = z5;
        this.f673t = sVar;
        this.f674u = s02;
        this.f675v = c0107z;
        this.f676w = i5;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        C0372q c0372q = (C0372q) obj2;
        ((Number) obj3).intValue();
        c0372q.X(851809892);
        Object N4 = c0372q.N();
        N.V v4 = C0364m.f5651a;
        if (N4 == v4) {
            N4 = new Object();
            c0372q.h0(N4);
        }
        G.W w4 = (G.W) N4;
        Object N5 = c0372q.N();
        if (N5 == v4) {
            N5 = new Object();
            c0372q.h0(N5);
        }
        S0 s02 = this.f674u;
        C0107z c0107z = (C0107z) this.f675v;
        z0 z0Var = new z0(this.f668o, this.f669p, this.f670q, this.f671r, this.f672s, w4, this.f673t, s02, (T) N5, c0107z, this.f676w);
        boolean i5 = c0372q.i(z0Var);
        Object N6 = c0372q.N();
        if (i5 || N6 == v4) {
            N6 = new A0(1, z0Var, z0.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, 0);
            c0372q.h0(N6);
        }
        Z.o a5 = androidx.compose.ui.input.key.a.a((B3.c) ((C3.j) N6));
        c0372q.q(false);
        return a5;
    }
}
