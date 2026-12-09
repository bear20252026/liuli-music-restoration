package J3;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class r implements k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3419a;

    /* renamed from: b, reason: collision with root package name */
    public final k f3420b;

    /* renamed from: c, reason: collision with root package name */
    public final B3.c f3421c;

    public /* synthetic */ r(k kVar, B3.c cVar, int i5) {
        this.f3419a = i5;
        this.f3420b = kVar;
        this.f3421c = cVar;
    }

    @Override // J3.k
    public final Iterator iterator() {
        switch (this.f3419a) {
            case 0:
                return new g(this);
            default:
                return new s(this);
        }
    }
}
