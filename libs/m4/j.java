package m4;

import e4.y;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import p3.AbstractC1308p;

/* loaded from: classes.dex */
public final class j extends n {

    /* renamed from: c, reason: collision with root package name */
    public final Method f12682c;

    /* renamed from: d, reason: collision with root package name */
    public final Method f12683d;

    /* renamed from: e, reason: collision with root package name */
    public final Method f12684e;

    /* renamed from: f, reason: collision with root package name */
    public final Class f12685f;

    /* renamed from: g, reason: collision with root package name */
    public final Class f12686g;

    public j(Method method, Method method2, Method method3, Class cls, Class cls2) {
        this.f12682c = method;
        this.f12683d = method2;
        this.f12684e = method3;
        this.f12685f = cls;
        this.f12686g = cls2;
    }

    @Override // m4.n
    public final void a(SSLSocket sSLSocket) {
        try {
            this.f12684e.invoke(null, sSLSocket);
        } catch (IllegalAccessException e5) {
            throw new AssertionError("failed to remove ALPN", e5);
        } catch (InvocationTargetException e6) {
            throw new AssertionError("failed to remove ALPN", e6);
        }
    }

    @Override // m4.n
    public final void d(SSLSocket sSLSocket, String str, List list) {
        C3.l.f(list, "protocols");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((y) obj) != y.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC1308p.c0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((y) it.next()).f9501n);
        }
        try {
            this.f12682c.invoke(null, sSLSocket, Proxy.newProxyInstance(n.class.getClassLoader(), new Class[]{this.f12685f, this.f12686g}, new i(arrayList2)));
        } catch (IllegalAccessException e5) {
            throw new AssertionError("failed to set ALPN", e5);
        } catch (InvocationTargetException e6) {
            throw new AssertionError("failed to set ALPN", e6);
        }
    }

    @Override // m4.n
    public final String f(SSLSocket sSLSocket) {
        try {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(this.f12683d.invoke(null, sSLSocket));
            C3.l.d(invocationHandler, "null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");
            i iVar = (i) invocationHandler;
            boolean z4 = iVar.f12680b;
            if (!z4 && iVar.f12681c == null) {
                n.i(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", null);
                return null;
            }
            if (z4) {
                return null;
            }
            return iVar.f12681c;
        } catch (IllegalAccessException e5) {
            throw new AssertionError("failed to get ALPN selected protocol", e5);
        } catch (InvocationTargetException e6) {
            throw new AssertionError("failed to get ALPN selected protocol", e6);
        }
    }
}
