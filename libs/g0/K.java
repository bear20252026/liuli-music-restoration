package g0;

import android.graphics.RadialGradient;
import android.graphics.Shader;
import e4.AbstractC0691c;
import f0.C0699c;
import f0.C0702f;
import f1.AbstractC0703a;
import java.util.List;

/* loaded from: classes.dex */
public final class K extends P {

    /* renamed from: c, reason: collision with root package name */
    public final List f9595c;

    /* renamed from: d, reason: collision with root package name */
    public final long f9596d;

    /* renamed from: e, reason: collision with root package name */
    public final float f9597e;

    /* renamed from: f, reason: collision with root package name */
    public final int f9598f;

    public K(List list, long j5, float f5, int i5) {
        this.f9595c = list;
        this.f9596d = j5;
        this.f9597e = f5;
        this.f9598f = i5;
    }

    @Override // g0.P
    public final Shader b(long j5) {
        float d5;
        float b5;
        long j6 = this.f9596d;
        if (e3.d.Q(j6)) {
            long t4 = AbstractC0691c.t(j5);
            d5 = C0699c.d(t4);
            b5 = C0699c.e(t4);
        } else {
            d5 = C0699c.d(j6) == Float.POSITIVE_INFINITY ? C0702f.d(j5) : C0699c.d(j6);
            b5 = C0699c.e(j6) == Float.POSITIVE_INFINITY ? C0702f.b(j5) : C0699c.e(j6);
        }
        long r5 = e3.d.r(d5, b5);
        float f5 = this.f9597e;
        if (f5 == Float.POSITIVE_INFINITY) {
            f5 = C0702f.c(j5) / 2;
        }
        List list = this.f9595c;
        L.L(list, null);
        return new RadialGradient(C0699c.d(r5), C0699c.e(r5), f5, L.y(list), (float[]) null, L.F(this.f9598f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K)) {
            return false;
        }
        K k5 = (K) obj;
        return C3.l.a(this.f9595c, k5.f9595c) && C3.l.a(null, null) && C0699c.b(this.f9596d, k5.f9596d) && this.f9597e == k5.f9597e && L.u(this.f9598f, k5.f9598f);
    }

    public final int hashCode() {
        return Integer.hashCode(this.f9598f) + AbstractC0703a.a(this.f9597e, AbstractC0703a.b(this.f9595c.hashCode() * 961, 31, this.f9596d), 31);
    }

    public final String toString() {
        String str;
        long j5 = this.f9596d;
        String str2 = "";
        if (e3.d.P(j5)) {
            str = "center=" + ((Object) C0699c.j(j5)) + ", ";
        } else {
            str = "";
        }
        float f5 = this.f9597e;
        if (!Float.isInfinite(f5) && !Float.isNaN(f5)) {
            str2 = "radius=" + f5 + ", ";
        }
        return "RadialGradient(colors=" + this.f9595c + ", stops=null, " + str + str2 + "tileMode=" + ((Object) L.K(this.f9598f)) + ')';
    }
}
