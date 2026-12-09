package S3;

import N3.InterfaceC0417w;
import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public final class c implements InterfaceC0417w {

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC1493i f7141n;

    public c(InterfaceC1493i interfaceC1493i) {
        this.f7141n = interfaceC1493i;
    }

    @Override // N3.InterfaceC0417w
    public final InterfaceC1493i o() {
        return this.f7141n;
    }

    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.f7141n + ')';
    }
}
