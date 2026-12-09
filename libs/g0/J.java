package g0;

import android.graphics.Path;
import android.graphics.RectF;
import f0.AbstractC0697a;
import f0.C0700d;
import f0.C0701e;
import p.AbstractC1254i;

/* loaded from: classes.dex */
public interface J {
    static void a(J j5, C0700d c0700d) {
        Path.Direction direction;
        C0732i c0732i = (C0732i) j5;
        float f5 = c0700d.f9517a;
        if (!Float.isNaN(f5)) {
            float f6 = c0700d.f9518b;
            if (!Float.isNaN(f6)) {
                float f7 = c0700d.f9519c;
                if (!Float.isNaN(f7)) {
                    float f8 = c0700d.f9520d;
                    if (!Float.isNaN(f8)) {
                        if (c0732i.f9668b == null) {
                            c0732i.f9668b = new RectF();
                        }
                        RectF rectF = c0732i.f9668b;
                        C3.l.c(rectF);
                        rectF.set(f5, f6, f7, f8);
                        RectF rectF2 = c0732i.f9668b;
                        C3.l.c(rectF2);
                        int c5 = AbstractC1254i.c(1);
                        if (c5 == 0) {
                            direction = Path.Direction.CCW;
                        } else {
                            if (c5 != 1) {
                                throw new RuntimeException();
                            }
                            direction = Path.Direction.CW;
                        }
                        c0732i.f9667a.addRect(rectF2, direction);
                        return;
                    }
                }
            }
        }
        throw new IllegalStateException("Invalid rectangle, make sure no value is NaN");
    }

    static void b(J j5, C0701e c0701e) {
        Path.Direction direction;
        C0732i c0732i = (C0732i) j5;
        if (c0732i.f9668b == null) {
            c0732i.f9668b = new RectF();
        }
        RectF rectF = c0732i.f9668b;
        C3.l.c(rectF);
        rectF.set(c0701e.f9521a, c0701e.f9522b, c0701e.f9523c, c0701e.f9524d);
        if (c0732i.f9669c == null) {
            c0732i.f9669c = new float[8];
        }
        float[] fArr = c0732i.f9669c;
        C3.l.c(fArr);
        long j6 = c0701e.f9525e;
        fArr[0] = AbstractC0697a.b(j6);
        fArr[1] = AbstractC0697a.c(j6);
        long j7 = c0701e.f9526f;
        fArr[2] = AbstractC0697a.b(j7);
        fArr[3] = AbstractC0697a.c(j7);
        long j8 = c0701e.f9527g;
        fArr[4] = AbstractC0697a.b(j8);
        fArr[5] = AbstractC0697a.c(j8);
        long j9 = c0701e.f9528h;
        fArr[6] = AbstractC0697a.b(j9);
        fArr[7] = AbstractC0697a.c(j9);
        RectF rectF2 = c0732i.f9668b;
        C3.l.c(rectF2);
        float[] fArr2 = c0732i.f9669c;
        C3.l.c(fArr2);
        int c5 = AbstractC1254i.c(1);
        if (c5 == 0) {
            direction = Path.Direction.CCW;
        } else {
            if (c5 != 1) {
                throw new RuntimeException();
            }
            direction = Path.Direction.CW;
        }
        c0732i.f9667a.addRoundRect(rectF2, fArr2, direction);
    }
}
