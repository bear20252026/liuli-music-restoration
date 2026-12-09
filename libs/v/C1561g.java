package v;

import f1.AbstractC0703a;

/* renamed from: v.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1561g implements InterfaceC1560f, InterfaceC1562h {

    /* renamed from: a, reason: collision with root package name */
    public final float f15669a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f15670b;

    /* renamed from: c, reason: collision with root package name */
    public final B3.e f15671c;

    /* renamed from: d, reason: collision with root package name */
    public final float f15672d;

    public C1561g(float f5, boolean z4, B3.e eVar) {
        this.f15669a = f5;
        this.f15670b = z4;
        this.f15671c = eVar;
        this.f15672d = f5;
    }

    @Override // v.InterfaceC1560f, v.InterfaceC1562h
    public final float a() {
        return this.f15672d;
    }

    @Override // v.InterfaceC1560f
    public final void b(T0.b bVar, int i5, int[] iArr, T0.k kVar, int[] iArr2) {
        int i6;
        int i7;
        if (iArr.length == 0) {
            return;
        }
        int Q4 = bVar.Q(this.f15669a);
        boolean z4 = this.f15670b && kVar == T0.k.f7206o;
        C1556b c1556b = AbstractC1564j.f15674a;
        if (z4) {
            int length = iArr.length - 1;
            i6 = 0;
            i7 = 0;
            while (-1 < length) {
                int i8 = iArr[length];
                int min = Math.min(i6, i5 - i8);
                iArr2[length] = min;
                int min2 = Math.min(Q4, (i5 - min) - i8);
                int i9 = iArr2[length] + i8 + min2;
                length--;
                i7 = min2;
                i6 = i9;
            }
        } else {
            int length2 = iArr.length;
            int i10 = 0;
            i6 = 0;
            i7 = 0;
            int i11 = 0;
            while (i10 < length2) {
                int i12 = iArr[i10];
                int min3 = Math.min(i6, i5 - i12);
                iArr2[i11] = min3;
                int min4 = Math.min(Q4, (i5 - min3) - i12);
                int i13 = iArr2[i11] + i12 + min4;
                i10++;
                i11++;
                i7 = min4;
                i6 = i13;
            }
        }
        int i14 = i6 - i7;
        B3.e eVar = this.f15671c;
        if (eVar == null || i14 >= i5) {
            return;
        }
        int intValue = ((Number) eVar.invoke(Integer.valueOf(i5 - i14), kVar)).intValue();
        int length3 = iArr2.length;
        for (int i15 = 0; i15 < length3; i15++) {
            iArr2[i15] = iArr2[i15] + intValue;
        }
    }

    @Override // v.InterfaceC1562h
    public final void c(T0.b bVar, int i5, int[] iArr, int[] iArr2) {
        b(bVar, i5, iArr, T0.k.f7205n, iArr2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1561g)) {
            return false;
        }
        C1561g c1561g = (C1561g) obj;
        return T0.e.a(this.f15669a, c1561g.f15669a) && this.f15670b == c1561g.f15670b && C3.l.a(this.f15671c, c1561g.f15671c);
    }

    public final int hashCode() {
        int d5 = AbstractC0703a.d(Float.hashCode(this.f15669a) * 31, 31, this.f15670b);
        B3.e eVar = this.f15671c;
        return d5 + (eVar == null ? 0 : eVar.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f15670b ? "" : "Absolute");
        sb.append("Arrangement#spacedAligned(");
        sb.append((Object) T0.e.b(this.f15669a));
        sb.append(", ");
        sb.append(this.f15671c);
        sb.append(')');
        return sb.toString();
    }
}
