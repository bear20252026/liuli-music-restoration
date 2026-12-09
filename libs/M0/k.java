package M0;

import f1.AbstractC0703a;
import p3.AbstractC1307o;

/* loaded from: classes.dex */
public final class k implements Comparable {

    /* renamed from: o, reason: collision with root package name */
    public static final k f5258o;

    /* renamed from: p, reason: collision with root package name */
    public static final k f5259p;

    /* renamed from: q, reason: collision with root package name */
    public static final k f5260q;

    /* renamed from: r, reason: collision with root package name */
    public static final k f5261r;

    /* renamed from: s, reason: collision with root package name */
    public static final k f5262s;

    /* renamed from: t, reason: collision with root package name */
    public static final k f5263t;

    /* renamed from: u, reason: collision with root package name */
    public static final k f5264u;

    /* renamed from: v, reason: collision with root package name */
    public static final k f5265v;

    /* renamed from: n, reason: collision with root package name */
    public final int f5266n;

    static {
        k kVar = new k(100);
        k kVar2 = new k(200);
        k kVar3 = new k(300);
        k kVar4 = new k(400);
        k kVar5 = new k(500);
        k kVar6 = new k(600);
        f5258o = kVar6;
        k kVar7 = new k(700);
        k kVar8 = new k(800);
        k kVar9 = new k(900);
        f5259p = kVar2;
        f5260q = kVar3;
        f5261r = kVar4;
        f5262s = kVar5;
        f5263t = kVar6;
        f5264u = kVar7;
        f5265v = kVar8;
        AbstractC1307o.W(kVar, kVar2, kVar3, kVar4, kVar5, kVar6, kVar7, kVar8, kVar9);
    }

    public k(int i5) {
        this.f5266n = i5;
        if (1 > i5 || i5 >= 1001) {
            throw new IllegalArgumentException(AbstractC0703a.g("Font weight can be in range [1, 1000]. Current value: ", i5).toString());
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return C3.l.g(this.f5266n, ((k) obj).f5266n);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k) {
            return this.f5266n == ((k) obj).f5266n;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5266n;
    }

    public final String toString() {
        return B1.s.j(new StringBuilder("FontWeight(weight="), this.f5266n, ')');
    }
}
