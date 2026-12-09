package e0;

import o3.z;

/* loaded from: classes.dex */
public final class t extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f9241o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ s f9242p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(s sVar, int i5) {
        super(0);
        this.f9241o = i5;
        this.f9242p = sVar;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f9241o) {
            case 0:
                this.f9242p.P0();
                return z.f13166a;
            default:
                s sVar = this.f9242p;
                if (sVar.f7933n.f7945z) {
                    AbstractC0661d.A(sVar);
                }
                return z.f13166a;
        }
    }
}
