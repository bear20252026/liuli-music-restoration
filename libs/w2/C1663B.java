package w2;

/* renamed from: w2.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1663B implements InterfaceC1669H {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1662A f16178a;

    /* renamed from: b, reason: collision with root package name */
    public final x1.r f16179b = new x1.r(32);

    /* renamed from: c, reason: collision with root package name */
    public int f16180c;

    /* renamed from: d, reason: collision with root package name */
    public int f16181d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f16182e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f16183f;

    public C1663B(InterfaceC1662A interfaceC1662A) {
        this.f16178a = interfaceC1662A;
    }

    @Override // w2.InterfaceC1669H
    public final void a() {
        this.f16183f = true;
    }

    @Override // w2.InterfaceC1669H
    public final void b(int i5, x1.r rVar) {
        boolean z4 = (i5 & 1) != 0;
        int u4 = z4 ? rVar.f16707b + rVar.u() : -1;
        if (this.f16183f) {
            if (!z4) {
                return;
            }
            this.f16183f = false;
            rVar.G(u4);
            this.f16181d = 0;
        }
        while (rVar.a() > 0) {
            int i6 = this.f16181d;
            x1.r rVar2 = this.f16179b;
            if (i6 < 3) {
                if (i6 == 0) {
                    int u5 = rVar.u();
                    rVar.G(rVar.f16707b - 1);
                    if (u5 == 255) {
                        this.f16183f = true;
                        return;
                    }
                }
                int min = Math.min(rVar.a(), 3 - this.f16181d);
                rVar.e(rVar2.f16706a, this.f16181d, min);
                int i7 = this.f16181d + min;
                this.f16181d = i7;
                if (i7 == 3) {
                    rVar2.G(0);
                    rVar2.F(3);
                    rVar2.H(1);
                    int u6 = rVar2.u();
                    int u7 = rVar2.u();
                    this.f16182e = (u6 & 128) != 0;
                    int i8 = (((u6 & 15) << 8) | u7) + 3;
                    this.f16180c = i8;
                    byte[] bArr = rVar2.f16706a;
                    if (bArr.length < i8) {
                        rVar2.b(Math.min(4098, Math.max(i8, bArr.length * 2)));
                    }
                }
            } else {
                int min2 = Math.min(rVar.a(), this.f16180c - this.f16181d);
                rVar.e(rVar2.f16706a, this.f16181d, min2);
                int i9 = this.f16181d + min2;
                this.f16181d = i9;
                int i10 = this.f16180c;
                if (i9 != i10) {
                    continue;
                } else {
                    if (!this.f16182e) {
                        rVar2.F(i10);
                    } else {
                        if (x1.y.k(0, i10, -1, rVar2.f16706a) != 0) {
                            this.f16183f = true;
                            return;
                        }
                        rVar2.F(this.f16180c - 4);
                    }
                    rVar2.G(0);
                    this.f16178a.c(rVar2);
                    this.f16181d = 0;
                }
            }
        }
    }

    @Override // w2.InterfaceC1669H
    public final void d(x1.w wVar, Q1.q qVar, C1668G c1668g) {
        this.f16178a.d(wVar, qVar, c1668g);
        this.f16183f = true;
    }
}
