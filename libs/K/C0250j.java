package K;

import B2.C0055t;
import N.C0346d;
import N.C0372q;
import o3.InterfaceC1230e;
import p.C1242c;
import r.C1374h;
import x.C1687H;

/* renamed from: K.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0250j extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f4004o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1230e f4005p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f4006q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f4007r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f4008s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f4009t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0250j(Object obj, Object obj2, Object obj3, B3.e eVar, int i5, int i6) {
        super(2);
        this.f4004o = i6;
        this.f4007r = obj;
        this.f4008s = obj2;
        this.f4009t = obj3;
        this.f4005p = eVar;
        this.f4006q = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f4004o) {
            case 0:
                ((Number) obj2).intValue();
                int c02 = C0346d.c0(this.f4006q | 1);
                Z.o oVar = (Z.o) this.f4008s;
                V.a aVar = (V.a) ((B3.e) this.f4005p);
                AbstractC0253k.d((B3.a) this.f4007r, oVar, (W0.q) this.f4009t, aVar, (C0372q) obj, c02);
                return o3.z.f13166a;
            case 1:
                ((Number) obj2).intValue();
                int c03 = C0346d.c0(this.f4006q | 1);
                C0225a1 c0225a1 = (C0225a1) this.f4008s;
                V.a aVar2 = (V.a) ((B3.e) this.f4005p);
                N.a((C0289x) this.f4007r, c0225a1, (T1) this.f4009t, aVar2, (C0372q) obj, c03);
                return o3.z.f13166a;
            case 2:
                ((Number) obj2).intValue();
                int c04 = C0346d.c0(this.f4006q | 1);
                C0288w0 c0288w0 = (C0288w0) this.f4008s;
                V.a aVar3 = (V.a) ((B3.e) this.f4005p);
                P.d((B3.a) this.f4007r, c0288w0, (C1242c) this.f4009t, aVar3, (C0372q) obj, c04);
                return o3.z.f13166a;
            case 3:
                ((Number) obj2).intValue();
                int c05 = C0346d.c0(this.f4006q | 1);
                C1374h c1374h = (C1374h) ((W0.x) this.f4009t);
                C0055t c0055t = (C0055t) ((B3.c) this.f4005p);
                r.o.c(c1374h, (B3.a) this.f4007r, (Z.o) this.f4008s, c0055t, (C0372q) obj, c05);
                return o3.z.f13166a;
            default:
                ((Number) obj2).intValue();
                int c06 = C0346d.c0(this.f4006q | 1);
                Z.o oVar2 = (Z.o) this.f4008s;
                e3.f.d((I3.c) ((B3.a) this.f4007r), oVar2, (C1687H) this.f4009t, (B3.e) this.f4005p, (C0372q) obj, c06);
                return o3.z.f13166a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0250j(C1374h c1374h, B3.a aVar, Z.o oVar, C0055t c0055t, int i5) {
        super(2);
        this.f4004o = 3;
        this.f4009t = c1374h;
        this.f4007r = aVar;
        this.f4008s = oVar;
        this.f4005p = c0055t;
        this.f4006q = i5;
    }
}
