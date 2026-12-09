package Q1;

import android.text.TextUtils;
import java.io.IOException;
import java.util.Iterator;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import m1.C1059t;
import m1.InterfaceC1053n;

/* loaded from: classes.dex */
public final class n implements InterfaceC1053n, n4.k, g3.q {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f6634n;

    /* renamed from: o, reason: collision with root package name */
    public final String f6635o;

    public /* synthetic */ n(String str, int i5) {
        this.f6634n = i5;
        this.f6635o = str;
    }

    public static n d(x1.r rVar) {
        String str;
        rVar.H(2);
        int u4 = rVar.u();
        int i5 = u4 >> 1;
        int u5 = ((rVar.u() >> 3) & 31) | ((u4 & 1) << 5);
        if (i5 == 4 || i5 == 5 || i5 == 7) {
            str = "dvhe";
        } else if (i5 == 8) {
            str = "hev1";
        } else {
            if (i5 != 9) {
                return null;
            }
            str = "avc3";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(".0");
        sb.append(i5);
        sb.append(u5 >= 10 ? "." : ".0");
        sb.append(u5);
        return new n(sb.toString(), 0);
    }

    @Override // n4.k
    public boolean a(SSLSocket sSLSocket) {
        return K3.v.g0(false, sSLSocket.getClass().getName(), this.f6635o + '.');
    }

    @Override // n4.k
    public n4.m b(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> cls2 = cls;
        while (!cls2.getSimpleName().equals("OpenSSLSocketImpl")) {
            cls2 = cls2.getSuperclass();
            if (cls2 == null) {
                throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
            }
        }
        return new n4.e(cls2);
    }

    public void c(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                Object next = it.next();
                Objects.requireNonNull(next);
                sb.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                while (it.hasNext()) {
                    sb.append((CharSequence) this.f6635o);
                    Object next2 = it.next();
                    Objects.requireNonNull(next2);
                    sb.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                }
            }
        } catch (IOException e5) {
            throw new AssertionError(e5);
        }
    }

    @Override // m1.InterfaceC1053n
    public Object e() {
        return this;
    }

    @Override // g3.q
    public void g(Throwable th) {
        x1.c.y("MediaNtfMng", "custom command " + this.f6635o + " produced an error: " + th.getMessage(), th);
    }

    @Override // g3.q
    public /* bridge */ /* synthetic */ void h(Object obj) {
    }

    @Override // m1.InterfaceC1053n
    public boolean i(CharSequence charSequence, int i5, int i6, C1059t c1059t) {
        if (!TextUtils.equals(charSequence.subSequence(i5, i6), this.f6635o)) {
            return true;
        }
        c1059t.f11885c = (c1059t.f11885c & 3) | 4;
        return false;
    }

    public String toString() {
        switch (this.f6634n) {
            case 1:
                return B1.s.k(new StringBuilder("<"), this.f6635o, '>');
            default:
                return super.toString();
        }
    }

    public n(String str) {
        this.f6634n = 2;
        str.getClass();
        this.f6635o = str;
    }

    public n() {
        this.f6634n = 4;
        this.f6635o = "com.google.android.gms.org.conscrypt";
    }
}
