package X0;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public static final a f7806b;

    /* renamed from: c, reason: collision with root package name */
    public static final a f7807c;

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f7808a;

    static {
        if (g.f7821q) {
            f7807c = null;
            f7806b = null;
        } else {
            f7807c = new a(false, null);
            f7806b = new a(true, null);
        }
    }

    public a(boolean z4, CancellationException cancellationException) {
        this.f7808a = cancellationException;
    }
}
