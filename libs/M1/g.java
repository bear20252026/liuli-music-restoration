package M1;

import D1.AbstractC0120e;
import c3.AbstractC0572A;
import u1.C1530q;

/* loaded from: classes.dex */
public final class g implements Comparable {

    /* renamed from: n, reason: collision with root package name */
    public final boolean f5314n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f5315o;

    public g(C1530q c1530q, int i5) {
        this.f5314n = (c1530q.f15469e & 1) != 0;
        this.f5315o = AbstractC0120e.p(i5, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        g gVar = (g) obj;
        return AbstractC0572A.f8790a.c(this.f5315o, gVar.f5315o).c(this.f5314n, gVar.f5314n).e();
    }
}
