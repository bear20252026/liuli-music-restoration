package N;

import N3.InterfaceC0417w;
import s3.InterfaceC1493i;

/* renamed from: N.o0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0369o0 implements InterfaceC0341a0, InterfaceC0417w {

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC1493i f5661n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f5662o;

    public C0369o0(InterfaceC0341a0 interfaceC0341a0, InterfaceC1493i interfaceC1493i) {
        this.f5661n = interfaceC1493i;
        this.f5662o = interfaceC0341a0;
    }

    @Override // N.U0
    public final Object getValue() {
        return this.f5662o.getValue();
    }

    @Override // N3.InterfaceC0417w
    public final InterfaceC1493i o() {
        return this.f5661n;
    }

    @Override // N.InterfaceC0341a0
    public final void setValue(Object obj) {
        this.f5662o.setValue(obj);
    }
}
