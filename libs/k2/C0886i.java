package k2;

import Q1.I;
import x1.y;

/* renamed from: k2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0886i {

    /* renamed from: a, reason: collision with root package name */
    public final I f10564a;

    /* renamed from: d, reason: collision with root package name */
    public t f10567d;

    /* renamed from: e, reason: collision with root package name */
    public C0884g f10568e;

    /* renamed from: f, reason: collision with root package name */
    public int f10569f;

    /* renamed from: g, reason: collision with root package name */
    public int f10570g;

    /* renamed from: h, reason: collision with root package name */
    public int f10571h;

    /* renamed from: i, reason: collision with root package name */
    public int f10572i;

    /* renamed from: l, reason: collision with root package name */
    public boolean f10575l;

    /* renamed from: b, reason: collision with root package name */
    public final s f10565b = new s();

    /* renamed from: c, reason: collision with root package name */
    public final x1.r f10566c = new x1.r();

    /* renamed from: j, reason: collision with root package name */
    public final x1.r f10573j = new x1.r(1);

    /* renamed from: k, reason: collision with root package name */
    public final x1.r f10574k = new x1.r();

    public C0886i(I i5, t tVar, C0884g c0884g) {
        this.f10564a = i5;
        this.f10567d = tVar;
        this.f10568e = c0884g;
        this.f10567d = tVar;
        this.f10568e = c0884g;
        i5.d(tVar.f10685a.f10657f);
        d();
    }

    public final r a() {
        if (!this.f10575l) {
            return null;
        }
        s sVar = this.f10565b;
        C0884g c0884g = sVar.f10668a;
        int i5 = y.f16720a;
        int i6 = c0884g.f10557a;
        r rVar = sVar.f10680m;
        if (rVar == null) {
            r[] rVarArr = this.f10567d.f10685a.f10662k;
            rVar = rVarArr == null ? null : rVarArr[i6];
        }
        if (rVar == null || !rVar.f10663a) {
            return null;
        }
        return rVar;
    }

    public final boolean b() {
        this.f10569f++;
        if (!this.f10575l) {
            return false;
        }
        int i5 = this.f10570g + 1;
        this.f10570g = i5;
        int[] iArr = this.f10565b.f10674g;
        int i6 = this.f10571h;
        if (i5 != iArr[i6]) {
            return true;
        }
        this.f10571h = i6 + 1;
        this.f10570g = 0;
        return false;
    }

    public final int c(int i5, int i6) {
        x1.r rVar;
        r a5 = a();
        if (a5 == null) {
            return 0;
        }
        s sVar = this.f10565b;
        int i7 = a5.f10666d;
        if (i7 != 0) {
            rVar = sVar.f10681n;
        } else {
            int i8 = y.f16720a;
            byte[] bArr = a5.f10667e;
            int length = bArr.length;
            x1.r rVar2 = this.f10574k;
            rVar2.E(bArr, length);
            i7 = bArr.length;
            rVar = rVar2;
        }
        boolean z4 = sVar.f10678k && sVar.f10679l[this.f10569f];
        boolean z5 = z4 || i6 != 0;
        x1.r rVar3 = this.f10573j;
        rVar3.f16706a[0] = (byte) ((z5 ? 128 : 0) | i7);
        rVar3.G(0);
        I i9 = this.f10564a;
        i9.c(rVar3, 1, 1);
        i9.c(rVar, i7, 1);
        if (!z5) {
            return i7 + 1;
        }
        x1.r rVar4 = this.f10566c;
        if (!z4) {
            rVar4.D(8);
            byte[] bArr2 = rVar4.f16706a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = (byte) 0;
            bArr2[3] = (byte) (i6 & 255);
            bArr2[4] = (byte) ((i5 >> 24) & 255);
            bArr2[5] = (byte) ((i5 >> 16) & 255);
            bArr2[6] = (byte) ((i5 >> 8) & 255);
            bArr2[7] = (byte) (i5 & 255);
            i9.c(rVar4, 8, 1);
            return i7 + 9;
        }
        x1.r rVar5 = sVar.f10681n;
        int A4 = rVar5.A();
        rVar5.H(-2);
        int i10 = (A4 * 6) + 2;
        if (i6 != 0) {
            rVar4.D(i10);
            byte[] bArr3 = rVar4.f16706a;
            rVar5.e(bArr3, 0, i10);
            int i11 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i6;
            bArr3[2] = (byte) ((i11 >> 8) & 255);
            bArr3[3] = (byte) (i11 & 255);
        } else {
            rVar4 = rVar5;
        }
        i9.c(rVar4, i10, 1);
        return i7 + 1 + i10;
    }

    public final void d() {
        s sVar = this.f10565b;
        sVar.f10671d = 0;
        sVar.f10683p = 0L;
        sVar.f10684q = false;
        sVar.f10678k = false;
        sVar.f10682o = false;
        sVar.f10680m = null;
        this.f10569f = 0;
        this.f10571h = 0;
        this.f10570g = 0;
        this.f10572i = 0;
        this.f10575l = false;
    }
}
