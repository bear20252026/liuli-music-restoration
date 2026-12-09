package g3;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* loaded from: classes.dex */
public interface w extends Future {
    void a(Runnable runnable, Executor executor);
}
