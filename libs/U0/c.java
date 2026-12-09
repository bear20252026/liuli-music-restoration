package U0;

import B2.C0045i;
import C3.l;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class c implements a {

    /* renamed from: a, reason: collision with root package name */
    public final float[] f7247a;

    /* renamed from: b, reason: collision with root package name */
    public final float[] f7248b;

    public c(float[] fArr, float[] fArr2) {
        if (fArr.length != fArr2.length || fArr.length == 0) {
            throw new IllegalArgumentException("Array lengths must match and be nonzero".toString());
        }
        this.f7247a = fArr;
        this.f7248b = fArr2;
    }

    @Override // U0.a
    public final float a(float f5) {
        return C0045i.L(f5, this.f7248b, this.f7247a);
    }

    @Override // U0.a
    public final float b(float f5) {
        return C0045i.L(f5, this.f7247a, this.f7248b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Arrays.equals(this.f7247a, cVar.f7247a) && Arrays.equals(this.f7248b, cVar.f7248b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f7248b) + (Arrays.hashCode(this.f7247a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FontScaleConverter{fromSpValues=");
        String arrays = Arrays.toString(this.f7247a);
        l.e(arrays, "toString(this)");
        sb.append(arrays);
        sb.append(", toDpValues=");
        String arrays2 = Arrays.toString(this.f7248b);
        l.e(arrays2, "toString(this)");
        sb.append(arrays2);
        sb.append('}');
        return sb.toString();
    }
}
