package m3;

import N.InterfaceC0341a0;
import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class I0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12014n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12015o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I0(InterfaceC0341a0 interfaceC0341a0, InterfaceC0341a0 interfaceC0341a02, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f12014n = interfaceC0341a0;
        this.f12015o = interfaceC0341a02;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new I0(this.f12014n, this.f12015o, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        I0 i02 = (I0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2);
        o3.z zVar = o3.z.f13166a;
        i02.invokeSuspend(zVar);
        return zVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        if (!NowPlayingScreen.k(this.f12014n)) {
            this.f12015o.setValue(Boolean.FALSE);
        }
        return o3.z.f13166a;
    }
}
