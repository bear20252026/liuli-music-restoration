package z2;

import v.AbstractC1557c;

/* renamed from: z2.G, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1865G implements x1.k, T {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f17822n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ V f17823o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f17824p;

    public /* synthetic */ C1865G(V v4, int i5, int i6) {
        this.f17822n = i6;
        this.f17823o = v4;
        this.f17824p = i5;
    }

    @Override // z2.T
    public void d(InterfaceC1906p interfaceC1906p, int i5) {
        switch (this.f17822n) {
            case 1:
                interfaceC1906p.X(this.f17823o.f17914c, i5, this.f17824p);
                return;
            case 2:
            case 4:
            default:
                interfaceC1906p.Q(this.f17823o.f17914c, i5, this.f17824p);
                return;
            case 3:
                interfaceC1906p.t(this.f17823o.f17914c, i5, this.f17824p);
                return;
            case AbstractC1557c.f15657f /* 5 */:
                interfaceC1906p.O0(this.f17823o.f17914c, i5, this.f17824p);
                return;
            case AbstractC1557c.f15655d /* 6 */:
                interfaceC1906p.w0(this.f17823o.f17914c, i5, this.f17824p);
                return;
            case 7:
                interfaceC1906p.Q0(this.f17823o.f17914c, i5, this.f17824p);
                return;
        }
    }

    @Override // x1.k
    public void invoke(Object obj) {
        u1.V v4 = (u1.V) obj;
        switch (this.f17822n) {
            case 0:
                v4.V(this.f17824p, this.f17823o.f17925n.f18191s);
                return;
            case 2:
                v4.V(this.f17824p, this.f17823o.f17925n.f18191s);
                return;
            case 4:
                v4.V(this.f17824p, this.f17823o.f17925n.f18191s);
                return;
            case 8:
                v4.V(this.f17824p, this.f17823o.f17925n.f18191s);
                return;
            case AbstractC1557c.f15654c /* 9 */:
                v4.V(this.f17824p, this.f17823o.f17925n.f18191s);
                return;
            default:
                v4.V(this.f17824p, this.f17823o.f17925n.f18191s);
                return;
        }
    }
}
