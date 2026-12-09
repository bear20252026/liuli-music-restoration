package B2;

import java.util.ArrayList;
import java.util.Iterator;
import m.C0994H;
import p3.AbstractC1306n;
import p3.AbstractC1307o;

/* loaded from: classes.dex */
public class I extends F implements Iterable, D3.a {

    /* renamed from: B, reason: collision with root package name */
    public static final /* synthetic */ int f479B = 0;

    /* renamed from: A, reason: collision with root package name */
    public String f480A;

    /* renamed from: x, reason: collision with root package name */
    public final C0994H f481x;

    /* renamed from: y, reason: collision with root package name */
    public int f482y;

    /* renamed from: z, reason: collision with root package name */
    public String f483z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(c0 c0Var) {
        super(c0Var);
        C3.l.f(c0Var, "navGraphNavigator");
        this.f481x = new C0994H(0);
    }

    @Override // B2.F
    public final D d(C c5) {
        return i(c5, false, this);
    }

    @Override // B2.F
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof I)) {
            return false;
        }
        if (super.equals(obj)) {
            C0994H c0994h = this.f481x;
            int f5 = c0994h.f();
            I i5 = (I) obj;
            C0994H c0994h2 = i5.f481x;
            if (f5 == c0994h2.f() && this.f482y == i5.f482y) {
                Iterator it = ((J3.a) J3.m.t0(new C3.b(1, c0994h))).iterator();
                while (it.hasNext()) {
                    F f6 = (F) it.next();
                    if (!f6.equals(c0994h2.c(f6.f467t))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final F g(String str, boolean z4) {
        Object obj;
        I i5;
        C3.l.f(str, "route");
        C0994H c0994h = this.f481x;
        C3.l.f(c0994h, "<this>");
        Iterator it = ((J3.a) J3.m.t0(new C3.b(1, c0994h))).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            F f5 = (F) obj;
            if (K3.v.Z(false, f5.f468u, str) || f5.e(str) != null) {
                break;
            }
        }
        F f6 = (F) obj;
        if (f6 != null) {
            return f6;
        }
        if (!z4 || (i5 = this.f462o) == null || K3.o.u0(str)) {
            return null;
        }
        return i5.g(str, true);
    }

    public final F h(int i5, F f5, boolean z4) {
        C0994H c0994h = this.f481x;
        F f6 = (F) c0994h.c(i5);
        if (f6 != null) {
            return f6;
        }
        if (z4) {
            Iterator it = ((J3.a) J3.m.t0(new C3.b(1, c0994h))).iterator();
            while (true) {
                if (!it.hasNext()) {
                    f6 = null;
                    break;
                }
                F f7 = (F) it.next();
                f6 = (!(f7 instanceof I) || C3.l.a(f7, f5)) ? null : ((I) f7).h(i5, this, true);
                if (f6 != null) {
                    break;
                }
            }
        }
        if (f6 != null) {
            return f6;
        }
        I i6 = this.f462o;
        if (i6 == null || i6.equals(f5)) {
            return null;
        }
        I i7 = this.f462o;
        C3.l.c(i7);
        return i7.h(i5, this, z4);
    }

    @Override // B2.F
    public final int hashCode() {
        int i5 = this.f482y;
        C0994H c0994h = this.f481x;
        int f5 = c0994h.f();
        for (int i6 = 0; i6 < f5; i6++) {
            i5 = (((i5 * 31) + c0994h.d(i6)) * 31) + ((F) c0994h.g(i6)).hashCode();
        }
        return i5;
    }

    public final D i(C c5, boolean z4, F f5) {
        D d5;
        C3.l.f(f5, "lastVisited");
        D d6 = super.d(c5);
        ArrayList arrayList = new ArrayList();
        H h5 = new H(this);
        while (true) {
            if (!h5.hasNext()) {
                break;
            }
            F f6 = (F) h5.next();
            d5 = C3.l.a(f6, f5) ? null : f6.d(c5);
            if (d5 != null) {
                arrayList.add(d5);
            }
        }
        D d7 = (D) AbstractC1306n.v0(arrayList);
        I i5 = this.f462o;
        if (i5 != null && z4 && !i5.equals(f5)) {
            d5 = i5.i(c5, true, this);
        }
        return (D) AbstractC1306n.v0(AbstractC1307o.X(d6, d7, d5));
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new H(this);
    }

    public final D j(String str, boolean z4, F f5) {
        D d5;
        C3.l.f(str, "route");
        C3.l.f(f5, "lastVisited");
        D e5 = e(str);
        ArrayList arrayList = new ArrayList();
        H h5 = new H(this);
        while (true) {
            if (!h5.hasNext()) {
                break;
            }
            F f6 = (F) h5.next();
            d5 = C3.l.a(f6, f5) ? null : f6 instanceof I ? ((I) f6).j(str, false, this) : f6.e(str);
            if (d5 != null) {
                arrayList.add(d5);
            }
        }
        D d6 = (D) AbstractC1306n.v0(arrayList);
        I i5 = this.f462o;
        if (i5 != null && z4 && !i5.equals(f5)) {
            d5 = i5.j(str, true, this);
        }
        return (D) AbstractC1306n.v0(AbstractC1307o.X(e5, d6, d5));
    }

    public final void k(String str) {
        int hashCode;
        if (str == null) {
            hashCode = 0;
        } else {
            if (!(!str.equals(this.f468u))) {
                throw new IllegalArgumentException(("Start destination " + str + " cannot use the same route as the graph " + this).toString());
            }
            if (!(!K3.o.u0(str))) {
                throw new IllegalArgumentException("Cannot have an empty start destination route".toString());
            }
            hashCode = "android-app://androidx.navigation/".concat(str).hashCode();
        }
        this.f482y = hashCode;
        this.f480A = str;
    }

    @Override // B2.F
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        String str = this.f480A;
        F g5 = (str == null || K3.o.u0(str)) ? null : g(str, true);
        if (g5 == null) {
            g5 = h(this.f482y, this, false);
        }
        sb.append(" startDestination=");
        if (g5 == null) {
            String str2 = this.f480A;
            if (str2 != null) {
                sb.append(str2);
            } else {
                String str3 = this.f483z;
                if (str3 != null) {
                    sb.append(str3);
                } else {
                    sb.append("0x" + Integer.toHexString(this.f482y));
                }
            }
        } else {
            sb.append("{");
            sb.append(g5.toString());
            sb.append("}");
        }
        String sb2 = sb.toString();
        C3.l.e(sb2, "sb.toString()");
        return sb2;
    }
}
