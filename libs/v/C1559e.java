package v;

/* renamed from: v.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1559e implements InterfaceC1560f, InterfaceC1562h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15667a;

    /* renamed from: b, reason: collision with root package name */
    public final float f15668b;

    public C1559e(int i5) {
        this.f15667a = i5;
        switch (i5) {
            case 1:
                this.f15668b = 0;
                return;
            case 2:
                this.f15668b = 0;
                return;
            case 3:
                this.f15668b = 0;
                return;
            default:
                this.f15668b = 0;
                return;
        }
    }

    @Override // v.InterfaceC1560f, v.InterfaceC1562h
    public final float a() {
        switch (this.f15667a) {
            case 0:
                return this.f15668b;
            case 1:
                return this.f15668b;
            case 2:
                return this.f15668b;
            default:
                return this.f15668b;
        }
    }

    @Override // v.InterfaceC1560f
    public final void b(T0.b bVar, int i5, int[] iArr, T0.k kVar, int[] iArr2) {
        switch (this.f15667a) {
            case 0:
                if (kVar == T0.k.f7205n) {
                    AbstractC1564j.a(i5, iArr, iArr2, false);
                    return;
                } else {
                    AbstractC1564j.a(i5, iArr, iArr2, true);
                    return;
                }
            case 1:
                if (kVar == T0.k.f7205n) {
                    AbstractC1564j.d(i5, iArr, iArr2, false);
                    return;
                } else {
                    AbstractC1564j.d(i5, iArr, iArr2, true);
                    return;
                }
            case 2:
                if (kVar == T0.k.f7205n) {
                    AbstractC1564j.e(i5, iArr, iArr2, false);
                    return;
                } else {
                    AbstractC1564j.e(i5, iArr, iArr2, true);
                    return;
                }
            default:
                if (kVar == T0.k.f7205n) {
                    AbstractC1564j.f(i5, iArr, iArr2, false);
                    return;
                } else {
                    AbstractC1564j.f(i5, iArr, iArr2, true);
                    return;
                }
        }
    }

    @Override // v.InterfaceC1562h
    public final void c(T0.b bVar, int i5, int[] iArr, int[] iArr2) {
        switch (this.f15667a) {
            case 0:
                AbstractC1564j.a(i5, iArr, iArr2, false);
                return;
            case 1:
                AbstractC1564j.d(i5, iArr, iArr2, false);
                return;
            case 2:
                AbstractC1564j.e(i5, iArr, iArr2, false);
                return;
            default:
                AbstractC1564j.f(i5, iArr, iArr2, false);
                return;
        }
    }

    public final String toString() {
        switch (this.f15667a) {
            case 0:
                return "Arrangement#Center";
            case 1:
                return "Arrangement#SpaceAround";
            case 2:
                return "Arrangement#SpaceBetween";
            default:
                return "Arrangement#SpaceEvenly";
        }
    }
}
