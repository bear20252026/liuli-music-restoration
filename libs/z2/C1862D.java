package z2;

import u1.C1527n;
import v.AbstractC1557c;

/* renamed from: z2.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1862D implements T, x1.l, x1.k {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f17792n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ V f17793o;

    public /* synthetic */ C1862D(V v4, int i5) {
        this.f17792n = i5;
        this.f17793o = v4;
    }

    @Override // z2.T
    public void d(InterfaceC1906p interfaceC1906p, int i5) {
        switch (this.f17792n) {
            case 0:
                interfaceC1906p.v0(this.f17793o.f17914c, i5);
                return;
            case 1:
                interfaceC1906p.b0(this.f17793o.f17914c, i5);
                return;
            case 2:
            default:
                interfaceC1906p.Z0(this.f17793o.f17914c, i5);
                return;
            case 3:
                interfaceC1906p.g1(this.f17793o.f17914c, i5);
                return;
            case 4:
                interfaceC1906p.j(this.f17793o.f17914c, i5);
                return;
            case AbstractC1557c.f15657f /* 5 */:
                interfaceC1906p.c1(this.f17793o.f17914c, i5);
                return;
            case AbstractC1557c.f15655d /* 6 */:
                interfaceC1906p.O(this.f17793o.f17914c, i5);
                return;
            case 7:
                interfaceC1906p.e1(this.f17793o.f17914c, i5);
                return;
            case 8:
                interfaceC1906p.d0(this.f17793o.f17914c, i5);
                return;
            case AbstractC1557c.f15654c /* 9 */:
                interfaceC1906p.x(this.f17793o.f17914c, i5);
                return;
            case AbstractC1557c.f15656e /* 10 */:
                interfaceC1906p.h0(this.f17793o.f17914c, i5);
                return;
            case 11:
                interfaceC1906p.j0(this.f17793o.f17914c, i5);
                return;
            case 12:
                interfaceC1906p.B(this.f17793o.f17914c, i5);
                return;
            case 13:
                interfaceC1906p.c0(this.f17793o.f17914c, i5);
                return;
        }
    }

    @Override // x1.k
    public void invoke(Object obj) {
        u1.V v4 = (u1.V) obj;
        switch (this.f17792n) {
            case 15:
                v4.R(this.f17793o.f17931t);
                return;
            default:
                v4.R(this.f17793o.f17931t);
                return;
        }
    }

    @Override // x1.l
    public void k(Object obj, C1527n c1527n) {
        this.f17793o.getClass();
        ((u1.V) obj).Q(new u1.U(c1527n));
    }
}
