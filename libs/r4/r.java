package r4;

import f1.AbstractC0703a;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* loaded from: classes.dex */
public final class r implements H {

    /* renamed from: n, reason: collision with root package name */
    public byte f14174n;

    /* renamed from: o, reason: collision with root package name */
    public final B f14175o;

    /* renamed from: p, reason: collision with root package name */
    public final Inflater f14176p;

    /* renamed from: q, reason: collision with root package name */
    public final s f14177q;

    /* renamed from: r, reason: collision with root package name */
    public final CRC32 f14178r;

    public r(H h5) {
        C3.l.f(h5, "source");
        B b5 = new B(h5);
        this.f14175o = b5;
        Inflater inflater = new Inflater(true);
        this.f14176p = inflater;
        this.f14177q = new s(b5, inflater);
        this.f14178r = new CRC32();
    }

    public static void b(int i5, int i6, String str) {
        if (i6 == i5) {
            return;
        }
        throw new IOException(str + ": actual 0x" + K3.o.z0(8, e3.d.b0(i6)) + " != expected 0x" + K3.o.z0(8, e3.d.b0(i5)));
    }

    @Override // r4.H
    public final long G(C1392h c1392h, long j5) {
        B b5;
        long j6;
        C3.l.f(c1392h, "sink");
        if (j5 < 0) {
            throw new IllegalArgumentException(AbstractC0703a.f(j5, "byteCount < 0: ").toString());
        }
        if (j5 == 0) {
            return 0L;
        }
        byte b6 = this.f14174n;
        CRC32 crc32 = this.f14178r;
        B b7 = this.f14175o;
        if (b6 == 0) {
            b7.J(10L);
            C1392h c1392h2 = b7.f14113o;
            byte g5 = c1392h2.g(3L);
            boolean z4 = ((g5 >> 1) & 1) == 1;
            if (z4) {
                c(b7.f14113o, 0L, 10L);
            }
            b(8075, b7.readShort(), "ID1ID2");
            b7.l(8L);
            if (((g5 >> 2) & 1) == 1) {
                b7.J(2L);
                if (z4) {
                    c(b7.f14113o, 0L, 2L);
                }
                long z5 = c1392h2.z() & 65535;
                b7.J(z5);
                if (z4) {
                    c(b7.f14113o, 0L, z5);
                    j6 = z5;
                } else {
                    j6 = z5;
                }
                b7.l(j6);
            }
            if (((g5 >> 3) & 1) == 1) {
                long b8 = b7.b((byte) 0, 0L, Long.MAX_VALUE);
                if (b8 == -1) {
                    throw new EOFException();
                }
                if (z4) {
                    b5 = b7;
                    c(b7.f14113o, 0L, b8 + 1);
                } else {
                    b5 = b7;
                }
                b5.l(b8 + 1);
            } else {
                b5 = b7;
            }
            if (((g5 >> 4) & 1) == 1) {
                long b9 = b5.b((byte) 0, 0L, Long.MAX_VALUE);
                if (b9 == -1) {
                    throw new EOFException();
                }
                if (z4) {
                    c(b5.f14113o, 0L, b9 + 1);
                }
                b5.l(b9 + 1);
            }
            if (z4) {
                b(b5.c(), (short) crc32.getValue(), "FHCRC");
                crc32.reset();
            }
            this.f14174n = (byte) 1;
        } else {
            b5 = b7;
        }
        if (this.f14174n == 1) {
            long j7 = c1392h.f14154o;
            long G4 = this.f14177q.G(c1392h, j5);
            if (G4 != -1) {
                c(c1392h, j7, G4);
                return G4;
            }
            this.f14174n = (byte) 2;
        }
        if (this.f14174n != 2) {
            return -1L;
        }
        b(b5.t(), (int) crc32.getValue(), "CRC");
        b(b5.t(), (int) this.f14176p.getBytesWritten(), "ISIZE");
        this.f14174n = (byte) 3;
        if (b5.v()) {
            return -1L;
        }
        throw new IOException("gzip finished without exhausting source");
    }

    @Override // r4.H
    public final J a() {
        return this.f14175o.f14112n.a();
    }

    public final void c(C1392h c1392h, long j5, long j6) {
        C c5 = c1392h.f14153n;
        C3.l.c(c5);
        while (true) {
            int i5 = c5.f14117c;
            int i6 = c5.f14116b;
            if (j5 < i5 - i6) {
                break;
            }
            j5 -= i5 - i6;
            c5 = c5.f14120f;
            C3.l.c(c5);
        }
        while (j6 > 0) {
            int min = (int) Math.min(c5.f14117c - r6, j6);
            this.f14178r.update(c5.f14115a, (int) (c5.f14116b + j5), min);
            j6 -= min;
            c5 = c5.f14120f;
            C3.l.c(c5);
            j5 = 0;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f14177q.close();
    }
}
