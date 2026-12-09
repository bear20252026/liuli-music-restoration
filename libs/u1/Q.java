package u1;

import java.util.Locale;

/* loaded from: classes.dex */
public final class Q {

    /* renamed from: d, reason: collision with root package name */
    public static final Q f15089d = new Q(1.0f);

    /* renamed from: e, reason: collision with root package name */
    public static final String f15090e;

    /* renamed from: f, reason: collision with root package name */
    public static final String f15091f;

    /* renamed from: a, reason: collision with root package name */
    public final float f15092a;

    /* renamed from: b, reason: collision with root package name */
    public final float f15093b;

    /* renamed from: c, reason: collision with root package name */
    public final int f15094c;

    static {
        int i5 = x1.y.f16720a;
        f15090e = Integer.toString(0, 36);
        f15091f = Integer.toString(1, 36);
    }

    public Q(float f5) {
        this(f5, 1.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Q.class != obj.getClass()) {
            return false;
        }
        Q q5 = (Q) obj;
        return this.f15092a == q5.f15092a && this.f15093b == q5.f15093b;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f15093b) + ((Float.floatToRawIntBits(this.f15092a) + 527) * 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f15092a), Float.valueOf(this.f15093b)};
        int i5 = x1.y.f16720a;
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", objArr);
    }

    public Q(float f5, float f6) {
        x1.c.d(f5 > 0.0f);
        x1.c.d(f6 > 0.0f);
        this.f15092a = f5;
        this.f15093b = f6;
        this.f15094c = Math.round(f5 * 1000.0f);
    }
}
