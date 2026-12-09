package o;

import f1.AbstractC0703a;
import java.util.LinkedHashMap;
import java.util.Map;
import p3.C1315w;

/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final C1173L f12882a;

    /* renamed from: b, reason: collision with root package name */
    public final C1185Y f12883b;

    /* renamed from: c, reason: collision with root package name */
    public final C1209w f12884c;

    /* renamed from: d, reason: collision with root package name */
    public final C1178Q f12885d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f12886e;

    /* renamed from: f, reason: collision with root package name */
    public final Map f12887f;

    public a0(C1173L c1173l, C1185Y c1185y, C1209w c1209w, C1178Q c1178q, boolean z4, Map map) {
        this.f12882a = c1173l;
        this.f12883b = c1185y;
        this.f12884c = c1209w;
        this.f12885d = c1178q;
        this.f12886e = z4;
        this.f12887f = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return C3.l.a(this.f12882a, a0Var.f12882a) && C3.l.a(this.f12883b, a0Var.f12883b) && C3.l.a(this.f12884c, a0Var.f12884c) && C3.l.a(this.f12885d, a0Var.f12885d) && this.f12886e == a0Var.f12886e && C3.l.a(this.f12887f, a0Var.f12887f);
    }

    public final int hashCode() {
        C1173L c1173l = this.f12882a;
        int hashCode = (c1173l == null ? 0 : c1173l.hashCode()) * 31;
        C1185Y c1185y = this.f12883b;
        int hashCode2 = (hashCode + (c1185y == null ? 0 : c1185y.hashCode())) * 31;
        C1209w c1209w = this.f12884c;
        int hashCode3 = (hashCode2 + (c1209w == null ? 0 : c1209w.hashCode())) * 31;
        C1178Q c1178q = this.f12885d;
        return this.f12887f.hashCode() + AbstractC0703a.d((hashCode3 + (c1178q != null ? c1178q.hashCode() : 0)) * 31, 31, this.f12886e);
    }

    public final String toString() {
        return "TransitionData(fade=" + this.f12882a + ", slide=" + this.f12883b + ", changeSize=" + this.f12884c + ", scale=" + this.f12885d + ", hold=" + this.f12886e + ", effectsMap=" + this.f12887f + ')';
    }

    public /* synthetic */ a0(C1173L c1173l, C1185Y c1185y, C1209w c1209w, C1178Q c1178q, boolean z4, LinkedHashMap linkedHashMap, int i5) {
        this((i5 & 1) != 0 ? null : c1173l, (i5 & 2) != 0 ? null : c1185y, (i5 & 4) != 0 ? null : c1209w, (i5 & 8) == 0 ? c1178q : null, (i5 & 16) != 0 ? false : z4, (i5 & 32) != 0 ? C1315w.f13648n : linkedHashMap);
    }
}
