package J3;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class p implements Iterable, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f3416n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f3417o;

    public /* synthetic */ p(int i5, Object obj) {
        this.f3416n = i5;
        this.f3417o = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f3416n) {
            case 0:
                return ((k) this.f3417o).iterator();
            case 1:
                return new Y3.i((Y3.g) this.f3417o, 1);
            default:
                return new c((Iterator) ((B3.a) this.f3417o).a());
        }
    }
}
