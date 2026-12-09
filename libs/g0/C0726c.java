package g0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import f0.C0699c;
import f0.C0700d;

/* renamed from: g0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0726c implements r {

    /* renamed from: a, reason: collision with root package name */
    public Canvas f9656a = AbstractC0727d.f9659a;

    /* renamed from: b, reason: collision with root package name */
    public Rect f9657b;

    /* renamed from: c, reason: collision with root package name */
    public Rect f9658c;

    @Override // g0.r
    public final void a(C0700d c0700d, x1.q qVar) {
        Canvas canvas = this.f9656a;
        Paint paint = (Paint) qVar.f16700o;
        canvas.saveLayer(c0700d.f9517a, c0700d.f9518b, c0700d.f9519c, c0700d.f9520d, paint, 31);
    }

    @Override // g0.r
    public final void b(J j5, x1.q qVar) {
        Canvas canvas = this.f9656a;
        if (!(j5 instanceof C0732i)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((C0732i) j5).f9667a, (Paint) qVar.f16700o);
    }

    @Override // g0.r
    public final void c(float f5, float f6) {
        this.f9656a.scale(f5, f6);
    }

    @Override // g0.r
    public final void d(float f5, float f6, float f7, float f8, float f9, float f10, x1.q qVar) {
        this.f9656a.drawRoundRect(f5, f6, f7, f8, f9, f10, (Paint) qVar.f16700o);
    }

    @Override // g0.r
    public final void e(float f5) {
        this.f9656a.rotate(f5);
    }

    @Override // g0.r
    public final void f(C0730g c0730g, long j5, long j6, long j7, long j8, x1.q qVar) {
        if (this.f9657b == null) {
            this.f9657b = new Rect();
            this.f9658c = new Rect();
        }
        Canvas canvas = this.f9656a;
        Bitmap l5 = L.l(c0730g);
        Rect rect = this.f9657b;
        C3.l.c(rect);
        int i5 = (int) (j5 >> 32);
        rect.left = i5;
        int i6 = (int) (j5 & 4294967295L);
        rect.top = i6;
        rect.right = i5 + ((int) (j6 >> 32));
        rect.bottom = i6 + ((int) (j6 & 4294967295L));
        Rect rect2 = this.f9658c;
        C3.l.c(rect2);
        int i7 = (int) (j7 >> 32);
        rect2.left = i7;
        int i8 = (int) (j7 & 4294967295L);
        rect2.top = i8;
        rect2.right = i7 + ((int) (j8 >> 32));
        rect2.bottom = i8 + ((int) (j8 & 4294967295L));
        canvas.drawBitmap(l5, rect, rect2, (Paint) qVar.f16700o);
    }

    @Override // g0.r
    public final void g(float f5, float f6, float f7, float f8, x1.q qVar) {
        this.f9656a.drawRect(f5, f6, f7, f8, (Paint) qVar.f16700o);
    }

    @Override // g0.r
    public final void h(J j5, int i5) {
        Canvas canvas = this.f9656a;
        if (!(j5 instanceof C0732i)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((C0732i) j5).f9667a, i5 == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // g0.r
    public final void i(float f5, float f6, float f7, float f8, int i5) {
        this.f9656a.clipRect(f5, f6, f7, f8, i5 == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // g0.r
    public final void j(float f5, float f6) {
        this.f9656a.translate(f5, f6);
    }

    @Override // g0.r
    public final void k(float f5, long j5, x1.q qVar) {
        this.f9656a.drawCircle(C0699c.d(j5), C0699c.e(j5), f5, (Paint) qVar.f16700o);
    }

    @Override // g0.r
    public final void m() {
        this.f9656a.restore();
    }

    @Override // g0.r
    public final void n() {
        this.f9656a.save();
    }

    @Override // g0.r
    public final void o(C0730g c0730g, long j5, x1.q qVar) {
        this.f9656a.drawBitmap(L.l(c0730g), C0699c.d(j5), C0699c.e(j5), (Paint) qVar.f16700o);
    }

    @Override // g0.r
    public final void p() {
        L.o(this.f9656a, false);
    }

    @Override // g0.r
    public final void q(float f5, float f6, float f7, float f8, x1.q qVar) {
        this.f9656a.drawOval(f5, f6, f7, f8, (Paint) qVar.f16700o);
    }

    @Override // g0.r
    public final void r(float[] fArr) {
        int i5 = 0;
        while (i5 < 4) {
            int i6 = 0;
            while (i6 < 4) {
                if (fArr[(i5 * 4) + i6] != (i5 == i6 ? 1.0f : 0.0f)) {
                    Matrix matrix = new Matrix();
                    L.z(matrix, fArr);
                    this.f9656a.concat(matrix);
                    return;
                }
                i6++;
            }
            i5++;
        }
    }

    @Override // g0.r
    public final void s() {
        L.o(this.f9656a, true);
    }

    @Override // g0.r
    public final void t(float f5, float f6, float f7, float f8, float f9, float f10, boolean z4, x1.q qVar) {
        this.f9656a.drawArc(f5, f6, f7, f8, f9, f10, z4, (Paint) qVar.f16700o);
    }

    @Override // g0.r
    public final void u(long j5, long j6, x1.q qVar) {
        this.f9656a.drawLine(C0699c.d(j5), C0699c.e(j5), C0699c.d(j6), C0699c.e(j6), (Paint) qVar.f16700o);
    }

    public final Canvas w() {
        return this.f9656a;
    }

    public final void x(Canvas canvas) {
        this.f9656a = canvas;
    }
}
