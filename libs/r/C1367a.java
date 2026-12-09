package r;

import B2.C0055t;
import N.C0346d;
import N.C0372q;
import e4.AbstractC0691c;
import o3.z;

/* renamed from: r.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1367a extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f14000o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ n f14001p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.a f14002q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Z.o f14003r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ B3.c f14004s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f14005t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1367a(n nVar, B3.a aVar, Z.o oVar, C0055t c0055t, int i5, int i6) {
        super(2);
        this.f14000o = i6;
        this.f14001p = nVar;
        this.f14002q = aVar;
        this.f14003r = oVar;
        this.f14004s = c0055t;
        this.f14005t = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f14000o) {
            case 0:
                ((Number) obj2).intValue();
                int c02 = C0346d.c0(this.f14005t | 1);
                B3.a aVar = this.f14002q;
                C0055t c0055t = (C0055t) this.f14004s;
                AbstractC0691c.a(this.f14001p, aVar, this.f14003r, c0055t, (C0372q) obj, c02);
                return z.f13166a;
            default:
                ((Number) obj2).intValue();
                int c03 = C0346d.c0(this.f14005t | 1);
                B3.a aVar2 = this.f14002q;
                C0055t c0055t2 = (C0055t) this.f14004s;
                AbstractC0691c.a(this.f14001p, aVar2, this.f14003r, c0055t2, (C0372q) obj, c03);
                return z.f13166a;
        }
    }
}
