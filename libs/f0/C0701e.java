package f0;

import e1.AbstractC0672c;
import f1.AbstractC0703a;
import p3.AbstractC1291E;

/* renamed from: f0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0701e {

    /* renamed from: a, reason: collision with root package name */
    public final float f9521a;

    /* renamed from: b, reason: collision with root package name */
    public final float f9522b;

    /* renamed from: c, reason: collision with root package name */
    public final float f9523c;

    /* renamed from: d, reason: collision with root package name */
    public final float f9524d;

    /* renamed from: e, reason: collision with root package name */
    public final long f9525e;

    /* renamed from: f, reason: collision with root package name */
    public final long f9526f;

    /* renamed from: g, reason: collision with root package name */
    public final long f9527g;

    /* renamed from: h, reason: collision with root package name */
    public final long f9528h;

    static {
        long j5 = AbstractC0697a.f9509a;
        AbstractC0672c.b(AbstractC0697a.b(j5), AbstractC0697a.c(j5));
    }

    public C0701e(float f5, float f6, float f7, float f8, long j5, long j6, long j7, long j8) {
        this.f9521a = f5;
        this.f9522b = f6;
        this.f9523c = f7;
        this.f9524d = f8;
        this.f9525e = j5;
        this.f9526f = j6;
        this.f9527g = j7;
        this.f9528h = j8;
    }

    public final float a() {
        return this.f9524d - this.f9522b;
    }

    public final float b() {
        return this.f9523c - this.f9521a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0701e)) {
            return false;
        }
        C0701e c0701e = (C0701e) obj;
        return Float.compare(this.f9521a, c0701e.f9521a) == 0 && Float.compare(this.f9522b, c0701e.f9522b) == 0 && Float.compare(this.f9523c, c0701e.f9523c) == 0 && Float.compare(this.f9524d, c0701e.f9524d) == 0 && AbstractC0697a.a(this.f9525e, c0701e.f9525e) && AbstractC0697a.a(this.f9526f, c0701e.f9526f) && AbstractC0697a.a(this.f9527g, c0701e.f9527g) && AbstractC0697a.a(this.f9528h, c0701e.f9528h);
    }

    public final int hashCode() {
        int a5 = AbstractC0703a.a(this.f9524d, AbstractC0703a.a(this.f9523c, AbstractC0703a.a(this.f9522b, Float.hashCode(this.f9521a) * 31, 31), 31), 31);
        int i5 = AbstractC0697a.f9510b;
        return Long.hashCode(this.f9528h) + AbstractC0703a.b(AbstractC0703a.b(AbstractC0703a.b(a5, 31, this.f9525e), 31, this.f9526f), 31, this.f9527g);
    }

    public final String toString() {
        String str = AbstractC1291E.D(this.f9521a) + ", " + AbstractC1291E.D(this.f9522b) + ", " + AbstractC1291E.D(this.f9523c) + ", " + AbstractC1291E.D(this.f9524d);
        long j5 = this.f9525e;
        long j6 = this.f9526f;
        boolean a5 = AbstractC0697a.a(j5, j6);
        long j7 = this.f9527g;
        long j8 = this.f9528h;
        if (!a5 || !AbstractC0697a.a(j6, j7) || !AbstractC0697a.a(j7, j8)) {
            return "RoundRect(rect=" + str + ", topLeft=" + ((Object) AbstractC0697a.d(j5)) + ", topRight=" + ((Object) AbstractC0697a.d(j6)) + ", bottomRight=" + ((Object) AbstractC0697a.d(j7)) + ", bottomLeft=" + ((Object) AbstractC0697a.d(j8)) + ')';
        }
        if (AbstractC0697a.b(j5) == AbstractC0697a.c(j5)) {
            return "RoundRect(rect=" + str + ", radius=" + AbstractC1291E.D(AbstractC0697a.b(j5)) + ')';
        }
        return "RoundRect(rect=" + str + ", x=" + AbstractC1291E.D(AbstractC0697a.b(j5)) + ", y=" + AbstractC1291E.D(AbstractC0697a.c(j5)) + ')';
    }
}
