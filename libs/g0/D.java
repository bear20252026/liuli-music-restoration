package g0;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import f0.C0699c;
import f0.C0702f;
import f1.AbstractC0703a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class D extends P {

    /* renamed from: c, reason: collision with root package name */
    public final List f9585c;

    /* renamed from: d, reason: collision with root package name */
    public final List f9586d;

    /* renamed from: e, reason: collision with root package name */
    public final long f9587e;

    /* renamed from: f, reason: collision with root package name */
    public final long f9588f;

    /* renamed from: g, reason: collision with root package name */
    public final int f9589g;

    public D(List list, ArrayList arrayList, long j5, long j6, int i5) {
        this.f9585c = list;
        this.f9586d = arrayList;
        this.f9587e = j5;
        this.f9588f = j6;
        this.f9589g = i5;
    }

    @Override // g0.P
    public final Shader b(long j5) {
        float[] fArr;
        long j6 = this.f9587e;
        float d5 = C0699c.d(j6) == Float.POSITIVE_INFINITY ? C0702f.d(j5) : C0699c.d(j6);
        float b5 = C0699c.e(j6) == Float.POSITIVE_INFINITY ? C0702f.b(j5) : C0699c.e(j6);
        long j7 = this.f9588f;
        float d6 = C0699c.d(j7) == Float.POSITIVE_INFINITY ? C0702f.d(j5) : C0699c.d(j7);
        float b6 = C0699c.e(j7) == Float.POSITIVE_INFINITY ? C0702f.b(j5) : C0699c.e(j7);
        long r5 = e3.d.r(d5, b5);
        long r6 = e3.d.r(d6, b6);
        List list = this.f9585c;
        List list2 = this.f9586d;
        L.L(list, list2);
        float d7 = C0699c.d(r5);
        float e5 = C0699c.e(r5);
        float d8 = C0699c.d(r6);
        float e6 = C0699c.e(r6);
        int[] y2 = L.y(list);
        if (list2 != null) {
            C3.l.f(list2, "<this>");
            fArr = new float[list2.size()];
            Iterator it = list2.iterator();
            int i5 = 0;
            while (it.hasNext()) {
                fArr[i5] = ((Number) it.next()).floatValue();
                i5++;
            }
        } else {
            fArr = null;
        }
        return new LinearGradient(d7, e5, d8, e6, y2, fArr, L.F(this.f9589g));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D)) {
            return false;
        }
        D d5 = (D) obj;
        return C3.l.a(this.f9585c, d5.f9585c) && C3.l.a(this.f9586d, d5.f9586d) && C0699c.b(this.f9587e, d5.f9587e) && C0699c.b(this.f9588f, d5.f9588f) && L.u(this.f9589g, d5.f9589g);
    }

    public final int hashCode() {
        int hashCode = this.f9585c.hashCode() * 31;
        List list = this.f9586d;
        return Integer.hashCode(this.f9589g) + AbstractC0703a.b(AbstractC0703a.b((hashCode + (list != null ? list.hashCode() : 0)) * 31, 31, this.f9587e), 31, this.f9588f);
    }

    public final String toString() {
        String str;
        long j5 = this.f9587e;
        String str2 = "";
        if (e3.d.O(j5)) {
            str = "start=" + ((Object) C0699c.j(j5)) + ", ";
        } else {
            str = "";
        }
        long j6 = this.f9588f;
        if (e3.d.O(j6)) {
            str2 = "end=" + ((Object) C0699c.j(j6)) + ", ";
        }
        return "LinearGradient(colors=" + this.f9585c + ", stops=" + this.f9586d + ", " + str + str2 + "tileMode=" + ((Object) L.K(this.f9589g)) + ')';
    }
}
