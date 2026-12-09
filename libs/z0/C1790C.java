package z0;

import java.util.Comparator;
import p3.AbstractC1291E;

/* renamed from: z0.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1790C implements Comparator {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f17310n = 0;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Comparator f17311o;

    public C1790C(Comparator comparator) {
        this.f17311o = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f17310n) {
            case 0:
                int compare = this.f17311o.compare(obj, obj2);
                if (compare != 0) {
                    return compare;
                }
                return y0.D.f16947V.compare(((F0.m) obj).f2162c, ((F0.m) obj2).f2162c);
            default:
                int compare2 = this.f17311o.compare(obj, obj2);
                return compare2 != 0 ? compare2 : AbstractC1291E.k(Integer.valueOf(((F0.m) obj).f2166g), Integer.valueOf(((F0.m) obj2).f2166g));
        }
    }

    public C1790C(C1790C c1790c) {
        this.f17311o = c1790c;
    }
}
