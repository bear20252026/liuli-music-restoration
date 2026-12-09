package n2;

import Q1.H;
import Q1.I;
import d.F;
import java.io.EOFException;
import u1.C1529p;
import u1.C1530q;
import u1.InterfaceC1523j;
import u1.M;
import x1.r;
import x1.y;

/* loaded from: classes.dex */
public final class o implements I {

    /* renamed from: a, reason: collision with root package name */
    public final I f12750a;

    /* renamed from: b, reason: collision with root package name */
    public final k f12751b;

    /* renamed from: h, reason: collision with root package name */
    public m f12757h;

    /* renamed from: i, reason: collision with root package name */
    public C1530q f12758i;

    /* renamed from: c, reason: collision with root package name */
    public final F f12752c = new F(16);

    /* renamed from: e, reason: collision with root package name */
    public int f12754e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f12755f = 0;

    /* renamed from: g, reason: collision with root package name */
    public byte[] f12756g = y.f16725f;

    /* renamed from: d, reason: collision with root package name */
    public final r f12753d = new r();

    public o(I i5, k kVar) {
        this.f12750a = i5;
        this.f12751b = kVar;
    }

    @Override // Q1.I
    public final int a(InterfaceC1523j interfaceC1523j, int i5, boolean z4) {
        if (this.f12757h == null) {
            return this.f12750a.a(interfaceC1523j, i5, z4);
        }
        e(i5);
        int n5 = interfaceC1523j.n(this.f12756g, this.f12755f, i5);
        if (n5 != -1) {
            this.f12755f += n5;
            return n5;
        }
        if (z4) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // Q1.I
    public final void b(long j5, int i5, int i6, int i7, H h5) {
        if (this.f12757h == null) {
            this.f12750a.b(j5, i5, i6, i7, h5);
            return;
        }
        x1.c.c("DRM on subtitles is not supported", h5 == null);
        int i8 = (this.f12755f - i7) - i6;
        this.f12757h.k(this.f12756g, i8, i6, l.f12744c, new E1.e(this, j5, i5));
        int i9 = i8 + i6;
        this.f12754e = i9;
        if (i9 == this.f12755f) {
            this.f12754e = 0;
            this.f12755f = 0;
        }
    }

    @Override // Q1.I
    public final void c(r rVar, int i5, int i6) {
        if (this.f12757h == null) {
            this.f12750a.c(rVar, i5, i6);
            return;
        }
        e(i5);
        rVar.e(this.f12756g, this.f12755f, i5);
        this.f12755f += i5;
    }

    @Override // Q1.I
    public final void d(C1530q c1530q) {
        c1530q.f15478n.getClass();
        String str = c1530q.f15478n;
        x1.c.d(M.e(str) == 3);
        boolean equals = c1530q.equals(this.f12758i);
        k kVar = this.f12751b;
        if (!equals) {
            this.f12758i = c1530q;
            this.f12757h = kVar.f(c1530q) ? kVar.g(c1530q) : null;
        }
        m mVar = this.f12757h;
        I i5 = this.f12750a;
        if (mVar == null) {
            i5.d(c1530q);
            return;
        }
        C1529p a5 = c1530q.a();
        a5.f15406m = M.i("application/x-media3-cues");
        a5.f15402i = str;
        a5.f15411r = Long.MAX_VALUE;
        a5.f15392G = kVar.a(c1530q);
        i5.d(new C1530q(a5));
    }

    public final void e(int i5) {
        int length = this.f12756g.length;
        int i6 = this.f12755f;
        if (length - i6 >= i5) {
            return;
        }
        int i7 = i6 - this.f12754e;
        int max = Math.max(i7 * 2, i5 + i7);
        byte[] bArr = this.f12756g;
        byte[] bArr2 = max <= bArr.length ? bArr : new byte[max];
        System.arraycopy(bArr, this.f12754e, bArr2, 0, i7);
        this.f12754e = 0;
        this.f12755f = i7;
        this.f12756g = bArr2;
    }
}
