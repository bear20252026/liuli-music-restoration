package z2;

import G.C0182k;
import android.util.SparseBooleanArray;
import java.util.List;

/* renamed from: z2.k0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1897k0 implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f18112n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f18113o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f18114p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f18115q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f18116r;

    public /* synthetic */ RunnableC1897k0(int i5, int i6, Object obj, Object obj2, Object obj3) {
        this.f18112n = i6;
        this.f18114p = obj;
        this.f18113o = i5;
        this.f18115q = obj2;
        this.f18116r = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18112n) {
            case 0:
                C1903n0 c1903n0 = (C1903n0) this.f18114p;
                if (this.f18113o == c1903n0.f18134h) {
                    C1916u0 c1916u0 = (C1916u0) this.f18115q;
                    c1903n0.d(c1916u0, (I1.A) this.f18116r, c1903n0.c(c1916u0, false));
                    return;
                }
                return;
            default:
                L0 l02 = (L0) ((C0182k) this.f18114p).f2632q;
                int i5 = this.f18113o;
                List list = (List) this.f18115q;
                if (i5 == -1) {
                    l02.f17852g.f17759s.n0(list);
                } else {
                    l02.f17852g.f17759s.y(i5, list);
                }
                B0 b02 = l02.f17852g;
                new SparseBooleanArray().append(20, true);
                b02.p((C1912s0) this.f18116r);
                return;
        }
    }
}
