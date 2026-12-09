package e4;

import f1.AbstractC0703a;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import p3.AbstractC1291E;

/* renamed from: e4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0689a {

    /* renamed from: a, reason: collision with root package name */
    public final C0690b f9345a;

    /* renamed from: b, reason: collision with root package name */
    public final SocketFactory f9346b;

    /* renamed from: c, reason: collision with root package name */
    public final SSLSocketFactory f9347c;

    /* renamed from: d, reason: collision with root package name */
    public final HostnameVerifier f9348d;

    /* renamed from: e, reason: collision with root package name */
    public final h f9349e;

    /* renamed from: f, reason: collision with root package name */
    public final C0690b f9350f;

    /* renamed from: g, reason: collision with root package name */
    public final ProxySelector f9351g;

    /* renamed from: h, reason: collision with root package name */
    public final s f9352h;

    /* renamed from: i, reason: collision with root package name */
    public final List f9353i;

    /* renamed from: j, reason: collision with root package name */
    public final List f9354j;

    public C0689a(String str, int i5, C0690b c0690b, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, h hVar, C0690b c0690b2, List list, List list2, ProxySelector proxySelector) {
        C3.l.f(str, "uriHost");
        C3.l.f(c0690b, "dns");
        C3.l.f(socketFactory, "socketFactory");
        C3.l.f(c0690b2, "proxyAuthenticator");
        C3.l.f(list, "protocols");
        C3.l.f(list2, "connectionSpecs");
        C3.l.f(proxySelector, "proxySelector");
        this.f9345a = c0690b;
        this.f9346b = socketFactory;
        this.f9347c = sSLSocketFactory;
        this.f9348d = hostnameVerifier;
        this.f9349e = hVar;
        this.f9350f = c0690b2;
        this.f9351g = proxySelector;
        r rVar = new r();
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (str2.equalsIgnoreCase("http")) {
            rVar.f9429d = "http";
        } else {
            if (!str2.equalsIgnoreCase("https")) {
                throw new IllegalArgumentException("unexpected scheme: ".concat(str2));
            }
            rVar.f9429d = "https";
        }
        String C4 = AbstractC1291E.C(C0690b.f(str, 0, 0, false, 7));
        if (C4 == null) {
            throw new IllegalArgumentException("unexpected host: ".concat(str));
        }
        rVar.f9432g = C4;
        if (1 > i5 || i5 >= 65536) {
            throw new IllegalArgumentException(AbstractC0703a.g("unexpected port: ", i5).toString());
        }
        rVar.f9427b = i5;
        this.f9352h = rVar.a();
        this.f9353i = f4.b.x(list);
        this.f9354j = f4.b.x(list2);
    }

    public final boolean a(C0689a c0689a) {
        C3.l.f(c0689a, "that");
        return C3.l.a(this.f9345a, c0689a.f9345a) && C3.l.a(this.f9350f, c0689a.f9350f) && C3.l.a(this.f9353i, c0689a.f9353i) && C3.l.a(this.f9354j, c0689a.f9354j) && C3.l.a(this.f9351g, c0689a.f9351g) && C3.l.a(null, null) && C3.l.a(this.f9347c, c0689a.f9347c) && C3.l.a(this.f9348d, c0689a.f9348d) && C3.l.a(this.f9349e, c0689a.f9349e) && this.f9352h.f9440e == c0689a.f9352h.f9440e;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0689a) {
            C0689a c0689a = (C0689a) obj;
            if (C3.l.a(this.f9352h, c0689a.f9352h) && a(c0689a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f9349e) + ((Objects.hashCode(this.f9348d) + ((Objects.hashCode(this.f9347c) + ((this.f9351g.hashCode() + AbstractC0703a.c(AbstractC0703a.c((this.f9350f.hashCode() + ((this.f9345a.hashCode() + B1.s.a(527, 31, this.f9352h.f9443h)) * 31)) * 31, 31, this.f9353i), 31, this.f9354j)) * 961)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        s sVar = this.f9352h;
        sb.append(sVar.f9439d);
        sb.append(':');
        sb.append(sVar.f9440e);
        sb.append(", ");
        sb.append("proxySelector=" + this.f9351g);
        sb.append('}');
        return sb.toString();
    }
}
