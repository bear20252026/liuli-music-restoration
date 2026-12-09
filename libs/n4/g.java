package n4;

import d.F;
import java.util.List;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

/* loaded from: classes.dex */
public final class g implements m {

    /* renamed from: a, reason: collision with root package name */
    public static final f f12794a = new Object();

    @Override // n4.m
    public final boolean a(SSLSocket sSLSocket) {
        return false;
    }

    @Override // n4.m
    public final String b(SSLSocket sSLSocket) {
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null ? true : C3.l.a(applicationProtocol, "")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // n4.m
    public final boolean c() {
        boolean z4 = m4.e.f12674d;
        return m4.e.f12674d;
    }

    @Override // n4.m
    public final void d(SSLSocket sSLSocket, String str, List list) {
        C3.l.f(list, "protocols");
        if (a(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            m4.n nVar = m4.n.f12702a;
            parameters.setApplicationProtocols((String[]) F.o(list).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }
}
