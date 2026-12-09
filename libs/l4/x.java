package l4;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;

/* loaded from: classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final int f11508a;

    /* renamed from: b, reason: collision with root package name */
    public final p f11509b;

    /* renamed from: c, reason: collision with root package name */
    public long f11510c;

    /* renamed from: d, reason: collision with root package name */
    public long f11511d;

    /* renamed from: e, reason: collision with root package name */
    public long f11512e;

    /* renamed from: f, reason: collision with root package name */
    public long f11513f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayDeque f11514g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f11515h;

    /* renamed from: i, reason: collision with root package name */
    public final v f11516i;

    /* renamed from: j, reason: collision with root package name */
    public final u f11517j;

    /* renamed from: k, reason: collision with root package name */
    public final w f11518k;

    /* renamed from: l, reason: collision with root package name */
    public final w f11519l;

    /* renamed from: m, reason: collision with root package name */
    public int f11520m;

    /* renamed from: n, reason: collision with root package name */
    public IOException f11521n;

    public x(int i5, p pVar, boolean z4, boolean z5, e4.q qVar) {
        C3.l.f(pVar, "connection");
        this.f11508a = i5;
        this.f11509b = pVar;
        this.f11513f = pVar.f11458F.a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f11514g = arrayDeque;
        this.f11516i = new v(this, pVar.f11457E.a(), z5);
        this.f11517j = new u(this, z4);
        this.f11518k = new w(this);
        this.f11519l = new w(this);
        if (qVar == null) {
            if (!g()) {
                throw new IllegalStateException("remotely-initiated streams should have headers".toString());
            }
        } else {
            if (!(!g())) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet".toString());
            }
            arrayDeque.add(qVar);
        }
    }

    public final void a() {
        boolean z4;
        boolean h5;
        byte[] bArr = f4.b.f9556a;
        synchronized (this) {
            try {
                v vVar = this.f11516i;
                if (!vVar.f11502o && vVar.f11505r) {
                    u uVar = this.f11517j;
                    if (uVar.f11497n || uVar.f11499p) {
                        z4 = true;
                        h5 = h();
                    }
                }
                z4 = false;
                h5 = h();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z4) {
            c(9, null);
        } else {
            if (h5) {
                return;
            }
            this.f11509b.g(this.f11508a);
        }
    }

    public final void b() {
        u uVar = this.f11517j;
        if (uVar.f11499p) {
            throw new IOException("stream closed");
        }
        if (uVar.f11497n) {
            throw new IOException("stream finished");
        }
        if (this.f11520m != 0) {
            IOException iOException = this.f11521n;
            if (iOException != null) {
                throw iOException;
            }
            int i5 = this.f11520m;
            B1.s.n(i5);
            throw new C(i5);
        }
    }

    public final void c(int i5, IOException iOException) {
        B1.s.o(i5, "rstStatusCode");
        if (d(i5, iOException)) {
            p pVar = this.f11509b;
            pVar.getClass();
            B1.s.o(i5, "statusCode");
            pVar.f11462L.j(this.f11508a, i5);
        }
    }

    public final boolean d(int i5, IOException iOException) {
        byte[] bArr = f4.b.f9556a;
        synchronized (this) {
            if (this.f11520m != 0) {
                return false;
            }
            this.f11520m = i5;
            this.f11521n = iOException;
            notifyAll();
            if (this.f11516i.f11502o) {
                if (this.f11517j.f11497n) {
                    return false;
                }
            }
            this.f11509b.g(this.f11508a);
            return true;
        }
    }

    public final void e(int i5) {
        B1.s.o(i5, "errorCode");
        if (d(i5, null)) {
            this.f11509b.q(this.f11508a, i5);
        }
    }

    public final u f() {
        synchronized (this) {
            if (!this.f11515h && !g()) {
                throw new IllegalStateException("reply before requesting the sink".toString());
            }
        }
        return this.f11517j;
    }

    public final boolean g() {
        return this.f11509b.f11465n == ((this.f11508a & 1) == 1);
    }

    public final synchronized boolean h() {
        if (this.f11520m != 0) {
            return false;
        }
        v vVar = this.f11516i;
        if (vVar.f11502o || vVar.f11505r) {
            u uVar = this.f11517j;
            if (uVar.f11497n || uVar.f11499p) {
                if (this.f11515h) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021 A[Catch: all -> 0x0016, TryCatch #0 {all -> 0x0016, blocks: (B:4:0x0008, B:8:0x0010, B:10:0x0021, B:11:0x0025, B:19:0x0018), top: B:3:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(e4.q r3, boolean r4) {
        /*
            r2 = this;
            java.lang.String r0 = "headers"
            C3.l.f(r3, r0)
            byte[] r0 = f4.b.f9556a
            monitor-enter(r2)
            boolean r0 = r2.f11515h     // Catch: java.lang.Throwable -> L16
            r1 = 1
            if (r0 == 0) goto L18
            if (r4 != 0) goto L10
            goto L18
        L10:
            l4.v r3 = r2.f11516i     // Catch: java.lang.Throwable -> L16
            r3.getClass()     // Catch: java.lang.Throwable -> L16
            goto L1f
        L16:
            r3 = move-exception
            goto L37
        L18:
            r2.f11515h = r1     // Catch: java.lang.Throwable -> L16
            java.util.ArrayDeque r0 = r2.f11514g     // Catch: java.lang.Throwable -> L16
            r0.add(r3)     // Catch: java.lang.Throwable -> L16
        L1f:
            if (r4 == 0) goto L25
            l4.v r3 = r2.f11516i     // Catch: java.lang.Throwable -> L16
            r3.f11502o = r1     // Catch: java.lang.Throwable -> L16
        L25:
            boolean r3 = r2.h()     // Catch: java.lang.Throwable -> L16
            r2.notifyAll()     // Catch: java.lang.Throwable -> L16
            monitor-exit(r2)
            if (r3 != 0) goto L36
            l4.p r3 = r2.f11509b
            int r4 = r2.f11508a
            r3.g(r4)
        L36:
            return
        L37:
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: l4.x.i(e4.q, boolean):void");
    }

    public final synchronized void j(int i5) {
        B1.s.o(i5, "errorCode");
        if (this.f11520m == 0) {
            this.f11520m = i5;
            notifyAll();
        }
    }

    public final void k() {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }
}
