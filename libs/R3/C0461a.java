package R3;

import java.util.concurrent.CancellationException;

/* renamed from: R3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0461a extends CancellationException {

    /* renamed from: n, reason: collision with root package name */
    public final transient Object f6953n;

    public C0461a(Object obj) {
        super("Flow was aborted, no more elements needed");
        this.f6953n = obj;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
