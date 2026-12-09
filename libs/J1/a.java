package J1;

import a2.C0479b;
import d2.C0644a;
import e2.C0682h;
import f1.AbstractC0703a;
import g2.c;
import u1.C1530q;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f3357a = new Object();

    public final E3.a a(C1530q c1530q) {
        String str = c1530q.f15478n;
        if (str != null) {
            char c5 = 65535;
            switch (str.hashCode()) {
                case -1354451219:
                    if (str.equals("application/vnd.dvb.ait")) {
                        c5 = 0;
                        break;
                    }
                    break;
                case -1348231605:
                    if (str.equals("application/x-icy")) {
                        c5 = 1;
                        break;
                    }
                    break;
                case -1248341703:
                    if (str.equals("application/id3")) {
                        c5 = 2;
                        break;
                    }
                    break;
                case 1154383568:
                    if (str.equals("application/x-emsg")) {
                        c5 = 3;
                        break;
                    }
                    break;
                case 1652648887:
                    if (str.equals("application/x-scte35")) {
                        c5 = 4;
                        break;
                    }
                    break;
            }
            switch (c5) {
                case 0:
                    return new C0479b(0);
                case 1:
                    return new C0644a();
                case 2:
                    return new C0682h(null);
                case 3:
                    return new C0479b(1);
                case 4:
                    return new c();
            }
        }
        throw new IllegalArgumentException(AbstractC0703a.h("Attempted to create decoder for unsupported MIME type: ", str));
    }

    public final boolean b(C1530q c1530q) {
        String str = c1530q.f15478n;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }
}
