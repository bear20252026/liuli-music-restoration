package k3;

import java.util.List;

/* loaded from: classes.dex */
public final class h0 implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f10880a;

    public h0(List list) {
        C3.l.f(list, "songs");
        this.f10880a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h0) && C3.l.a(this.f10880a, ((h0) obj).f10880a);
    }

    public final int hashCode() {
        return this.f10880a.hashCode();
    }

    public final String toString() {
        return "Download(songs=" + this.f10880a + ")";
    }
}
