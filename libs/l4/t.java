package l4;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import r4.C1392h;
import r4.C1395k;
import r4.InterfaceC1394j;

/* loaded from: classes.dex */
public final class t implements Closeable {

    /* renamed from: r, reason: collision with root package name */
    public static final Logger f11492r;

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC1394j f11493n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f11494o;

    /* renamed from: p, reason: collision with root package name */
    public final s f11495p;

    /* renamed from: q, reason: collision with root package name */
    public final T2.f f11496q;

    static {
        Logger logger = Logger.getLogger(e.class.getName());
        C3.l.e(logger, "getLogger(Http2::class.java.name)");
        f11492r = logger;
    }

    public t(InterfaceC1394j interfaceC1394j, boolean z4) {
        C3.l.f(interfaceC1394j, "source");
        this.f11493n = interfaceC1394j;
        this.f11494o = z4;
        s sVar = new s(interfaceC1394j);
        this.f11495p = sVar;
        this.f11496q = new T2.f(sVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:155:0x0256, code lost:
    
        throw new java.io.IOException(f1.AbstractC0703a.g("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: ", r9));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b(boolean r25, l4.k r26) {
        /*
            Method dump skipped, instructions count: 914
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l4.t.b(boolean, l4.k):boolean");
    }

    public final void c(k kVar) {
        C3.l.f(kVar, "handler");
        if (this.f11494o) {
            if (!b(true, kVar)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        C1395k c1395k = e.f11421a;
        C1395k k5 = this.f11493n.k(c1395k.f14156n.length);
        Level level = Level.FINE;
        Logger logger = f11492r;
        if (logger.isLoggable(level)) {
            logger.fine(f4.b.i("<< CONNECTION " + k5.e(), new Object[0]));
        }
        if (!c1395k.equals(k5)) {
            throw new IOException("Expected a connection header but was ".concat(k5.q()));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f11493n.close();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [r4.h, java.lang.Object] */
    public final void f(k kVar, int i5, int i6, int i7) {
        int i8;
        int i9;
        x xVar;
        boolean z4;
        boolean z5;
        if (i7 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z6 = (i6 & 1) != 0;
        if ((i6 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        if ((i6 & 8) != 0) {
            byte readByte = this.f11493n.readByte();
            byte[] bArr = f4.b.f9556a;
            i9 = readByte & 255;
            i8 = i5;
        } else {
            i8 = i5;
            i9 = 0;
        }
        int a5 = r.a(i8, i6, i9);
        InterfaceC1394j interfaceC1394j = this.f11493n;
        kVar.getClass();
        C3.l.f(interfaceC1394j, "source");
        ((p) kVar.f11438p).getClass();
        long j5 = 0;
        if (i7 != 0 && (i7 & 1) == 0) {
            p pVar = (p) kVar.f11438p;
            pVar.getClass();
            ?? obj = new Object();
            long j6 = a5;
            interfaceC1394j.J(j6);
            interfaceC1394j.G(obj, j6);
            pVar.f11474w.c(new l(pVar.f11468q + '[' + i7 + "] onData", pVar, i7, obj, a5, z6), 0L);
        } else {
            x f5 = ((p) kVar.f11438p).f(i7);
            if (f5 == null) {
                ((p) kVar.f11438p).q(i7, 2);
                long j7 = a5;
                ((p) kVar.f11438p).j(j7);
                interfaceC1394j.l(j7);
            } else {
                byte[] bArr2 = f4.b.f9556a;
                v vVar = f5.f11516i;
                long j8 = a5;
                vVar.getClass();
                long j9 = j8;
                while (true) {
                    if (j9 <= j5) {
                        xVar = f5;
                        byte[] bArr3 = f4.b.f9556a;
                        vVar.f11506s.f11509b.j(j8);
                        break;
                    }
                    synchronized (vVar.f11506s) {
                        z4 = vVar.f11502o;
                        xVar = f5;
                        z5 = vVar.f11504q.f14154o + j9 > vVar.f11501n;
                    }
                    if (z5) {
                        interfaceC1394j.l(j9);
                        vVar.f11506s.e(4);
                        break;
                    }
                    if (z4) {
                        interfaceC1394j.l(j9);
                        break;
                    }
                    long G4 = interfaceC1394j.G(vVar.f11503p, j9);
                    if (G4 == -1) {
                        throw new EOFException();
                    }
                    j9 -= G4;
                    x xVar2 = vVar.f11506s;
                    synchronized (xVar2) {
                        try {
                            if (vVar.f11505r) {
                                vVar.f11503p.b();
                                j5 = 0;
                            } else {
                                C1392h c1392h = vVar.f11504q;
                                j5 = 0;
                                boolean z7 = c1392h.f14154o == 0;
                                c1392h.I(vVar.f11503p);
                                if (z7) {
                                    xVar2.notifyAll();
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    f5 = xVar;
                }
                if (z6) {
                    xVar.i(f4.b.f9557b, true);
                }
            }
        }
        this.f11493n.l(i9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ee, code lost:
    
        throw new java.io.IOException("Invalid dynamic table size update " + r6.f7231b);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List g(int r6, int r7, int r8, int r9) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l4.t.g(int, int, int, int):java.util.List");
    }

    public final void i(k kVar, int i5, int i6, int i7) {
        int i8;
        int i9 = 1;
        if (i7 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z4 = false;
        boolean z5 = (i6 & 1) != 0;
        if ((i6 & 8) != 0) {
            byte readByte = this.f11493n.readByte();
            byte[] bArr = f4.b.f9556a;
            i8 = readByte & 255;
        } else {
            i8 = 0;
        }
        if ((i6 & 32) != 0) {
            InterfaceC1394j interfaceC1394j = this.f11493n;
            interfaceC1394j.readInt();
            interfaceC1394j.readByte();
            byte[] bArr2 = f4.b.f9556a;
            kVar.getClass();
            i5 -= 5;
        }
        List g5 = g(r.a(i5, i6, i8), i8, i6, i7);
        kVar.getClass();
        ((p) kVar.f11438p).getClass();
        if (i7 != 0 && (i7 & 1) == 0) {
            z4 = true;
        }
        if (z4) {
            p pVar = (p) kVar.f11438p;
            pVar.getClass();
            pVar.f11474w.c(new m(pVar.f11468q + '[' + i7 + "] onHeaders", pVar, i7, g5, z5), 0L);
            return;
        }
        p pVar2 = (p) kVar.f11438p;
        synchronized (pVar2) {
            x f5 = pVar2.f(i7);
            if (f5 != null) {
                f5.i(f4.b.v(g5), z5);
                return;
            }
            if (pVar2.f11471t) {
                return;
            }
            if (i7 <= pVar2.f11469r) {
                return;
            }
            if (i7 % 2 == pVar2.f11470s % 2) {
                return;
            }
            x xVar = new x(i7, pVar2, false, z5, f4.b.v(g5));
            pVar2.f11469r = i7;
            pVar2.f11467p.put(Integer.valueOf(i7), xVar);
            pVar2.f11472u.f().c(new h(pVar2.f11468q + '[' + i7 + "] onStream", pVar2, xVar, i9), 0L);
        }
    }

    public final void j(k kVar, int i5, int i6, int i7) {
        int i8;
        if (i7 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        if ((i6 & 8) != 0) {
            byte readByte = this.f11493n.readByte();
            byte[] bArr = f4.b.f9556a;
            i8 = readByte & 255;
        } else {
            i8 = 0;
        }
        int readInt = this.f11493n.readInt() & Integer.MAX_VALUE;
        List g5 = g(r.a(i5 - 4, i6, i8), i8, i6, i7);
        kVar.getClass();
        p pVar = (p) kVar.f11438p;
        pVar.getClass();
        synchronized (pVar) {
            if (pVar.f11464N.contains(Integer.valueOf(readInt))) {
                pVar.q(readInt, 2);
                return;
            }
            pVar.f11464N.add(Integer.valueOf(readInt));
            pVar.f11474w.c(new m(pVar.f11468q + '[' + readInt + "] onRequest", pVar, readInt, g5), 0L);
        }
    }
}
