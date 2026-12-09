package R3;

import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class f extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f6965n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f6966o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ g f6967p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f6967p = gVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        f fVar = new f(this.f6967p, interfaceC1488d);
        fVar.f6966o = obj;
        return fVar;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((f) create((P3.t) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f6965n;
        if (i5 == 0) {
            e3.d.a0(obj);
            P3.t tVar = (P3.t) this.f6966o;
            this.f6965n = 1;
            if (this.f6967p.e(tVar, this) == aVar) {
                return aVar;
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
