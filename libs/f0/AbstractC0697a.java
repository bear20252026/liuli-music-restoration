package f0;

import e1.AbstractC0672c;
import p3.AbstractC1291E;

/* renamed from: f0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0697a {

    /* renamed from: a, reason: collision with root package name */
    public static final long f9509a = AbstractC0672c.b(0.0f, 0.0f);

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f9510b = 0;

    public static final boolean a(long j5, long j6) {
        return j5 == j6;
    }

    public static final float b(long j5) {
        return Float.intBitsToFloat((int) (j5 >> 32));
    }

    public static final float c(long j5) {
        return Float.intBitsToFloat((int) (j5 & 4294967295L));
    }

    public static String d(long j5) {
        if (b(j5) == c(j5)) {
            return "CornerRadius.circular(" + AbstractC1291E.D(b(j5)) + ')';
        }
        return "CornerRadius.elliptical(" + AbstractC1291E.D(b(j5)) + ", " + AbstractC1291E.D(c(j5)) + ')';
    }
}
