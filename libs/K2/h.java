package K2;

import N3.InterfaceC0417w;
import o3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class h extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f4639n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ l f4640o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ V2.i f4641p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(l lVar, V2.i iVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f4640o = lVar;
        this.f4641p = iVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new h(this.f4640o, this.f4641p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((h) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f4639n;
        if (i5 == 0) {
            e3.d.a0(obj);
            this.f4639n = 1;
            obj = l.a(this.f4640o, this.f4641p, 1, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        return obj;
    }
}
