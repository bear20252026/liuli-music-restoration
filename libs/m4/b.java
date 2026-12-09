package m4;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes.dex */
public final class b implements q4.d {

    /* renamed from: a, reason: collision with root package name */
    public final X509TrustManager f12657a;

    /* renamed from: b, reason: collision with root package name */
    public final Method f12658b;

    public b(X509TrustManager x509TrustManager, Method method) {
        this.f12657a = x509TrustManager;
        this.f12658b = method;
    }

    @Override // q4.d
    public final X509Certificate a(X509Certificate x509Certificate) {
        try {
            Object invoke = this.f12658b.invoke(this.f12657a, x509Certificate);
            C3.l.d(invoke, "null cannot be cast to non-null type java.security.cert.TrustAnchor");
            return ((TrustAnchor) invoke).getTrustedCert();
        } catch (IllegalAccessException e5) {
            throw new AssertionError("unable to get issues and signature", e5);
        } catch (InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return C3.l.a(this.f12657a, bVar.f12657a) && C3.l.a(this.f12658b, bVar.f12658b);
    }

    public final int hashCode() {
        return this.f12658b.hashCode() + (this.f12657a.hashCode() * 31);
    }

    public final String toString() {
        return "CustomTrustRootIndex(trustManager=" + this.f12657a + ", findByIssuerAndSignatureMethod=" + this.f12658b + ')';
    }
}
