package a4;

import java.util.List;
import p3.C1314v;

/* loaded from: classes.dex */
public final class G implements Y3.g {

    /* renamed from: a, reason: collision with root package name */
    public final Y3.g f8068a;

    /* renamed from: b, reason: collision with root package name */
    public final Y3.g f8069b;

    public G(Y3.g gVar, Y3.g gVar2) {
        C3.l.f(gVar, "keyDesc");
        C3.l.f(gVar2, "valueDesc");
        this.f8068a = gVar;
        this.f8069b = gVar2;
    }

    @Override // Y3.g
    public final int a(String str) {
        C3.l.f(str, "name");
        Integer i02 = K3.v.i0(str);
        if (i02 != null) {
            return i02.intValue();
        }
        throw new IllegalArgumentException(str.concat(" is not a valid map index"));
    }

    @Override // Y3.g
    public final String b() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // Y3.g
    public final m4.l c() {
        return Y3.k.f7900o;
    }

    @Override // Y3.g
    public final List d() {
        return C1314v.f13647n;
    }

    @Override // Y3.g
    public final int e() {
        return 2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G)) {
            return false;
        }
        G g5 = (G) obj;
        g5.getClass();
        return "kotlin.collections.LinkedHashMap".equals("kotlin.collections.LinkedHashMap") && C3.l.a(this.f8068a, g5.f8068a) && C3.l.a(this.f8069b, g5.f8069b);
    }

    @Override // Y3.g
    public final String f(int i5) {
        return String.valueOf(i5);
    }

    @Override // Y3.g
    public final boolean g() {
        return false;
    }

    public final int hashCode() {
        return this.f8069b.hashCode() + ((this.f8068a.hashCode() + 710441009) * 31);
    }

    @Override // Y3.g
    public final boolean i() {
        return false;
    }

    @Override // Y3.g
    public final List j(int i5) {
        if (i5 >= 0) {
            return C1314v.f13647n;
        }
        throw new IllegalArgumentException(B1.s.g("Illegal index ", i5, ", kotlin.collections.LinkedHashMap expects only non-negative indices").toString());
    }

    @Override // Y3.g
    public final Y3.g k(int i5) {
        if (i5 < 0) {
            throw new IllegalArgumentException(B1.s.g("Illegal index ", i5, ", kotlin.collections.LinkedHashMap expects only non-negative indices").toString());
        }
        int i6 = i5 % 2;
        if (i6 == 0) {
            return this.f8068a;
        }
        if (i6 == 1) {
            return this.f8069b;
        }
        throw new IllegalStateException("Unreached".toString());
    }

    @Override // Y3.g
    public final boolean l(int i5) {
        if (i5 >= 0) {
            return false;
        }
        throw new IllegalArgumentException(B1.s.g("Illegal index ", i5, ", kotlin.collections.LinkedHashMap expects only non-negative indices").toString());
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.f8068a + ", " + this.f8069b + ')';
    }
}
