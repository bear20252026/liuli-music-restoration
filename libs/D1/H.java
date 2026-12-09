package D1;

import java.util.List;
import z2.B0;
import z2.C1912s0;
import z2.h1;

/* loaded from: classes.dex */
public final /* synthetic */ class H implements x1.k, h1 {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f1338n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ List f1339o;

    public /* synthetic */ H(int i5, List list) {
        this.f1338n = i5;
        this.f1339o = list;
    }

    @Override // z2.h1
    public Object f(B0 b02, C1912s0 c1912s0, int i5) {
        switch (this.f1338n) {
            case 1:
                return b02.k(c1912s0, (c3.f0) this.f1339o);
            default:
                return b02.k(c1912s0, (c3.f0) this.f1339o);
        }
    }

    @Override // x1.k
    public void invoke(Object obj) {
        ((u1.V) obj).q(this.f1339o);
    }
}
