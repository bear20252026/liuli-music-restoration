package m;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public Object[] f11622a = new Object[16];

    /* renamed from: b, reason: collision with root package name */
    public int f11623b;

    public final void a(Object obj) {
        int i5 = this.f11623b + 1;
        Object[] objArr = this.f11622a;
        if (objArr.length < i5) {
            Object[] copyOf = Arrays.copyOf(objArr, Math.max(i5, (objArr.length * 3) / 2));
            C3.l.e(copyOf, "copyOf(this, newSize)");
            this.f11622a = copyOf;
        }
        Object[] objArr2 = this.f11622a;
        int i6 = this.f11623b;
        objArr2[i6] = obj;
        this.f11623b = i6 + 1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v) {
            v vVar = (v) obj;
            int i5 = vVar.f11623b;
            int i6 = this.f11623b;
            if (i5 == i6) {
                Object[] objArr = this.f11622a;
                Object[] objArr2 = vVar.f11622a;
                H3.d S4 = m4.d.S(0, i6);
                int i7 = S4.f3024n;
                int i8 = S4.f3025o;
                if (i7 > i8) {
                    return true;
                }
                while (C3.l.a(objArr[i7], objArr2[i7])) {
                    if (i7 == i8) {
                        return true;
                    }
                    i7++;
                }
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object[] objArr = this.f11622a;
        int i5 = this.f11623b;
        int i6 = 0;
        for (int i7 = 0; i7 < i5; i7++) {
            Object obj = objArr[i7];
            i6 += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return i6;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        Object[] objArr = this.f11622a;
        int i5 = this.f11623b;
        int i6 = 0;
        while (true) {
            if (i6 >= i5) {
                sb.append((CharSequence) "]");
                break;
            }
            Object obj = objArr[i6];
            if (i6 == -1) {
                sb.append((CharSequence) "...");
                break;
            }
            if (i6 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append((CharSequence) (obj == this ? "(this)" : String.valueOf(obj)));
            i6++;
        }
        String sb2 = sb.toString();
        C3.l.e(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
