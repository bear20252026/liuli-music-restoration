package i4;

import e1.AbstractC0672c;
import e4.InterfaceC0695g;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import m4.n;

/* loaded from: classes.dex */
public final class e implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC0695g f10167n;

    /* renamed from: o, reason: collision with root package name */
    public volatile AtomicInteger f10168o = new AtomicInteger(0);

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ h f10169p;

    public e(h hVar, InterfaceC0695g interfaceC0695g) {
        this.f10169p = hVar;
        this.f10167n = interfaceC0695g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        D2.a aVar;
        String str = "OkHttp " + this.f10169p.f10178o.f9294a.f();
        h hVar = this.f10169p;
        Thread currentThread = Thread.currentThread();
        String name = currentThread.getName();
        currentThread.setName(str);
        try {
            hVar.f10182s.h();
            boolean z4 = false;
            try {
                try {
                    try {
                        this.f10167n.onResponse(hVar, hVar.h());
                        aVar = hVar.f10177n.f9481n;
                    } catch (IOException e5) {
                        e = e5;
                        z4 = true;
                        if (z4) {
                            n nVar = n.f12702a;
                            n nVar2 = n.f12702a;
                            String str2 = "Callback failure for " + h.a(hVar);
                            nVar2.getClass();
                            n.i(4, str2, e);
                        } else {
                            this.f10167n.onFailure(hVar, e);
                        }
                        aVar = hVar.f10177n.f9481n;
                        aVar.p(this);
                    } catch (Throwable th) {
                        th = th;
                        z4 = true;
                        hVar.d();
                        if (!z4) {
                            IOException iOException = new IOException("canceled due to " + th);
                            AbstractC0672c.k(iOException, th);
                            this.f10167n.onFailure(hVar, iOException);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    hVar.f10177n.f9481n.p(this);
                    throw th2;
                }
            } catch (IOException e6) {
                e = e6;
            } catch (Throwable th3) {
                th = th3;
            }
            aVar.p(this);
        } finally {
            currentThread.setName(name);
        }
    }
}
