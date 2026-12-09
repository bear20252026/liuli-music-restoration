package v;

import w0.AbstractC1623Q;
import w0.AbstractC1624S;
import w0.InterfaceC1618L;

/* loaded from: classes.dex */
public final class c0 extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ d0 f15658o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f15659p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ AbstractC1624S f15660q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f15661r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1618L f15662s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(d0 d0Var, int i5, AbstractC1624S abstractC1624S, int i6, InterfaceC1618L interfaceC1618L) {
        super(1);
        this.f15658o = d0Var;
        this.f15659p = i5;
        this.f15660q = abstractC1624S;
        this.f15661r = i6;
        this.f15662s = interfaceC1618L;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        B3.e eVar = this.f15658o.f15666C;
        AbstractC1624S abstractC1624S = this.f15660q;
        AbstractC1623Q.e((AbstractC1623Q) obj, abstractC1624S, ((T0.h) eVar.invoke(new T0.j(q0.c.d(this.f15659p - abstractC1624S.f16034n, this.f15661r - abstractC1624S.f16035o)), this.f15662s.getLayoutDirection())).f7198a);
        return o3.z.f13166a;
    }
}
