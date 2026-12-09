package k3;

import java.util.List;

/* loaded from: classes.dex */
public final class g0 implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f10877a;

    public g0(List list) {
        this.f10877a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g0) && C3.l.a(this.f10877a, ((g0) obj).f10877a);
    }

    public final int hashCode() {
        return this.f10877a.hashCode();
    }

    public final String toString() {
        return "AddToPlaylist(songs=" + this.f10877a + ")";
    }
}
