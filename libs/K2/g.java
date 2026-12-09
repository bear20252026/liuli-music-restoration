package K2;

import N3.InterfaceC0417w;
import o3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class g extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f4636n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ l f4637o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ V2.i f4638p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(l lVar, V2.i iVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f4637o = lVar;
        this.f4638p = iVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new g(this.f4637o, this.f4638p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f4636n;
        l lVar = this.f4637o;
        if (i5 == 0) {
            e3.d.a0(obj);
            this.f4636n = 1;
            obj = l.a(lVar, this.f4638p, 0, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        if (((V2.j) obj) instanceof V2.e) {
            lVar.getClass();
        }
        return obj;
    }
}
