package s0;

import f0.C0699c;
import f0.C0702f;

/* renamed from: s0.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1480o {

    /* renamed from: a, reason: collision with root package name */
    public static final C1466a f14635a = new C1466a(1000);

    /* renamed from: b, reason: collision with root package name */
    public static final StackTraceElement[] f14636b;

    static {
        new C1466a(1007);
        new C1466a(1008);
        new C1466a(1002);
        f14636b = new StackTraceElement[0];
    }

    public static final boolean a(q qVar) {
        return !qVar.f14645h && qVar.f14641d;
    }

    public static final boolean b(q qVar) {
        return (qVar.b() || !qVar.f14645h || qVar.f14641d) ? false : true;
    }

    public static final boolean c(q qVar) {
        return qVar.f14645h && !qVar.f14641d;
    }

    public static final boolean d(int i5, int i6) {
        return i5 == i6;
    }

    public static final boolean e(int i5, int i6) {
        return i5 == i6;
    }

    public static final boolean f(q qVar, long j5) {
        long j6 = qVar.f14640c;
        float d5 = C0699c.d(j6);
        float e5 = C0699c.e(j6);
        return d5 < 0.0f || d5 > ((float) ((int) (j5 >> 32))) || e5 < 0.0f || e5 > ((float) ((int) (j5 & 4294967295L)));
    }

    public static final boolean g(q qVar, long j5, long j6) {
        if (!e(qVar.f14646i, 1)) {
            return f(qVar, j5);
        }
        long j7 = qVar.f14640c;
        float d5 = C0699c.d(j7);
        float e5 = C0699c.e(j7);
        return d5 < (-C0702f.d(j6)) || d5 > C0702f.d(j6) + ((float) ((int) (j5 >> 32))) || e5 < (-C0702f.b(j6)) || e5 > C0702f.b(j6) + ((float) ((int) (j5 & 4294967295L)));
    }

    public static final long h(q qVar, boolean z4) {
        long g5 = C0699c.g(qVar.f14640c, qVar.f14644g);
        if (z4 || !qVar.b()) {
            return g5;
        }
        return 0L;
    }
}
