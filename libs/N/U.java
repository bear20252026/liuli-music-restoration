package N;

import java.util.concurrent.CancellationException;
import s0.AbstractC1480o;

/* loaded from: classes.dex */
public final class U extends CancellationException {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f5590n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ U(String str, int i5) {
        super(str);
        this.f5590n = i5;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch (this.f5590n) {
            case 0:
                setStackTrace(new StackTraceElement[0]);
                return this;
            case 1:
                setStackTrace(Z.a.f7904c);
                return this;
            case 2:
                setStackTrace(new StackTraceElement[0]);
                return this;
            case 3:
                setStackTrace(new StackTraceElement[0]);
                return this;
            default:
                setStackTrace(AbstractC1480o.f14636b);
                return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U() {
        super("The coroutine scope left the composition");
        this.f5590n = 0;
    }
}
