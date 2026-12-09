package l4;

import r4.C1392h;
import r4.F;
import r4.J;

/* loaded from: classes.dex */
public final class u implements F {

    /* renamed from: n, reason: collision with root package name */
    public final boolean f11497n;

    /* renamed from: o, reason: collision with root package name */
    public final C1392h f11498o = new Object();

    /* renamed from: p, reason: collision with root package name */
    public boolean f11499p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ x f11500q;

    /* JADX WARN: Type inference failed for: r1v1, types: [r4.h, java.lang.Object] */
    public u(x xVar, boolean z4) {
        this.f11500q = xVar;
        this.f11497n = z4;
    }

    @Override // r4.F
    public final J a() {
        return this.f11500q.f11519l;
    }

    public final void b(boolean z4) {
        long min;
        boolean z5;
        x xVar = this.f11500q;
        synchronized (xVar) {
            xVar.f11519l.h();
            while (xVar.f11512e >= xVar.f11513f && !this.f11497n && !this.f11499p) {
                try {
                    synchronized (xVar) {
                        int i5 = xVar.f11520m;
                        if (i5 != 0) {
                            break;
                        } else {
                            xVar.k();
                        }
                    }
                } finally {
                    xVar.f11519l.l();
                }
            }
            xVar.f11519l.l();
            xVar.b();
            min = Math.min(xVar.f11513f - xVar.f11512e, this.f11498o.f14154o);
            xVar.f11512e += min;
            z5 = z4 && min == this.f11498o.f14154o;
        }
        this.f11500q.f11519l.h();
        try {
            x xVar2 = this.f11500q;
            xVar2.f11509b.o(xVar2.f11508a, z5, this.f11498o, min);
        } finally {
            xVar = this.f11500q;
        }
    }

    @Override // r4.F, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z4;
        x xVar = this.f11500q;
        byte[] bArr = f4.b.f9556a;
        synchronized (xVar) {
            if (this.f11499p) {
                return;
            }
            synchronized (xVar) {
                z4 = xVar.f11520m == 0;
            }
            x xVar2 = this.f11500q;
            if (!xVar2.f11517j.f11497n) {
                if (this.f11498o.f14154o > 0) {
                    while (this.f11498o.f14154o > 0) {
                        b(true);
                    }
                } else if (z4) {
                    xVar2.f11509b.o(xVar2.f11508a, true, null, 0L);
                }
            }
            synchronized (this.f11500q) {
                this.f11499p = true;
            }
            this.f11500q.f11509b.flush();
            this.f11500q.a();
        }
    }

    @Override // r4.F
    public final void e(C1392h c1392h, long j5) {
        C3.l.f(c1392h, "source");
        byte[] bArr = f4.b.f9556a;
        C1392h c1392h2 = this.f11498o;
        c1392h2.e(c1392h, j5);
        while (c1392h2.f14154o >= 16384) {
            b(false);
        }
    }

    @Override // r4.F, java.io.Flushable
    public final void flush() {
        x xVar = this.f11500q;
        byte[] bArr = f4.b.f9556a;
        synchronized (xVar) {
            xVar.b();
        }
        while (this.f11498o.f14154o > 0) {
            b(false);
            this.f11500q.f11509b.flush();
        }
    }
}
