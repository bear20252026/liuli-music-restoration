package r3;

import C3.l;
import java.util.Comparator;

/* renamed from: r3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1384a implements Comparator {

    /* renamed from: o, reason: collision with root package name */
    public static final C1384a f14106o = new C1384a(0);

    /* renamed from: p, reason: collision with root package name */
    public static final C1384a f14107p = new C1384a(1);

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f14108n;

    public /* synthetic */ C1384a(int i5) {
        this.f14108n = i5;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f14108n) {
            case 0:
                Comparable comparable = (Comparable) obj;
                Comparable comparable2 = (Comparable) obj2;
                l.f(comparable, "a");
                l.f(comparable2, "b");
                return comparable.compareTo(comparable2);
            default:
                Comparable comparable3 = (Comparable) obj;
                Comparable comparable4 = (Comparable) obj2;
                l.f(comparable3, "a");
                l.f(comparable4, "b");
                return comparable4.compareTo(comparable3);
        }
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        switch (this.f14108n) {
            case 0:
                return f14107p;
            default:
                return f14106o;
        }
    }
}
