package L0;

import C3.l;
import java.util.Map;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public int[] f4869a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f4870b;

    /* renamed from: c, reason: collision with root package name */
    public int f4871c;

    public final int a(int i5, Object obj) {
        int i6 = this.f4871c;
        if (i6 == 0) {
            return -1;
        }
        int a5 = a.a(this.f4869a, i6, i5);
        if (a5 < 0 || l.a(obj, this.f4870b[a5 << 1])) {
            return a5;
        }
        int i7 = a5 + 1;
        while (i7 < i6 && this.f4869a[i7] == i5) {
            if (l.a(obj, this.f4870b[i7 << 1])) {
                return i7;
            }
            i7++;
        }
        for (int i8 = a5 - 1; i8 >= 0 && this.f4869a[i8] == i5; i8--) {
            if (l.a(obj, this.f4870b[i8 << 1])) {
                return i8;
            }
        }
        return ~i7;
    }

    public final int b() {
        int i5 = this.f4871c;
        if (i5 == 0) {
            return -1;
        }
        int a5 = a.a(this.f4869a, i5, 0);
        if (a5 < 0 || this.f4870b[a5 << 1] == null) {
            return a5;
        }
        int i6 = a5 + 1;
        while (i6 < i5 && this.f4869a[i6] == 0) {
            if (this.f4870b[i6 << 1] == null) {
                return i6;
            }
            i6++;
        }
        for (int i7 = a5 - 1; i7 >= 0 && this.f4869a[i7] == 0; i7--) {
            if (this.f4870b[i7 << 1] == null) {
                return i7;
            }
        }
        return ~i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (!(obj instanceof c)) {
                if (!(obj instanceof Map) || this.f4871c != ((Map) obj).size()) {
                    return false;
                }
                int i5 = this.f4871c;
                for (int i6 = 0; i6 < i5; i6++) {
                    Object[] objArr = this.f4870b;
                    int i7 = i6 << 1;
                    Object obj2 = objArr[i7];
                    Object obj3 = objArr[i7 + 1];
                    Object obj4 = ((Map) obj).get(obj2);
                    if (obj3 == null) {
                        if (obj4 != null || !((Map) obj).containsKey(obj2)) {
                            return false;
                        }
                    } else if (!obj3.equals(obj4)) {
                        return false;
                    }
                }
                return true;
            }
            c cVar = (c) obj;
            int i8 = this.f4871c;
            if (i8 != cVar.f4871c) {
                return false;
            }
            for (int i9 = 0; i9 < i8; i9++) {
                Object[] objArr2 = this.f4870b;
                int i10 = i9 << 1;
                Object obj5 = objArr2[i10];
                Object obj6 = objArr2[i10 + 1];
                int b5 = obj5 == null ? cVar.b() : cVar.a(obj5.hashCode(), obj5);
                Object obj7 = b5 >= 0 ? cVar.f4870b[(b5 << 1) + 1] : null;
                if (obj6 == null) {
                    if (obj7 == null) {
                        if ((obj5 == null ? cVar.b() : cVar.a(obj5.hashCode(), obj5)) >= 0) {
                        }
                    }
                    return false;
                }
                if (!obj6.equals(obj7)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.f4869a;
        Object[] objArr = this.f4870b;
        int i5 = this.f4871c;
        int i6 = 1;
        int i7 = 0;
        int i8 = 0;
        while (i7 < i5) {
            Object obj = objArr[i6];
            i8 += (obj != null ? obj.hashCode() : 0) ^ iArr[i7];
            i7++;
            i6 += 2;
        }
        return i8;
    }

    public final String toString() {
        int i5 = this.f4871c;
        if (i5 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i5 * 28);
        sb.append('{');
        int i6 = this.f4871c;
        for (int i7 = 0; i7 < i6; i7++) {
            if (i7 > 0) {
                sb.append(", ");
            }
            int i8 = i7 << 1;
            Object obj = this.f4870b[i8];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object obj2 = this.f4870b[i8 + 1];
            if (obj2 != this) {
                sb.append(obj2);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
