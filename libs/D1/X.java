package D1;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class X {

    /* renamed from: a, reason: collision with root package name */
    public final long f1474a;

    /* renamed from: b, reason: collision with root package name */
    public final float f1475b;

    /* renamed from: c, reason: collision with root package name */
    public final long f1476c;

    public X(W w4) {
        this.f1474a = w4.f1471a;
        this.f1475b = w4.f1472b;
        this.f1476c = w4.f1473c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X)) {
            return false;
        }
        X x4 = (X) obj;
        return this.f1474a == x4.f1474a && this.f1475b == x4.f1475b && this.f1476c == x4.f1476c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f1474a), Float.valueOf(this.f1475b), Long.valueOf(this.f1476c)});
    }
}
