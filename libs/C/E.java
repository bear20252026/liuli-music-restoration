package C;

import v.AbstractC1557c;

/* loaded from: classes.dex */
public final class E extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f697o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ G.P f698p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ E(G.P p4, int i5) {
        super(0);
        this.f697o = i5;
        this.f698p = p4;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f697o) {
            case 0:
                this.f698p.n();
                return Boolean.TRUE;
            case 1:
                this.f698p.h(true);
                return Boolean.TRUE;
            case 2:
                this.f698p.d(true);
                return Boolean.TRUE;
            case 3:
                this.f698p.f();
                return Boolean.TRUE;
            case 4:
                G.P p4 = this.f698p;
                p4.d(true);
                p4.m();
                return o3.z.f13166a;
            case AbstractC1557c.f15657f /* 5 */:
                G.P p5 = this.f698p;
                p5.f();
                p5.m();
                return o3.z.f13166a;
            case AbstractC1557c.f15655d /* 6 */:
                G.P p6 = this.f698p;
                p6.n();
                p6.m();
                return o3.z.f13166a;
            default:
                this.f698p.o();
                return o3.z.f13166a;
        }
    }
}
