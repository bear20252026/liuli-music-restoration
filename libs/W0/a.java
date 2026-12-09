package W0;

import o3.z;

/* loaded from: classes.dex */
public final class a extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f7550o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ r f7551p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(r rVar, int i5) {
        super(1);
        this.f7550o = i5;
        this.f7551p = rVar;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f7550o) {
            case 0:
                r rVar = this.f7551p;
                rVar.show();
                return new C.r(2, rVar);
            default:
                r rVar2 = this.f7551p;
                if (rVar2.f7598r.f7594a) {
                    rVar2.f7597q.a();
                }
                return z.f13166a;
        }
    }
}
