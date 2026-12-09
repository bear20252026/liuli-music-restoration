package N3;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class Z extends CancellationException {

    /* renamed from: n, reason: collision with root package name */
    public final transient Y f6045n;

    public Z(String str, Throwable th, Y y2) {
        super(str);
        this.f6045n = y2;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Z) {
                Z z4 = (Z) obj;
                if (!C3.l.a(z4.getMessage(), getMessage()) || !C3.l.a(z4.f6045n, this.f6045n) || !C3.l.a(z4.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        C3.l.c(message);
        int hashCode = (this.f6045n.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return hashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.f6045n;
    }
}
