package k4;

import C3.l;
import F1.Q;
import G.C0182k;
import e4.A;
import e4.C;
import e4.D;
import e4.q;
import e4.s;
import e4.x;
import e4.y;
import f1.AbstractC0703a;
import i4.j;
import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;
import r4.F;
import r4.H;
import r4.InterfaceC1393i;
import r4.InterfaceC1394j;

/* loaded from: classes.dex */
public final class g implements j4.d {

    /* renamed from: a, reason: collision with root package name */
    public InterfaceC1394j f10992a;

    /* renamed from: b, reason: collision with root package name */
    public InterfaceC1393i f10993b;

    /* renamed from: c, reason: collision with root package name */
    public int f10994c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f10995d;

    /* renamed from: e, reason: collision with root package name */
    public Object f10996e;

    /* renamed from: f, reason: collision with root package name */
    public Object f10997f;

    /* renamed from: g, reason: collision with root package name */
    public Object f10998g;

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, F1.Q] */
    public g(x xVar, j jVar, InterfaceC1394j interfaceC1394j, InterfaceC1393i interfaceC1393i) {
        l.f(jVar, "connection");
        l.f(interfaceC1394j, "source");
        l.f(interfaceC1393i, "sink");
        this.f10995d = xVar;
        this.f10996e = jVar;
        this.f10992a = interfaceC1394j;
        this.f10993b = interfaceC1393i;
        l.f(interfaceC1394j, "source");
        ?? obj = new Object();
        obj.f2307o = interfaceC1394j;
        obj.f2306n = 262144L;
        this.f10997f = obj;
    }

    @Override // j4.d
    public void a(A a5) {
        l.f(a5, "request");
        Proxy.Type type = ((j) this.f10996e).f10191b.f9336b.type();
        l.e(type, "connection.route().proxy.type()");
        StringBuilder sb = new StringBuilder();
        sb.append(a5.f9295b);
        sb.append(' ');
        s sVar = a5.f9294a;
        if (sVar.f9444i || type != Proxy.Type.HTTP) {
            String b5 = sVar.b();
            String d5 = sVar.d();
            if (d5 != null) {
                b5 = b5 + '?' + d5;
            }
            sb.append(b5);
        } else {
            sb.append(sVar);
        }
        sb.append(" HTTP/1.1");
        String sb2 = sb.toString();
        l.e(sb2, "StringBuilder().apply(builderAction).toString()");
        j(a5.f9296c, sb2);
    }

    @Override // j4.d
    public long b(D d5) {
        if (!j4.e.a(d5)) {
            return 0L;
        }
        if ("chunked".equalsIgnoreCase(D.c(d5, "Transfer-Encoding"))) {
            return -1L;
        }
        return f4.b.k(d5);
    }

    @Override // j4.d
    public void c() {
        this.f10993b.flush();
    }

    @Override // j4.d
    public void cancel() {
        Socket socket = ((j) this.f10996e).f10192c;
        if (socket != null) {
            f4.b.e(socket);
        }
    }

    @Override // j4.d
    public void d() {
        this.f10993b.flush();
    }

    @Override // j4.d
    public H e(D d5) {
        if (!j4.e.a(d5)) {
            return i(0L);
        }
        if ("chunked".equalsIgnoreCase(D.c(d5, "Transfer-Encoding"))) {
            s sVar = d5.f9318n.f9294a;
            if (this.f10994c == 4) {
                this.f10994c = 5;
                return new c(this, sVar);
            }
            throw new IllegalStateException(("state: " + this.f10994c).toString());
        }
        long k5 = f4.b.k(d5);
        if (k5 != -1) {
            return i(k5);
        }
        if (this.f10994c == 4) {
            this.f10994c = 5;
            ((j) this.f10996e).k();
            return new a(this);
        }
        throw new IllegalStateException(("state: " + this.f10994c).toString());
    }

    @Override // j4.d
    public C f(boolean z4) {
        Q q5 = (Q) this.f10997f;
        int i5 = this.f10994c;
        if (i5 != 1 && i5 != 2 && i5 != 3) {
            throw new IllegalStateException(("state: " + this.f10994c).toString());
        }
        try {
            String E4 = ((InterfaceC1394j) q5.f2307o).E(q5.f2306n);
            q5.f2306n -= E4.length();
            C0182k x4 = e3.f.x(E4);
            int i6 = x4.f2630o;
            C c5 = new C();
            c5.f9305b = (y) x4.f2631p;
            c5.f9306c = i6;
            c5.f9307d = (String) x4.f2632q;
            c5.f9309f = q5.q().e();
            if (z4 && i6 == 100) {
                return null;
            }
            if (i6 == 100) {
                this.f10994c = 3;
                return c5;
            }
            if (102 > i6 || i6 >= 200) {
                this.f10994c = 4;
                return c5;
            }
            this.f10994c = 3;
            return c5;
        } catch (EOFException e5) {
            throw new IOException(AbstractC0703a.h("unexpected end of stream on ", ((j) this.f10996e).f10191b.f9335a.f9352h.f()), e5);
        }
    }

    @Override // j4.d
    public F g(A a5, long j5) {
        l.f(a5, "request");
        if ("chunked".equalsIgnoreCase(a5.f9296c.a("Transfer-Encoding"))) {
            if (this.f10994c == 1) {
                this.f10994c = 2;
                return new b(this);
            }
            throw new IllegalStateException(("state: " + this.f10994c).toString());
        }
        if (j5 == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        if (this.f10994c == 1) {
            this.f10994c = 2;
            return new e(this);
        }
        throw new IllegalStateException(("state: " + this.f10994c).toString());
    }

    @Override // j4.d
    public j h() {
        return (j) this.f10996e;
    }

    public d i(long j5) {
        if (this.f10994c == 4) {
            this.f10994c = 5;
            return new d(this, j5);
        }
        throw new IllegalStateException(("state: " + this.f10994c).toString());
    }

    public void j(q qVar, String str) {
        l.f(qVar, "headers");
        l.f(str, "requestLine");
        if (this.f10994c != 0) {
            throw new IllegalStateException(("state: " + this.f10994c).toString());
        }
        InterfaceC1393i interfaceC1393i = this.f10993b;
        interfaceC1393i.K(str).K("\r\n");
        int size = qVar.size();
        for (int i5 = 0; i5 < size; i5++) {
            interfaceC1393i.K(qVar.d(i5)).K(": ").K(qVar.g(i5)).K("\r\n");
        }
        interfaceC1393i.K("\r\n");
        this.f10994c = 1;
    }

    public g(h4.d dVar) {
        l.f(dVar, "taskRunner");
        this.f10995d = dVar;
        this.f10998g = l4.g.f11425a;
    }
}
