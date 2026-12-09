package w2;

import Q1.K;
import f1.AbstractC0703a;

/* loaded from: classes.dex */
public final class w implements InterfaceC1669H {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1677h f16483a;

    /* renamed from: b, reason: collision with root package name */
    public final K f16484b = new K(new byte[10], 10);

    /* renamed from: c, reason: collision with root package name */
    public int f16485c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f16486d;

    /* renamed from: e, reason: collision with root package name */
    public x1.w f16487e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f16488f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f16489g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f16490h;

    /* renamed from: i, reason: collision with root package name */
    public int f16491i;

    /* renamed from: j, reason: collision with root package name */
    public int f16492j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f16493k;

    /* renamed from: l, reason: collision with root package name */
    public long f16494l;

    public w(InterfaceC1677h interfaceC1677h) {
        this.f16483a = interfaceC1677h;
    }

    @Override // w2.InterfaceC1669H
    public final void a() {
        this.f16485c = 0;
        this.f16486d = 0;
        this.f16490h = false;
        this.f16483a.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [Q1.K] */
    /* JADX WARN: Type inference failed for: r5v0, types: [w2.h] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // w2.InterfaceC1669H
    public final void b(int i5, x1.r rVar) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        x1.c.j(this.f16487e);
        int i11 = i5 & 1;
        ?? r5 = this.f16483a;
        int i12 = -1;
        int i13 = 3;
        int i14 = 2;
        ?? r9 = 0;
        if (i11 != 0) {
            int i15 = this.f16485c;
            if (i15 != 0 && i15 != 1) {
                if (i15 == 2) {
                    x1.c.x("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i15 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.f16492j != -1) {
                        x1.c.x("PesReader", "Unexpected start indicator: expected " + this.f16492j + " more bytes");
                    }
                    r5.d(rVar.f16708c == 0);
                }
            }
            this.f16485c = 1;
            this.f16486d = 0;
        }
        int i16 = i5;
        while (rVar.a() > 0) {
            int i17 = this.f16485c;
            if (i17 != 0) {
                ?? r11 = this.f16484b;
                if (i17 == 1) {
                    i7 = i13;
                    int i18 = r9;
                    if (c(rVar, r11.f6545d, 9)) {
                        r11.q(i18);
                        int i19 = r11.i(24);
                        if (i19 != 1) {
                            AbstractC0703a.q("Unexpected start code prefix: ", i19, "PesReader");
                            this.f16492j = -1;
                            i6 = -1;
                            i10 = 0;
                            i8 = 2;
                        } else {
                            r11.t(8);
                            int i20 = r11.i(16);
                            r11.t(5);
                            this.f16493k = r11.h();
                            i8 = 2;
                            r11.t(2);
                            this.f16488f = r11.h();
                            this.f16489g = r11.h();
                            r11.t(6);
                            int i21 = r11.i(8);
                            this.f16491i = i21;
                            if (i20 == 0) {
                                this.f16492j = -1;
                                i6 = -1;
                            } else {
                                int i22 = (i20 - 3) - i21;
                                this.f16492j = i22;
                                if (i22 < 0) {
                                    x1.c.x("PesReader", "Found negative packet payload size: " + this.f16492j);
                                    i6 = -1;
                                    this.f16492j = -1;
                                } else {
                                    i6 = -1;
                                }
                            }
                            i10 = 2;
                        }
                        this.f16485c = i10;
                        i9 = 0;
                        this.f16486d = 0;
                    } else {
                        i9 = i18;
                        i6 = -1;
                        i8 = 2;
                    }
                } else if (i17 == i14) {
                    if (c(rVar, r11.f6545d, Math.min(10, this.f16491i)) && c(rVar, null, this.f16491i)) {
                        r11.q(r9);
                        this.f16494l = -9223372036854775807L;
                        if (this.f16488f) {
                            r11.t(4);
                            r11.t(1);
                            r11.t(1);
                            long i23 = (r11.i(i13) << 30) | (r11.i(15) << 15) | r11.i(15);
                            r11.t(1);
                            if (!this.f16490h && this.f16489g) {
                                r11.t(4);
                                r11.t(1);
                                r11.t(1);
                                r11.t(1);
                                this.f16487e.b((r11.i(15) << 15) | (r11.i(i13) << 30) | r11.i(15));
                                this.f16490h = true;
                            }
                            this.f16494l = this.f16487e.b(i23);
                        }
                        i16 |= this.f16493k ? 4 : 0;
                        r5.f(this.f16494l, i16);
                        this.f16485c = 3;
                        this.f16486d = 0;
                        r9 = 0;
                        i14 = 2;
                        i13 = 3;
                        i12 = -1;
                    } else {
                        i7 = i13;
                        i6 = -1;
                        int i24 = r9;
                        i8 = i14;
                        i9 = i24;
                    }
                } else {
                    if (i17 != i13) {
                        throw new IllegalStateException();
                    }
                    int a5 = rVar.a();
                    int i25 = this.f16492j;
                    int i26 = i25 == i12 ? r9 : a5 - i25;
                    if (i26 > 0) {
                        a5 -= i26;
                        rVar.F(rVar.f16707b + a5);
                    }
                    r5.c(rVar);
                    int i27 = this.f16492j;
                    if (i27 != i12) {
                        int i28 = i27 - a5;
                        this.f16492j = i28;
                        if (i28 == 0) {
                            r5.d(r9);
                            this.f16485c = 1;
                            this.f16486d = r9;
                        }
                    }
                    int i29 = i13;
                    i6 = i12;
                    i7 = i29;
                    int i30 = r9;
                    i8 = i14;
                    i9 = i30;
                }
            } else {
                int i31 = i13;
                i6 = i12;
                i7 = i31;
                int i32 = r9;
                i8 = i14;
                i9 = i32;
                rVar.H(rVar.a());
            }
            int i33 = i6;
            i13 = i7;
            i12 = i33;
            int i34 = i8;
            r9 = i9;
            i14 = i34;
        }
    }

    public final boolean c(x1.r rVar, byte[] bArr, int i5) {
        int min = Math.min(rVar.a(), i5 - this.f16486d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            rVar.H(min);
        } else {
            rVar.e(bArr, this.f16486d, min);
        }
        int i6 = this.f16486d + min;
        this.f16486d = i6;
        return i6 == i5;
    }

    @Override // w2.InterfaceC1669H
    public final void d(x1.w wVar, Q1.q qVar, C1668G c1668g) {
        this.f16487e = wVar;
        this.f16483a.e(qVar, c1668g);
    }
}
