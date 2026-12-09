package C;

import B2.C0049m;
import G.InterfaceC0184m;
import N.C0346d;
import N.C0372q;
import a.AbstractC0474a;
import r.C1368b;
import v.AbstractC1557c;
import w0.AbstractC1629X;
import x.C1695P;
import z0.AbstractC1819g0;

/* loaded from: classes.dex */
public final class K extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f752o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f753p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f754q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f755r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f756s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ K(int i5, int i6, Object obj, Object obj2, Object obj3) {
        super(2);
        this.f752o = i6;
        this.f755r = obj;
        this.f756s = obj2;
        this.f753p = obj3;
        this.f754q = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f752o) {
            case 0:
                ((Number) obj2).intValue();
                int c02 = C0346d.c0(this.f754q | 1);
                Z.o oVar = (Z.o) this.f755r;
                V.a aVar = (V.a) ((B3.e) this.f753p);
                AbstractC0073f0.d(oVar, (G.P) this.f756s, aVar, (C0372q) obj, c02);
                return o3.z.f13166a;
            case 1:
                ((Number) obj2).intValue();
                int c03 = C0346d.c0(this.f754q | 1);
                C0049m c0049m = (C0049m) this.f755r;
                V.a aVar2 = (V.a) ((B3.e) this.f753p);
                E3.a.E(c0049m, (W.c) this.f756s, aVar2, (C0372q) obj, c03);
                return o3.z.f13166a;
            case 2:
                ((Number) obj2).intValue();
                int c04 = C0346d.c0(this.f754q | 1);
                InterfaceC0184m interfaceC0184m = (InterfaceC0184m) this.f755r;
                V.a aVar3 = (V.a) ((B3.e) this.f753p);
                AbstractC0474a.b(interfaceC0184m, (Z.c) this.f756s, aVar3, (C0372q) obj, c04);
                return o3.z.f13166a;
            case 3:
                ((Number) obj2).intValue();
                int c05 = C0346d.c0(this.f754q) | 1;
                Object obj3 = this.f756s;
                Object obj4 = this.f753p;
                ((V.a) this.f755r).d(obj3, obj4, (C0372q) obj, c05);
                return o3.z.f13166a;
            case 4:
                ((Number) obj2).intValue();
                int c06 = C0346d.c0(this.f754q | 1);
                W.g gVar = (W.g) this.f755r;
                V.a aVar4 = (V.a) ((B3.e) this.f753p);
                gVar.a(this.f756s, aVar4, (C0372q) obj, c06);
                return o3.z.f13166a;
            case AbstractC1557c.f15657f /* 5 */:
                ((Number) obj2).intValue();
                int c07 = C0346d.c0(this.f754q | 1);
                B3.a aVar5 = (B3.a) this.f755r;
                V.a aVar6 = (V.a) ((B3.e) this.f753p);
                m4.d.b(aVar5, (W0.q) this.f756s, aVar6, (C0372q) obj, c07);
                return o3.z.f13166a;
            case AbstractC1557c.f15655d /* 6 */:
                ((Number) obj2).intValue();
                int c08 = C0346d.c0(this.f754q | 1);
                C1368b c1368b = (C1368b) this.f756s;
                V.a aVar7 = (V.a) ((B3.f) this.f753p);
                r.o.a(c1368b, (Z.o) this.f755r, aVar7, (C0372q) obj, c08);
                return o3.z.f13166a;
            case 7:
                ((Number) obj2).intValue();
                int c09 = C0346d.c0(this.f754q | 1);
                B3.e eVar = (B3.e) this.f753p;
                AbstractC1629X.c((w0.a0) this.f756s, (Z.o) this.f755r, eVar, (C0372q) obj, c09);
                return o3.z.f13166a;
            case 8:
                ((Number) obj2).intValue();
                int c010 = C0346d.c0(this.f754q | 1);
                C1695P c1695p = (C1695P) this.f755r;
                V.a aVar8 = (V.a) ((B3.e) this.f753p);
                c1695p.a(this.f756s, aVar8, (C0372q) obj, c010);
                return o3.z.f13166a;
            default:
                ((Number) obj2).intValue();
                int c011 = C0346d.c0(this.f754q | 1);
                z0.W w4 = (z0.W) this.f756s;
                B3.e eVar2 = (B3.e) this.f753p;
                AbstractC1819g0.a((y0.e0) this.f755r, w4, eVar2, (C0372q) obj, c011);
                return o3.z.f13166a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ K(Object obj, Z.o oVar, B3.e eVar, int i5, int i6) {
        super(2);
        this.f752o = i6;
        this.f756s = obj;
        this.f755r = oVar;
        this.f753p = eVar;
        this.f754q = i5;
    }
}
