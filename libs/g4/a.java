package g4;

import e4.C;
import e4.D;

/* loaded from: classes.dex */
public final class a {
    public static final D a(D d5) {
        if ((d5 != null ? d5.f9324t : null) == null) {
            return d5;
        }
        C g5 = d5.g();
        g5.f9310g = null;
        return g5.a();
    }

    public static boolean b(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }
}
