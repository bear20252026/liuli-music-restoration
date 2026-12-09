package K;

import w0.AbstractC1623Q;
import w0.AbstractC1624S;
import w0.InterfaceC1618L;

/* loaded from: classes.dex */
public final class J0 extends C3.m implements B3.c {

    /* renamed from: A, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1618L f3632A;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f3633o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f3634p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ AbstractC1624S f3635q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ AbstractC1624S f3636r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ AbstractC1624S f3637s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ AbstractC1624S f3638t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ AbstractC1624S f3639u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ AbstractC1624S f3640v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ AbstractC1624S f3641w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ AbstractC1624S f3642x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ AbstractC1624S f3643y;

    /* renamed from: z, reason: collision with root package name */
    public final /* synthetic */ K0 f3644z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J0(int i5, int i6, AbstractC1624S abstractC1624S, AbstractC1624S abstractC1624S2, AbstractC1624S abstractC1624S3, AbstractC1624S abstractC1624S4, AbstractC1624S abstractC1624S5, AbstractC1624S abstractC1624S6, AbstractC1624S abstractC1624S7, AbstractC1624S abstractC1624S8, AbstractC1624S abstractC1624S9, K0 k02, InterfaceC1618L interfaceC1618L) {
        super(1);
        this.f3633o = i5;
        this.f3634p = i6;
        this.f3635q = abstractC1624S;
        this.f3636r = abstractC1624S2;
        this.f3637s = abstractC1624S3;
        this.f3638t = abstractC1624S4;
        this.f3639u = abstractC1624S5;
        this.f3640v = abstractC1624S6;
        this.f3641w = abstractC1624S7;
        this.f3642x = abstractC1624S8;
        this.f3643y = abstractC1624S9;
        this.f3644z = k02;
        this.f3632A = interfaceC1618L;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        int i5;
        float f5;
        AbstractC1623Q abstractC1623Q = (AbstractC1623Q) obj;
        K0 k02 = this.f3644z;
        float f6 = k02.f3661c;
        InterfaceC1618L interfaceC1618L = this.f3632A;
        float a5 = interfaceC1618L.a();
        T0.k layoutDirection = interfaceC1618L.getLayoutDirection();
        float f7 = I0.f3608a;
        AbstractC1623Q.e(abstractC1623Q, this.f3642x, 0L);
        AbstractC1624S abstractC1624S = this.f3643y;
        int e5 = this.f3633o - L.N.e(abstractC1624S);
        v.L l5 = k02.f3662d;
        int g02 = E3.a.g0(l5.d() * a5);
        int g03 = E3.a.g0(androidx.compose.foundation.layout.a.f(l5, layoutDirection) * a5);
        float f8 = L.N.f4756c * a5;
        AbstractC1624S abstractC1624S2 = this.f3635q;
        if (abstractC1624S2 != null) {
            AbstractC1623Q.f(abstractC1623Q, abstractC1624S2, 0, Math.round((1 + 0.0f) * ((e5 - abstractC1624S2.f16035o) / 2.0f)));
        }
        boolean z4 = k02.f3660b;
        AbstractC1624S abstractC1624S3 = this.f3640v;
        if (abstractC1624S3 != null) {
            if (z4) {
                i5 = Math.round((1 + 0.0f) * ((e5 - abstractC1624S3.f16035o) / 2.0f));
            } else {
                i5 = g02;
            }
            int a02 = E3.a.a0(f6, i5, -(abstractC1624S3.f16035o / 2));
            if (abstractC1624S2 == null) {
                f5 = 0.0f;
            } else {
                f5 = (1 - f6) * (L.N.f(abstractC1624S2) - f8);
            }
            AbstractC1623Q.f(abstractC1623Q, abstractC1624S3, E3.a.g0(f5) + g03, a02);
        }
        AbstractC1624S abstractC1624S4 = this.f3637s;
        if (abstractC1624S4 != null) {
            AbstractC1623Q.f(abstractC1623Q, abstractC1624S4, L.N.f(abstractC1624S2), I0.e(z4, e5, g02, abstractC1624S3, abstractC1624S4));
        }
        int f9 = L.N.f(abstractC1624S4) + L.N.f(abstractC1624S2);
        AbstractC1624S abstractC1624S5 = this.f3639u;
        AbstractC1623Q.f(abstractC1623Q, abstractC1624S5, f9, I0.e(z4, e5, g02, abstractC1624S3, abstractC1624S5));
        AbstractC1624S abstractC1624S6 = this.f3641w;
        if (abstractC1624S6 != null) {
            AbstractC1623Q.f(abstractC1623Q, abstractC1624S6, f9, I0.e(z4, e5, g02, abstractC1624S3, abstractC1624S6));
        }
        int i6 = this.f3634p;
        AbstractC1624S abstractC1624S7 = this.f3636r;
        AbstractC1624S abstractC1624S8 = this.f3638t;
        if (abstractC1624S8 != null) {
            AbstractC1623Q.f(abstractC1623Q, abstractC1624S8, (i6 - L.N.f(abstractC1624S7)) - abstractC1624S8.f16034n, I0.e(z4, e5, g02, abstractC1624S3, abstractC1624S8));
        }
        if (abstractC1624S7 != null) {
            AbstractC1623Q.f(abstractC1623Q, abstractC1624S7, i6 - abstractC1624S7.f16034n, Math.round((1 + 0.0f) * ((e5 - abstractC1624S7.f16035o) / 2.0f)));
        }
        if (abstractC1624S != null) {
            AbstractC1623Q.f(abstractC1623Q, abstractC1624S, 0, e5);
        }
        return o3.z.f13166a;
    }
}
