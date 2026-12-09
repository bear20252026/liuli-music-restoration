package R3;

import s3.InterfaceC1488d;
import s3.InterfaceC1493i;
import u3.InterfaceC1543d;

/* loaded from: classes.dex */
public final class C implements InterfaceC1488d, InterfaceC1543d {

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC1488d f6948n;

    /* renamed from: o, reason: collision with root package name */
    public final InterfaceC1493i f6949o;

    public C(InterfaceC1488d interfaceC1488d, InterfaceC1493i interfaceC1493i) {
        this.f6948n = interfaceC1488d;
        this.f6949o = interfaceC1493i;
    }

    @Override // u3.InterfaceC1543d
    public final InterfaceC1543d getCallerFrame() {
        InterfaceC1488d interfaceC1488d = this.f6948n;
        if (interfaceC1488d instanceof InterfaceC1543d) {
            return (InterfaceC1543d) interfaceC1488d;
        }
        return null;
    }

    @Override // s3.InterfaceC1488d
    public final InterfaceC1493i getContext() {
        return this.f6949o;
    }

    @Override // s3.InterfaceC1488d
    public final void resumeWith(Object obj) {
        this.f6948n.resumeWith(obj);
    }
}
