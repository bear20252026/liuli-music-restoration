package R3;

import Q3.InterfaceC0445f;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class h extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f6971n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f6972o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ i f6973p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f6973p = iVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        h hVar = new h(this.f6973p, interfaceC1488d);
        hVar.f6972o = obj;
        return hVar;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((h) create((InterfaceC0445f) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f6971n;
        if (i5 == 0) {
            e3.d.a0(obj);
            InterfaceC0445f interfaceC0445f = (InterfaceC0445f) this.f6972o;
            this.f6971n = 1;
            if (this.f6973p.j(interfaceC0445f, this) == aVar) {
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
