package m4;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import d.F;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import p3.AbstractC1307o;

/* loaded from: classes.dex */
public final class c extends n {

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f12659e;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f12660c;

    /* renamed from: d, reason: collision with root package name */
    public final n4.h f12661d;

    static {
        boolean z4 = false;
        if (F.z() && Build.VERSION.SDK_INT < 30) {
            z4 = true;
        }
        f12659e = z4;
    }

    public c() {
        n4.e eVar;
        Method method;
        Method method2;
        Method method3 = null;
        try {
            Class<?> cls = Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketImpl"));
            Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketFactoryImpl"));
            Class.forName("com.android.org.conscrypt".concat(".SSLParametersImpl"));
            eVar = new n4.e(cls);
        } catch (Exception e5) {
            n.f12702a.getClass();
            n.i(5, "unable to load android socket classes", e5);
            eVar = null;
        }
        ArrayList X3 = AbstractC1307o.X(eVar, new n4.l(n4.e.f12788f), new n4.l(n4.j.f12798a), new n4.l(n4.g.f12794a));
        ArrayList arrayList = new ArrayList();
        Iterator it = X3.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((n4.m) next).c()) {
                arrayList.add(next);
            }
        }
        this.f12660c = arrayList;
        try {
            Class<?> cls2 = Class.forName("dalvik.system.CloseGuard");
            Method method4 = cls2.getMethod("get", null);
            method2 = cls2.getMethod("open", String.class);
            method = cls2.getMethod("warnIfOpen", null);
            method3 = method4;
        } catch (Exception unused) {
            method = null;
            method2 = null;
        }
        this.f12661d = new n4.h(method3, method2, method);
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
    public final q4.d c(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new b(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.c(x509TrustManager);
        }
    }

    @Override // m4.n
    public final void d(SSLSocket sSLSocket, String str, List list) {
        Object obj;
        C3.l.f(list, "protocols");
        Iterator it = this.f12660c.iterator();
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
    public final void e(Socket socket, InetSocketAddress inetSocketAddress, int i5) {
        C3.l.f(inetSocketAddress, "address");
        try {
            socket.connect(inetSocketAddress, i5);
        } catch (ClassCastException e5) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e5;
            }
            throw new IOException("Exception in connect", e5);
        }
    }

    @Override // m4.n
    public final String f(SSLSocket sSLSocket) {
        Object obj;
        Iterator it = this.f12660c.iterator();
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
    public final Object g() {
        n4.h hVar = this.f12661d;
        hVar.getClass();
        Method method = hVar.f12795a;
        if (method == null) {
            return null;
        }
        try {
            Object invoke = method.invoke(null, null);
            Method method2 = hVar.f12796b;
            C3.l.c(method2);
            method2.invoke(invoke, "response.body().close()");
            return invoke;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // m4.n
    public final boolean h(String str) {
        C3.l.f(str, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    @Override // m4.n
    public final void j(Object obj, String str) {
        C3.l.f(str, "message");
        n4.h hVar = this.f12661d;
        hVar.getClass();
        if (obj != null) {
            try {
                Method method = hVar.f12797c;
                C3.l.c(method);
                method.invoke(obj, null);
                return;
            } catch (Exception unused) {
            }
        }
        n.i(5, str, null);
    }
}
