package f3;

import java.io.Serializable;
import m4.l;

/* renamed from: f3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0710a implements Serializable {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f9547p = 0;

    /* renamed from: n, reason: collision with root package name */
    public final int[] f9548n;

    /* renamed from: o, reason: collision with root package name */
    public final int f9549o;

    static {
        new C0710a(new int[0]);
    }

    public C0710a(int[] iArr) {
        int length = iArr.length;
        this.f9548n = iArr;
        this.f9549o = length;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0710a)) {
            return false;
        }
        C0710a c0710a = (C0710a) obj;
        int i5 = c0710a.f9549o;
        int i6 = this.f9549o;
        if (i6 != i5) {
            return false;
        }
        for (int i7 = 0; i7 < i6; i7++) {
            l.l(i7, i6);
            int i8 = this.f9548n[i7];
            l.l(i7, c0710a.f9549o);
            if (i8 != c0710a.f9548n[i7]) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int i5 = 1;
        for (int i6 = 0; i6 < this.f9549o; i6++) {
            i5 = (i5 * 31) + this.f9548n[i6];
        }
        return i5;
    }

    public final String toString() {
        int i5 = this.f9549o;
        if (i5 == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(i5 * 5);
        sb.append('[');
        int[] iArr = this.f9548n;
        sb.append(iArr[0]);
        for (int i6 = 1; i6 < i5; i6++) {
            sb.append(", ");
            sb.append(iArr[i6]);
        }
        sb.append(']');
        return sb.toString();
    }
}
