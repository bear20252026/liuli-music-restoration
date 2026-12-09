package l4;

import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;
import r4.InterfaceC1393i;
import r4.InterfaceC1394j;

/* loaded from: classes.dex */
public final class p implements Closeable {

    /* renamed from: O, reason: collision with root package name */
    public static final B f11452O;

    /* renamed from: A, reason: collision with root package name */
    public long f11453A;

    /* renamed from: B, reason: collision with root package name */
    public long f11454B;

    /* renamed from: C, reason: collision with root package name */
    public long f11455C;

    /* renamed from: D, reason: collision with root package name */
    public long f11456D;

    /* renamed from: E, reason: collision with root package name */
    public final B f11457E;

    /* renamed from: F, reason: collision with root package name */
    public B f11458F;

    /* renamed from: G, reason: collision with root package name */
    public long f11459G;
    public long H;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public long f11460J;

    /* renamed from: K, reason: collision with root package name */
    public final Socket f11461K;

    /* renamed from: L, reason: collision with root package name */
    public final y f11462L;

    /* renamed from: M, reason: collision with root package name */
    public final k f11463M;

    /* renamed from: N, reason: collision with root package name */
    public final LinkedHashSet f11464N;

    /* renamed from: o, reason: collision with root package name */
    public final g f11466o;

    /* renamed from: q, reason: collision with root package name */
    public final String f11468q;

    /* renamed from: r, reason: collision with root package name */
    public int f11469r;

    /* renamed from: s, reason: collision with root package name */
    public int f11470s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11471t;

    /* renamed from: u, reason: collision with root package name */
    public final h4.d f11472u;

    /* renamed from: v, reason: collision with root package name */
    public final h4.c f11473v;

    /* renamed from: w, reason: collision with root package name */
    public final h4.c f11474w;

    /* renamed from: x, reason: collision with root package name */
    public final h4.c f11475x;

    /* renamed from: y, reason: collision with root package name */
    public final A f11476y;

    /* renamed from: z, reason: collision with root package name */
    public long f11477z;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f11465n = true;

    /* renamed from: p, reason: collision with root package name */
    public final LinkedHashMap f11467p = new LinkedHashMap();

    static {
        B b5 = new B();
        b5.c(7, 65535);
        b5.c(5, 16384);
        f11452O = b5;
    }

    public p(k4.g gVar) {
        this.f11466o = (g) gVar.f10998g;
        String str = (String) gVar.f10997f;
        if (str == null) {
            C3.l.j("connectionName");
            throw null;
        }
        this.f11468q = str;
        this.f11470s = 3;
        h4.d dVar = (h4.d) gVar.f10995d;
        this.f11472u = dVar;
        h4.c f5 = dVar.f();
        this.f11473v = f5;
        this.f11474w = dVar.f();
        this.f11475x = dVar.f();
        this.f11476y = A.f11397a;
        B b5 = new B();
        b5.c(7, 16777216);
        this.f11457E = b5;
        this.f11458F = f11452O;
        this.f11460J = r3.a();
        Socket socket = (Socket) gVar.f10996e;
        if (socket == null) {
            C3.l.j("socket");
            throw null;
        }
        this.f11461K = socket;
        InterfaceC1393i interfaceC1393i = gVar.f10993b;
        if (interfaceC1393i == null) {
            C3.l.j("sink");
            throw null;
        }
        this.f11462L = new y(interfaceC1393i, true);
        InterfaceC1394j interfaceC1394j = gVar.f10992a;
        if (interfaceC1394j == null) {
            C3.l.j("source");
            throw null;
        }
        this.f11463M = new k(this, new t(interfaceC1394j, true));
        this.f11464N = new LinkedHashSet();
        int i5 = gVar.f10994c;
        if (i5 != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(i5);
            f5.c(new n(str.concat(" ping"), this, nanos), nanos);
        }
    }

