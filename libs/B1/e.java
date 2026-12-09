package B1;

import A1.D;
import A1.I;
import A1.InterfaceC0007h;
import A1.J;
import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import x1.y;

/* loaded from: classes.dex */
public final class e implements InterfaceC0007h {

    /* renamed from: A, reason: collision with root package name */
    public long f356A;

    /* renamed from: B, reason: collision with root package name */
    public long f357B;

    /* renamed from: C, reason: collision with root package name */
    public v f358C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f359D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f360E;

    /* renamed from: F, reason: collision with root package name */
    public long f361F;

    /* renamed from: n, reason: collision with root package name */
    public final b f362n;

    /* renamed from: o, reason: collision with root package name */
    public final InterfaceC0007h f363o;

    /* renamed from: p, reason: collision with root package name */
    public final I f364p;

    /* renamed from: q, reason: collision with root package name */
    public final InterfaceC0007h f365q;

    /* renamed from: r, reason: collision with root package name */
    public final h f366r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f367s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f368t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f369u;

    /* renamed from: v, reason: collision with root package name */
    public Uri f370v;

    /* renamed from: w, reason: collision with root package name */
    public A1.o f371w;

    /* renamed from: x, reason: collision with root package name */
    public A1.o f372x;

    /* renamed from: y, reason: collision with root package name */
    public InterfaceC0007h f373y;

    /* renamed from: z, reason: collision with root package name */
    public long f374z;

    public e(b bVar, InterfaceC0007h interfaceC0007h, InterfaceC0007h interfaceC0007h2, d dVar, int i5) {
        h hVar = h.f380a;
        this.f362n = bVar;
        this.f363o = interfaceC0007h2;
        this.f366r = hVar;
        this.f367s = (i5 & 1) != 0;
        this.f368t = (i5 & 2) != 0;
        this.f369u = (i5 & 4) != 0;
        if (interfaceC0007h != null) {
            this.f365q = interfaceC0007h;
            this.f364p = dVar != null ? new I(interfaceC0007h, dVar) : null;
        } else {
            this.f365q = D.f13n;
            this.f364p = null;
        }
    }

    @Override // A1.InterfaceC0007h
    public final void c(J j5) {
        j5.getClass();
        this.f363o.c(j5);
        this.f365q.c(j5);
    }

    @Override // A1.InterfaceC0007h
    public final void close() {
        this.f371w = null;
        this.f370v = null;
        this.f356A = 0L;
        try {
            k();
        } catch (Throwable th) {
            if (this.f373y == this.f363o || (th instanceof a)) {
                this.f359D = true;
            }
            throw th;
        }
    }

