package l4;

import f1.AbstractC0703a;
import java.io.Closeable;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import p.AbstractC1254i;
import p3.AbstractC1304l;
import r4.C1392h;
import r4.InterfaceC1393i;

/* loaded from: classes.dex */
public final class y implements Closeable {

    /* renamed from: t, reason: collision with root package name */
    public static final Logger f11522t = Logger.getLogger(e.class.getName());

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC1393i f11523n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f11524o;

    /* renamed from: p, reason: collision with root package name */
    public final C1392h f11525p;

    /* renamed from: q, reason: collision with root package name */
    public int f11526q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f11527r;

    /* renamed from: s, reason: collision with root package name */
    public final C0986c f11528s;

    /* JADX WARN: Type inference failed for: r2v1, types: [r4.h, java.lang.Object] */
    public y(InterfaceC1393i interfaceC1393i, boolean z4) {
        C3.l.f(interfaceC1393i, "sink");
        this.f11523n = interfaceC1393i;
        this.f11524o = z4;
        ?? obj = new Object();
        this.f11525p = obj;
        this.f11526q = 16384;
        this.f11528s = new C0986c(obj);
    }

    public final synchronized void b(B b5) {
        try {
            C3.l.f(b5, "peerSettings");
            if (this.f11527r) {
                throw new IOException("closed");
            }
            int i5 = this.f11526q;
            int i6 = b5.f11398a;
            if ((i6 & 32) != 0) {
                i5 = b5.f11399b[5];
            }
            this.f11526q = i5;
            if (((i6 & 2) != 0 ? b5.f11399b[1] : -1) != -1) {
                C0986c c0986c = this.f11528s;
                int i7 = (i6 & 2) != 0 ? b5.f11399b[1] : -1;
                c0986c.getClass();
                int min = Math.min(i7, 16384);
                int i8 = c0986c.f11414e;
                if (i8 != min) {
                    if (min < i8) {
                        c0986c.f11412c = Math.min(c0986c.f11412c, min);
                    }
                    c0986c.f11413d = true;
                    c0986c.f11414e = min;
                    int i9 = c0986c.f11418i;
                    if (min < i9) {
                        if (min == 0) {
                            AbstractC1304l.O(0, r6.length, null, c0986c.f11415f);
                            c0986c.f11416g = c0986c.f11415f.length - 1;
                            c0986c.f11417h = 0;
                            c0986c.f11418i = 0;
                        } else {
                            c0986c.a(i9 - min);
                        }
                    }
                }
            }
            f(0, 0, 4, 1);
            this.f11523n.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(boolean z4, int i5, C1392h c1392h, int i6) {
        if (this.f11527r) {
            throw new IOException("closed");
        }
        f(i5, i6, 0, z4 ? 1 : 0);
        if (i6 > 0) {
            C3.l.c(c1392h);
            this.f11523n.e(c1392h, i6);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f11527r = true;
        this.f11523n.close();
    }

    public final void f(int i5, int i6, int i7, int i8) {
        Level level = Level.FINE;
        Logger logger = f11522t;
        if (logger.isLoggable(level)) {
            logger.fine(e.a(false, i5, i6, i7, i8));
        }
        if (i6 > this.f11526q) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f11526q + ": " + i6).toString());
        }
        if ((Integer.MIN_VALUE & i5) != 0) {
            throw new IllegalArgumentException(AbstractC0703a.g("reserved bit set: ", i5).toString());
        }
        byte[] bArr = f4.b.f9556a;
        InterfaceC1393i interfaceC1393i = this.f11523n;
        C3.l.f(interfaceC1393i, "<this>");
        interfaceC1393i.w((i6 >>> 16) & 255);
        interfaceC1393i.w((i6 >>> 8) & 255);
        interfaceC1393i.w(i6 & 255);
        interfaceC1393i.w(i7 & 255);
        interfaceC1393i.w(i8 & 255);
        interfaceC1393i.p(i5 & Integer.MAX_VALUE);
    }

    public final synchronized void flush() {
        if (this.f11527r) {
            throw new IOException("closed");
        }
        this.f11523n.flush();
    }

    public final synchronized void g(byte[] bArr, int i5, int i6) {
        try {
            B1.s.o(i6, "errorCode");
            if (this.f11527r) {
                throw new IOException("closed");
            }
            if (AbstractC1254i.c(i6) == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1".toString());
            }
            f(0, bArr.length + 8, 7, 0);
            this.f11523n.p(i5);
            this.f11523n.p(AbstractC1254i.c(i6));
            if (!(bArr.length == 0)) {
                this.f11523n.y(bArr);
            }
            this.f11523n.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void i(int i5, int i6, boolean z4) {
        if (this.f11527r) {
            throw new IOException("closed");
        }
        f(0, 8, 6, z4 ? 1 : 0);
        this.f11523n.p(i5);
        this.f11523n.p(i6);
        this.f11523n.flush();
    }

    public final synchronized void j(int i5, int i6) {
        B1.s.o(i6, "errorCode");
        if (this.f11527r) {
            throw new IOException("closed");
        }
        if (AbstractC1254i.c(i6) == -1) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        f(i5, 4, 3, 0);
        this.f11523n.p(AbstractC1254i.c(i6));
        this.f11523n.flush();
    }

    public final synchronized void o(long j5, int i5) {
        if (this.f11527r) {
            throw new IOException("closed");
        }
        if (j5 == 0 || j5 > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j5).toString());
        }
        f(i5, 4, 8, 0);
        this.f11523n.p((int) j5);
        this.f11523n.flush();
    }

    public final void q(long j5, int i5) {
        while (j5 > 0) {
            long min = Math.min(this.f11526q, j5);
            j5 -= min;
            f(i5, (int) min, 9, j5 == 0 ? 4 : 0);
            this.f11523n.e(this.f11525p, min);
        }
    }
}
