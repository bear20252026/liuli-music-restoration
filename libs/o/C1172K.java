package o;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: o.K, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1172K {

    /* renamed from: b, reason: collision with root package name */
    public static final C1172K f12841b = new C1172K(new a0(null, null, null, null, false, null, 63));

    /* renamed from: c, reason: collision with root package name */
    public static final C1172K f12842c = new C1172K(new a0(null, null, null, null, true, null, 47));

    /* renamed from: a, reason: collision with root package name */
    public final a0 f12843a;

    public C1172K(a0 a0Var) {
        this.f12843a = a0Var;
    }

    public final C1172K a(C1172K c1172k) {
        a0 a0Var = c1172k.f12843a;
        C1173L c1173l = a0Var.f12882a;
        a0 a0Var2 = this.f12843a;
        if (c1173l == null) {
            c1173l = a0Var2.f12882a;
        }
        C1173L c1173l2 = c1173l;
        C1185Y c1185y = a0Var.f12883b;
        if (c1185y == null) {
            c1185y = a0Var2.f12883b;
        }
        C1185Y c1185y2 = c1185y;
        C1209w c1209w = a0Var.f12884c;
        if (c1209w == null) {
            c1209w = a0Var2.f12884c;
        }
        C1209w c1209w2 = c1209w;
        C1178Q c1178q = a0Var.f12885d;
        if (c1178q == null) {
            c1178q = a0Var2.f12885d;
        }
        C1178Q c1178q2 = c1178q;
        boolean z4 = a0Var.f12886e || a0Var2.f12886e;
        Map map = a0Var2.f12887f;
        C3.l.f(map, "<this>");
        Map map2 = a0Var.f12887f;
        C3.l.f(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return new C1172K(new a0(c1173l2, c1185y2, c1209w2, c1178q2, z4, linkedHashMap));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1172K) && C3.l.a(((C1172K) obj).f12843a, this.f12843a);
    }

    public final int hashCode() {
        return this.f12843a.hashCode();
    }

    public final String toString() {
        if (equals(f12841b)) {
            return "ExitTransition.None";
        }
        if (equals(f12842c)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        StringBuilder sb = new StringBuilder("ExitTransition: \nFade - ");
        a0 a0Var = this.f12843a;
        C1173L c1173l = a0Var.f12882a;
        sb.append(c1173l != null ? c1173l.toString() : null);
        sb.append(",\nSlide - ");
        C1185Y c1185y = a0Var.f12883b;
        sb.append(c1185y != null ? c1185y.toString() : null);
        sb.append(",\nShrink - ");
        C1209w c1209w = a0Var.f12884c;
        sb.append(c1209w != null ? c1209w.toString() : null);
        sb.append(",\nScale - ");
        C1178Q c1178q = a0Var.f12885d;
        sb.append(c1178q != null ? c1178q.toString() : null);
        sb.append(",\nKeepUntilTransitionsFinished - ");
        sb.append(a0Var.f12886e);
        return sb.toString();
    }
}
