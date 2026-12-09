package M1;

import D1.AbstractC0120e;
import u1.h0;

/* loaded from: classes.dex */
public final class f extends n implements Comparable {

    /* renamed from: r, reason: collision with root package name */
    public final int f5312r;

    /* renamed from: s, reason: collision with root package name */
    public final int f5313s;

    public f(int i5, h0 h0Var, int i6, i iVar, int i7) {
        super(i5, h0Var, i6);
        this.f5312r = AbstractC0120e.p(i7, iVar.f5360t0) ? 1 : 0;
        this.f5313s = this.f5378q.b();
    }

    @Override // M1.n
    public final int a() {
        return this.f5312r;
    }

    @Override // M1.n
    public final /* bridge */ /* synthetic */ boolean b(n nVar) {
        return false;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f5313s, ((f) obj).f5313s);
    }
}
