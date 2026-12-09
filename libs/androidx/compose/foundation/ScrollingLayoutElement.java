package androidx.compose.foundation;

import C3.l;
import Z.n;
import f1.AbstractC0703a;
import q.H0;
import q.I0;
import y0.Q;

/* loaded from: classes.dex */
public final class ScrollingLayoutElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final H0 f8288b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f8289c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f8290d = true;

    public ScrollingLayoutElement(H0 h02, boolean z4) {
        this.f8288b = h02;
        this.f8289c = z4;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ScrollingLayoutElement)) {
            return false;
        }
        ScrollingLayoutElement scrollingLayoutElement = (ScrollingLayoutElement) obj;
        return l.a(this.f8288b, scrollingLayoutElement.f8288b) && this.f8289c == scrollingLayoutElement.f8289c && this.f8290d == scrollingLayoutElement.f8290d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f8290d) + AbstractC0703a.d(this.f8288b.hashCode() * 31, 31, this.f8289c);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [q.I0, Z.n] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f13703A = this.f8288b;
        nVar.f13704B = this.f8289c;
        nVar.f13705C = this.f8290d;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        I0 i02 = (I0) nVar;
        i02.f13703A = this.f8288b;
        i02.f13704B = this.f8289c;
        i02.f13705C = this.f8290d;
    }
}
