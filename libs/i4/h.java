package i4;

import B1.n;
import e4.A;
import e4.C0690b;
import e4.D;
import e4.InterfaceC0694f;
import e4.InterfaceC0695g;
import e4.x;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class h implements InterfaceC0694f {

    /* renamed from: A, reason: collision with root package name */
    public boolean f10172A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f10173B;

    /* renamed from: C, reason: collision with root package name */
    public volatile boolean f10174C;

    /* renamed from: D, reason: collision with root package name */
    public volatile n f10175D;

    /* renamed from: E, reason: collision with root package name */
    public volatile j f10176E;

    /* renamed from: n, reason: collision with root package name */
    public final x f10177n;

    /* renamed from: o, reason: collision with root package name */
    public final A f10178o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f10179p;

    /* renamed from: q, reason: collision with root package name */
    public final k f10180q;

    /* renamed from: r, reason: collision with root package name */
    public final C0690b f10181r;

    /* renamed from: s, reason: collision with root package name */
    public final g f10182s;

    /* renamed from: t, reason: collision with root package name */
    public final AtomicBoolean f10183t;

    /* renamed from: u, reason: collision with root package name */
    public Object f10184u;

    /* renamed from: v, reason: collision with root package name */
    public d f10185v;

    /* renamed from: w, reason: collision with root package name */
    public j f10186w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f10187x;

    /* renamed from: y, reason: collision with root package name */
    public n f10188y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f10189z;

    public h(x xVar, A a5) {
        C3.l.f(xVar, "client");
        C3.l.f(a5, "originalRequest");
        this.f10177n = xVar;
        this.f10178o = a5;
        this.f10179p = false;
        this.f10180q = (k) xVar.f9482o.f311n;
        C0690b c0690b = (C0690b) xVar.f9485r.f1337o;
        C3.l.f(c0690b, "$this_asFactory");
        this.f10181r = c0690b;
        g gVar = new g(this);
        gVar.g(0, TimeUnit.MILLISECONDS);
        this.f10182s = gVar;
        this.f10183t = new AtomicBoolean();
        this.f10173B = true;
    }

    public static final String a(h hVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(hVar.f10174C ? "canceled " : "");
        sb.append(hVar.f10179p ? "web socket" : "call");
        sb.append(" to ");
        sb.append(hVar.f10178o.f9294a.f());
        return sb.toString();
    }

    public final void b(j jVar) {
        byte[] bArr = f4.b.f9556a;
        if (this.f10186w != null) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.f10186w = jVar;
        jVar.f10205p.add(new f(this, this.f10184u));
    }

    public final IOException c(IOException iOException) {
        IOException interruptedIOException;
        Socket k5;
        byte[] bArr = f4.b.f9556a;
        j jVar = this.f10186w;
        if (jVar != null) {
            synchronized (jVar) {
                k5 = k();
            }
            if (this.f10186w == null) {
                if (k5 != null) {
                    f4.b.e(k5);
                }
                this.f10181r.getClass();
            } else if (k5 != null) {
                throw new IllegalStateException("Check failed.".toString());
            }
        }
        if (!this.f10187x && this.f10182s.i()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        } else {
            interruptedIOException = iOException;
        }
        if (iOException != null) {
            C0690b c0690b = this.f10181r;
            C3.l.c(interruptedIOException);
            c0690b.getClass();
        } else {
            this.f10181r.getClass();
        }
        return interruptedIOException;
    }

    public final Object clone() {
        return new h(this.f10177n, this.f10178o);
    }

    public final void d() {
        Socket socket;
        if (this.f10174C) {
            return;
        }
        this.f10174C = true;
        n nVar = this.f10175D;
        if (nVar != null) {
            ((j4.d) nVar.f411f).cancel();
        }
        j jVar = this.f10176E;
        if (jVar != null && (socket = jVar.f10192c) != null) {
            f4.b.e(socket);
        }
        this.f10181r.getClass();
    }

    public final void e(InterfaceC0695g interfaceC0695g) {
        e eVar;
        if (!this.f10183t.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed".toString());
        }
        m4.n nVar = m4.n.f12702a;
        this.f10184u = m4.n.f12702a.g();
        this.f10181r.getClass();
        D2.a aVar = this.f10177n.f9481n;
        e eVar2 = new e(this, interfaceC0695g);
        aVar.getClass();
        synchronized (aVar) {
            ((ArrayDeque) aVar.f1761p).add(eVar2);
            if (!this.f10179p) {
                String str = this.f10178o.f9294a.f9439d;
                Iterator it = ((ArrayDeque) aVar.f1762q).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        Iterator it2 = ((ArrayDeque) aVar.f1761p).iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                eVar = null;
                                break;
                            } else {
                                eVar = (e) it2.next();
                                if (C3.l.a(eVar.f10169p.f10178o.f9294a.f9439d, str)) {
                                    break;
                                }
                            }
                        }
                    } else {
                        eVar = (e) it.next();
                        if (C3.l.a(eVar.f10169p.f10178o.f9294a.f9439d, str)) {
                            break;
                        }
                    }
                }
                if (eVar != null) {
                    eVar2.f10168o = eVar.f10168o;
                }
            }
        }
        aVar.J();
    }

    public final D f() {
        if (!this.f10183t.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed".toString());
        }
        this.f10182s.h();
        m4.n nVar = m4.n.f12702a;
        this.f10184u = m4.n.f12702a.g();
        this.f10181r.getClass();
        try {
            D2.a aVar = this.f10177n.f9481n;
            synchronized (aVar) {
                ((ArrayDeque) aVar.f1763r).add(this);
            }
            return h();
        } finally {
            D2.a aVar2 = this.f10177n.f9481n;
            aVar2.getClass();
            aVar2.o((ArrayDeque) aVar2.f1763r, this);
        }
    }

    public final void g(boolean z4) {
        n nVar;
        synchronized (this) {
            if (!this.f10173B) {
                throw new IllegalStateException("released".toString());
            }
        }
        if (z4 && (nVar = this.f10175D) != null) {
            ((j4.d) nVar.f411f).cancel();
            ((h) nVar.f408c).i(nVar, true, true, null);
        }
        this.f10188y = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final e4.D h() {
        /*
            r11 = this;
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            e4.x r0 = r11.f10177n
            java.util.List r0 = r0.f9483p
            p3.AbstractC1312t.e0(r2, r0)
            j4.a r0 = new j4.a
            e4.x r1 = r11.f10177n
            r0.<init>(r1)
            r2.add(r0)
            j4.a r0 = new j4.a
            e4.x r1 = r11.f10177n
            e4.b r1 = r1.f9490w
            r0.<init>(r1)
            r2.add(r0)
            g4.b r0 = new g4.b
            e4.x r1 = r11.f10177n
            r1.getClass()
            r0.<init>()
            r2.add(r0)
            i4.a r0 = i4.a.f10145a
            r2.add(r0)
            boolean r0 = r11.f10179p
            if (r0 != 0) goto L3f
            e4.x r0 = r11.f10177n
            java.util.List r0 = r0.f9484q
            p3.AbstractC1312t.e0(r2, r0)
        L3f:
            j4.b r0 = new j4.b
            boolean r1 = r11.f10179p
            r0.<init>(r1)
            r2.add(r0)
            j4.f r9 = new j4.f
            e4.A r5 = r11.f10178o
            e4.x r0 = r11.f10177n
            int r6 = r0.I
            int r7 = r0.f9478J
            int r8 = r0.f9479K
            r3 = 0
            r4 = 0
            r0 = r9
            r1 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r0 = 0
            r1 = 0
            e4.A r2 = r11.f10178o     // Catch: java.lang.Throwable -> L77 java.io.IOException -> L79
            e4.D r2 = r9.b(r2)     // Catch: java.lang.Throwable -> L77 java.io.IOException -> L79
            boolean r3 = r11.f10174C     // Catch: java.lang.Throwable -> L77 java.io.IOException -> L79
            if (r3 != 0) goto L6c
            r11.j(r0)
            return r2
        L6c:
            f4.b.d(r2)     // Catch: java.lang.Throwable -> L77 java.io.IOException -> L79
            java.io.IOException r2 = new java.io.IOException     // Catch: java.lang.Throwable -> L77 java.io.IOException -> L79
            java.lang.String r3 = "Canceled"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L77 java.io.IOException -> L79
            throw r2     // Catch: java.lang.Throwable -> L77 java.io.IOException -> L79
        L77:
            r2 = move-exception
            goto L89
        L79:
            r1 = move-exception
            r2 = 1
            java.io.IOException r1 = r11.j(r1)     // Catch: java.lang.Throwable -> L85
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Throwable"
            C3.l.d(r1, r3)     // Catch: java.lang.Throwable -> L85
            throw r1     // Catch: java.lang.Throwable -> L85
        L85:
            r1 = move-exception
            r10 = r2
            r2 = r1
            r1 = r10
        L89:
            if (r1 != 0) goto L8e
            r11.j(r0)
        L8e:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: i4.h.h():e4.D");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:50:0x0013, B:12:0x0022, B:14:0x0026, B:15:0x0028, B:17:0x002c, B:21:0x0035, B:23:0x0039, B:9:0x001c), top: B:49:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0026 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:50:0x0013, B:12:0x0022, B:14:0x0026, B:15:0x0028, B:17:0x002c, B:21:0x0035, B:23:0x0039, B:9:0x001c), top: B:49:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.IOException i(B1.n r3, boolean r4, boolean r5, java.io.IOException r6) {
        /*
            r2 = this;
            java.lang.String r0 = "exchange"
            C3.l.f(r3, r0)
            B1.n r0 = r2.f10175D
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto Le
            return r6
        Le:
            monitor-enter(r2)
            r3 = 1
            r0 = 0
            if (r4 == 0) goto L1a
            boolean r1 = r2.f10189z     // Catch: java.lang.Throwable -> L18
            if (r1 != 0) goto L20
            goto L1a
        L18:
            r3 = move-exception
            goto L41
        L1a:
            if (r5 == 0) goto L43
            boolean r1 = r2.f10172A     // Catch: java.lang.Throwable -> L18
            if (r1 == 0) goto L43
        L20:
            if (r4 == 0) goto L24
            r2.f10189z = r0     // Catch: java.lang.Throwable -> L18
        L24:
            if (r5 == 0) goto L28
            r2.f10172A = r0     // Catch: java.lang.Throwable -> L18
        L28:
            boolean r4 = r2.f10189z     // Catch: java.lang.Throwable -> L18
            if (r4 != 0) goto L32
            boolean r5 = r2.f10172A     // Catch: java.lang.Throwable -> L18
            if (r5 != 0) goto L32
            r5 = r3
            goto L33
        L32:
            r5 = r0
        L33:
            if (r4 != 0) goto L3e
            boolean r4 = r2.f10172A     // Catch: java.lang.Throwable -> L18
            if (r4 != 0) goto L3e
            boolean r4 = r2.f10173B     // Catch: java.lang.Throwable -> L18
            if (r4 != 0) goto L3e
            r0 = r3
        L3e:
            r4 = r0
            r0 = r5
            goto L44
        L41:
            monitor-exit(r2)
            throw r3
        L43:
            r4 = r0
        L44:
            monitor-exit(r2)
            if (r0 == 0) goto L59
            r5 = 0
            r2.f10175D = r5
            i4.j r5 = r2.f10186w
            if (r5 == 0) goto L59
            monitor-enter(r5)
            int r0 = r5.f10202m     // Catch: java.lang.Throwable -> L56
            int r0 = r0 + r3
            r5.f10202m = r0     // Catch: java.lang.Throwable -> L56
            monitor-exit(r5)
            goto L59
        L56:
            r3 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L56
            throw r3
        L59:
            if (r4 == 0) goto L60
            java.io.IOException r3 = r2.c(r6)
            return r3
        L60:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: i4.h.i(B1.n, boolean, boolean, java.io.IOException):java.io.IOException");
    }

    public final IOException j(IOException iOException) {
        boolean z4;
        synchronized (this) {
            z4 = false;
            if (this.f10173B) {
                this.f10173B = false;
                if (!this.f10189z) {
                    if (!this.f10172A) {
                        z4 = true;
                    }
                }
            }
        }
        return z4 ? c(iOException) : iOException;
    }

    public final Socket k() {
        j jVar = this.f10186w;
        C3.l.c(jVar);
        byte[] bArr = f4.b.f9556a;
        ArrayList arrayList = jVar.f10205p;
        Iterator it = arrayList.iterator();
        int i5 = 0;
        while (true) {
            if (!it.hasNext()) {
                i5 = -1;
                break;
            }
            if (C3.l.a(((Reference) it.next()).get(), this)) {
                break;
            }
            i5++;
        }
        if (i5 == -1) {
            throw new IllegalStateException("Check failed.".toString());
        }
        arrayList.remove(i5);
        this.f10186w = null;
        if (arrayList.isEmpty()) {
            jVar.f10206q = System.nanoTime();
            k kVar = this.f10180q;
            kVar.getClass();
            byte[] bArr2 = f4.b.f9556a;
            boolean z4 = jVar.f10199j;
            h4.c cVar = (h4.c) kVar.f10209c;
            if (z4 || kVar.f10208b == 0) {
                jVar.f10199j = true;
                ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) kVar.f10211e;
                concurrentLinkedQueue.remove(jVar);
                if (concurrentLinkedQueue.isEmpty()) {
                    cVar.a();
                }
                Socket socket = jVar.f10193d;
                C3.l.c(socket);
                return socket;
            }
            cVar.c((h4.b) kVar.f10210d, 0L);
        }
        return null;
    }
}
