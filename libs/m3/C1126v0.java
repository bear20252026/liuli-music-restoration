package m3;

import N.C0353g0;
import N.InterfaceC0341a0;
import N3.InterfaceC0417w;
import java.util.List;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: m3.v0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1126v0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12584n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0353g0 f12585o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1126v0(InterfaceC0341a0 interfaceC0341a0, C0353g0 c0353g0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f12584n = interfaceC0341a0;
        this.f12585o = c0353g0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C1126v0((InterfaceC0341a0) this.f12584n, this.f12585o, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        C1126v0 c1126v0 = (C1126v0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2);
        o3.z zVar = o3.z.f13166a;
        c1126v0.invokeSuspend(zVar);
        return zVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        List list = NowPlayingScreen.f12327a;
        if (((Boolean) this.f12584n.getValue()).booleanValue()) {
            this.f12585o.k(System.currentTimeMillis());
        }
        return o3.z.f13166a;
    }
}
