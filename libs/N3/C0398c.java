package N3;

import java.util.concurrent.locks.LockSupport;
import s3.InterfaceC1493i;

/* renamed from: N3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0398c extends AbstractC0396a {

    /* renamed from: q, reason: collision with root package name */
    public final Thread f6050q;

    /* renamed from: r, reason: collision with root package name */
    public final P f6051r;

    public C0398c(InterfaceC1493i interfaceC1493i, Thread thread, P p4) {
        super(interfaceC1493i, true);
        this.f6050q = thread;
        this.f6051r = p4;
    }

    @Override // N3.f0
    public final void s(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.f6050q;
        if (C3.l.a(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
