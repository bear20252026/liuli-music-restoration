package y0;

import v.C1552D;

/* renamed from: y0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1749b extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f17131o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1750c f17132p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1749b(C1750c c1750c, int i5) {
        super(0);
        this.f17131o = i5;
        this.f17132p = c1750c;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f17131o) {
            case 0:
                this.f17132p.R0();
                return o3.z.f13166a;
            default:
                C1750c c1750c = this.f17132p;
                Z.m mVar = c1750c.f17134A;
                C3.l.d(mVar, "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer");
                ((C1552D) mVar).j(c1750c);
                return o3.z.f13166a;
        }
    }
}
