package s3;

import C3.l;
import java.io.Serializable;

/* renamed from: s3.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1494j implements InterfaceC1493i, Serializable {

    /* renamed from: n, reason: collision with root package name */
    public static final C1494j f14697n = new Object();

    @Override // s3.InterfaceC1493i
    public final Object f(Object obj, B3.e eVar) {
        return obj;
    }

    @Override // s3.InterfaceC1493i
    public final InterfaceC1493i g(InterfaceC1493i interfaceC1493i) {
        l.f(interfaceC1493i, "context");
        return interfaceC1493i;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // s3.InterfaceC1493i
    public final InterfaceC1491g i(InterfaceC1492h interfaceC1492h) {
        l.f(interfaceC1492h, "key");
        return null;
    }

    @Override // s3.InterfaceC1493i
    public final InterfaceC1493i q(InterfaceC1492h interfaceC1492h) {
        l.f(interfaceC1492h, "key");
        return this;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }
}
