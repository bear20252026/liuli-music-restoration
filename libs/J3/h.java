package J3;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class h implements k {

    /* renamed from: a, reason: collision with root package name */
    public final k f3401a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f3402b;

    /* renamed from: c, reason: collision with root package name */
    public final B3.c f3403c;

    public h(k kVar, boolean z4, B3.c cVar) {
        this.f3401a = kVar;
        this.f3402b = z4;
        this.f3403c = cVar;
    }

    @Override // J3.k
    public final Iterator iterator() {
        return new g(this);
    }
}
