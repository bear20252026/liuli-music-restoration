package M2;

import java.io.Closeable;
import r4.B;
import r4.InterfaceC1394j;
import r4.y;

/* loaded from: classes.dex */
public final class m extends n {

    /* renamed from: n, reason: collision with root package name */
    public final y f5445n;

    /* renamed from: o, reason: collision with root package name */
    public final r4.n f5446o;

    /* renamed from: p, reason: collision with root package name */
    public final String f5447p;

    /* renamed from: q, reason: collision with root package name */
    public final Closeable f5448q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f5449r;

    /* renamed from: s, reason: collision with root package name */
    public B f5450s;

    public m(y yVar, r4.n nVar, String str, Closeable closeable) {
        this.f5445n = yVar;
        this.f5446o = nVar;
        this.f5447p = str;
        this.f5448q = closeable;
    }

    @Override // M2.n, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            this.f5449r = true;
            B b5 = this.f5450s;
            if (b5 != null) {
                Z2.e.a(b5);
            }
            Closeable closeable = this.f5448q;
            if (closeable != null) {
                Z2.e.a(closeable);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // M2.n
    public final E3.a g() {
        return null;
    }

    @Override // M2.n
    public final synchronized InterfaceC1394j i() {
        if (!(!this.f5449r)) {
            throw new IllegalStateException("closed".toString());
        }
        B b5 = this.f5450s;
        if (b5 != null) {
            return b5;
        }
        B n5 = e3.f.n(this.f5446o.l(this.f5445n));
        this.f5450s = n5;
        return n5;
    }
}
