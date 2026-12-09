package w;

import f1.AbstractC0703a;
import java.util.List;
import w0.AbstractC1623Q;
import w0.AbstractC1624S;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final int f15935a;

    /* renamed from: b, reason: collision with root package name */
    public final List f15936b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f15937c;

    /* renamed from: d, reason: collision with root package name */
    public final Z.e f15938d;

    /* renamed from: e, reason: collision with root package name */
    public final Z.f f15939e;

    /* renamed from: f, reason: collision with root package name */
    public final T0.k f15940f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f15941g;

    /* renamed from: h, reason: collision with root package name */
    public final int f15942h;

    /* renamed from: i, reason: collision with root package name */
    public final long f15943i;

    /* renamed from: j, reason: collision with root package name */
    public final Object f15944j;

    /* renamed from: k, reason: collision with root package name */
    public final Object f15945k;

    /* renamed from: l, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.layout.a f15946l;

    /* renamed from: m, reason: collision with root package name */
    public int f15947m;

    /* renamed from: n, reason: collision with root package name */
    public final int f15948n;

    /* renamed from: o, reason: collision with root package name */
    public final int f15949o;

    /* renamed from: p, reason: collision with root package name */
    public final int f15950p;

    /* renamed from: q, reason: collision with root package name */
    public int f15951q = Integer.MIN_VALUE;

    /* renamed from: r, reason: collision with root package name */
    public final int[] f15952r;

    public q(int i5, List list, boolean z4, Z.e eVar, Z.f fVar, T0.k kVar, boolean z5, int i6, int i7, int i8, long j5, Object obj, Object obj2, androidx.compose.foundation.lazy.layout.a aVar, long j6) {
        this.f15935a = i5;
        this.f15936b = list;
        this.f15937c = z4;
        this.f15938d = eVar;
        this.f15939e = fVar;
        this.f15940f = kVar;
        this.f15941g = z5;
        this.f15942h = i8;
        this.f15943i = j5;
        this.f15944j = obj;
        this.f15945k = obj2;
        this.f15946l = aVar;
        int size = list.size();
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC1624S abstractC1624S = (AbstractC1624S) list.get(i11);
            boolean z6 = this.f15937c;
            i9 += z6 ? abstractC1624S.f16035o : abstractC1624S.f16034n;
            i10 = Math.max(i10, !z6 ? abstractC1624S.f16035o : abstractC1624S.f16034n);
        }
        this.f15948n = i9;
        int i12 = i9 + this.f15942h;
        this.f15949o = i12 >= 0 ? i12 : 0;
        this.f15950p = i10;
        this.f15952r = new int[this.f15936b.size() * 2];
    }

    public final long a(int i5) {
        int i6 = i5 * 2;
        int[] iArr = this.f15952r;
        return m4.l.a(iArr[i6], iArr[i6 + 1]);
    }

    public final void b(AbstractC1623Q abstractC1623Q) {
        if (this.f15951q == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("position() should be called first".toString());
        }
        List list = this.f15936b;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            AbstractC1624S abstractC1624S = (AbstractC1624S) list.get(i5);
            boolean z4 = this.f15937c;
            if (z4) {
                int i6 = abstractC1624S.f16035o;
            } else {
                int i7 = abstractC1624S.f16034n;
            }
            long a5 = a(i5);
            AbstractC0703a.p(this.f15946l.f8369a.e(this.f15944j));
            if (this.f15941g) {
                a5 = m4.l.a(z4 ? (int) (a5 >> 32) : (this.f15951q - ((int) (a5 >> 32))) - (z4 ? abstractC1624S.f16035o : abstractC1624S.f16034n), z4 ? (this.f15951q - ((int) (a5 & 4294967295L))) - (z4 ? abstractC1624S.f16035o : abstractC1624S.f16034n) : (int) (a5 & 4294967295L));
            }
            long c5 = T0.h.c(a5, this.f15943i);
            if (z4) {
                AbstractC1623Q.j(abstractC1623Q, abstractC1624S, c5);
            } else {
                AbstractC1623Q.h(abstractC1623Q, abstractC1624S, c5);
            }
        }
    }

    public final void c(int i5, int i6, int i7) {
        int i8;
        this.f15947m = i5;
        boolean z4 = this.f15937c;
        this.f15951q = z4 ? i7 : i6;
        List list = this.f15936b;
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            AbstractC1624S abstractC1624S = (AbstractC1624S) list.get(i9);
            int i10 = i9 * 2;
            int[] iArr = this.f15952r;
            if (z4) {
                Z.e eVar = this.f15938d;
                if (eVar == null) {
                    throw new IllegalArgumentException("null horizontalAlignment when isVertical == true".toString());
                }
                iArr[i10] = eVar.a(abstractC1624S.f16034n, i6, this.f15940f);
                iArr[i10 + 1] = i5;
                i8 = abstractC1624S.f16035o;
            } else {
                iArr[i10] = i5;
                int i11 = i10 + 1;
                Z.f fVar = this.f15939e;
                if (fVar == null) {
                    throw new IllegalArgumentException("null verticalAlignment when isVertical == false".toString());
                }
                iArr[i11] = fVar.a(abstractC1624S.f16035o, i7);
                i8 = abstractC1624S.f16034n;
            }
            i5 += i8;
        }
    }
}
