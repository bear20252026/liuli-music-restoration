package e4;

import java.util.ArrayList;
import java.util.Set;
import p3.AbstractC1306n;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: c, reason: collision with root package name */
    public static final h f9374c = new h(AbstractC1306n.J0(new ArrayList()), null);

    /* renamed from: a, reason: collision with root package name */
    public final Set f9375a;

    /* renamed from: b, reason: collision with root package name */
    public final e3.g f9376b;

    public h(Set set, e3.g gVar) {
        C3.l.f(set, "pins");
        this.f9375a = set;
        this.f9376b = gVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (C3.l.a(hVar.f9375a, this.f9375a) && C3.l.a(hVar.f9376b, this.f9376b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f9375a.hashCode() + 1517) * 41;
        e3.g gVar = this.f9376b;
        return hashCode + (gVar != null ? gVar.hashCode() : 0);
    }
}
