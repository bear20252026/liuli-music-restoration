package O;

import N.AbstractC0375s;
import N.C0344c;
import N.C0346d;
import N.C0372q;
import N.N;
import N.X;
import N.Y;
import a.AbstractC0474a;
import java.util.ArrayList;

/* renamed from: O.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0422b {

    /* renamed from: a, reason: collision with root package name */
    public final C0372q f6142a;

    /* renamed from: b, reason: collision with root package name */
    public C0421a f6143b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f6144c;

    /* renamed from: f, reason: collision with root package name */
    public int f6147f;

    /* renamed from: g, reason: collision with root package name */
    public int f6148g;

    /* renamed from: l, reason: collision with root package name */
    public int f6153l;

    /* renamed from: d, reason: collision with root package name */
    public final N f6145d = new N();

    /* renamed from: e, reason: collision with root package name */
    public boolean f6146e = true;

    /* renamed from: h, reason: collision with root package name */
    public final L1.c f6149h = new L1.c(1);

    /* renamed from: i, reason: collision with root package name */
    public int f6150i = -1;

    /* renamed from: j, reason: collision with root package name */
    public int f6151j = -1;

    /* renamed from: k, reason: collision with root package name */
    public int f6152k = -1;

    public C0422b(C0372q c0372q, C0421a c0421a) {
        this.f6142a = c0372q;
        this.f6143b = c0421a;
    }

    public final void a(ArrayList arrayList, V.b bVar) {
        C0421a c0421a = this.f6143b;
        c0421a.getClass();
        if (!arrayList.isEmpty()) {
            C0427g c0427g = C0427g.f6159c;
            H h5 = c0421a.f6141o;
            h5.O(c0427g);
            AbstractC0474a.H(h5, 1, arrayList);
            AbstractC0474a.H(h5, 0, bVar);
            int i5 = h5.f6139u;
            int i6 = c0427g.f6131a;
            int H = H.H(h5, i6);
            int i7 = c0427g.f6132b;
            if (i5 == H && h5.f6140v == H.H(h5, i7)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i8 = 0;
            for (int i9 = 0; i9 < i6; i9++) {
                if (((1 << i9) & h5.f6139u) != 0) {
                    if (i8 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c0427g.b(i9));
                    i8++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder m2 = B1.s.m(sb2, "StringBuilder().apply(builderAction).toString()");
            int i10 = 0;
            for (int i11 = 0; i11 < i7; i11++) {
                if (((1 << i11) & h5.f6140v) != 0) {
                    if (i8 > 0) {
                        m2.append(", ");
                    }
                    m2.append(c0427g.c(i11));
                    i10++;
                }
            }
            String sb3 = m2.toString();
            C3.l.e(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(c0427g);
            sb4.append(". Not all arguments were provided. Missing ");
            B1.s.s(sb4, i8, " int arguments (", sb2, ") and ");
            B1.s.u(sb4, i10, " object arguments (", sb3, ").");
            throw null;
        }
    }

    public final void b(X x4, AbstractC0375s abstractC0375s, Y y2, Y y4) {
        C0421a c0421a = this.f6143b;
        c0421a.getClass();
        C0428h c0428h = C0428h.f6160c;
        H h5 = c0421a.f6141o;
        h5.O(c0428h);
        AbstractC0474a.H(h5, 0, x4);
        AbstractC0474a.H(h5, 1, abstractC0375s);
        AbstractC0474a.H(h5, 3, y4);
        AbstractC0474a.H(h5, 2, y2);
        int i5 = h5.f6139u;
        int i6 = c0428h.f6131a;
        int H = H.H(h5, i6);
        int i7 = c0428h.f6132b;
        if (i5 == H && h5.f6140v == H.H(h5, i7)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i8 = 0;
        for (int i9 = 0; i9 < i6; i9++) {
            if (((1 << i9) & h5.f6139u) != 0) {
                if (i8 > 0) {
                    sb.append(", ");
                }
                sb.append(c0428h.b(i9));
                i8++;
            }
        }
        String sb2 = sb.toString();
        StringBuilder m2 = B1.s.m(sb2, "StringBuilder().apply(builderAction).toString()");
        int i10 = 0;
        for (int i11 = 0; i11 < i7; i11++) {
            if (((1 << i11) & h5.f6140v) != 0) {
                if (i8 > 0) {
                    m2.append(", ");
                }
                m2.append(c0428h.c(i11));
                i10++;
            }
        }
        String sb3 = m2.toString();
        C3.l.e(sb3, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb4 = new StringBuilder("Error while pushing ");
        sb4.append(c0428h);
        sb4.append(". Not all arguments were provided. Missing ");
        B1.s.s(sb4, i8, " int arguments (", sb2, ") and ");
        B1.s.u(sb4, i10, " object arguments (", sb3, ").");
        throw null;
    }

    public final void c(V.b bVar, C0344c c0344c) {
        f();
        C0421a c0421a = this.f6143b;
        c0421a.getClass();
        j jVar = j.f6162c;
        H h5 = c0421a.f6141o;
        h5.O(jVar);
        AbstractC0474a.H(h5, 0, bVar);
        AbstractC0474a.H(h5, 1, c0344c);
        int i5 = h5.f6139u;
        int i6 = jVar.f6131a;
        int H = H.H(h5, i6);
        int i7 = jVar.f6132b;
        if (i5 == H && h5.f6140v == H.H(h5, i7)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i8 = 0;
        for (int i9 = 0; i9 < i6; i9++) {
            if (((1 << i9) & h5.f6139u) != 0) {
                if (i8 > 0) {
                    sb.append(", ");
                }
                sb.append(jVar.b(i9));
                i8++;
            }
        }
        String sb2 = sb.toString();
        StringBuilder m2 = B1.s.m(sb2, "StringBuilder().apply(builderAction).toString()");
        int i10 = 0;
        for (int i11 = 0; i11 < i7; i11++) {
            if (((1 << i11) & h5.f6140v) != 0) {
                if (i8 > 0) {
                    m2.append(", ");
                }
                m2.append(jVar.c(i11));
                i10++;
            }
        }
        String sb3 = m2.toString();
        C3.l.e(sb3, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb4 = new StringBuilder("Error while pushing ");
        sb4.append(jVar);
        sb4.append(". Not all arguments were provided. Missing ");
        B1.s.s(sb4, i8, " int arguments (", sb2, ") and ");
        B1.s.u(sb4, i10, " object arguments (", sb3, ").");
        throw null;
    }

    public final void d(C0421a c0421a, V.b bVar) {
        C0421a c0421a2 = this.f6143b;
        c0421a2.getClass();
        if (c0421a.f6141o.L()) {
            C0426f c0426f = C0426f.f6158c;
            H h5 = c0421a2.f6141o;
            h5.O(c0426f);
            AbstractC0474a.H(h5, 0, c0421a);
            AbstractC0474a.H(h5, 1, bVar);
            int i5 = h5.f6139u;
            int i6 = c0426f.f6131a;
            int H = H.H(h5, i6);
            int i7 = c0426f.f6132b;
            if (i5 == H && h5.f6140v == H.H(h5, i7)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i8 = 0;
            for (int i9 = 0; i9 < i6; i9++) {
                if (((1 << i9) & h5.f6139u) != 0) {
                    if (i8 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c0426f.b(i9));
                    i8++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder m2 = B1.s.m(sb2, "StringBuilder().apply(builderAction).toString()");
            int i10 = 0;
            for (int i11 = 0; i11 < i7; i11++) {
                if (((1 << i11) & h5.f6140v) != 0) {
                    if (i8 > 0) {
                        m2.append(", ");
                    }
                    m2.append(c0426f.c(i11));
                    i10++;
                }
            }
            String sb3 = m2.toString();
            C3.l.e(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(c0426f);
            sb4.append(". Not all arguments were provided. Missing ");
            B1.s.s(sb4, i8, " int arguments (", sb2, ") and ");
            B1.s.u(sb4, i10, " object arguments (", sb3, ").");
            throw null;
        }
    }

    public final void e() {
        g();
        L1.c cVar = this.f6149h;
        if (!(!cVar.f4874n.isEmpty())) {
            this.f6148g++;
        } else {
            cVar.f4874n.remove(r0.size() - 1);
        }
    }

    public final void f() {
        C0422b c0422b = this;
        int i5 = c0422b.f6148g;
        int i6 = 0;
        if (i5 > 0) {
            C0421a c0421a = c0422b.f6143b;
            c0421a.getClass();
            E e5 = E.f6129c;
            H h5 = c0421a.f6141o;
            h5.O(e5);
            AbstractC0474a.G(h5, 0, i5);
            int i7 = h5.f6139u;
            int i8 = e5.f6131a;
            int H = H.H(h5, i8);
            int i9 = e5.f6132b;
            if (i7 != H || h5.f6140v != H.H(h5, i9)) {
                StringBuilder sb = new StringBuilder();
                int i10 = 0;
                while (i10 < i8) {
                    int i11 = i8;
                    if (((1 << i10) & h5.f6139u) != 0) {
                        if (i6 > 0) {
                            sb.append(", ");
                        }
                        sb.append(e5.b(i10));
                        i6++;
                    }
                    i10++;
                    i8 = i11;
                }
                String sb2 = sb.toString();
                StringBuilder m2 = B1.s.m(sb2, "StringBuilder().apply(builderAction).toString()");
                int i12 = 0;
                int i13 = 0;
                while (i13 < i9) {
                    int i14 = i9;
                    if (((1 << i13) & h5.f6140v) != 0) {
                        if (i6 > 0) {
                            m2.append(", ");
                        }
                        m2.append(e5.c(i13));
                        i12++;
                    }
                    i13++;
                    i9 = i14;
                }
                String sb3 = m2.toString();
                C3.l.e(sb3, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb4 = new StringBuilder("Error while pushing ");
                sb4.append(e5);
                sb4.append(". Not all arguments were provided. Missing ");
                B1.s.s(sb4, i6, " int arguments (", sb2, ") and ");
                B1.s.u(sb4, i12, " object arguments (", sb3, ").");
                throw null;
            }
            c0422b.f6148g = 0;
        } else {
            c0422b = this;
        }
        L1.c cVar = c0422b.f6149h;
        if (!cVar.f4874n.isEmpty()) {
            C0421a c0421a2 = c0422b.f6143b;
            ArrayList arrayList = cVar.f4874n;
            int size = arrayList.size();
            Object[] objArr = new Object[size];
            for (int i15 = 0; i15 < size; i15++) {
                objArr[i15] = arrayList.get(i15);
            }
            c0421a2.getClass();
            if (!(size == 0)) {
                k kVar = k.f6163c;
                H h6 = c0421a2.f6141o;
                h6.O(kVar);
                AbstractC0474a.H(h6, 0, objArr);
                int i16 = h6.f6139u;
                int i17 = kVar.f6131a;
                int H2 = H.H(h6, i17);
                int i18 = kVar.f6132b;
                if (i16 != H2 || h6.f6140v != H.H(h6, i18)) {
                    StringBuilder sb5 = new StringBuilder();
                    int i19 = 0;
                    for (int i20 = 0; i20 < i17; i20++) {
                        if (((1 << i20) & h6.f6139u) != 0) {
                            if (i19 > 0) {
                                sb5.append(", ");
                            }
                            sb5.append(kVar.b(i20));
                            i19++;
                        }
                    }
                    String sb6 = sb5.toString();
                    StringBuilder m5 = B1.s.m(sb6, "StringBuilder().apply(builderAction).toString()");
                    int i21 = 0;
                    int i22 = 0;
                    while (i21 < i18) {
                        int i23 = i18;
                        if (((1 << i21) & h6.f6140v) != 0) {
                            if (i19 > 0) {
                                m5.append(", ");
                            }
                            m5.append(kVar.c(i21));
                            i22++;
                        }
                        i21++;
                        i18 = i23;
                    }
                    String sb7 = m5.toString();
                    C3.l.e(sb7, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb8 = new StringBuilder("Error while pushing ");
                    sb8.append(kVar);
                    sb8.append(". Not all arguments were provided. Missing ");
                    B1.s.s(sb8, i19, " int arguments (", sb6, ") and ");
                    B1.s.u(sb8, i22, " object arguments (", sb7, ").");
                    throw null;
                }
            }
            arrayList.clear();
        }
    }

    public final void g() {
        int i5 = this.f6153l;
        if (i5 > 0) {
            int i6 = this.f6150i;
            if (i6 >= 0) {
                f();
                C0421a c0421a = this.f6143b;
                c0421a.getClass();
                x xVar = x.f6180c;
                H h5 = c0421a.f6141o;
                h5.O(xVar);
                AbstractC0474a.G(h5, 0, i6);
                AbstractC0474a.G(h5, 1, i5);
                int i7 = h5.f6139u;
                int i8 = xVar.f6131a;
                int H = H.H(h5, i8);
                int i9 = xVar.f6132b;
                if (i7 != H || h5.f6140v != H.H(h5, i9)) {
                    StringBuilder sb = new StringBuilder();
                    int i10 = 0;
                    int i11 = 0;
                    while (i10 < i8) {
                        int i12 = i8;
                        if (((1 << i10) & h5.f6139u) != 0) {
                            if (i11 > 0) {
                                sb.append(", ");
                            }
                            sb.append(xVar.b(i10));
                            i11++;
                        }
                        i10++;
                        i8 = i12;
                    }
                    String sb2 = sb.toString();
                    StringBuilder m2 = B1.s.m(sb2, "StringBuilder().apply(builderAction).toString()");
                    int i13 = 0;
                    int i14 = 0;
                    while (i14 < i9) {
                        int i15 = i9;
                        if (((1 << i14) & h5.f6140v) != 0) {
                            if (i11 > 0) {
                                m2.append(", ");
                            }
                            m2.append(xVar.c(i14));
                            i13++;
                        }
                        i14++;
                        i9 = i15;
                    }
                    String sb3 = m2.toString();
                    C3.l.e(sb3, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb4 = new StringBuilder("Error while pushing ");
                    sb4.append(xVar);
                    sb4.append(". Not all arguments were provided. Missing ");
                    B1.s.s(sb4, i11, " int arguments (", sb2, ") and ");
                    B1.s.u(sb4, i13, " object arguments (", sb3, ").");
                    throw null;
                }
                this.f6150i = -1;
            } else {
                int i16 = this.f6152k;
                int i17 = this.f6151j;
                f();
                C0421a c0421a2 = this.f6143b;
                c0421a2.getClass();
                u uVar = u.f6177c;
                H h6 = c0421a2.f6141o;
                h6.O(uVar);
                AbstractC0474a.G(h6, 1, i16);
                AbstractC0474a.G(h6, 0, i17);
                AbstractC0474a.G(h6, 2, i5);
                int i18 = h6.f6139u;
                int i19 = uVar.f6131a;
                int H2 = H.H(h6, i19);
                int i20 = uVar.f6132b;
                if (i18 != H2 || h6.f6140v != H.H(h6, i20)) {
                    int i21 = 0;
                    StringBuilder sb5 = new StringBuilder();
                    for (int i22 = 0; i22 < i19; i22++) {
                        if (((1 << i22) & h6.f6139u) != 0) {
                            if (i21 > 0) {
                                sb5.append(", ");
                            }
                            sb5.append(uVar.b(i22));
                            i21++;
                        }
                    }
                    String sb6 = sb5.toString();
                    StringBuilder m5 = B1.s.m(sb6, "StringBuilder().apply(builderAction).toString()");
                    int i23 = 0;
                    int i24 = 0;
                    while (i23 < i20) {
                        int i25 = i20;
                        if (((1 << i23) & h6.f6140v) != 0) {
                            if (i21 > 0) {
                                m5.append(", ");
                            }
                            m5.append(uVar.c(i23));
                            i24++;
                        }
                        i23++;
                        i20 = i25;
                    }
                    String sb7 = m5.toString();
                    C3.l.e(sb7, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb8 = new StringBuilder("Error while pushing ");
                    sb8.append(uVar);
                    sb8.append(". Not all arguments were provided. Missing ");
                    B1.s.s(sb8, i21, " int arguments (", sb6, ") and ");
                    B1.s.u(sb8, i24, " object arguments (", sb7, ").");
                    throw null;
                }
                this.f6151j = -1;
                this.f6152k = -1;
            }
            this.f6153l = 0;
        }
    }

    public final void h(boolean z4) {
        C0372q c0372q = this.f6142a;
        int i5 = z4 ? c0372q.f5671F.f5477i : c0372q.f5671F.f5475g;
        int i6 = i5 - this.f6147f;
        if (!(i6 >= 0)) {
            C0346d.y("Tried to seek backward");
            throw null;
        }
        if (i6 > 0) {
            C0421a c0421a = this.f6143b;
            c0421a.getClass();
            C0424d c0424d = C0424d.f6156c;
            H h5 = c0421a.f6141o;
            h5.O(c0424d);
            AbstractC0474a.G(h5, 0, i6);
            int i7 = h5.f6139u;
            int i8 = c0424d.f6131a;
            int H = H.H(h5, i8);
            int i9 = c0424d.f6132b;
            if (i7 == H && h5.f6140v == H.H(h5, i9)) {
                this.f6147f = i5;
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i10 = 0;
            for (int i11 = 0; i11 < i8; i11++) {
                if (((1 << i11) & h5.f6139u) != 0) {
                    if (i10 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c0424d.b(i11));
                    i10++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder m2 = B1.s.m(sb2, "StringBuilder().apply(builderAction).toString()");
            int i12 = 0;
            for (int i13 = 0; i13 < i9; i13++) {
                if (((1 << i13) & h5.f6140v) != 0) {
                    if (i10 > 0) {
                        m2.append(", ");
                    }
                    m2.append(c0424d.c(i13));
                    i12++;
                }
            }
            String sb3 = m2.toString();
            C3.l.e(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(c0424d);
            sb4.append(". Not all arguments were provided. Missing ");
            B1.s.s(sb4, i10, " int arguments (", sb2, ") and ");
            B1.s.u(sb4, i12, " object arguments (", sb3, ").");
            throw null;
        }
    }

    public final void i(int i5, int i6) {
        if (i6 > 0) {
            if (!(i5 >= 0)) {
                C0346d.y("Invalid remove index " + i5);
                throw null;
            }
            if (this.f6150i == i5) {
                this.f6153l += i6;
                return;
            }
            g();
            this.f6150i = i5;
            this.f6153l = i6;
        }
    }
}
