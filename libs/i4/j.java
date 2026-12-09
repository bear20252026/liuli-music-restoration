package i4;

import B1.s;
import K.C0254k0;
import c4.q;
import e1.AbstractC0672c;
import e4.C;
import e4.C0689a;
import e4.C0690b;
import e4.D;
import e4.F;
import e4.InterfaceC0694f;
import e4.p;
import e4.x;
import e4.y;
import e4.z;
import f1.AbstractC0703a;
import h1.C0792h;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import m4.n;
import p3.AbstractC1291E;
import p3.AbstractC1304l;
import p3.AbstractC1306n;
import r4.A;
import r4.B;
import r4.C1395k;

/* loaded from: classes.dex */
public final class j extends l4.g {

    /* renamed from: b, reason: collision with root package name */
    public final F f10191b;

    /* renamed from: c, reason: collision with root package name */
    public Socket f10192c;

    /* renamed from: d, reason: collision with root package name */
    public Socket f10193d;

    /* renamed from: e, reason: collision with root package name */
    public p f10194e;

    /* renamed from: f, reason: collision with root package name */
    public y f10195f;

    /* renamed from: g, reason: collision with root package name */
    public l4.p f10196g;

    /* renamed from: h, reason: collision with root package name */
    public B f10197h;

    /* renamed from: i, reason: collision with root package name */
    public A f10198i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f10199j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f10200k;

    /* renamed from: l, reason: collision with root package name */
    public int f10201l;

    /* renamed from: m, reason: collision with root package name */
    public int f10202m;

    /* renamed from: n, reason: collision with root package name */
    public int f10203n;

    /* renamed from: o, reason: collision with root package name */
    public int f10204o;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f10205p;

    /* renamed from: q, reason: collision with root package name */
    public long f10206q;

    public j(k kVar, F f5) {
        C3.l.f(kVar, "connectionPool");
        C3.l.f(f5, "route");
        this.f10191b = f5;
        this.f10204o = 1;
        this.f10205p = new ArrayList();
        this.f10206q = Long.MAX_VALUE;
    }

    public static void d(x xVar, F f5, IOException iOException) {
        C3.l.f(xVar, "client");
        C3.l.f(f5, "failedRoute");
        C3.l.f(iOException, "failure");
        if (f5.f9336b.type() != Proxy.Type.DIRECT) {
            C0689a c0689a = f5.f9335a;
            c0689a.f9351g.connectFailed(c0689a.f9352h.g(), f5.f9336b.address(), iOException);
        }
        C0792h c0792h = xVar.f9480L;
        synchronized (c0792h) {
            ((LinkedHashSet) c0792h.f9926o).add(f5);
        }
    }

    @Override // l4.g
    public final synchronized void a(l4.p pVar, l4.B b5) {
        C3.l.f(pVar, "connection");
        C3.l.f(b5, "settings");
        this.f10204o = (b5.f11398a & 16) != 0 ? b5.f11399b[4] : Integer.MAX_VALUE;
    }

    @Override // l4.g
    public final void b(l4.x xVar) {
        C3.l.f(xVar, "stream");
        xVar.c(8, null);
    }

