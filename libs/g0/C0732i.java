package g0;

import android.graphics.Path;
import android.graphics.RectF;
import f0.C0700d;

/* renamed from: g0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0732i implements J {

    /* renamed from: a, reason: collision with root package name */
    public final Path f9667a;

    /* renamed from: b, reason: collision with root package name */
    public RectF f9668b;

    /* renamed from: c, reason: collision with root package name */
    public float[] f9669c;

    public C0732i(Path path) {
        this.f9667a = path;
    }

    public final void c(float f5, float f6, float f7, float f8, float f9, float f10) {
        this.f9667a.cubicTo(f5, f6, f7, f8, f9, f10);
    }

    public final C0700d d() {
        if (this.f9668b == null) {
            this.f9668b = new RectF();
        }
        RectF rectF = this.f9668b;
        C3.l.c(rectF);
        this.f9667a.computeBounds(rectF, true);
        return new C0700d(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public final boolean e(J j5, J j6, int i5) {
        Path.Op op = i5 == 0 ? Path.Op.DIFFERENCE : i5 == 1 ? Path.Op.INTERSECT : i5 == 4 ? Path.Op.REVERSE_DIFFERENCE : i5 == 2 ? Path.Op.UNION : Path.Op.XOR;
        if (!(j5 instanceof C0732i)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path = ((C0732i) j5).f9667a;
        if (j6 instanceof C0732i) {
            return this.f9667a.op(path, ((C0732i) j6).f9667a, op);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    public final void f() {
        this.f9667a.reset();
    }

    public final void g(int i5) {
        this.f9667a.setFillType(i5 == 1 ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
    }
}
