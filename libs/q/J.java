package q;

import N3.InterfaceC0417w;
import e4.AbstractC0691c;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class J extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f13706n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ K f13707o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(K k5, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f13707o = k5;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new J(this.f13707o, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((J) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f13706n;
        if (i5 == 0) {
            e3.d.a0(obj);
            this.f13706n = 1;
            if (AbstractC0691c.y(this.f13707o, null, this) == aVar) {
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
