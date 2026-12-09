package K1;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import u1.C1513A;
import u1.C1515b;
import u1.C1534v;
import u1.C1537y;
import u1.C1538z;

/* loaded from: classes.dex */
public final class a0 extends u1.g0 {

    /* renamed from: j, reason: collision with root package name */
    public static final Object f4490j = new Object();

    /* renamed from: e, reason: collision with root package name */
    public final long f4491e;

    /* renamed from: f, reason: collision with root package name */
    public final long f4492f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f4493g;

    /* renamed from: h, reason: collision with root package name */
    public final u1.G f4494h;

    /* renamed from: i, reason: collision with root package name */
    public final C1513A f4495i;

    static {
        C1534v c1534v = new C1534v();
        F1.L l5 = new F1.L();
        List emptyList = Collections.emptyList();
        c3.f0 f0Var = c3.f0.f8859r;
        C1538z c1538z = new C1538z();
        u1.C c5 = u1.C.f14928d;
        Uri uri = Uri.EMPTY;
        x1.c.i(((Uri) l5.f2283e) == null || ((UUID) l5.f2282d) != null);
        if (uri != null) {
            new u1.B(uri, null, ((UUID) l5.f2282d) != null ? new C1537y(l5) : null, null, emptyList, null, f0Var, null, -9223372036854775807L);
        }
        c1534v.a();
        c1538z.a();
        u1.J j5 = u1.J.f15004J;
    }

    public a0(long j5, boolean z4, boolean z5, u1.G g5) {
        C1513A c1513a = z5 ? g5.f14965c : null;
        this.f4491e = j5;
        this.f4492f = j5;
        this.f4493g = z4;
        g5.getClass();
        this.f4494h = g5;
        this.f4495i = c1513a;
    }

    @Override // u1.g0
    public final int b(Object obj) {
        return f4490j.equals(obj) ? 0 : -1;
    }

    @Override // u1.g0
    public final u1.d0 g(int i5, u1.d0 d0Var, boolean z4) {
        x1.c.f(i5, 1);
        Object obj = z4 ? f4490j : null;
        d0Var.getClass();
        d0Var.j(null, obj, 0, this.f4491e, 0L, C1515b.f15146g, false);
        return d0Var;
    }

    @Override // u1.g0
    public final int i() {
        return 1;
    }

    @Override // u1.g0
    public final Object m(int i5) {
        x1.c.f(i5, 1);
        return f4490j;
    }

    @Override // u1.g0
    public final u1.f0 n(int i5, u1.f0 f0Var, long j5) {
        x1.c.f(i5, 1);
        f0Var.b(u1.f0.f15196q, this.f4494h, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f4493g, false, this.f4495i, 0L, this.f4492f, 0, 0, 0L);
        return f0Var;
    }

    @Override // u1.g0
    public final int p() {
        return 1;
    }
}
