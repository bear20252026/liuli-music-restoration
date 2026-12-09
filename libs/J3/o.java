package J3;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class o implements k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3414a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3415b;

    public /* synthetic */ o(int i5, Object obj) {
        this.f3414a = i5;
        this.f3415b = obj;
    }

    @Override // J3.k
    public final Iterator iterator() {
        switch (this.f3414a) {
            case 0:
                return (Iterator) this.f3415b;
            default:
                return ((Iterable) this.f3415b).iterator();
        }
    }
}
