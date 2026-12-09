package M1;

import D1.AbstractC0120e;
import c3.AbstractC0572A;
import c3.AbstractC0582K;
import c3.c0;
import c3.m0;
import java.util.Comparator;
import u1.h0;

/* loaded from: classes.dex */
public final class l extends n implements Comparable {

    /* renamed from: r, reason: collision with root package name */
    public final int f5366r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f5367s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f5368t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f5369u;

    /* renamed from: v, reason: collision with root package name */
    public final int f5370v;

    /* renamed from: w, reason: collision with root package name */
    public final int f5371w;

    /* renamed from: x, reason: collision with root package name */
    public final int f5372x;

    /* renamed from: y, reason: collision with root package name */
    public final int f5373y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f5374z;

    public l(int i5, h0 h0Var, int i6, i iVar, int i7, String str) {
        super(i5, h0Var, i6);
        int i8;
        int i9 = 0;
        this.f5367s = AbstractC0120e.p(i7, false);
        int i10 = this.f5378q.f15469e & (~iVar.f15367v);
        this.f5368t = (i10 & 1) != 0;
        this.f5369u = (i10 & 2) != 0;
        AbstractC0582K abstractC0582K = iVar.f15365t;
        AbstractC0582K p4 = abstractC0582K.isEmpty() ? AbstractC0582K.p("") : abstractC0582K;
        int i11 = 0;
        while (true) {
            if (i11 >= p4.size()) {
                i11 = Integer.MAX_VALUE;
                i8 = 0;
                break;
            } else {
                i8 = p.d(this.f5378q, (String) p4.get(i11), iVar.f15368w);
                if (i8 > 0) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        this.f5370v = i11;
        this.f5371w = i8;
        int b5 = p.b(this.f5378q.f15470f, iVar.f15366u);
        this.f5372x = b5;
        this.f5374z = (this.f5378q.f15470f & 1088) != 0;
        int d5 = p.d(this.f5378q, str, p.g(str) == null);
        this.f5373y = d5;
        boolean z4 = i8 > 0 || (abstractC0582K.isEmpty() && b5 > 0) || this.f5368t || (this.f5369u && d5 > 0);
        if (AbstractC0120e.p(i7, iVar.f5360t0) && z4) {
            i9 = 1;
        }
        this.f5366r = i9;
    }

    @Override // M1.n
    public final int a() {
        return this.f5366r;
    }

    @Override // M1.n
    public final /* bridge */ /* synthetic */ boolean b(n nVar) {
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(l lVar) {
        AbstractC0572A c5 = AbstractC0572A.f8790a.c(this.f5367s, lVar.f5367s);
        Integer valueOf = Integer.valueOf(this.f5370v);
        Integer valueOf2 = Integer.valueOf(lVar.f5370v);
        Comparator comparator = c0.f8845n;
        comparator.getClass();
        m0 m0Var = m0.f8894n;
        AbstractC0572A b5 = c5.b(valueOf, valueOf2, m0Var);
        int i5 = this.f5371w;
        AbstractC0572A a5 = b5.a(i5, lVar.f5371w);
        int i6 = this.f5372x;
        AbstractC0572A c6 = a5.a(i6, lVar.f5372x).c(this.f5368t, lVar.f5368t);
        Boolean valueOf3 = Boolean.valueOf(this.f5369u);
        Boolean valueOf4 = Boolean.valueOf(lVar.f5369u);
        if (i5 != 0) {
            comparator = m0Var;
        }
        AbstractC0572A a6 = c6.b(valueOf3, valueOf4, comparator).a(this.f5373y, lVar.f5373y);
        if (i6 == 0) {
            a6 = a6.d(this.f5374z, lVar.f5374z);
        }
        return a6.e();
    }
}
