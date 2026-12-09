package n4;

import d.F;
import java.util.List;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* loaded from: classes.dex */
public final class j implements m {

    /* renamed from: a, reason: collision with root package name */
    public static final i f12798a = new Object();

    @Override // n4.m
    public final boolean a(SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // n4.m
    public final String b(SSLSocket sSLSocket) {
        if (a(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // n4.m
    public final boolean c() {
        boolean z4 = m4.h.f12677d;
        return m4.h.f12677d;
    }

    @Override // n4.m
    public final void d(SSLSocket sSLSocket, String str, List list) {
        C3.l.f(list, "protocols");
        if (a(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            m4.n nVar = m4.n.f12702a;
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) F.o(list).toArray(new String[0]));
        }
    }
}
