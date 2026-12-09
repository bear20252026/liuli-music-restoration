package n2;

import D1.G;
import Q1.C0439k;
import Q1.I;
import Q1.p;
import Q1.q;
import Q1.s;
import Q1.z;
import d.F;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import u1.C1529p;
import u1.C1530q;
import u1.M;
import u1.N;
import x1.r;
import x1.y;

/* renamed from: n2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1153h implements Q1.o {

    /* renamed from: a, reason: collision with root package name */
    public final m f12729a;

    /* renamed from: c, reason: collision with root package name */
    public final C1530q f12731c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f12732d;

    /* renamed from: g, reason: collision with root package name */
    public I f12735g;

    /* renamed from: h, reason: collision with root package name */
    public int f12736h;

    /* renamed from: i, reason: collision with root package name */
    public int f12737i;

    /* renamed from: j, reason: collision with root package name */
    public long[] f12738j;

    /* renamed from: k, reason: collision with root package name */
    public long f12739k;

    /* renamed from: b, reason: collision with root package name */
    public final F f12730b = new F(16);

    /* renamed from: f, reason: collision with root package name */
    public byte[] f12734f = y.f16725f;

    /* renamed from: e, reason: collision with root package name */
    public final r f12733e = new r();

    public C1153h(m mVar, C1530q c1530q) {
        this.f12729a = mVar;
        C1529p a5 = c1530q.a();
        a5.f15406m = M.i("application/x-media3-cues");
        a5.f15402i = c1530q.f15478n;
        a5.f15392G = mVar.m();
        this.f12731c = new C1530q(a5);
        this.f12732d = new ArrayList();
        this.f12737i = 0;
        this.f12738j = y.f16726g;
        this.f12739k = -9223372036854775807L;
    }

    @Override // Q1.o
    public final void a() {
        if (this.f12737i == 5) {
            return;
        }
        this.f12729a.a();
        this.f12737i = 5;
    }

    public final void c(C1152g c1152g) {
        x1.c.j(this.f12735g);
        byte[] bArr = c1152g.f12728o;
        int length = bArr.length;
        r rVar = this.f12733e;
        rVar.getClass();
        rVar.E(bArr, bArr.length);
        this.f12735g.c(rVar, length, 0);
        this.f12735g.b(c1152g.f12727n, 1, length, 0, null);
    }

    @Override // Q1.o
    public final void d(long j5, long j6) {
        int i5 = this.f12737i;
        x1.c.i((i5 == 0 || i5 == 5) ? false : true);
        this.f12739k = j6;
        if (this.f12737i == 2) {
            this.f12737i = 1;
        }
        if (this.f12737i == 4) {
            this.f12737i = 3;
        }
    }

    @Override // Q1.o
    public final boolean e(p pVar) {
        return true;
    }

    @Override // Q1.o
    public final int i(p pVar, s sVar) {
        int i5 = this.f12737i;
        x1.c.i((i5 == 0 || i5 == 5) ? false : true);
        if (this.f12737i == 1) {
            int r5 = ((C0439k) pVar).f6621p != -1 ? e4.l.r(((C0439k) pVar).f6621p) : 1024;
            if (r5 > this.f12734f.length) {
                this.f12734f = new byte[r5];
            }
            this.f12736h = 0;
            this.f12737i = 2;
        }
        int i6 = this.f12737i;
        ArrayList arrayList = this.f12732d;
        if (i6 == 2) {
            byte[] bArr = this.f12734f;
            if (bArr.length == this.f12736h) {
                this.f12734f = Arrays.copyOf(bArr, bArr.length + 1024);
            }
            byte[] bArr2 = this.f12734f;
            int i7 = this.f12736h;
            C0439k c0439k = (C0439k) pVar;
            int n5 = c0439k.n(bArr2, i7, bArr2.length - i7);
            if (n5 != -1) {
                this.f12736h += n5;
            }
            long j5 = c0439k.f6621p;
            if ((j5 != -1 && this.f12736h == j5) || n5 == -1) {
                try {
                    long j6 = this.f12739k;
                    this.f12729a.k(this.f12734f, 0, this.f12736h, j6 != -9223372036854775807L ? new l(j6, true) : l.f12744c, new G(17, this));
                    Collections.sort(arrayList);
                    this.f12738j = new long[arrayList.size()];
                    for (int i8 = 0; i8 < arrayList.size(); i8++) {
                        this.f12738j[i8] = ((C1152g) arrayList.get(i8)).f12727n;
                    }
                    this.f12734f = y.f16725f;
                    this.f12737i = 4;
                } catch (RuntimeException e5) {
                    throw N.a(e5, "SubtitleParser failed.");
                }
            }
        }
        if (this.f12737i == 3) {
            if (((C0439k) pVar).s(((C0439k) pVar).f6621p != -1 ? e4.l.r(((C0439k) pVar).f6621p) : 1024) == -1) {
                long j7 = this.f12739k;
                for (int e6 = j7 == -9223372036854775807L ? 0 : y.e(this.f12738j, j7, true); e6 < arrayList.size(); e6++) {
                    c((C1152g) arrayList.get(e6));
                }
                this.f12737i = 4;
            }
        }
        return this.f12737i == 4 ? -1 : 0;
    }

    @Override // Q1.o
    public final void m(q qVar) {
        x1.c.i(this.f12737i == 0);
        I z4 = qVar.z(0, 3);
        this.f12735g = z4;
        z4.d(this.f12731c);
        qVar.k();
        qVar.K(new z(-9223372036854775807L, new long[]{0}, new long[]{0}));
        this.f12737i = 1;
    }
}
