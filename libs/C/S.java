package C;

import G.C0182k;
import K.AbstractC0253k;
import N.C0346d;
import N.C0372q;
import e4.AbstractC0691c;
import v.AbstractC1557c;
import v.AbstractC1569o;
import w.C1601h;
import w.C1604k;
import x.C1706g;
import z0.C1817f0;

/* loaded from: classes.dex */
public final class S extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f803o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f804p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f805q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ S(int i5, int i6, Object obj) {
        super(2);
        this.f803o = i6;
        this.f805q = obj;
        this.f804p = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f803o) {
            case 0:
                ((Number) obj2).intValue();
                int c02 = C0346d.c0(this.f804p | 1);
                AbstractC0073f0.e((G.P) this.f805q, (C0372q) obj, c02);
                return o3.z.f13166a;
            case 1:
                ((Number) obj2).intValue();
                int c03 = C0346d.c0(this.f804p | 1);
                q0.c.c((C2.r) this.f805q, (C0372q) obj, c03);
                return o3.z.f13166a;
            case 2:
                ((Number) obj2).intValue();
                int c04 = C0346d.c0(this.f804p | 1);
                AbstractC0253k.b((V.a) ((B3.e) this.f805q), (C0372q) obj, c04);
                return o3.z.f13166a;
            case 3:
                ((Number) obj2).intValue();
                int c05 = C0346d.c0(this.f804p | 1);
                ((K.Y) this.f805q).a(c05, (C0372q) obj);
                return o3.z.f13166a;
            case 4:
                ((Number) obj2).intValue();
                int c06 = C0346d.c0(this.f804p | 1);
                ((W0.p) this.f805q).a(c06, (C0372q) obj);
                return o3.z.f13166a;
            case AbstractC1557c.f15657f /* 5 */:
                ((Number) obj2).intValue();
                int c07 = C0346d.c0(this.f804p | 1);
                ((W0.u) this.f805q).a(c07, (C0372q) obj);
                return o3.z.f13166a;
            case AbstractC1557c.f15655d /* 6 */:
                ((Number) obj2).intValue();
                int c08 = C0346d.c0(this.f804p | 1);
                ((p.J) this.f805q).a(c08, (C0372q) obj);
                return o3.z.f13166a;
            case 7:
                ((Number) obj2).intValue();
                int c09 = C0346d.c0(this.f804p | 1);
                AbstractC1569o.a((Z.o) this.f805q, (C0372q) obj, c09);
                return o3.z.f13166a;
            case 8:
                C0372q c0372q = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
                    c0372q.S();
                } else {
                    C1604k c1604k = (C1604k) this.f805q;
                    C0182k c0182k = c1604k.f15871b.f15864a;
                    int i5 = this.f804p;
                    C1706g l5 = c0182k.l(i5);
                    int i6 = i5 - l5.f16591a;
                    ((C1601h) l5.f16593c).f15863c.i(c1604k.f15872c, Integer.valueOf(i6), c0372q, 0);
                }
                return o3.z.f13166a;
            case AbstractC1557c.f15654c /* 9 */:
                ((Number) obj2).intValue();
                int c010 = C0346d.c0(this.f804p | 1);
                AbstractC0691c.h((V.a) ((B3.f) this.f805q), (C0372q) obj, c010);
                return o3.z.f13166a;
            case AbstractC1557c.f15656e /* 10 */:
                C0372q c0372q2 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    C0182k C4 = ((y.v) this.f805q).f16909b.C();
                    int i7 = this.f804p;
                    C1706g l6 = C4.l(i7);
                    ((y.q) l6.f16593c).f16899b.i(y.y.f16941a, Integer.valueOf(i7 - l6.f16591a), c0372q2, 0);
                }
                return o3.z.f13166a;
            default:
                ((Number) obj2).intValue();
                int c011 = C0346d.c0(this.f804p | 1);
                ((C1817f0) this.f805q).a(c011, (C0372q) obj);
                return o3.z.f13166a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(V.a aVar, int i5) {
        super(2);
        this.f803o = 2;
        float f5 = AbstractC0253k.f4018c;
        float f6 = AbstractC0253k.f4019d;
        this.f805q = aVar;
        this.f804p = i5;
    }
}
