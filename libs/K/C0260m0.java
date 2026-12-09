package K;

import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: K.m0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0260m0 extends AbstractC1548i implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ float f4051n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ B3.c f4052o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0260m0(B3.c cVar, InterfaceC1488d interfaceC1488d) {
        super(3, interfaceC1488d);
        this.f4052o = cVar;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        float floatValue = ((Number) obj2).floatValue();
        C0260m0 c0260m0 = new C0260m0(this.f4052o, (InterfaceC1488d) obj3);
        c0260m0.f4051n = floatValue;
        o3.z zVar = o3.z.f13166a;
        c0260m0.invokeSuspend(zVar);
        return zVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        this.f4052o.invoke(new Float(this.f4051n));
        return o3.z.f13166a;
    }
}
