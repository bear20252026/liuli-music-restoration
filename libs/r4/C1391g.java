package r4;

import java.io.IOException;
import java.io.InputStream;

/* renamed from: r4.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1391g extends InputStream {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f14151n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1394j f14152o;

    public /* synthetic */ C1391g(InterfaceC1394j interfaceC1394j, int i5) {
        this.f14151n = i5;
        this.f14152o = interfaceC1394j;
    }

    private final void b() {
    }

    @Override // java.io.InputStream
    public final int available() {
        switch (this.f14151n) {
            case 0:
                return (int) Math.min(((C1392h) this.f14152o).f14154o, Integer.MAX_VALUE);
            default:
                B b5 = (B) this.f14152o;
                if (b5.f14114p) {
                    throw new IOException("closed");
                }
                return (int) Math.min(b5.f14113o.f14154o, Integer.MAX_VALUE);
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f14151n) {
            case 0:
                return;
            default:
                ((B) this.f14152o).close();
                return;
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        switch (this.f14151n) {
            case 0:
                C1392h c1392h = (C1392h) this.f14152o;
                if (c1392h.f14154o > 0) {
                    return c1392h.readByte() & 255;
                }
                return -1;
            default:
                B b5 = (B) this.f14152o;
                if (!b5.f14114p) {
                    C1392h c1392h2 = b5.f14113o;
                    if (c1392h2.f14154o == 0 && b5.f14112n.G(c1392h2, 8192L) == -1) {
                        return -1;
                    }
                    return c1392h2.readByte() & 255;
                }
                throw new IOException("closed");
        }
    }

    public final String toString() {
        switch (this.f14151n) {
            case 0:
                return ((C1392h) this.f14152o) + ".inputStream()";
            default:
                return ((B) this.f14152o) + ".inputStream()";
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i5, int i6) {
        switch (this.f14151n) {
            case 0:
                C3.l.f(bArr, "sink");
                return ((C1392h) this.f14152o).q(bArr, i5, i6);
            default:
                C3.l.f(bArr, "data");
                B b5 = (B) this.f14152o;
                if (!b5.f14114p) {
                    e3.d.H(bArr.length, i5, i6);
                    C1392h c1392h = b5.f14113o;
                    if (c1392h.f14154o == 0 && b5.f14112n.G(c1392h, 8192L) == -1) {
                        return -1;
                    }
                    return c1392h.q(bArr, i5, i6);
                }
                throw new IOException("closed");
        }
    }
}
