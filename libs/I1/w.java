package I1;

import java.util.Comparator;
import p3.AbstractC1291E;

/* loaded from: classes.dex */
public final /* synthetic */ class w implements Comparator {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f3236n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f3237o;

    public /* synthetic */ w(int i5, Object obj) {
        this.f3236n = i5;
        this.f3237o = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f3236n) {
            case 0:
                B b5 = (B) this.f3237o;
                return b5.c(obj2) - b5.c(obj);
            case 1:
                return ((Number) ((B3.e) this.f3237o).invoke(obj, obj2)).intValue();
            default:
                for (B3.c cVar : (B3.c[]) this.f3237o) {
                    int k5 = AbstractC1291E.k((Comparable) cVar.invoke(obj), (Comparable) cVar.invoke(obj2));
                    if (k5 != 0) {
                        return k5;
                    }
                }
                return 0;
        }
    }
}
