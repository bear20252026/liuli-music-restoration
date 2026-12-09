package v;

import w0.AbstractC1623Q;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1618L;

/* renamed from: v.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1570p extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ AbstractC1624S f15695o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1615I f15696p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1618L f15697q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f15698r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f15699s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ C1571q f15700t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1570p(AbstractC1624S abstractC1624S, InterfaceC1615I interfaceC1615I, InterfaceC1618L interfaceC1618L, int i5, int i6, C1571q c1571q) {
        super(1);
        this.f15695o = abstractC1624S;
        this.f15696p = interfaceC1615I;
        this.f15697q = interfaceC1618L;
        this.f15698r = i5;
        this.f15699s = i6;
        this.f15700t = c1571q;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        T0.k layoutDirection = this.f15697q.getLayoutDirection();
        Z.c cVar = this.f15700t.f15701a;
        AbstractC1569o.b((AbstractC1623Q) obj, this.f15695o, this.f15696p, layoutDirection, this.f15698r, this.f15699s, cVar);
        return o3.z.f13166a;
    }
}
