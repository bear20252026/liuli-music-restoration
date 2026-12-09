package H0;

import G.C0188q;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.text.Layout;
import e4.AbstractC0691c;
import f0.C0699c;
import f0.C0700d;
import f1.AbstractC0703a;
import g0.AbstractC0739p;
import g0.C0740q;
import g0.P;
import g0.Q;
import g0.U;
import i0.AbstractC0812e;
import java.util.ArrayList;
import java.util.List;
import p3.AbstractC1306n;
import p3.AbstractC1307o;
import p3.AbstractC1312t;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final p f2896a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2897b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f2898c;

    /* renamed from: d, reason: collision with root package name */
    public final float f2899d;

    /* renamed from: e, reason: collision with root package name */
    public final float f2900e;

    /* renamed from: f, reason: collision with root package name */
    public final int f2901f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f2902g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f2903h;

    public n(p pVar, long j5, int i5, boolean z4) {
        boolean z5;
        int g5;
        this.f2896a = pVar;
        this.f2897b = i5;
        if (T0.a.j(j5) != 0 || T0.a.i(j5) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.".toString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) pVar.f2906n;
        int size = arrayList2.size();
        int i6 = 0;
        int i7 = 0;
        float f5 = 0.0f;
        while (i6 < size) {
            r rVar = (r) arrayList2.get(i6);
            s sVar = rVar.f2918a;
            int h5 = T0.a.h(j5);
            if (T0.a.c(j5)) {
                g5 = T0.a.g(j5) - ((int) Math.ceil(f5));
                if (g5 < 0) {
                    g5 = 0;
                }
            } else {
                g5 = T0.a.g(j5);
            }
            C0200a c0200a = new C0200a((P0.d) sVar, this.f2897b - i7, z4, J2.a.t(h5, g5, 5));
            float b5 = c0200a.b() + f5;
            I0.z zVar = c0200a.f2858d;
            int i8 = i7 + zVar.f3088g;
            arrayList.add(new q(c0200a, rVar.f2919b, rVar.f2920c, i7, i8, f5, b5));
            if (zVar.f3085d) {
                i7 = i8;
            } else {
                i7 = i8;
                if (i7 != this.f2897b || i6 == AbstractC1307o.V((ArrayList) this.f2896a.f2906n)) {
                    i6++;
                    f5 = b5;
                }
            }
            z5 = true;
            f5 = b5;
            break;
        }
        z5 = false;
        this.f2900e = f5;
        this.f2901f = i7;
        this.f2898c = z5;
        this.f2903h = arrayList;
        this.f2899d = T0.a.h(j5);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i9 = 0; i9 < size2; i9++) {
            q qVar = (q) arrayList.get(i9);
            List list = qVar.f2911a.f2860f;
            ArrayList arrayList4 = new ArrayList(list.size());
            int size3 = list.size();
            for (int i10 = 0; i10 < size3; i10++) {
                C0700d c0700d = (C0700d) list.get(i10);
                arrayList4.add(c0700d != null ? c0700d.i(e3.d.r(0.0f, qVar.f2916f)) : null);
            }
            AbstractC1312t.e0(arrayList3, arrayList4);
        }
        if (arrayList3.size() < ((List) this.f2896a.f2908p).size()) {
            int size4 = ((List) this.f2896a.f2908p).size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size4);
            for (int i11 = 0; i11 < size4; i11++) {
                arrayList5.add(null);
            }
            arrayList3 = AbstractC1306n.x0(arrayList3, arrayList5);
        }
        this.f2902g = arrayList3;
    }

    public static void g(n nVar, g0.r rVar, long j5, Q q5, S0.j jVar, AbstractC0812e abstractC0812e) {
        nVar.getClass();
        rVar.n();
        ArrayList arrayList = nVar.f2903h;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            q qVar = (q) arrayList.get(i5);
            qVar.f2911a.f(rVar, j5, q5, jVar, abstractC0812e, 3);
            rVar.j(0.0f, qVar.f2911a.b());
        }
        rVar.m();
    }

    public static void h(n nVar, g0.r rVar, AbstractC0739p abstractC0739p, float f5, Q q5, S0.j jVar, AbstractC0812e abstractC0812e) {
        nVar.getClass();
        rVar.n();
        ArrayList arrayList = nVar.f2903h;
        if (arrayList.size() <= 1) {
            P0.k.b(nVar, rVar, abstractC0739p, f5, q5, jVar, abstractC0812e, 3);
        } else if (abstractC0739p instanceof U) {
            P0.k.b(nVar, rVar, abstractC0739p, f5, q5, jVar, abstractC0812e, 3);
        } else if (abstractC0739p instanceof P) {
            int size = arrayList.size();
            float f6 = 0.0f;
            float f7 = 0.0f;
            for (int i5 = 0; i5 < size; i5++) {
                q qVar = (q) arrayList.get(i5);
                f7 += qVar.f2911a.b();
                f6 = Math.max(f6, qVar.f2911a.d());
            }
            Shader b5 = ((P) abstractC0739p).b(AbstractC0691c.i(f6, f7));
            Matrix matrix = new Matrix();
            b5.getLocalMatrix(matrix);
            int size2 = arrayList.size();
            for (int i6 = 0; i6 < size2; i6++) {
                q qVar2 = (q) arrayList.get(i6);
                qVar2.f2911a.g(rVar, new C0740q(b5), f5, q5, jVar, abstractC0812e, 3);
                C0200a c0200a = qVar2.f2911a;
                rVar.j(0.0f, c0200a.b());
                matrix.setTranslate(0.0f, -c0200a.b());
                b5.setLocalMatrix(matrix);
            }
        }
        rVar.m();
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [C3.u, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0, types: [C3.t, java.lang.Object] */
    public final void a(long j5, float[] fArr) {
        i(I.e(j5));
        j(I.d(j5));
        ?? obj = new Object();
        obj.f1299n = 0;
        q0.c.v(this.f2903h, j5, new m(j5, fArr, (C3.u) obj, (C3.t) new Object()));
    }

    public final float b(int i5) {
        k(i5);
        ArrayList arrayList = this.f2903h;
        q qVar = (q) arrayList.get(q0.c.t(i5, arrayList));
        C0200a c0200a = qVar.f2911a;
        return c0200a.f2858d.e(i5 - qVar.f2914d) + qVar.f2916f;
    }

    public final int c(float f5) {
        ArrayList arrayList = this.f2903h;
        q qVar = (q) arrayList.get(q0.c.u(arrayList, f5));
        int i5 = qVar.f2913c - qVar.f2912b;
        int i6 = qVar.f2914d;
        if (i5 == 0) {
            return i6;
        }
        float f6 = f5 - qVar.f2916f;
        I0.z zVar = qVar.f2911a.f2858d;
        return i6 + zVar.f3087f.getLineForVertical(((int) f6) - zVar.f3089h);
    }

    public final float d(int i5) {
        k(i5);
        ArrayList arrayList = this.f2903h;
        q qVar = (q) arrayList.get(q0.c.t(i5, arrayList));
        C0200a c0200a = qVar.f2911a;
        return c0200a.f2858d.g(i5 - qVar.f2914d) + qVar.f2916f;
    }

    public final int e(long j5) {
        ArrayList arrayList = this.f2903h;
        q qVar = (q) arrayList.get(q0.c.u(arrayList, C0699c.e(j5)));
        int i5 = qVar.f2913c;
        int i6 = qVar.f2912b;
        if (i5 - i6 == 0) {
            return i6;
        }
        long r5 = e3.d.r(C0699c.d(j5), C0699c.e(j5) - qVar.f2916f);
        C0200a c0200a = qVar.f2911a;
        c0200a.getClass();
        int e5 = (int) C0699c.e(r5);
        I0.z zVar = c0200a.f2858d;
        int i7 = e5 - zVar.f3089h;
        Layout layout = zVar.f3087f;
        int lineForVertical = layout.getLineForVertical(i7);
        return i6 + layout.getOffsetForHorizontal(lineForVertical, (zVar.b(lineForVertical) * (-1)) + C0699c.d(r5));
    }

    public final long f(C0700d c0700d, int i5, C0188q c0188q) {
        long j5;
        long j6;
        ArrayList arrayList = this.f2903h;
        int u4 = q0.c.u(arrayList, c0700d.f9518b);
        float f5 = ((q) arrayList.get(u4)).f2917g;
        float f6 = c0700d.f9520d;
        if (f5 >= f6 || u4 == AbstractC1307o.V(arrayList)) {
            q qVar = (q) arrayList.get(u4);
            return qVar.a(qVar.f2911a.c(c0700d.i(e3.d.r(0.0f, -qVar.f2916f)), i5, c0188q), true);
        }
        int u5 = q0.c.u(arrayList, f6);
        long j7 = I.f2846b;
        while (true) {
            j5 = I.f2846b;
            if (!I.a(j7, j5) || u4 > u5) {
                break;
            }
            q qVar2 = (q) arrayList.get(u4);
            j7 = qVar2.a(qVar2.f2911a.c(c0700d.i(e3.d.r(0.0f, -qVar2.f2916f)), i5, c0188q), true);
            u4++;
        }
        if (I.a(j7, j5)) {
            return j5;
        }
        while (true) {
            j6 = I.f2846b;
            if (!I.a(j5, j6) || u4 > u5) {
                break;
            }
            q qVar3 = (q) arrayList.get(u5);
            j5 = qVar3.a(qVar3.f2911a.c(c0700d.i(e3.d.r(0.0f, -qVar3.f2916f)), i5, c0188q), true);
            u5--;
        }
        return I.a(j5, j6) ? j7 : J2.a.w((int) (j7 >> 32), (int) (4294967295L & j5));
    }

    public final void i(int i5) {
        p pVar = this.f2896a;
        if (i5 < 0 || i5 >= ((C0205f) pVar.f2907o).f2873a.length()) {
            StringBuilder j5 = AbstractC0703a.j("offset(", i5, ") is out of bounds [0, ");
            j5.append(((C0205f) pVar.f2907o).f2873a.length());
            j5.append(')');
            throw new IllegalArgumentException(j5.toString().toString());
        }
    }

    public final void j(int i5) {
        p pVar = this.f2896a;
        if (i5 < 0 || i5 > ((C0205f) pVar.f2907o).f2873a.length()) {
            StringBuilder j5 = AbstractC0703a.j("offset(", i5, ") is out of bounds [0, ");
            j5.append(((C0205f) pVar.f2907o).f2873a.length());
            j5.append(']');
            throw new IllegalArgumentException(j5.toString().toString());
        }
    }

    public final void k(int i5) {
        int i6 = this.f2901f;
        if (i5 < 0 || i5 >= i6) {
            throw new IllegalArgumentException(("lineIndex(" + i5 + ") is out of bounds [0, " + i6 + ')').toString());
        }
    }
}
