package j4;

import B1.n;
import C3.l;
import e1.AbstractC0672c;
import e4.A;
import e4.AbstractC0691c;
import e4.C;
import e4.C0689a;
import e4.C0690b;
import e4.D;
import e4.E;
import e4.F;
import e4.q;
import e4.r;
import e4.s;
import e4.t;
import e4.u;
import e4.v;
import e4.x;
import e4.z;
import i4.h;
import i4.j;
import i4.k;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import l4.C0984a;
import p3.AbstractC1306n;
import p3.C1314v;

/* loaded from: classes.dex */
public final class a implements u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10522a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Object f10523b;

    public a(C0690b c0690b) {
        l.f(c0690b, "cookieJar");
        this.f10523b = c0690b;
    }

    public static int c(D d5, int i5) {
        String c5 = D.c(d5, "Retry-After");
        if (c5 == null) {
            return i5;
        }
        Pattern compile = Pattern.compile("\\d+");
        l.e(compile, "compile(...)");
        if (!compile.matcher(c5).matches()) {
            return Integer.MAX_VALUE;
        }
        Integer valueOf = Integer.valueOf(c5);
        l.e(valueOf, "valueOf(header)");
        return valueOf.intValue();
    }

    public A a(D d5, n nVar) {
        String c5;
        r rVar;
        j jVar;
        F f5 = (nVar == null || (jVar = (j) nVar.f412g) == null) ? null : jVar.f10191b;
        int i5 = d5.f9321q;
        String str = d5.f9318n.f9295b;
        if (i5 != 307 && i5 != 308) {
            if (i5 == 401) {
                ((x) this.f10523b).f9487t.getClass();
                return null;
            }
            if (i5 == 421) {
                if (nVar == null || !(!l.a(((i4.d) nVar.f410e).f10158b.f9352h.f9439d, ((j) nVar.f412g).f10191b.f9335a.f9352h.f9439d))) {
                    return null;
                }
                j jVar2 = (j) nVar.f412g;
                synchronized (jVar2) {
                    jVar2.f10200k = true;
                }
                return d5.f9318n;
            }
            if (i5 == 503) {
                D d6 = d5.f9327w;
                if ((d6 == null || d6.f9321q != 503) && c(d5, Integer.MAX_VALUE) == 0) {
                    return d5.f9318n;
                }
                return null;
            }
            if (i5 == 407) {
                l.c(f5);
                if (f5.f9336b.type() != Proxy.Type.HTTP) {
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                ((x) this.f10523b).f9493z.getClass();
                return null;
            }
            if (i5 == 408) {
                if (!((x) this.f10523b).f9486s) {
                    return null;
                }
                D d7 = d5.f9327w;
                if ((d7 == null || d7.f9321q != 408) && c(d5, 0) <= 0) {
                    return d5.f9318n;
                }
                return null;
            }
            switch (i5) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        x xVar = (x) this.f10523b;
        if (!xVar.f9488u || (c5 = D.c(d5, "Location")) == null) {
            return null;
        }
        A a5 = d5.f9318n;
        s sVar = a5.f9294a;
        sVar.getClass();
        try {
            rVar = new r();
            rVar.d(sVar, c5);
        } catch (IllegalArgumentException unused) {
            rVar = null;
        }
        s a6 = rVar != null ? rVar.a() : null;
        if (a6 == null) {
            return null;
        }
        if (!l.a(a6.f9436a, a5.f9294a.f9436a) && !xVar.f9489v) {
            return null;
        }
        z b5 = a5.b();
        if (e3.d.T(str)) {
            boolean equals = str.equals("PROPFIND");
            int i6 = d5.f9321q;
            boolean z4 = equals || i6 == 308 || i6 == 307;
            if (!(true ^ str.equals("PROPFIND")) || i6 == 308 || i6 == 307) {
                b5.d(str, z4 ? a5.f9297d : null);
            } else {
                b5.d("GET", null);
            }
            if (!z4) {
                b5.f9504c.u("Transfer-Encoding");
                b5.f9504c.u("Content-Length");
                b5.f9504c.u("Content-Type");
            }
        }
        if (!f4.b.a(a5.f9294a, a6)) {
            b5.f9504c.u("Authorization");
        }
        b5.f9502a = a6;
        return b5.a();
    }

    public boolean b(IOException iOException, h hVar, A a5, boolean z4) {
        r rVar;
        boolean c5;
        j jVar;
        if (!((x) this.f10523b).f9486s) {
            return false;
        }
        if ((z4 && (iOException instanceof FileNotFoundException)) || (iOException instanceof ProtocolException) || (!(iOException instanceof InterruptedIOException) ? !(((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) : (iOException instanceof SocketTimeoutException) && !z4)) {
            return false;
        }
        i4.d dVar = hVar.f10185v;
        l.c(dVar);
        int i5 = dVar.f10163g;
        if (i5 == 0 && dVar.f10164h == 0 && dVar.f10165i == 0) {
            c5 = false;
        } else {
            if (dVar.f10166j == null) {
                F f5 = null;
                if (i5 <= 1 && dVar.f10164h <= 1 && dVar.f10165i <= 0 && (jVar = dVar.f10159c.f10186w) != null) {
                    synchronized (jVar) {
                        if (jVar.f10201l == 0) {
                            if (f4.b.a(jVar.f10191b.f9335a.f9352h, dVar.f10158b.f9352h)) {
                                f5 = jVar.f10191b;
                            }
                        }
                    }
                }
                if (f5 != null) {
                    dVar.f10166j = f5;
                } else {
                    I1.A a6 = dVar.f10161e;
                    if ((a6 == null || !a6.n()) && (rVar = dVar.f10162f) != null) {
                        c5 = rVar.c();
                    }
                }
            }
            c5 = true;
        }
        return c5;
    }

    @Override // e4.u
    public final D intercept(t tVar) {
        M2.n nVar;
        List list;
        n nVar2;
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        e4.h hVar;
        switch (this.f10522a) {
            case 0:
                f fVar = (f) tVar;
                A a5 = fVar.f10532e;
                z b5 = a5.b();
                long j5 = -1;
                AbstractC0691c abstractC0691c = a5.f9297d;
                if (abstractC0691c != null) {
                    v q5 = abstractC0691c.q();
                    if (q5 != null) {
                        b5.c("Content-Type", q5.f9447a);
                    }
                    long p4 = abstractC0691c.p();
                    if (p4 != -1) {
                        b5.c("Content-Length", String.valueOf(p4));
                        b5.f9504c.u("Transfer-Encoding");
                    } else {
                        b5.c("Transfer-Encoding", "chunked");
                        b5.f9504c.u("Content-Length");
                    }
                }
                q qVar = a5.f9296c;
                String a6 = qVar.a("Host");
                boolean z4 = false;
                s sVar = a5.f9294a;
                if (a6 == null) {
                    b5.c("Host", f4.b.w(sVar, false));
                }
                if (qVar.a("Connection") == null) {
                    b5.c("Connection", "Keep-Alive");
                }
                if (qVar.a("Accept-Encoding") == null && qVar.a("Range") == null) {
                    b5.c("Accept-Encoding", "gzip");
                    z4 = true;
                }
                C0690b c0690b = (C0690b) this.f10523b;
                c0690b.getClass();
                l.f(sVar, "url");
                if (qVar.a("User-Agent") == null) {
                    b5.c("User-Agent", "okhttp/4.12.0");
                }
                D b6 = fVar.b(b5.a());
                q qVar2 = b6.f9323s;
                e.b(c0690b, sVar, qVar2);
                C g5 = b6.g();
                g5.f9304a = a5;
                if (z4 && "gzip".equalsIgnoreCase(D.c(b6, "Content-Encoding")) && e.a(b6) && (nVar = b6.f9324t) != null) {
                    r4.r rVar = new r4.r(nVar.i());
                    L1.c e5 = qVar2.e();
                    e5.u("Content-Encoding");
                    e5.u("Content-Length");
                    g5.f9309f = e5.i().e();
                    g5.f9310g = new E(D.c(b6, "Content-Type"), j5, e3.f.n(rVar), 1);
                }
                return g5.a();
            default:
                f fVar2 = (f) tVar;
                A a7 = fVar2.f10532e;
                h hVar2 = fVar2.f10528a;
                boolean z5 = true;
                List list2 = C1314v.f13647n;
                D d5 = null;
                int i5 = 0;
                A a8 = a7;
                boolean z6 = true;
                while (true) {
                    hVar2.getClass();
                    l.f(a8, "request");
                    if (hVar2.f10188y != null) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    synchronized (hVar2) {
                        try {
                            if (!(hVar2.f10172A ^ z5)) {
                                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()".toString());
                            }
                            if (!(hVar2.f10189z ^ z5)) {
                                throw new IllegalStateException("Check failed.".toString());
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (z6) {
                        k kVar = hVar2.f10180q;
                        s sVar2 = a8.f9294a;
                        boolean z7 = sVar2.f9444i;
                        x xVar = hVar2.f10177n;
                        if (z7) {
                            SSLSocketFactory sSLSocketFactory2 = xVar.f9472B;
                            if (sSLSocketFactory2 == null) {
                                throw new IllegalStateException("CLEARTEXT-only client");
                            }
                            HostnameVerifier hostnameVerifier2 = xVar.f9476F;
                            hVar = xVar.f9477G;
                            sSLSocketFactory = sSLSocketFactory2;
                            hostnameVerifier = hostnameVerifier2;
                        } else {
                            sSLSocketFactory = null;
                            hostnameVerifier = null;
                            hVar = null;
                        }
                        list = list2;
                        hVar2.f10185v = new i4.d(kVar, new C0689a(sVar2.f9439d, sVar2.f9440e, xVar.f9491x, xVar.f9471A, sSLSocketFactory, hostnameVerifier, hVar, xVar.f9493z, xVar.f9475E, xVar.f9474D, xVar.f9492y), hVar2);
                    } else {
                        list = list2;
                    }
                    try {
                        if (hVar2.f10174C) {
                            throw new IOException("Canceled");
                        }
                        try {
                            D b7 = fVar2.b(a8);
                            if (d5 != null) {
                                C g6 = b7.g();
                                C g7 = d5.g();
                                g7.f9310g = null;
                                D a9 = g7.a();
                                if (a9.f9324t != null) {
                                    throw new IllegalArgumentException("priorResponse.body != null".toString());
                                }
                                g6.f9313j = a9;
                                b7 = g6.a();
                            }
                            d5 = b7;
                            nVar2 = hVar2.f10188y;
                            a8 = a(d5, nVar2);
                        } catch (i4.l e6) {
                            List list3 = list;
                            if (!b(e6.f10213o, hVar2, a8, false)) {
                                IOException iOException = e6.f10212n;
                                l.f(iOException, "<this>");
                                Iterator it = list3.iterator();
                                while (it.hasNext()) {
                                    AbstractC0672c.k(iOException, (Exception) it.next());
                                }
                                throw iOException;
                            }
                            list2 = AbstractC1306n.y0(list3, e6.f10212n);
                            hVar2.g(true);
                            z5 = true;
                            z6 = false;
                        } catch (IOException e7) {
                            if (!b(e7, hVar2, a8, !(e7 instanceof C0984a))) {
                                Iterator it2 = list.iterator();
                                while (it2.hasNext()) {
                                    AbstractC0672c.k(e7, (Exception) it2.next());
                                }
                                throw e7;
                            }
                            list2 = AbstractC1306n.y0(list, e7);
                            hVar2.g(true);
                            z5 = true;
                            z6 = false;
                        }
                        if (a8 == null) {
                            if (nVar2 != null && nVar2.f406a) {
                                if (!(!hVar2.f10187x)) {
                                    throw new IllegalStateException("Check failed.".toString());
                                }
                                hVar2.f10187x = true;
                                hVar2.f10182s.i();
                            }
                            hVar2.g(false);
                            return d5;
                        }
                        M2.n nVar3 = d5.f9324t;
                        if (nVar3 != null) {
                            f4.b.d(nVar3);
                        }
                        i5++;
                        if (i5 > 20) {
                            throw new ProtocolException("Too many follow-up requests: " + i5);
                        }
                        hVar2.g(true);
                        list2 = list;
                        z6 = true;
                        z5 = true;
                    } catch (Throwable th2) {
                        hVar2.g(true);
                        throw th2;
                    }
                }
                break;
        }
    }

    public a(x xVar) {
        l.f(xVar, "client");
        this.f10523b = xVar;
    }
}
