package z0;

import f0.C0700d;
import java.util.Comparator;

/* renamed from: z0.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1854y implements Comparator {

    /* renamed from: o, reason: collision with root package name */
    public static final C1854y f17720o = new C1854y(0);

    /* renamed from: p, reason: collision with root package name */
    public static final C1854y f17721p = new C1854y(1);

    /* renamed from: q, reason: collision with root package name */
    public static final C1854y f17722q = new C1854y(2);

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f17723n;

    public /* synthetic */ C1854y(int i5) {
        this.f17723n = i5;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f17723n) {
            case 0:
                C0700d f5 = ((F0.m) obj).f();
                C0700d f6 = ((F0.m) obj2).f();
                int compare = Float.compare(f5.f9517a, f6.f9517a);
                if (compare != 0) {
                    return compare;
                }
                int compare2 = Float.compare(f5.f9518b, f6.f9518b);
                if (compare2 != 0) {
                    return compare2;
                }
                int compare3 = Float.compare(f5.f9520d, f6.f9520d);
                return compare3 != 0 ? compare3 : Float.compare(f5.f9519c, f6.f9519c);
            case 1:
                C0700d f7 = ((F0.m) obj).f();
                C0700d f8 = ((F0.m) obj2).f();
                int compare4 = Float.compare(f8.f9519c, f7.f9519c);
                if (compare4 != 0) {
                    return compare4;
                }
                int compare5 = Float.compare(f7.f9518b, f8.f9518b);
                if (compare5 != 0) {
                    return compare5;
                }
                int compare6 = Float.compare(f7.f9520d, f8.f9520d);
                return compare6 != 0 ? compare6 : Float.compare(f8.f9517a, f7.f9517a);
            default:
                o3.j jVar = (o3.j) obj;
                o3.j jVar2 = (o3.j) obj2;
                int compare7 = Float.compare(((C0700d) jVar.f13145n).f9518b, ((C0700d) jVar2.f13145n).f9518b);
                return compare7 != 0 ? compare7 : Float.compare(((C0700d) jVar.f13145n).f9520d, ((C0700d) jVar2.f13145n).f9520d);
        }
    }
}
