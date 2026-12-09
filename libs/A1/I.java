package A1;

import android.net.Uri;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;

/* loaded from: classes.dex */
public final class I implements InterfaceC0007h {

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC0007h f26n;

    /* renamed from: o, reason: collision with root package name */
    public final B1.d f27o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f28p;

    /* renamed from: q, reason: collision with root package name */
    public long f29q;

    public I(InterfaceC0007h interfaceC0007h, B1.d dVar) {
        interfaceC0007h.getClass();
        this.f26n = interfaceC0007h;
        dVar.getClass();
        this.f27o = dVar;
    }

    @Override // A1.InterfaceC0007h
    public final void c(J j5) {
        j5.getClass();
        this.f26n.c(j5);
    }

    @Override // A1.InterfaceC0007h
    public final void close() {
        B1.d dVar = this.f27o;
        try {
            this.f26n.close();
            if (this.f28p) {
                this.f28p = false;
                if (dVar.f349d == null) {
                    return;
                }
                try {
                    dVar.a();
                } catch (IOException e5) {
                    throw new IOException(e5);
                }
            }
        } catch (Throwable th) {
            if (this.f28p) {
                this.f28p = false;
                if (dVar.f349d != null) {
                    try {
                        dVar.a();
                    } catch (IOException e6) {
                        throw new IOException(e6);
                    }
                }
            }
            throw th;
        }
    }

    @Override // A1.InterfaceC0007h
    public final Map d() {
        return this.f26n.d();
    }

    @Override // A1.InterfaceC0007h
    public final long g(o oVar) {
        o oVar2 = oVar;
        long g5 = this.f26n.g(oVar2);
        this.f29q = g5;
        if (g5 == 0) {
            return 0L;
        }
        long j5 = oVar2.f89g;
        if (j5 == -1 && g5 != -1 && j5 != g5) {
            oVar2 = new o(oVar2.f83a, oVar2.f84b, oVar2.f85c, oVar2.f86d, oVar2.f87e, oVar2.f88f, g5, oVar2.f90h, oVar2.f91i, oVar2.f92j);
        }
        this.f28p = true;
        B1.d dVar = this.f27o;
        dVar.getClass();
        oVar2.f90h.getClass();
        long j6 = oVar2.f89g;
        int i5 = oVar2.f91i;
        if (j6 == -1 && (i5 & 2) == 2) {
            dVar.f349d = null;
        } else {
            dVar.f349d = oVar2;
            dVar.f350e = (i5 & 4) == 4 ? dVar.f347b : Long.MAX_VALUE;
            dVar.f354i = 0L;
            try {
                dVar.b(oVar2);
            } catch (IOException e5) {
                throw new IOException(e5);
            }
        }
        return this.f29q;
    }

    @Override // A1.InterfaceC0007h
    public final Uri h() {
        return this.f26n.h();
    }

    @Override // u1.InterfaceC1523j
    public final int n(byte[] bArr, int i5, int i6) {
        if (this.f29q == 0) {
            return -1;
        }
        int n5 = this.f26n.n(bArr, i5, i6);
        if (n5 > 0) {
            B1.d dVar = this.f27o;
            o oVar = dVar.f349d;
            if (oVar != null) {
                int i7 = 0;
                while (i7 < n5) {
                    try {
                        if (dVar.f353h == dVar.f350e) {
                            dVar.a();
                            dVar.b(oVar);
                        }
                        int min = (int) Math.min(n5 - i7, dVar.f350e - dVar.f353h);
                        OutputStream outputStream = dVar.f352g;
                        int i8 = x1.y.f16720a;
                        outputStream.write(bArr, i5 + i7, min);
                        i7 += min;
                        long j5 = min;
                        dVar.f353h += j5;
                        dVar.f354i += j5;
                    } catch (IOException e5) {
                        throw new IOException(e5);
                    }
                }
            }
            long j6 = this.f29q;
            if (j6 != -1) {
                this.f29q = j6 - n5;
            }
        }
        return n5;
    }
}
