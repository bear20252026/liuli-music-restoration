package N3;

import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public final class u0 extends AbstractC0413s {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f6102p = 0;

    static {
        new AbstractC0413s();
    }

    @Override // N3.AbstractC0413s
    public final void S(InterfaceC1493i interfaceC1493i, Runnable runnable) {
        y0 y0Var = (y0) interfaceC1493i.i(y0.f6121p);
        if (y0Var == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        y0Var.f6122o = true;
    }

    @Override // N3.AbstractC0413s
    public final AbstractC0413s V(int i5, String str) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // N3.AbstractC0413s
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
