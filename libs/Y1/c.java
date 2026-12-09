package Y1;

import F1.Q;
import Q1.B;
import Q1.C;
import Q1.D;
import Q1.v;

/* loaded from: classes.dex */
public final class c extends v {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C f7846b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q f7847c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Q q5, C c5, C c6) {
        super(c5);
        this.f7847c = q5;
        this.f7846b = c6;
    }

    @Override // Q1.v, Q1.C
    public final B j(long j5) {
        B j6 = this.f7846b.j(j5);
        D d5 = j6.f6519a;
        long j7 = d5.f6522a;
        long j8 = d5.f6523b;
        long j9 = this.f7847c.f2306n;
        D d6 = new D(j7, j8 + j9);
        D d7 = j6.f6520b;
        return new B(d6, new D(d7.f6522a, d7.f6523b + j9));
    }
}
