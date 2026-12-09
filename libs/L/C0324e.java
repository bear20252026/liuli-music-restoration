package L;

import p.AbstractC1244d;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: L.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0324e extends AbstractC1548i implements B3.g {

    /* renamed from: n, reason: collision with root package name */
    public int f4771n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ r f4772o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ B f4773p;

    /* renamed from: q, reason: collision with root package name */
    public /* synthetic */ Object f4774q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ t f4775r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ float f4776s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0324e(t tVar, float f5, InterfaceC1488d interfaceC1488d) {
        super(4, interfaceC1488d);
        this.f4775r = tVar;
        this.f4776s = f5;
    }

    @Override // B3.g
    public final Object i(Object obj, Object obj2, Object obj3, Object obj4) {
        C0324e c0324e = new C0324e(this.f4775r, this.f4776s, (InterfaceC1488d) obj4);
        c0324e.f4772o = (r) obj;
        c0324e.f4773p = (B) obj2;
        c0324e.f4774q = obj3;
        return c0324e.invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [C3.t, java.lang.Object] */
    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f4771n;
        if (i5 == 0) {
            e3.d.a0(obj);
            r rVar = this.f4772o;
            float d5 = this.f4773p.d(this.f4774q);
            if (!Float.isNaN(d5)) {
                ?? obj2 = new Object();
                t tVar = this.f4775r;
                float j5 = Float.isNaN(tVar.f4834j.j()) ? 0.0f : tVar.f4834j.j();
                obj2.f1298n = j5;
                C2.l lVar = new C2.l(rVar, 6, obj2);
                this.f4772o = null;
                this.f4773p = null;
                this.f4771n = 1;
                if (AbstractC1244d.c(j5, d5, this.f4776s, tVar.f4827c, lVar, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        return o3.z.f13166a;
    }
}
