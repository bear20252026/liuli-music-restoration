package n4;

import d.F;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* loaded from: classes.dex */
public class e implements m {

    /* renamed from: f, reason: collision with root package name */
    public static final Q1.n f12788f = new Q1.n();

    /* renamed from: a, reason: collision with root package name */
    public final Class f12789a;

    /* renamed from: b, reason: collision with root package name */
    public final Method f12790b;

    /* renamed from: c, reason: collision with root package name */
    public final Method f12791c;

    /* renamed from: d, reason: collision with root package name */
    public final Method f12792d;

    /* renamed from: e, reason: collision with root package name */
    public final Method f12793e;

    public e(Class cls) {
        this.f12789a = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        C3.l.e(declaredMethod, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.f12790b = declaredMethod;
        this.f12791c = cls.getMethod("setHostname", String.class);
        this.f12792d = cls.getMethod("getAlpnSelectedProtocol", null);
        this.f12793e = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // n4.m
    public final boolean a(SSLSocket sSLSocket) {
        return this.f12789a.isInstance(sSLSocket);
    }

    @Override // n4.m
    public final String b(SSLSocket sSLSocket) {
        if (!this.f12789a.isInstance(sSLSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.f12792d.invoke(sSLSocket, null);
            if (bArr != null) {
                return new String(bArr, K3.a.f4666a);
            }
            return null;
        } catch (IllegalAccessException e5) {
            throw new AssertionError(e5);
        } catch (InvocationTargetException e6) {
            Throwable cause = e6.getCause();
            if ((cause instanceof NullPointerException) && C3.l.a(((NullPointerException) cause).getMessage(), "ssl == null")) {
                return null;
            }
            throw new AssertionError(e6);
        }
    }

    @Override // n4.m
    public final boolean c() {
        boolean z4 = m4.c.f12659e;
        return m4.c.f12659e;
    }

    @Override // n4.m
    public final void d(SSLSocket sSLSocket, String str, List list) {
        C3.l.f(list, "protocols");
        if (this.f12789a.isInstance(sSLSocket)) {
            try {
                this.f12790b.invoke(sSLSocket, Boolean.TRUE);
                if (str != null) {
                    this.f12791c.invoke(sSLSocket, str);
                }
                Method method = this.f12793e;
                m4.n nVar = m4.n.f12702a;
                method.invoke(sSLSocket, F.q(list));
            } catch (IllegalAccessException e5) {
                throw new AssertionError(e5);
            } catch (InvocationTargetException e6) {
                throw new AssertionError(e6);
            }
        }
    }
}
