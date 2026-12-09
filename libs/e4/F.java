package e4;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* loaded from: classes.dex */
public final class F {

    /* renamed from: a, reason: collision with root package name */
    public final C0689a f9335a;

    /* renamed from: b, reason: collision with root package name */
    public final Proxy f9336b;

    /* renamed from: c, reason: collision with root package name */
    public final InetSocketAddress f9337c;

    public F(C0689a c0689a, Proxy proxy, InetSocketAddress inetSocketAddress) {
        C3.l.f(c0689a, "address");
        C3.l.f(inetSocketAddress, "socketAddress");
        this.f9335a = c0689a;
        this.f9336b = proxy;
        this.f9337c = inetSocketAddress;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof F) {
            F f5 = (F) obj;
            if (C3.l.a(f5.f9335a, this.f9335a) && C3.l.a(f5.f9336b, this.f9336b) && C3.l.a(f5.f9337c, this.f9337c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f9337c.hashCode() + ((this.f9336b.hashCode() + ((this.f9335a.hashCode() + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Route{" + this.f9337c + '}';
    }
}
