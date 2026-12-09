package q;

import g0.C0730g;
import i0.C0809b;

/* renamed from: q.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1347p {

    /* renamed from: a, reason: collision with root package name */
    public C0730g f13855a = null;

    /* renamed from: b, reason: collision with root package name */
    public g0.r f13856b = null;

    /* renamed from: c, reason: collision with root package name */
    public C0809b f13857c = null;

    /* renamed from: d, reason: collision with root package name */
    public g0.J f13858d = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1347p)) {
            return false;
        }
        C1347p c1347p = (C1347p) obj;
        return C3.l.a(this.f13855a, c1347p.f13855a) && C3.l.a(this.f13856b, c1347p.f13856b) && C3.l.a(this.f13857c, c1347p.f13857c) && C3.l.a(this.f13858d, c1347p.f13858d);
    }

    public final int hashCode() {
        C0730g c0730g = this.f13855a;
        int hashCode = (c0730g == null ? 0 : c0730g.hashCode()) * 31;
        g0.r rVar = this.f13856b;
        int hashCode2 = (hashCode + (rVar == null ? 0 : rVar.hashCode())) * 31;
        C0809b c0809b = this.f13857c;
        int hashCode3 = (hashCode2 + (c0809b == null ? 0 : c0809b.hashCode())) * 31;
        g0.J j5 = this.f13858d;
        return hashCode3 + (j5 != null ? j5.hashCode() : 0);
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.f13855a + ", canvas=" + this.f13856b + ", canvasDrawScope=" + this.f13857c + ", borderPath=" + this.f13858d + ')';
    }
}
