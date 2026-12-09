package l4;

import f1.AbstractC0703a;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import r4.C1392h;
import r4.C1395k;
import r4.H;
import r4.InterfaceC1394j;
import r4.J;

/* loaded from: classes.dex */
public final class s implements H {

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC1394j f11486n;

    /* renamed from: o, reason: collision with root package name */
    public int f11487o;

    /* renamed from: p, reason: collision with root package name */
    public int f11488p;

    /* renamed from: q, reason: collision with root package name */
    public int f11489q;

    /* renamed from: r, reason: collision with root package name */
    public int f11490r;

    /* renamed from: s, reason: collision with root package name */
    public int f11491s;

    public s(InterfaceC1394j interfaceC1394j) {
        C3.l.f(interfaceC1394j, "source");
        this.f11486n = interfaceC1394j;
    }

    @Override // r4.H
    public final long G(C1392h c1392h, long j5) {
        int i5;
        int readInt;
        C3.l.f(c1392h, "sink");
        do {
            int i6 = this.f11490r;
            InterfaceC1394j interfaceC1394j = this.f11486n;
            if (i6 != 0) {
                long G4 = interfaceC1394j.G(c1392h, Math.min(j5, i6));
                if (G4 == -1) {
                    return -1L;
                }
                this.f11490r -= (int) G4;
                return G4;
            }
            interfaceC1394j.l(this.f11491s);
            this.f11491s = 0;
            if ((this.f11488p & 4) != 0) {
                return -1L;
            }
            i5 = this.f11489q;
            int t4 = f4.b.t(interfaceC1394j);
            this.f11490r = t4;
            this.f11487o = t4;
            int readByte = interfaceC1394j.readByte() & 255;
            this.f11488p = interfaceC1394j.readByte() & 255;
            Logger logger = t.f11492r;
            if (logger.isLoggable(Level.FINE)) {
                C1395k c1395k = e.f11421a;
                logger.fine(e.a(true, this.f11489q, this.f11487o, readByte, this.f11488p));
            }
            readInt = interfaceC1394j.readInt() & Integer.MAX_VALUE;
            this.f11489q = readInt;
            if (readByte != 9) {
                throw new IOException(AbstractC0703a.e(readByte, " != TYPE_CONTINUATION"));
            }
        } while (readInt == i5);
        throw new IOException("TYPE_CONTINUATION streamId changed");
    }

    @Override // r4.H
    public final J a() {
        return this.f11486n.a();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
