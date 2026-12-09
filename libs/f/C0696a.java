package f;

import java.io.Serializable;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Logger;

/* renamed from: f.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0696a {

    /* renamed from: a, reason: collision with root package name */
    public final Serializable f9507a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f9508b;

    public C0696a(Class cls) {
        this.f9507a = cls.getName();
    }

    public Logger a() {
        Logger logger = (Logger) this.f9508b;
        if (logger != null) {
            return logger;
        }
        synchronized (this) {
            try {
                Logger logger2 = (Logger) this.f9508b;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger((String) this.f9507a);
                this.f9508b = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C0696a() {
        this.f9507a = new CopyOnWriteArraySet();
    }
}
