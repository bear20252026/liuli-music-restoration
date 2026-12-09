package s;

import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: s.t0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1451t0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f14546n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f14547o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1451t0(long j5, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14547o = j5;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1451t0 c1451t0 = new C1451t0(this.f14547o, interfaceC1488d);
        c1451t0.f14546n = obj;
        return c1451t0;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        C1451t0 c1451t0 = (C1451t0) create((C0) obj, (InterfaceC1488d) obj2);
        o3.z zVar = o3.z.f13166a;
        c1451t0.invokeSuspend(zVar);
        return zVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        F0 f02 = ((C0) this.f14546n).f14232a;
        F0.a(f02, f02.f14261h, this.f14547o, 1);
        return o3.z.f13166a;
    }
}
