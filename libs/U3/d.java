package U3;

import N3.AbstractC0413s;
import N3.Q;
import S3.t;
import java.util.concurrent.Executor;
import s3.C1494j;
import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public final class d extends Q implements Executor {

    /* renamed from: p, reason: collision with root package name */
    public static final d f7299p = new AbstractC0413s();

    /* renamed from: q, reason: collision with root package name */
    public static final AbstractC0413s f7300q;

    /* JADX WARN: Type inference failed for: r0v0, types: [U3.d, N3.s] */
    static {
        l lVar = l.f7313p;
        int i5 = t.f7178a;
        if (64 >= i5) {
            i5 = 64;
        }
        f7300q = lVar.V(S3.a.l("kotlinx.coroutines.io.parallelism", i5, 0, 0, 12), null);
    }

    @Override // N3.AbstractC0413s
    public final void S(InterfaceC1493i interfaceC1493i, Runnable runnable) {
        f7300q.S(interfaceC1493i, runnable);
    }

    @Override // N3.AbstractC0413s
    public final void T(InterfaceC1493i interfaceC1493i, Runnable runnable) {
        f7300q.T(interfaceC1493i, runnable);
    }

    @Override // N3.AbstractC0413s
    public final AbstractC0413s V(int i5, String str) {
        return l.f7313p.V(1, str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        S(C1494j.f14697n, runnable);
    }

    @Override // N3.AbstractC0413s
    public final String toString() {
        return "Dispatchers.IO";
    }
}
