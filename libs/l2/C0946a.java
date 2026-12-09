package l2;

import Q1.B;
import Q1.C;
import Q1.D;
import java.math.BigInteger;
import x1.y;

/* renamed from: l2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0946a implements C {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0947b f11026a;

    public C0946a(C0947b c0947b) {
        this.f11026a = c0947b;
    }

    @Override // Q1.C
    public final boolean g() {
        return true;
    }

    @Override // Q1.C
    public final B j(long j5) {
        C0947b c0947b = this.f11026a;
        BigInteger valueOf = BigInteger.valueOf((c0947b.f11030q.f11062i * j5) / 1000000);
        long j6 = c0947b.f11029p;
        long j7 = c0947b.f11028o;
        D d5 = new D(j5, y.j((valueOf.multiply(BigInteger.valueOf(j6 - j7)).divide(BigInteger.valueOf(c0947b.f11032s)).longValue() + j7) - 30000, c0947b.f11028o, j6 - 1));
        return new B(d5, d5);
    }

    @Override // Q1.C
    public final long l() {
        return (this.f11026a.f11032s * 1000000) / r0.f11030q.f11062i;
    }
}
