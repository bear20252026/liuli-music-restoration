package g0;

import android.graphics.Shader;
import android.graphics.SweepGradient;
import e4.AbstractC0691c;
import f0.C0699c;
import f0.C0702f;
import f1.AbstractC0703a;
import java.util.List;

/* loaded from: classes.dex */
public final class V extends P {

    /* renamed from: c, reason: collision with root package name */
    public final long f9648c;

    /* renamed from: d, reason: collision with root package name */
    public final List f9649d;

    public V(long j5, List list) {
        this.f9648c = j5;
        this.f9649d = list;
    }

    @Override // g0.P
    public final Shader b(long j5) {
        long r5;
        long j6 = this.f9648c;
        if (e3.d.Q(j6)) {
            r5 = AbstractC0691c.t(j5);
        } else {
            r5 = e3.d.r(C0699c.d(j6) == Float.POSITIVE_INFINITY ? C0702f.d(j5) : C0699c.d(j6), C0699c.e(j6) == Float.POSITIVE_INFINITY ? C0702f.b(j5) : C0699c.e(j6));
        }
        List list = this.f9649d;
        L.L(list, null);
        return new SweepGradient(C0699c.d(r5), C0699c.e(r5), L.y(list), (float[]) null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V)) {
            return false;
        }
        V v4 = (V) obj;
        return C0699c.b(this.f9648c, v4.f9648c) && C3.l.a(this.f9649d, v4.f9649d) && C3.l.a(null, null);
    }

    public final int hashCode() {
        return AbstractC0703a.c(Long.hashCode(this.f9648c) * 31, 31, this.f9649d);
    }

    public final String toString() {
        String str;
        long j5 = this.f9648c;
        if (e3.d.P(j5)) {
            str = "center=" + ((Object) C0699c.j(j5)) + ", ";
        } else {
            str = "";
        }
        return "SweepGradient(" + str + "colors=" + this.f9649d + ", stops=null)";
    }
}