    public final void c(int i5, int i6, int i7, boolean z4, InterfaceC0694f interfaceC0694f, C0690b c0690b) {
        F f5;
        C3.l.f(interfaceC0694f, "call");
        C3.l.f(c0690b, "eventListener");
        if (this.f10195f != null) {
            throw new IllegalStateException("already connected".toString());
        }
        List list = this.f10191b.f9335a.f9354j;
        q qVar = new q(list);
        C0689a c0689a = this.f10191b.f9335a;
        if (c0689a.f9347c == null) {
            if (!list.contains(e4.k.f9398f)) {
                throw new l(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.f10191b.f9335a.f9352h.f9439d;
            n nVar = n.f12702a;
            if (!n.f12702a.h(str)) {
                throw new l(new UnknownServiceException(s.i("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (c0689a.f9353i.contains(y.H2_PRIOR_KNOWLEDGE)) {
            throw new l(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        l lVar = null;
        do {
            try {
                F f6 = this.f10191b;
                if (f6.f9335a.f9347c != null && f6.f9336b.type() == Proxy.Type.HTTP) {
                    f(i5, i6, i7, interfaceC0694f, c0690b);
                    if (this.f10192c == null) {
                        f5 = this.f10191b;
                        if (f5.f9335a.f9347c == null && f5.f9336b.type() == Proxy.Type.HTTP && this.f10192c == null) {
                            throw new l(new ProtocolException("Too many tunnel connections attempted: 21"));
                        }
                        this.f10206q = System.nanoTime();
                        return;
                    }
                } else {
                    try {
                        e(i5, i6, interfaceC0694f, c0690b);
                    } catch (IOException e5) {
                        e = e5;
                        Socket socket = this.f10193d;
                        if (socket != null) {
                            f4.b.e(socket);
                        }
                        Socket socket2 = this.f10192c;
                        if (socket2 != null) {
                            f4.b.e(socket2);
                        }
                        this.f10193d = null;
                        this.f10192c = null;
                        this.f10197h = null;
                        this.f10198i = null;
                        this.f10194e = null;
                        this.f10195f = null;
                        this.f10196g = null;
                        this.f10204o = 1;
                        F f7 = this.f10191b;
                        InetSocketAddress inetSocketAddress = f7.f9337c;
                        Proxy proxy = f7.f9336b;
                        C3.l.f(inetSocketAddress, "inetSocketAddress");
                        C3.l.f(proxy, "proxy");
                        if (lVar == null) {
                            lVar = new l(e);
                        } else {
                            AbstractC0672c.k(lVar.f10212n, e);
                            lVar.f10213o = e;
                        }
                        if (!z4) {
                            throw lVar;
                        }
                        qVar.f8964c = true;
                        if (!qVar.f8963b) {
                            throw lVar;
                        }
                        if (e instanceof ProtocolException) {
                            throw lVar;
                        }
                        if (e instanceof InterruptedIOException) {
                            throw lVar;
                        }
                        if ((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) {
                            throw lVar;
                        }
                        if (e instanceof SSLPeerUnverifiedException) {
                            throw lVar;
                        }
                    }
                }
                g(qVar, interfaceC0694f, c0690b);
                C3.l.f(this.f10191b.f9337c, "inetSocketAddress");
                f5 = this.f10191b;
                if (f5.f9335a.f9347c == null) {
                }
                this.f10206q = System.nanoTime();
                return;
            } catch (IOException e6) {
                e = e6;
            }
        } while (e instanceof SSLException);
        throw lVar;
    }

    public final void e(int i5, int i6, InterfaceC0694f interfaceC0694f, C0690b c0690b) {
        Socket createSocket;
        F f5 = this.f10191b;
        Proxy proxy = f5.f9336b;
        C0689a c0689a = f5.f9335a;
        Proxy.Type type = proxy.type();
        int i7 = type == null ? -1 : i.f10190a[type.ordinal()];
        if (i7 == 1 || i7 == 2) {
            createSocket = c0689a.f9346b.createSocket();
            C3.l.c(createSocket);
        } else {
            createSocket = new Socket(proxy);
        }
        this.f10192c = createSocket;
        InetSocketAddress inetSocketAddress = this.f10191b.f9337c;
        c0690b.getClass();
        C3.l.f(interfaceC0694f, "call");
        C3.l.f(inetSocketAddress, "inetSocketAddress");
        createSocket.setSoTimeout(i6);
        try {
            n nVar = n.f12702a;
            n.f12702a.e(createSocket, this.f10191b.f9337c, i5);
            try {
                this.f10197h = e3.f.n(e3.f.E(createSocket));
                this.f10198i = e3.f.m(e3.f.C(createSocket));
            } catch (NullPointerException e5) {
                if (C3.l.a(e5.getMessage(), "throw with null exception")) {
                    throw new IOException(e5);
                }
            }
        } catch (ConnectException e6) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f10191b.f9337c);
            connectException.initCause(e6);
            throw connectException;
        }
    }

    public final void f(int i5, int i6, int i7, InterfaceC0694f interfaceC0694f, C0690b c0690b) {
        z zVar = new z();
        F f5 = this.f10191b;
        e4.s sVar = f5.f9335a.f9352h;
        C3.l.f(sVar, "url");
        zVar.f9502a = sVar;
        zVar.d("CONNECT", null);
        C0689a c0689a = f5.f9335a;
        zVar.c("Host", f4.b.w(c0689a.f9352h, true));
        zVar.c("Proxy-Connection", "Keep-Alive");
        zVar.c("User-Agent", "okhttp/4.12.0");
        e4.A a5 = zVar.a();
        C c5 = new C();
        c5.f9304a = a5;
        c5.f9305b = y.HTTP_1_1;
        c5.f9306c = 407;
        c5.f9307d = "Preemptive Authenticate";
        c5.f9310g = f4.b.f9558c;
        c5.f9314k = -1L;
        c5.f9315l = -1L;
        L1.c cVar = c5.f9309f;
        cVar.getClass();
        AbstractC1291E.i("Proxy-Authenticate");
        AbstractC1291E.j("OkHttp-Preemptive", "Proxy-Authenticate");
        cVar.u("Proxy-Authenticate");
        cVar.f("Proxy-Authenticate", "OkHttp-Preemptive");
        c5.a();
        c0689a.f9350f.getClass();
        e(i5, i6, interfaceC0694f, c0690b);
        String str = "CONNECT " + f4.b.w(a5.f9294a, true) + " HTTP/1.1";
        B b5 = this.f10197h;
        C3.l.c(b5);
        A a6 = this.f10198i;
        C3.l.c(a6);
        k4.g gVar = new k4.g(null, this, b5, a6);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        b5.f14112n.a().g(i6, timeUnit);
        a6.f14109n.a().g(i7, timeUnit);
        gVar.j(a5.f9296c, str);
        gVar.c();
        C f6 = gVar.f(false);
        C3.l.c(f6);
        f6.f9304a = a5;
        D a7 = f6.a();
        long k5 = f4.b.k(a7);
        if (k5 != -1) {
            k4.d i8 = gVar.i(k5);
            f4.b.u(i8, Integer.MAX_VALUE, timeUnit);
            i8.close();
        }
        int i9 = a7.f9321q;
        if (i9 != 200) {
            if (i9 != 407) {
                throw new IOException(AbstractC0703a.g("Unexpected response code for CONNECT: ", i9));
            }
            c0689a.f9350f.getClass();
            throw new IOException("Failed to authenticate with proxy");
        }
        if (!b5.f14113o.v() || !a6.f14110o.v()) {
            throw new IOException("TLS tunnel buffered too many bytes!");
        }
    }

    public final void g(q qVar, InterfaceC0694f interfaceC0694f, C0690b c0690b) {
        SSLSocket sSLSocket;
        C0689a c0689a = this.f10191b.f9335a;
        SSLSocketFactory sSLSocketFactory = c0689a.f9347c;
        y yVar = y.HTTP_1_1;
        if (sSLSocketFactory == null) {
            List list = c0689a.f9353i;
            y yVar2 = y.H2_PRIOR_KNOWLEDGE;
            if (!list.contains(yVar2)) {
                this.f10193d = this.f10192c;
                this.f10195f = yVar;
                return;
            } else {
                this.f10193d = this.f10192c;
                this.f10195f = yVar2;
                l();
                return;
            }
        }
        c0690b.getClass();
        C3.l.f(interfaceC0694f, "call");
        C0689a c0689a2 = this.f10191b.f9335a;
        SSLSocketFactory sSLSocketFactory2 = c0689a2.f9347c;
        SSLSocket sSLSocket2 = null;
        String str = null;
        try {
            C3.l.c(sSLSocketFactory2);
            Socket socket = this.f10192c;
            e4.s sVar = c0689a2.f9352h;
            Socket createSocket = sSLSocketFactory2.createSocket(socket, sVar.f9439d, sVar.f9440e, true);
            C3.l.d(createSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            sSLSocket = (SSLSocket) createSocket;
        } catch (Throwable th) {
            th = th;
        }
        try {
            e4.k b5 = qVar.b(sSLSocket);
            if (b5.f9400b) {
                n nVar = n.f12702a;
                n.f12702a.d(sSLSocket, c0689a2.f9352h.f9439d, c0689a2.f9353i);
            }
            sSLSocket.startHandshake();
            SSLSession session = sSLSocket.getSession();
            C3.l.e(session, "sslSocketSession");
            p p4 = AbstractC0672c.p(session);
            HostnameVerifier hostnameVerifier = c0689a2.f9348d;
            C3.l.c(hostnameVerifier);
            if (hostnameVerifier.verify(c0689a2.f9352h.f9439d, session)) {
                e4.h hVar = c0689a2.f9349e;
                C3.l.c(hVar);
                this.f10194e = new p(p4.f9421a, p4.f9422b, p4.f9423c, new C0254k0(hVar, p4, c0689a2, 3));
                C3.l.f(c0689a2.f9352h.f9439d, "hostname");
                Iterator it = hVar.f9375a.iterator();
                if (it.hasNext()) {
                    AbstractC0703a.p(it.next());
                    throw null;
                }
                if (b5.f9400b) {
                    n nVar2 = n.f12702a;
                    str = n.f12702a.f(sSLSocket);
                }
                this.f10193d = sSLSocket;
                this.f10197h = e3.f.n(e3.f.E(sSLSocket));
                this.f10198i = e3.f.m(e3.f.C(sSLSocket));
                if (str != null) {
                    yVar = e3.f.u(str);
                }
                this.f10195f = yVar;
                n nVar3 = n.f12702a;
                n.f12702a.a(sSLSocket);
                if (this.f10195f == y.HTTP_2) {
                    l();
                    return;
                }
                return;
            }
            List a5 = p4.a();
            if (!(!a5.isEmpty())) {
                throw new SSLPeerUnverifiedException("Hostname " + c0689a2.f9352h.f9439d + " not verified (no certificates)");
            }
            Object obj = a5.get(0);
            C3.l.d(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            X509Certificate x509Certificate = (X509Certificate) obj;
            StringBuilder sb = new StringBuilder("\n              |Hostname ");
            sb.append(c0689a2.f9352h.f9439d);
            sb.append(" not verified:\n              |    certificate: ");
            e4.h hVar2 = e4.h.f9374c;
            StringBuilder sb2 = new StringBuilder("sha256/");
            C1395k c1395k = C1395k.f14155q;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            C3.l.e(encoded, "publicKey.encoded");
            C1395k c1395k2 = C1395k.f14155q;
            int length = encoded.length;
            e3.d.H(encoded.length, 0, length);
            sb2.append(new C1395k(AbstractC1304l.M(encoded, 0, length)).c("SHA-256").a());
            sb.append(sb2.toString());
            sb.append("\n              |    DN: ");
            sb.append(x509Certificate.getSubjectDN().getName());
            sb.append("\n              |    subjectAltNames: ");
            sb.append(AbstractC1306n.x0(q4.c.a(x509Certificate, 7), q4.c.a(x509Certificate, 2)));
            sb.append("\n              ");
            throw new SSLPeerUnverifiedException(K3.p.W(sb.toString()));
        } catch (Throwable th2) {
            th = th2;
            sSLSocket2 = sSLSocket;
            if (sSLSocket2 != null) {
                n nVar4 = n.f12702a;
                n.f12702a.a(sSLSocket2);
            }
            if (sSLSocket2 != null) {
                f4.b.e(sSLSocket2);
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b1, code lost:
    
        if (q4.c.c(r1, (java.security.cert.X509Certificate) r11) != false) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean h(e4.C0689a r10, java.util.ArrayList r11) {
        /*
            r9 = this;
            java.lang.String r0 = "hostname"
            java.lang.String r1 = "address"
            C3.l.f(r10, r1)
            byte[] r1 = f4.b.f9556a
            java.util.ArrayList r1 = r9.f10205p
            int r1 = r1.size()
            int r2 = r9.f10204o
            r3 = 0
            if (r1 >= r2) goto Le1
            boolean r1 = r9.f10199j
            if (r1 == 0) goto L1a
            goto Le1
        L1a:
            e4.F r1 = r9.f10191b
            e4.a r2 = r1.f9335a
            boolean r2 = r2.a(r10)
            if (r2 != 0) goto L25
            return r3
        L25:
            e4.s r2 = r10.f9352h
            java.lang.String r4 = r2.f9439d
            e4.a r5 = r1.f9335a
            e4.s r6 = r5.f9352h
            java.lang.String r6 = r6.f9439d
            boolean r4 = C3.l.a(r4, r6)
            r6 = 1
            if (r4 == 0) goto L37
            return r6
        L37:
            l4.p r4 = r9.f10196g
            if (r4 != 0) goto L3c
            return r3
        L3c:
            if (r11 == 0) goto Le1
            boolean r4 = r11.isEmpty()
            if (r4 == 0) goto L46
            goto Le1
        L46:
            java.util.Iterator r11 = r11.iterator()
        L4a:
            boolean r4 = r11.hasNext()
            if (r4 == 0) goto Le1
            java.lang.Object r4 = r11.next()
            e4.F r4 = (e4.F) r4
            java.net.Proxy r7 = r4.f9336b
            java.net.Proxy$Type r7 = r7.type()
            java.net.Proxy$Type r8 = java.net.Proxy.Type.DIRECT
            if (r7 != r8) goto L4a
            java.net.Proxy r7 = r1.f9336b
            java.net.Proxy$Type r7 = r7.type()
            if (r7 != r8) goto L4a
            java.net.InetSocketAddress r4 = r4.f9337c
            java.net.InetSocketAddress r7 = r1.f9337c
            boolean r4 = C3.l.a(r7, r4)
            if (r4 == 0) goto L4a
            q4.c r11 = q4.c.f13999a
            javax.net.ssl.HostnameVerifier r1 = r10.f9348d
            if (r1 == r11) goto L79
            return r3
        L79:
            byte[] r11 = f4.b.f9556a
            e4.s r11 = r5.f9352h
            int r1 = r11.f9440e
            int r4 = r2.f9440e
            if (r4 == r1) goto L84
            goto Le1
        L84:
            java.lang.String r11 = r11.f9439d
            java.lang.String r1 = r2.f9439d
            boolean r11 = C3.l.a(r1, r11)
            if (r11 == 0) goto L8f
            goto Lb3
        L8f:
            boolean r11 = r9.f10200k
            if (r11 != 0) goto Le1
            e4.p r11 = r9.f10194e
            if (r11 == 0) goto Le1
            java.util.List r11 = r11.a()
            boolean r2 = r11.isEmpty()
            r2 = r2 ^ r6
            if (r2 == 0) goto Le1
            java.lang.Object r11 = r11.get(r3)
            java.lang.String r2 = "null cannot be cast to non-null type java.security.cert.X509Certificate"
            C3.l.d(r11, r2)
            java.security.cert.X509Certificate r11 = (java.security.cert.X509Certificate) r11
            boolean r11 = q4.c.c(r1, r11)
            if (r11 == 0) goto Le1
        Lb3:
            e4.h r10 = r10.f9349e     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le1
            C3.l.c(r10)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le1
            e4.p r11 = r9.f10194e     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le1
            C3.l.c(r11)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le1
            java.util.List r11 = r11.a()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le1
            C3.l.f(r1, r0)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le1
            java.lang.String r0 = "peerCertificates"
            C3.l.f(r11, r0)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le1
            java.util.Set r10 = r10.f9375a     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le1
            java.lang.Iterable r10 = (java.lang.Iterable) r10     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le1
            java.util.Iterator r10 = r10.iterator()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le1
            boolean r11 = r10.hasNext()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le1
            if (r11 != 0) goto Ld8
            return r6
        Ld8:
            java.lang.Object r10 = r10.next()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le1
            f1.AbstractC0703a.p(r10)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le1
            r10 = 0
            throw r10     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le1
        Le1:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: i4.j.h(e4.a, java.util.ArrayList):boolean");
    }

    public final boolean i(boolean z4) {
        long j5;
        byte[] bArr = f4.b.f9556a;
        long nanoTime = System.nanoTime();
        Socket socket = this.f10192c;
        C3.l.c(socket);
        Socket socket2 = this.f10193d;
        C3.l.c(socket2);
        B b5 = this.f10197h;
        C3.l.c(b5);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        l4.p pVar = this.f10196g;
        if (pVar != null) {
            synchronized (pVar) {
                if (pVar.f11471t) {
                    return false;
                }
                if (pVar.f11455C < pVar.f11454B) {
                    if (nanoTime >= pVar.f11456D) {
                        return false;
                    }
                }
                return true;
            }
        }
        synchronized (this) {
            j5 = nanoTime - this.f10206q;
        }
        if (j5 < 10000000000L || !z4) {
            return true;
        }
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                boolean z5 = !b5.v();
                socket2.setSoTimeout(soTimeout);
                return z5;
            } catch (Throwable th) {
                socket2.setSoTimeout(soTimeout);
                throw th;
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public final j4.d j(x xVar, j4.f fVar) {
        C3.l.f(xVar, "client");
        Socket socket = this.f10193d;
        C3.l.c(socket);
        B b5 = this.f10197h;
        C3.l.c(b5);
        A a5 = this.f10198i;
        C3.l.c(a5);
        l4.p pVar = this.f10196g;
        if (pVar != null) {
            return new l4.q(xVar, this, fVar, pVar);
        }
        int i5 = fVar.f10534g;
        socket.setSoTimeout(i5);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        b5.f14112n.a().g(i5, timeUnit);
        a5.f14109n.a().g(fVar.f10535h, timeUnit);
        return new k4.g(xVar, this, b5, a5);
    }

    public final synchronized void k() {
        this.f10199j = true;
    }

    public final void l() {
        Socket socket = this.f10193d;
        C3.l.c(socket);
        B b5 = this.f10197h;
        C3.l.c(b5);
        A a5 = this.f10198i;
        C3.l.c(a5);
        socket.setSoTimeout(0);
        h4.d dVar = h4.d.f9960i;
        k4.g gVar = new k4.g(dVar);
        String str = this.f10191b.f9335a.f9352h.f9439d;
        C3.l.f(str, "peerName");
        gVar.f10996e = socket;
        String str2 = f4.b.f9562g + ' ' + str;
        C3.l.f(str2, "<set-?>");
        gVar.f10997f = str2;
        gVar.f10992a = b5;
        gVar.f10993b = a5;
        gVar.f10998g = this;
        gVar.f10994c = 0;
        l4.p pVar = new l4.p(gVar);
        this.f10196g = pVar;
        l4.B b6 = l4.p.f11452O;
        this.f10204o = (b6.f11398a & 16) != 0 ? b6.f11399b[4] : Integer.MAX_VALUE;
        l4.y yVar = pVar.f11462L;
        synchronized (yVar) {
            try {
                if (yVar.f11527r) {
                    throw new IOException("closed");
                }
                if (yVar.f11524o) {
                    Logger logger = l4.y.f11522t;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(f4.b.i(">> CONNECTION " + l4.e.f11421a.e(), new Object[0]));
                    }
                    yVar.f11523n.d(l4.e.f11421a);
                    yVar.f11523n.flush();
                }
            } finally {
            }
        }
        l4.y yVar2 = pVar.f11462L;
        l4.B b7 = pVar.f11457E;
        synchronized (yVar2) {
            try {
                C3.l.f(b7, "settings");
                if (yVar2.f11527r) {
                    throw new IOException("closed");
                }
                yVar2.f(0, Integer.bitCount(b7.f11398a) * 6, 4, 0);
                int i5 = 0;
                while (i5 < 10) {
                    boolean z4 = true;
                    if (((1 << i5) & b7.f11398a) == 0) {
                        z4 = false;
                    }
                    if (z4) {
                        yVar2.f11523n.m(i5 != 4 ? i5 != 7 ? i5 : 4 : 3);
                        yVar2.f11523n.p(b7.f11399b[i5]);
                    }
                    i5++;
                }
                yVar2.f11523n.flush();
            } finally {
            }
        }
        if (pVar.f11457E.a() != 65535) {
            pVar.f11462L.o(r1 - 65535, 0);
        }
        dVar.f().c(new h4.b(pVar.f11468q, pVar.f11463M, 0), 0L);
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Connection{");
        F f5 = this.f10191b;
        sb.append(f5.f9335a.f9352h.f9439d);
        sb.append(':');
        sb.append(f5.f9335a.f9352h.f9440e);
        sb.append(", proxy=");
        sb.append(f5.f9336b);
        sb.append(" hostAddress=");
        sb.append(f5.f9337c);
        sb.append(" cipherSuite=");
        p pVar = this.f10194e;
        if (pVar == null || (obj = pVar.f9422b) == null) {
            obj = "none";
        }
        sb.append(obj);
        sb.append(" protocol=");
        sb.append(this.f10195f);
        sb.append('}');
        return sb.toString();
    }
}
