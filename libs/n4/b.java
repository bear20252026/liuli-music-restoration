package n4;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes.dex */
public final class b extends e3.g {

    /* renamed from: a, reason: collision with root package name */
    public final X509TrustManager f12783a;

    /* renamed from: b, reason: collision with root package name */
    public final X509TrustManagerExtensions f12784b;

    public b(X509TrustManager x509TrustManager, X509TrustManagerExtensions x509TrustManagerExtensions) {
        this.f12783a = x509TrustManager;
        this.f12784b = x509TrustManagerExtensions;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof b) && ((b) obj).f12783a == this.f12783a;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f12783a);
    }

    @Override // e3.g
    public final List x(String str, List list) {
        C3.l.f(list, "chain");
        C3.l.f(str, "hostname");
        try {
            List<X509Certificate> checkServerTrusted = this.f12784b.checkServerTrusted((X509Certificate[]) list.toArray(new X509Certificate[0]), "RSA", str);
            C3.l.e(checkServerTrusted, "x509TrustManagerExtensio…ficates, \"RSA\", hostname)");
            return checkServerTrusted;
        } catch (CertificateException e5) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e5.getMessage());
            sSLPeerUnverifiedException.initCause(e5);
            throw sSLPeerUnverifiedException;
        }
    }
}
