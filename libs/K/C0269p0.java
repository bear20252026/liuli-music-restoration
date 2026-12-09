package K;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: K.p0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0269p0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f4090n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0240f1 f4091o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0269p0(C0240f1 c0240f1, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f4091o = c0240f1;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C0269p0(this.f4091o, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0269p0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f4090n;
        if (i5 == 0) {
            e3.d.a0(obj);
            this.f4090n = 1;
            if (this.f4091o.d(this) == aVar) {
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
