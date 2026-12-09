package S3;

import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public final class e extends RuntimeException {

    /* renamed from: n, reason: collision with root package name */
    public final transient InterfaceC1493i f7143n;

    public e(InterfaceC1493i interfaceC1493i) {
        this.f7143n = interfaceC1493i;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return this.f7143n.toString();
    }
}
