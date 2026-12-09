package e3;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f9291a = 0;

    static {
        Math.log(2.0d);
    }

    public static boolean a(double d5) {
        if (Math.getExponent(d5) > 1023) {
            return false;
        }
        if (d5 != 0.0d) {
            if (!(Math.getExponent(d5) <= 1023)) {
                throw new IllegalArgumentException("not a normal value");
            }
            int exponent = Math.getExponent(d5);
            long doubleToRawLongBits = Double.doubleToRawLongBits(d5) & 4503599627370495L;
            if (52 - Long.numberOfTrailingZeros(exponent == -1023 ? doubleToRawLongBits << 1 : doubleToRawLongBits | 4503599627370496L) > Math.getExponent(d5)) {
                return false;
            }
        }
        return true;
    }
}
