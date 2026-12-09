package p;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class X extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f13295n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1245d0 f13296o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X(C1245d0 c1245d0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f13296o = c1245d0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new X(this.f13296o, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((X) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f13295n;
        if (i5 == 0) {
            e3.d.a0(obj);
            this.f13295n = 1;
            if (C1245d0.d1(this.f13296o, this) == aVar) {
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
