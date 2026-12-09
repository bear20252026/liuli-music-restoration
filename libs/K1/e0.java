package K1;

import A1.InterfaceC0006g;
import B2.C0045i;
import G.C0182k;
import android.net.Uri;
import c3.AbstractC0582K;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import u1.C1513A;
import u1.C1529p;
import u1.C1530q;
import u1.C1534v;
import u1.C1535w;
import u1.C1537y;
import u1.C1538z;

/* loaded from: classes.dex */
public final class e0 extends AbstractC0295a {

    /* renamed from: h, reason: collision with root package name */
    public final A1.o f4530h;

    /* renamed from: i, reason: collision with root package name */
    public final InterfaceC0006g f4531i;

    /* renamed from: j, reason: collision with root package name */
    public final C1530q f4532j;

    /* renamed from: l, reason: collision with root package name */
    public final C0045i f4534l;

    /* renamed from: n, reason: collision with root package name */
    public final a0 f4536n;

    /* renamed from: o, reason: collision with root package name */
    public final u1.G f4537o;

    /* renamed from: p, reason: collision with root package name */
    public A1.J f4538p;

    /* renamed from: k, reason: collision with root package name */
    public final long f4533k = -9223372036854775807L;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f4535m = true;

    /* JADX WARN: Type inference failed for: r7v5, types: [u1.w, u1.x] */
    public e0(u1.F f5, InterfaceC0006g interfaceC0006g, C0045i c0045i) {
        C1538z c1538z;
        u1.B b5;
        this.f4531i = interfaceC0006g;
        this.f4534l = c0045i;
        boolean z4 = true;
        C1534v c1534v = new C1534v();
        F1.L l5 = new F1.L();
        List emptyList = Collections.emptyList();
        c3.f0 f0Var = c3.f0.f8859r;
        C1538z c1538z2 = new C1538z();
        u1.C c5 = u1.C.f14928d;
        Uri uri = Uri.EMPTY;
        String uri2 = f5.f14949a.toString();
        uri2.getClass();
        AbstractC0582K k5 = AbstractC0582K.k(AbstractC0582K.p(f5));
        if (((Uri) l5.f2283e) != null && ((UUID) l5.f2282d) == null) {
            z4 = false;
        }
        x1.c.i(z4);
        if (uri != null) {
            c1538z = c1538z2;
            b5 = new u1.B(uri, null, ((UUID) l5.f2282d) != null ? new C1537y(l5) : null, null, emptyList, null, k5, null, -9223372036854775807L);
        } else {
            c1538z = c1538z2;
            b5 = null;
        }
        u1.G g5 = new u1.G(uri2, new C1535w(c1534v), b5, new C1513A(c1538z), u1.J.f15004J, c5);
        this.f4537o = g5;
        C1529p c1529p = new C1529p();
        String str = f5.f14950b;
        c1529p.f15406m = u1.M.i(str == null ? "text/x-unknown" : str);
        c1529p.f15397d = f5.f14951c;
        c1529p.f15398e = f5.f14952d;
        c1529p.f15399f = f5.f14953e;
        c1529p.f15395b = f5.f14954f;
        String str2 = f5.f14955g;
        c1529p.f15394a = str2 == null ? null : str2;
        this.f4532j = new C1530q(c1529p);
        Map emptyMap = Collections.emptyMap();
        Uri uri3 = f5.f14949a;
        x1.c.k(uri3, "The uri must be set.");
        this.f4530h = new A1.o(uri3, 0L, 1, null, emptyMap, 0L, -1L, null, 1, null);
        this.f4536n = new a0(-9223372036854775807L, true, false, g5);
    }

    @Override // K1.AbstractC0295a
    public final InterfaceC0318y b(A a5, N1.e eVar, long j5) {
        A1.J j6 = this.f4538p;
        C0182k c0182k = new C0182k((CopyOnWriteArrayList) this.f4485c.f2632q, 0, a5);
        return new d0(this.f4530h, this.f4531i, j6, this.f4532j, this.f4533k, this.f4534l, c0182k, this.f4535m);
    }

    @Override // K1.AbstractC0295a
    public final u1.G h() {
        return this.f4537o;
    }

    @Override // K1.AbstractC0295a
    public final void j() {
    }

    @Override // K1.AbstractC0295a
    public final void l(A1.J j5) {
        this.f4538p = j5;
        m(this.f4536n);
    }

    @Override // K1.AbstractC0295a
    public final void n(InterfaceC0318y interfaceC0318y) {
        N1.n nVar = ((d0) interfaceC0318y).f4525v;
        N1.j jVar = nVar.f5958b;
        if (jVar != null) {
            jVar.a(true);
        }
        nVar.f5957a.shutdown();
    }

    @Override // K1.AbstractC0295a
    public final void p() {
    }
}
