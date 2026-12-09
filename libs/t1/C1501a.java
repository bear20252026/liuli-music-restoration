package t1;

import C3.l;
import N3.C0414t;
import N3.InterfaceC0417w;
import N3.Y;
import s3.InterfaceC1493i;

/* renamed from: t1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1501a implements AutoCloseable, InterfaceC0417w {

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC1493i f14795n;

    public C1501a(InterfaceC1493i interfaceC1493i) {
        l.f(interfaceC1493i, "coroutineContext");
        this.f14795n = interfaceC1493i;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        Y y2 = (Y) this.f14795n.i(C0414t.f6098o);
        if (y2 != null) {
            y2.c(null);
        }
    }

    @Override // N3.InterfaceC0417w
    public final InterfaceC1493i o() {
        return this.f14795n;
    }
}