    @Override // A1.InterfaceC0007h
    public final Map d() {
        return (this.f373y == this.f363o) ^ true ? this.f365q.d() : Collections.emptyMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0070 A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:3:0x0006, B:7:0x0018, B:9:0x003a, B:14:0x004d, B:17:0x005a, B:21:0x006a, B:23:0x0070, B:26:0x0099, B:29:0x00a5, B:30:0x00a1, B:31:0x00a7, B:39:0x00b7, B:41:0x00b1, B:42:0x0075, B:44:0x0085, B:47:0x008d, B:48:0x0094, B:49:0x005f, B:54:0x0046, B:56:0x0010), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0099 A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:3:0x0006, B:7:0x0018, B:9:0x003a, B:14:0x004d, B:17:0x005a, B:21:0x006a, B:23:0x0070, B:26:0x0099, B:29:0x00a5, B:30:0x00a1, B:31:0x00a7, B:39:0x00b7, B:41:0x00b1, B:42:0x0075, B:44:0x0085, B:47:0x008d, B:48:0x0094, B:49:0x005f, B:54:0x0046, B:56:0x0010), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b7 A[Catch: all -> 0x0073, TRY_LEAVE, TryCatch #0 {all -> 0x0073, blocks: (B:3:0x0006, B:7:0x0018, B:9:0x003a, B:14:0x004d, B:17:0x005a, B:21:0x006a, B:23:0x0070, B:26:0x0099, B:29:0x00a5, B:30:0x00a1, B:31:0x00a7, B:39:0x00b7, B:41:0x00b1, B:42:0x0075, B:44:0x0085, B:47:0x008d, B:48:0x0094, B:49:0x005f, B:54:0x0046, B:56:0x0010), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0075 A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:3:0x0006, B:7:0x0018, B:9:0x003a, B:14:0x004d, B:17:0x005a, B:21:0x006a, B:23:0x0070, B:26:0x0099, B:29:0x00a5, B:30:0x00a1, B:31:0x00a7, B:39:0x00b7, B:41:0x00b1, B:42:0x0075, B:44:0x0085, B:47:0x008d, B:48:0x0094, B:49:0x005f, B:54:0x0046, B:56:0x0010), top: B:2:0x0006 }] */
    @Override // A1.InterfaceC0007h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long g(A1.o r17) {
        /*
            Method dump skipped, instructions count: 200
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B1.e.g(A1.o):long");
    }

    @Override // A1.InterfaceC0007h
    public final Uri h() {
        return this.f370v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k() {
        b bVar = this.f362n;
        InterfaceC0007h interfaceC0007h = this.f373y;
        if (interfaceC0007h == null) {
            return;
        }
        try {
            interfaceC0007h.close();
        } finally {
            this.f372x = null;
            this.f373y = null;
            v vVar = this.f358C;
            if (vVar != null) {
                ((u) bVar).j(vVar);
                this.f358C = null;
            }
        }
    }

    @Override // u1.InterfaceC1523j
    public final int n(byte[] bArr, int i5, int i6) {
        int i7;
        InterfaceC0007h interfaceC0007h = this.f363o;
        if (i6 == 0) {
            return 0;
        }
        if (this.f357B == 0) {
            return -1;
        }
        A1.o oVar = this.f371w;
        oVar.getClass();
        A1.o oVar2 = this.f372x;
        oVar2.getClass();
        try {
            if (this.f356A >= this.f361F) {
                p(oVar, true);
            }
            InterfaceC0007h interfaceC0007h2 = this.f373y;
            interfaceC0007h2.getClass();
            int n5 = interfaceC0007h2.n(bArr, i5, i6);
            if (n5 != -1) {
                long j5 = n5;
                this.f356A += j5;
                this.f374z += j5;
                long j6 = this.f357B;
                if (j6 != -1) {
                    this.f357B = j6 - j5;
                }
                return n5;
            }
            InterfaceC0007h interfaceC0007h3 = this.f373y;
            if (!(interfaceC0007h3 == interfaceC0007h)) {
                i7 = n5;
                long j7 = oVar2.f89g;
                if (j7 == -1 || this.f374z < j7) {
                    String str = oVar.f90h;
                    int i8 = y.f16720a;
                    this.f357B = 0L;
                    if (!(interfaceC0007h3 == this.f364p)) {
                        return i7;
                    }
                    g gVar = new g();
                    gVar.a(Long.valueOf(this.f356A), "exo_len");
                    ((u) this.f362n).c(str, gVar);
                    return i7;
                }
            } else {
                i7 = n5;
            }
            long j8 = this.f357B;
            if (j8 <= 0 && j8 != -1) {
                return i7;
            }
            k();
            p(oVar, false);
            return n(bArr, i5, i6);
        } catch (Throwable th) {
            if (this.f373y == interfaceC0007h || (th instanceof a)) {
                this.f359D = true;
            }
            throw th;
        }
    }

    public final void p(A1.o oVar, boolean z4) {
        v n5;
        A1.o a5;
        InterfaceC0007h interfaceC0007h;
        String str = oVar.f90h;
        int i5 = y.f16720a;
        if (this.f360E) {
            n5 = null;
        } else if (this.f367s) {
            try {
                b bVar = this.f362n;
                long j5 = this.f356A;
                long j6 = this.f357B;
                u uVar = (u) bVar;
                synchronized (uVar) {
                    uVar.d();
                    while (true) {
                        n5 = uVar.n(j5, j6, str);
                        if (n5 != null) {
                            break;
                        } else {
                            uVar.wait();
                        }
                    }
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            n5 = ((u) this.f362n).n(this.f356A, this.f357B, str);
        }
        if (n5 == null) {
            interfaceC0007h = this.f365q;
            A1.n a6 = oVar.a();
            a6.f77f = this.f356A;
            a6.f78g = this.f357B;
            a5 = a6.a();
        } else if (n5.f384q) {
            Uri fromFile = Uri.fromFile(n5.f385r);
            long j7 = n5.f382o;
            long j8 = this.f356A - j7;
            long j9 = n5.f383p - j8;
            long j10 = this.f357B;
            if (j10 != -1) {
                j9 = Math.min(j9, j10);
            }
            A1.n a7 = oVar.a();
            a7.f72a = fromFile;
            a7.f73b = j7;
            a7.f77f = j8;
            a7.f78g = j9;
            a5 = a7.a();
            interfaceC0007h = this.f363o;
        } else {
            long j11 = n5.f383p;
            if (j11 == -1) {
                j11 = this.f357B;
            } else {
                long j12 = this.f357B;
                if (j12 != -1) {
                    j11 = Math.min(j11, j12);
                }
            }
            A1.n a8 = oVar.a();
            a8.f77f = this.f356A;
            a8.f78g = j11;
            a5 = a8.a();
            interfaceC0007h = this.f364p;
            if (interfaceC0007h == null) {
                interfaceC0007h = this.f365q;
                ((u) this.f362n).j(n5);
                n5 = null;
            }
        }
        this.f361F = (this.f360E || interfaceC0007h != this.f365q) ? Long.MAX_VALUE : this.f356A + 102400;
        if (z4) {
            x1.c.i(this.f373y == this.f365q);
            if (interfaceC0007h == this.f365q) {
                return;
            }
            try {
                k();
            } finally {
            }
        }
        if (n5 != null && (!n5.f384q)) {
            this.f358C = n5;
        }
        this.f373y = interfaceC0007h;
        this.f372x = a5;
        this.f374z = 0L;
        long g5 = interfaceC0007h.g(a5);
        g gVar = new g();
        if (a5.f89g == -1 && g5 != -1) {
            this.f357B = g5;
            gVar.a(Long.valueOf(this.f356A + g5), "exo_len");
        }
        if (!(this.f373y == this.f363o)) {
            Uri h5 = interfaceC0007h.h();
            this.f370v = h5;
            Uri uri = oVar.f83a.equals(h5) ^ true ? this.f370v : null;
            if (uri == null) {
                ((ArrayList) gVar.f379b).add("exo_redir");
                ((HashMap) gVar.f378a).remove("exo_redir");
            } else {
                gVar.a(uri.toString(), "exo_redir");
            }
        }
        if (this.f373y == this.f364p) {
            ((u) this.f362n).c(str, gVar);
        }
    }
}
