package a4;

/* renamed from: a4.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0498s {

    /* renamed from: e, reason: collision with root package name */
    public static final long[] f8160e = new long[0];

    /* renamed from: a, reason: collision with root package name */
    public final Y3.g f8161a;

    /* renamed from: b, reason: collision with root package name */
    public final B3.e f8162b;

    /* renamed from: c, reason: collision with root package name */
    public long f8163c;

    /* renamed from: d, reason: collision with root package name */
    public final long[] f8164d;

    public C0498s(Y3.g gVar, c4.k kVar) {
        C3.l.f(gVar, "descriptor");
        this.f8161a = gVar;
        this.f8162b = kVar;
        int e5 = gVar.e();
        if (e5 <= 64) {
            this.f8163c = e5 != 64 ? (-1) << e5 : 0L;
            this.f8164d = f8160e;
            return;
        }
        this.f8163c = 0L;
        int i5 = (e5 - 1) >>> 6;
        long[] jArr = new long[i5];
        if ((e5 & 63) != 0) {
            jArr[i5 - 1] = (-1) << e5;
        }
        this.f8164d = jArr;
    }
}
