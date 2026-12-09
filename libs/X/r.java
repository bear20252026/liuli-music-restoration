package X;

import e0.AbstractC0661d;
import java.util.Collection;
import java.util.List;
import w.C1594a;
import x.AbstractC1688I;
import x.C1685F;
import x.C1687H;
import x.C1696Q;

/* loaded from: classes.dex */
public final class r extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f7764o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f7765p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f7766q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(int i5, int i6, Object obj) {
        super(1);
        this.f7764o = i6;
        this.f7766q = obj;
        this.f7765p = i5;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f7764o) {
            case 0:
                return Boolean.valueOf(((List) obj).addAll(this.f7765p, (Collection) this.f7766q));
            case 1:
                Boolean C4 = AbstractC0661d.C((e0.s) obj, this.f7765p);
                ((C3.w) this.f7766q).f1301n = C4;
                return Boolean.valueOf(C4 != null ? C4.booleanValue() : false);
            default:
                C1685F c1685f = (C1685F) obj;
                C1594a c1594a = ((w.x) this.f7766q).f15970a;
                AbstractC0472g c5 = t.c();
                t.f(c5, t.d(c5), c5 != null ? c5.f() : null);
                for (int i5 = 0; i5 < c1594a.f15828a; i5++) {
                    int i6 = this.f7765p + i5;
                    c1685f.getClass();
                    long j5 = AbstractC1688I.f16541a;
                    C1687H c1687h = c1685f.f16536b;
                    B2.C c6 = c1687h.f16540d;
                    if (c6 != null) {
                        c1685f.f16535a.add(new C1696Q(c6, i6, j5, c1687h.f16539c));
                    }
                }
                return o3.z.f13166a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(int i5, Collection collection) {
        super(1);
        this.f7764o = 0;
        this.f7765p = i5;
        this.f7766q = collection;
    }
}
