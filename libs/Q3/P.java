package Q3;

import p3.AbstractC1306n;
import q3.C1362b;
import s3.C1494j;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class P implements J {

    /* renamed from: a, reason: collision with root package name */
    public final long f6798a;

    /* renamed from: b, reason: collision with root package name */
    public final long f6799b;

    public P(long j5, long j6) {
        this.f6798a = j5;
        this.f6799b = j6;
        if (j5 < 0) {
            throw new IllegalArgumentException(("stopTimeout(" + j5 + " ms) cannot be negative").toString());
        }
        if (j6 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("replayExpiration(" + j6 + " ms) cannot be negative").toString());
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [Q3.O, u3.i] */
    @Override // Q3.J
    public final InterfaceC0444e a(R3.D d5) {
        N n5 = new N(this, null);
        int i5 = AbstractC0455p.f6860a;
        return AbstractC0448i.f(new C0452m(new R3.n(n5, d5, C1494j.f14697n, -2, P3.a.f6448n), new AbstractC1548i(2, null)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof P) {
            P p4 = (P) obj;
            if (this.f6798a == p4.f6798a && this.f6799b == p4.f6799b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f6799b) + (Long.hashCode(this.f6798a) * 31);
    }

    public final String toString() {
        C1362b c1362b = new C1362b(2);
        long j5 = this.f6798a;
        if (j5 > 0) {
            c1362b.add("stopTimeout=" + j5 + "ms");
        }
        long j6 = this.f6799b;
        if (j6 < Long.MAX_VALUE) {
            c1362b.add("replayExpiration=" + j6 + "ms");
        }
        return B1.s.k(new StringBuilder("SharingStarted.WhileSubscribed("), AbstractC1306n.s0(e4.l.q(c1362b), null, null, null, null, 63), ')');
    }
}
