package F1;

import android.graphics.Matrix;
import c3.AbstractC0582K;
import c3.C0580I;
import c3.f0;
import c3.k0;
import u1.C1537y;
import z0.AbstractC1798K;

/* loaded from: classes.dex */
public final class L {

    /* renamed from: a, reason: collision with root package name */
    public boolean f2279a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f2280b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f2281c;

    /* renamed from: d, reason: collision with root package name */
    public Object f2282d;

    /* renamed from: e, reason: collision with root package name */
    public Object f2283e;

    /* renamed from: f, reason: collision with root package name */
    public Object f2284f;

    /* renamed from: g, reason: collision with root package name */
    public Object f2285g;

    /* renamed from: h, reason: collision with root package name */
    public Object f2286h;

    public L(B3.e eVar) {
        this.f2282d = eVar;
        this.f2279a = true;
        this.f2280b = true;
        this.f2281c = true;
    }

    public C1537y a() {
        return new C1537y(this);
    }

    public float[] b(Object obj) {
        float[] fArr = (float[]) this.f2286h;
        if (fArr == null) {
            fArr = g0.E.a();
            this.f2286h = fArr;
        }
        if (this.f2280b) {
            this.f2281c = AbstractC1798K.q(c(obj), fArr);
            this.f2280b = false;
        }
        if (this.f2281c) {
            return fArr;
        }
        return null;
    }

    public float[] c(Object obj) {
        float[] fArr = (float[]) this.f2285g;
        if (fArr == null) {
            fArr = g0.E.a();
            this.f2285g = fArr;
        }
        if (!this.f2279a) {
            return fArr;
        }
        Matrix matrix = (Matrix) this.f2283e;
        if (matrix == null) {
            matrix = new Matrix();
            this.f2283e = matrix;
        }
        ((B3.e) this.f2282d).invoke(obj, matrix);
        Matrix matrix2 = (Matrix) this.f2284f;
        if (matrix2 == null || !matrix.equals(matrix2)) {
            g0.L.A(matrix, fArr);
            this.f2283e = matrix2;
            this.f2284f = matrix;
        }
        this.f2279a = false;
        return fArr;
    }

    public void d() {
        this.f2279a = true;
        this.f2280b = true;
    }

    public L() {
        this.f2284f = k0.f8881t;
        this.f2280b = true;
        C0580I c0580i = AbstractC0582K.f8806o;
        this.f2285g = f0.f8859r;
    }
}
