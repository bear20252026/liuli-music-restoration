package G;

import N.C0346d;
import N.C0372q;
import z0.AbstractC1819g0;
import z0.O0;

/* renamed from: G.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0174c extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ O0 f2599o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f2600p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f2601q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Z.o f2602r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0184m f2603s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0174c(O0 o02, long j5, boolean z4, Z.o oVar, InterfaceC0184m interfaceC0184m) {
        super(2);
        this.f2599o = o02;
        this.f2600p = j5;
        this.f2601q = z4;
        this.f2602r = oVar;
        this.f2603s = interfaceC0184m;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        C0372q c0372q = (C0372q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            C0346d.a(AbstractC1819g0.f17546q.a(this.f2599o), V.f.b(-1426434671, new C0173b(this.f2600p, this.f2601q, this.f2602r, this.f2603s), c0372q), c0372q, 56);
        }
        return o3.z.f13166a;
    }
}
