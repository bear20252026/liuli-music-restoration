package m4;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import d.F;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import p3.AbstractC1307o;

/* loaded from: classes.dex */
public final class a extends n {

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f12655d;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f12656c;

    static {
        f12655d = F.z() && Build.VERSION.SDK_INT >= 29;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a() {
        ArrayList X3 = AbstractC1307o.X((!F.z() || Build.VERSION.SDK_INT < 29) ? null : new Object(), new n4.l(n4.e.f12788f), new n4.l(n4.j.f12798a), new n4.l(n4.g.f12794a));
        ArrayList arrayList = new ArrayList();
        Iterator it = X3.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((n4.m) next).c()) {
                arrayList.add(next);
            }
        }
        this.f12656c = arrayList;
    }

    @Override // m4.n
    public final e3.g b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        n4.b bVar = x509TrustManagerExtensions != null ? new n4.b(x509TrustManager, x509TrustManagerExtensions) : null;
        return bVar != null ? bVar : new q4.a(c(x509TrustManager));
    }

    @Override // m4.n
    public final void d(SSLSocket sSLSocket, String str, List list) {
        Object obj;
        C3.l.f(list, "protocols");
        Iterator it = this.f12656c.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((n4.m) obj).a(sSLSocket)) {
                    break;
                }
            }
        }
        n4.m mVar = (n4.m) obj;
        if (mVar != null) {
            mVar.d(sSLSocket, str, list);
        }
    }

    @Override // m4.n
    public final String f(SSLSocket sSLSocket) {
        Object obj;
        Iterator it = this.f12656c.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((n4.m) obj).a(sSLSocket)) {
                break;
            }
        }
        n4.m mVar = (n4.m) obj;
        if (mVar != null) {
            return mVar.b(sSLSocket);
        }
        return null;
    }

    @Override // m4.n
    public final boolean h(String str) {
        C3.l.f(str, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }
}
