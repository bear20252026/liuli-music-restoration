package G;

import N.C0346d;
import N.C0372q;
import a.AbstractC0474a;

/* renamed from: G.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0175d extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0184m f2604o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f2605p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ S0.h f2606q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ boolean f2607r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ long f2608s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Z.o f2609t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f2610u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0175d(InterfaceC0184m interfaceC0184m, boolean z4, S0.h hVar, boolean z5, long j5, Z.o oVar, int i5) {
        super(2);
        this.f2604o = interfaceC0184m;
        this.f2605p = z4;
        this.f2606q = hVar;
        this.f2607r = z5;
        this.f2608s = j5;
        this.f2609t = oVar;
        this.f2610u = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int c02 = C0346d.c0(this.f2610u | 1);
        S0.h hVar = this.f2606q;
        boolean z4 = this.f2607r;
        AbstractC0474a.d(this.f2604o, this.f2605p, hVar, z4, this.f2608s, this.f2609t, (C0372q) obj, c02);
        return o3.z.f13166a;
    }
}
