package n4;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* loaded from: classes.dex */
public final class i implements k {
    @Override // n4.k
    public final boolean a(SSLSocket sSLSocket) {
        boolean z4 = m4.h.f12677d;
        return m4.f.b() && Conscrypt.isConscrypt(sSLSocket);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [n4.m, java.lang.Object] */
    @Override // n4.k
    public final m b(SSLSocket sSLSocket) {
        return new Object();
    }
}
