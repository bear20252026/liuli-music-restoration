package V2;

import java.util.Map;
import p3.C1315w;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: b, reason: collision with root package name */
    public static final q f7493b = new q(C1315w.f13648n);

    /* renamed from: a, reason: collision with root package name */
    public final Map f7494a;

    public q(Map map) {
        this.f7494a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q) {
            if (C3.l.a(this.f7494a, ((q) obj).f7494a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f7494a.hashCode();
    }

    public final String toString() {
        return "Tags(tags=" + this.f7494a + ')';
    }
}
