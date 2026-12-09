package n4;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* loaded from: classes.dex */
public final class l implements m {

    /* renamed from: a, reason: collision with root package name */
    public final k f12799a;

    /* renamed from: b, reason: collision with root package name */
    public m f12800b;

    public l(k kVar) {
        this.f12799a = kVar;
    }

    @Override // n4.m
    public final boolean a(SSLSocket sSLSocket) {
        return this.f12799a.a(sSLSocket);
    }

    @Override // n4.m
    public final String b(SSLSocket sSLSocket) {
        m e5 = e(sSLSocket);
        if (e5 != null) {
            return e5.b(sSLSocket);
        }
        return null;
    }

    @Override // n4.m
    public final boolean c() {
        return true;
    }

    @Override // n4.m
    public final void d(SSLSocket sSLSocket, String str, List list) {
        C3.l.f(list, "protocols");
        m e5 = e(sSLSocket);
        if (e5 != null) {
            e5.d(sSLSocket, str, list);
        }
    }

    public final synchronized m e(SSLSocket sSLSocket) {
        try {
            if (this.f12800b == null && this.f12799a.a(sSLSocket)) {
                this.f12800b = this.f12799a.b(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f12800b;
    }
}
