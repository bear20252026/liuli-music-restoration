package y;

import java.util.List;
import w0.AbstractC1624S;

/* renamed from: y.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1745j {

    /* renamed from: a, reason: collision with root package name */
    public final int f16874a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16875b;

    /* renamed from: c, reason: collision with root package name */
    public final List f16876c;

    /* renamed from: d, reason: collision with root package name */
    public final long f16877d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f16878e;

    /* renamed from: f, reason: collision with root package name */
    public final Z.e f16879f;

    /* renamed from: g, reason: collision with root package name */
    public final Z.f f16880g;

    /* renamed from: h, reason: collision with root package name */
    public final T0.k f16881h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f16882i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f16883j;

    /* renamed from: k, reason: collision with root package name */
    public final int f16884k;

    /* renamed from: l, reason: collision with root package name */
    public final int[] f16885l;

    /* renamed from: m, reason: collision with root package name */
    public int f16886m;

    /* renamed from: n, reason: collision with root package name */
    public int f16887n;

    public C1745j(int i5, int i6, List list, long j5, Object obj, Z.f fVar, T0.k kVar, boolean z4) {
        Z.e eVar = Z.b.f7905A;
        this.f16874a = i5;
        this.f16875b = i6;
        this.f16876c = list;
        this.f16877d = j5;
        this.f16878e = obj;
        this.f16879f = eVar;
        this.f16880g = fVar;
        this.f16881h = kVar;
        this.f16882i = z4;
        this.f16883j = false;
        int size = list.size();
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            AbstractC1624S abstractC1624S = (AbstractC1624S) list.get(i8);
            i7 = Math.max(i7, !this.f16883j ? abstractC1624S.f16035o : abstractC1624S.f16034n);
        }
        this.f16884k = i7;
        this.f16885l = new int[this.f16876c.size() * 2];
        this.f16887n = Integer.MIN_VALUE;
    }

    public final void a(int i5) {
        this.f16886m += i5;
        int[] iArr = this.f16885l;
        int length = iArr.length;
        for (int i6 = 0; i6 < length; i6++) {
            boolean z4 = this.f16883j;
            if ((z4 && i6 % 2 == 1) || (!z4 && i6 % 2 == 0)) {
                iArr[i6] = iArr[i6] + i5;
            }
        }
    }

    public final void b(int i5, int i6, int i7) {
        int i8;
        this.f16886m = i5;
        boolean z4 = this.f16883j;
        this.f16887n = z4 ? i7 : i6;
        List list = this.f16876c;
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            AbstractC1624S abstractC1624S = (AbstractC1624S) list.get(i9);
            int i10 = i9 * 2;
            int[] iArr = this.f16885l;
            if (z4) {
                Z.e eVar = this.f16879f;
                if (eVar == null) {
                    throw new IllegalArgumentException("null horizontalAlignment".toString());
                }
                iArr[i10] = eVar.a(abstractC1624S.f16034n, i6, this.f16881h);
                iArr[i10 + 1] = i5;
                i8 = abstractC1624S.f16035o;
            } else {
                iArr[i10] = i5;
                int i11 = i10 + 1;
                Z.f fVar = this.f16880g;
                if (fVar == null) {
                    throw new IllegalArgumentException("null verticalAlignment".toString());
                }
                iArr[i11] = fVar.a(abstractC1624S.f16035o, i7);
                i8 = abstractC1624S.f16034n;
            }
            i5 += i8;
        }
    }
}