    public final void b(int i5, int i6, IOException iOException) {
        int i7;
        Object[] objArr;
        B1.s.o(i5, "connectionCode");
        B1.s.o(i6, "streamCode");
        byte[] bArr = f4.b.f9556a;
        try {
            i(i5);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (!this.f11467p.isEmpty()) {
                objArr = this.f11467p.values().toArray(new x[0]);
                this.f11467p.clear();
            } else {
                objArr = null;
            }
        }
        x[] xVarArr = (x[]) objArr;
        if (xVarArr != null) {
            for (x xVar : xVarArr) {
                try {
                    xVar.c(i6, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.f11462L.close();
        } catch (IOException unused3) {
        }
        try {
            this.f11461K.close();
        } catch (IOException unused4) {
        }
        this.f11473v.e();
        this.f11474w.e();
        this.f11475x.e();
    }

    public final void c(IOException iOException) {
        b(2, 2, iOException);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        b(1, 9, null);
    }

    public final synchronized x f(int i5) {
        return (x) this.f11467p.get(Integer.valueOf(i5));
    }

    public final void flush() {
        this.f11462L.flush();
    }

    public final synchronized x g(int i5) {
        x xVar;
        xVar = (x) this.f11467p.remove(Integer.valueOf(i5));
        notifyAll();
        return xVar;
    }

    public final void i(int i5) {
        B1.s.o(i5, "statusCode");
        synchronized (this.f11462L) {
            synchronized (this) {
                if (this.f11471t) {
                    return;
                }
                this.f11471t = true;
                this.f11462L.g(f4.b.f9556a, this.f11469r, i5);
            }
        }
    }

    public final synchronized void j(long j5) {
        long j6 = this.f11459G + j5;
        this.f11459G = j6;
        long j7 = j6 - this.H;
        if (j7 >= this.f11457E.a() / 2) {
            x(j7, 0);
            this.H += j7;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        throw new java.io.IOException("stream closed");
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0035, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r6 - r4), r8.f11462L.f11526q);
        r6 = r2;
        r8.I += r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o(int r9, boolean r10, r4.C1392h r11, long r12) {
        /*
            r8 = this;
            r0 = 0
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            r3 = 0
            if (r2 != 0) goto Ld
            l4.y r12 = r8.f11462L
            r12.c(r10, r9, r11, r3)
            return
        Ld:
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 <= 0) goto L68
            monitor-enter(r8)
        L12:
            long r4 = r8.I     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            long r6 = r8.f11460J     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 < 0) goto L34
            java.util.LinkedHashMap r2 = r8.f11467p     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            boolean r2 = r2.containsKey(r4)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            if (r2 == 0) goto L2c
            r8.wait()     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            goto L12
        L2a:
            r9 = move-exception
            goto L66
        L2c:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            throw r9     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
        L34:
            long r6 = r6 - r4
            long r4 = java.lang.Math.min(r12, r6)     // Catch: java.lang.Throwable -> L2a
            int r2 = (int) r4     // Catch: java.lang.Throwable -> L2a
            l4.y r4 = r8.f11462L     // Catch: java.lang.Throwable -> L2a
            int r4 = r4.f11526q     // Catch: java.lang.Throwable -> L2a
            int r2 = java.lang.Math.min(r2, r4)     // Catch: java.lang.Throwable -> L2a
            long r4 = r8.I     // Catch: java.lang.Throwable -> L2a
            long r6 = (long) r2     // Catch: java.lang.Throwable -> L2a
            long r4 = r4 + r6
            r8.I = r4     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r8)
            long r12 = r12 - r6
            l4.y r4 = r8.f11462L
            if (r10 == 0) goto L54
            int r5 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r5 != 0) goto L54
            r5 = 1
            goto L55
        L54:
            r5 = r3
        L55:
            r4.c(r5, r9, r11, r2)
            goto Ld
        L59:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L2a
            r9.interrupt()     // Catch: java.lang.Throwable -> L2a
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L2a
            r9.<init>()     // Catch: java.lang.Throwable -> L2a
            throw r9     // Catch: java.lang.Throwable -> L2a
        L66:
            monitor-exit(r8)
            throw r9
        L68:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l4.p.o(int, boolean, r4.h, long):void");
    }

    public final void q(int i5, int i6) {
        B1.s.o(i6, "errorCode");
        this.f11473v.c(new i(this.f11468q + '[' + i5 + "] writeSynReset", this, i5, i6, 2), 0L);
    }

    public final void x(long j5, int i5) {
        this.f11473v.c(new o(this.f11468q + '[' + i5 + "] windowUpdate", this, i5, j5), 0L);
    }
}
