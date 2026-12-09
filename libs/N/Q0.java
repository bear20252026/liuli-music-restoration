package N;

import N3.InterfaceC0417w;
import Q3.InterfaceC0444e;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class Q0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f5568n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0444e f5569o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0369o0 f5570p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q0(InterfaceC0444e interfaceC0444e, C0369o0 c0369o0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f5569o = interfaceC0444e;
        this.f5570p = c0369o0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new Q0(this.f5569o, this.f5570p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((Q0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f5568n;
        if (i5 == 0) {
            e3.d.a0(obj);
            P0 p02 = new P0(this.f5570p, 1);
            this.f5568n = 1;
            if (this.f5569o.a(p02, this) == aVar) {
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
