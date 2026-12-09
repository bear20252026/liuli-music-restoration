package e4;

import java.io.Closeable;

/* loaded from: classes.dex */
public final class D implements Closeable {

    /* renamed from: A, reason: collision with root package name */
    public C0692d f9317A;

    /* renamed from: n, reason: collision with root package name */
    public final A f9318n;

    /* renamed from: o, reason: collision with root package name */
    public final y f9319o;

    /* renamed from: p, reason: collision with root package name */
    public final String f9320p;

    /* renamed from: q, reason: collision with root package name */
    public final int f9321q;

    /* renamed from: r, reason: collision with root package name */
    public final p f9322r;

    /* renamed from: s, reason: collision with root package name */
    public final q f9323s;

    /* renamed from: t, reason: collision with root package name */
    public final M2.n f9324t;

    /* renamed from: u, reason: collision with root package name */
    public final D f9325u;

    /* renamed from: v, reason: collision with root package name */
    public final D f9326v;

    /* renamed from: w, reason: collision with root package name */
    public final D f9327w;

    /* renamed from: x, reason: collision with root package name */
    public final long f9328x;

    /* renamed from: y, reason: collision with root package name */
    public final long f9329y;

    /* renamed from: z, reason: collision with root package name */
    public final B1.n f9330z;

    public D(A a5, y yVar, String str, int i5, p pVar, q qVar, M2.n nVar, D d5, D d6, D d7, long j5, long j6, B1.n nVar2) {
        C3.l.f(a5, "request");
        C3.l.f(yVar, "protocol");
        C3.l.f(str, "message");
        this.f9318n = a5;
        this.f9319o = yVar;
        this.f9320p = str;
        this.f9321q = i5;
        this.f9322r = pVar;
        this.f9323s = qVar;
        this.f9324t = nVar;
        this.f9325u = d5;
        this.f9326v = d6;
        this.f9327w = d7;
        this.f9328x = j5;
        this.f9329y = j6;
        this.f9330z = nVar2;
    }

    public static String c(D d5, String str) {
        d5.getClass();
        String a5 = d5.f9323s.a(str);
        if (a5 == null) {
            return null;
        }
        return a5;
    }

    public final C0692d b() {
        C0692d c0692d = this.f9317A;
        if (c0692d != null) {
            return c0692d;
        }
        C0692d c0692d2 = C0692d.f9359n;
        C0692d w4 = AbstractC0691c.w(this.f9323s);
        this.f9317A = w4;
        return w4;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        M2.n nVar = this.f9324t;
        if (nVar == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed".toString());
        }
        nVar.close();
    }

    public final boolean f() {
        int i5 = this.f9321q;
        return 200 <= i5 && i5 < 300;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, e4.C] */
    public final C g() {
        ?? obj = new Object();
        obj.f9304a = this.f9318n;
        obj.f9305b = this.f9319o;
        obj.f9306c = this.f9321q;
        obj.f9307d = this.f9320p;
        obj.f9308e = this.f9322r;
        obj.f9309f = this.f9323s.e();
        obj.f9310g = this.f9324t;
        obj.f9311h = this.f9325u;
        obj.f9312i = this.f9326v;
        obj.f9313j = this.f9327w;
        obj.f9314k = this.f9328x;
        obj.f9315l = this.f9329y;
        obj.f9316m = this.f9330z;
        return obj;
    }

    public final String toString() {
        return "Response{protocol=" + this.f9319o + ", code=" + this.f9321q + ", message=" + this.f9320p + ", url=" + this.f9318n.f9294a + '}';
    }
}
