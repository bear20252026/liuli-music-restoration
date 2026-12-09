package W1;

import K1.i0;
import Q1.C0431c;
import Q1.I;
import f1.AbstractC0703a;
import u1.C1529p;
import u1.M;
import x1.r;
import y1.g;

/* loaded from: classes.dex */
public final class e extends d {

    /* renamed from: b, reason: collision with root package name */
    public final r f7655b;

    /* renamed from: c, reason: collision with root package name */
    public final r f7656c;

    /* renamed from: d, reason: collision with root package name */
    public int f7657d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f7658e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f7659f;

    /* renamed from: g, reason: collision with root package name */
    public int f7660g;

    public e(I i5) {
        super(i5);
        this.f7655b = new r(g.f17262a);
        this.f7656c = new r(4);
    }

    public final boolean b1(r rVar) {
        int u4 = rVar.u();
        int i5 = (u4 >> 4) & 15;
        int i6 = u4 & 15;
        if (i6 != 7) {
            throw new i0(AbstractC0703a.g("Video format not supported: ", i6));
        }
        this.f7660g = i5;
        return i5 != 5;
    }

    public final boolean c1(long j5, r rVar) {
        int u4 = rVar.u();
        byte[] bArr = rVar.f16706a;
        int i5 = rVar.f16707b;
        int i6 = i5 + 1;
        rVar.f16707b = i6;
        int i7 = ((bArr[i5] & 255) << 24) >> 8;
        rVar.f16707b = i5 + 2;
        int i8 = ((bArr[i6] & 255) << 8) | i7;
        rVar.f16707b = i5 + 3;
        long j6 = (((bArr[r5] & 255) | i8) * 1000) + j5;
        I i9 = (I) this.f7654a;
        if (u4 == 0 && !this.f7658e) {
            byte[] bArr2 = new byte[rVar.a()];
            r rVar2 = new r(bArr2);
            rVar.e(bArr2, 0, rVar.a());
            C0431c a5 = C0431c.a(rVar2);
            this.f7657d = a5.f6576b;
            C1529p c1529p = new C1529p();
            c1529p.f15406m = M.i("video/avc");
            c1529p.f15402i = a5.f6586l;
            c1529p.f15412s = a5.f6577c;
            c1529p.f15413t = a5.f6578d;
            c1529p.f15416w = a5.f6585k;
            c1529p.f15409p = a5.f6575a;
            i9.d(c1529p.a());
            this.f7658e = true;
            return false;
        }
        if (u4 != 1 || !this.f7658e) {
            return false;
        }
        int i10 = this.f7660g == 1 ? 1 : 0;
        if (!this.f7659f && i10 == 0) {
            return false;
        }
        r rVar3 = this.f7656c;
        byte[] bArr3 = rVar3.f16706a;
        bArr3[0] = 0;
        bArr3[1] = 0;
        bArr3[2] = 0;
        int i11 = 4 - this.f7657d;
        int i12 = 0;
        while (rVar.a() > 0) {
            rVar.e(rVar3.f16706a, i11, this.f7657d);
            rVar3.G(0);
            int y2 = rVar3.y();
            r rVar4 = this.f7655b;
            rVar4.G(0);
            i9.c(rVar4, 4, 0);
            i9.c(rVar, y2, 0);
            i12 = i12 + 4 + y2;
        }
        ((I) this.f7654a).b(j6, i10, i12, 0, null);
        this.f7659f = true;
        return true;
    }
}
