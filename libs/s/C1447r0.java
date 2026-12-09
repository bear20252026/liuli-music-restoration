package s;

import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: s.r0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1447r0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f14539n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f14540o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1447r0(long j5, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14540o = j5;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1447r0 c1447r0 = new C1447r0(this.f14540o, interfaceC1488d);
        c1447r0.f14539n = obj;
        return c1447r0;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        C1447r0 c1447r0 = (C1447r0) create((C0) obj, (InterfaceC1488d) obj2);
        o3.z zVar = o3.z.f13166a;
        c1447r0.invokeSuspend(zVar);
        return zVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        F0 f02 = ((C0) this.f14539n).f14232a;
        F0.a(f02, f02.f14261h, this.f14540o, 1);
        return o3.z.f13166a;
    }
}
