package K1;

import B2.C0045i;
import G1.C0197b;
import android.net.Uri;
import c3.AbstractC0614r;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.UUID;
import u1.C1534v;
import u1.C1538z;

/* loaded from: classes.dex */
public final class H extends AbstractC0303i {

    /* renamed from: r, reason: collision with root package name */
    public static final u1.G f4355r;

    /* renamed from: k, reason: collision with root package name */
    public final AbstractC0295a[] f4356k;

    /* renamed from: l, reason: collision with root package name */
    public final u1.g0[] f4357l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f4358m;

    /* renamed from: n, reason: collision with root package name */
    public final C0045i f4359n;

    /* renamed from: o, reason: collision with root package name */
    public int f4360o;

    /* renamed from: p, reason: collision with root package name */
    public long[][] f4361p;

    /* renamed from: q, reason: collision with root package name */
    public C0197b f4362q;

    static {
        C1534v c1534v = new C1534v();
        F1.L l5 = new F1.L();
        Collections.emptyList();
        c3.f0 f0Var = c3.f0.f8859r;
        C1538z c1538z = new C1538z();
        u1.C c5 = u1.C.f14928d;
        x1.c.i(((Uri) l5.f2283e) == null || ((UUID) l5.f2282d) != null);
        f4355r = new u1.G("MergingMediaSource", c1534v.a(), null, c1538z.a(), u1.J.f15004J, c5);
    }

    public H(AbstractC0295a... abstractC0295aArr) {
        C0045i c0045i = new C0045i(8);
        this.f4356k = abstractC0295aArr;
        this.f4359n = c0045i;
        this.f4358m = new ArrayList(Arrays.asList(abstractC0295aArr));
        this.f4360o = -1;
        this.f4357l = new u1.g0[abstractC0295aArr.length];
        this.f4361p = new long[0];
        new HashMap();
        AbstractC0614r.e(8, "expectedKeys");
        new AbstractC0614r(7).b().e();
    }

    @Override // K1.AbstractC0295a
    public final boolean a(u1.G g5) {
        AbstractC0295a[] abstractC0295aArr = this.f4356k;
        return abstractC0295aArr.length > 0 && abstractC0295aArr[0].a(g5);
    }

    @Override // K1.AbstractC0295a
    public final InterfaceC0318y b(A a5, N1.e eVar, long j5) {
        AbstractC0295a[] abstractC0295aArr = this.f4356k;
        int length = abstractC0295aArr.length;
        InterfaceC0318y[] interfaceC0318yArr = new InterfaceC0318y[length];
        u1.g0[] g0VarArr = this.f4357l;
        int b5 = g0VarArr[0].b(a5.f4332a);
        for (int i5 = 0; i5 < length; i5++) {
            interfaceC0318yArr[i5] = abstractC0295aArr[i5].b(a5.a(g0VarArr[i5].m(b5)), eVar, j5 - this.f4361p[b5][i5]);
        }
        return new G(this.f4359n, this.f4361p[b5], interfaceC0318yArr);
    }

    @Override // K1.AbstractC0295a
    public final u1.G h() {
        AbstractC0295a[] abstractC0295aArr = this.f4356k;
        return abstractC0295aArr.length > 0 ? abstractC0295aArr[0].h() : f4355r;
    }

    @Override // K1.AbstractC0303i, K1.AbstractC0295a
    public final void j() {
        C0197b c0197b = this.f4362q;
        if (c0197b != null) {
            throw c0197b;
        }
        super.j();
    }

    @Override // K1.AbstractC0295a
    public final void l(A1.J j5) {
        this.f4567j = j5;
        this.f4566i = x1.y.l(null);
        int i5 = 0;
        while (true) {
            AbstractC0295a[] abstractC0295aArr = this.f4356k;
            if (i5 >= abstractC0295aArr.length) {
                return;
            }
            x(Integer.valueOf(i5), abstractC0295aArr[i5]);
            i5++;
        }
    }

    @Override // K1.AbstractC0295a
    public final void n(InterfaceC0318y interfaceC0318y) {
        G g5 = (G) interfaceC0318y;
        int i5 = 0;
        while (true) {
            AbstractC0295a[] abstractC0295aArr = this.f4356k;
            if (i5 >= abstractC0295aArr.length) {
                return;
            }
            AbstractC0295a abstractC0295a = abstractC0295aArr[i5];
            InterfaceC0318y interfaceC0318y2 = g5.f4346n[i5];
            if (interfaceC0318y2 instanceof g0) {
                interfaceC0318y2 = ((g0) interfaceC0318y2).f4554n;
            }
            abstractC0295a.n(interfaceC0318y2);
            i5++;
        }
    }

    @Override // K1.AbstractC0303i, K1.AbstractC0295a
    public final void p() {
        super.p();
        Arrays.fill(this.f4357l, (Object) null);
        this.f4360o = -1;
        this.f4362q = null;
        ArrayList arrayList = this.f4358m;
        arrayList.clear();
        Collections.addAll(arrayList, this.f4356k);
    }

    @Override // K1.AbstractC0295a
    public final void s(u1.G g5) {
        this.f4356k[0].s(g5);
    }

    @Override // K1.AbstractC0303i
    public final A t(Object obj, A a5) {
        if (((Integer) obj).intValue() == 0) {
            return a5;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.IOException, G1.b] */
    @Override // K1.AbstractC0303i
    public final void w(Object obj, AbstractC0295a abstractC0295a, u1.g0 g0Var) {
        Integer num = (Integer) obj;
        if (this.f4362q != null) {
            return;
        }
        if (this.f4360o == -1) {
            this.f4360o = g0Var.i();
        } else if (g0Var.i() != this.f4360o) {
            this.f4362q = new IOException();
            return;
        }
        int length = this.f4361p.length;
        u1.g0[] g0VarArr = this.f4357l;
        if (length == 0) {
            this.f4361p = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.f4360o, g0VarArr.length);
        }
        ArrayList arrayList = this.f4358m;
        arrayList.remove(abstractC0295a);
        g0VarArr[num.intValue()] = g0Var;
        if (arrayList.isEmpty()) {
            m(g0VarArr[0]);
        }
    }
}
