package g0;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import e1.AbstractC0672c;
import e4.AbstractC0691c;
import f0.AbstractC0697a;
import f0.C0700d;
import f0.C0701e;
import h0.AbstractC0759b;
import h0.AbstractC0760c;
import h0.C0761d;
import h0.C0769l;
import h0.C0770m;
import h0.C0774q;
import i0.C0814g;
import i0.InterfaceC0811d;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

/* loaded from: classes.dex */
public abstract class L {

    /* renamed from: a, reason: collision with root package name */
    public static final d.F f9599a = new d.F(3);

    /* renamed from: b, reason: collision with root package name */
    public static Method f9600b;

    /* renamed from: c, reason: collision with root package name */
    public static Method f9601c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f9602d;

    public static final void A(Matrix matrix, float[] fArr) {
        matrix.getValues(fArr);
        float f5 = fArr[0];
        float f6 = fArr[1];
        float f7 = fArr[2];
        float f8 = fArr[3];
        float f9 = fArr[4];
        float f10 = fArr[5];
        float f11 = fArr[6];
        float f12 = fArr[7];
        float f13 = fArr[8];
        fArr[0] = f5;
        fArr[1] = f8;
        fArr[2] = 0.0f;
        fArr[3] = f11;
        fArr[4] = f6;
        fArr[5] = f9;
        fArr[6] = 0.0f;
        fArr[7] = f12;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = f7;
        fArr[13] = f10;
        fArr[14] = 0.0f;
        fArr[15] = f13;
    }

    public static final BlendMode B(int i5) {
        BlendMode blendMode;
        BlendMode blendMode2;
        BlendMode blendMode3;
        BlendMode blendMode4;
        BlendMode blendMode5;
        BlendMode blendMode6;
        BlendMode blendMode7;
        BlendMode blendMode8;
        BlendMode blendMode9;
        BlendMode blendMode10;
        BlendMode blendMode11;
        BlendMode blendMode12;
        BlendMode blendMode13;
        BlendMode blendMode14;
        BlendMode blendMode15;
        BlendMode blendMode16;
        BlendMode blendMode17;
        BlendMode blendMode18;
        BlendMode blendMode19;
        BlendMode blendMode20;
        BlendMode blendMode21;
        BlendMode blendMode22;
        BlendMode blendMode23;
        BlendMode blendMode24;
        BlendMode blendMode25;
        BlendMode blendMode26;
        BlendMode blendMode27;
        BlendMode blendMode28;
        BlendMode blendMode29;
        BlendMode blendMode30;
        if (p(i5, 0)) {
            blendMode30 = BlendMode.CLEAR;
            return blendMode30;
        }
        if (p(i5, 1)) {
            blendMode29 = BlendMode.SRC;
            return blendMode29;
        }
        if (p(i5, 2)) {
            blendMode28 = BlendMode.DST;
            return blendMode28;
        }
        if (p(i5, 3)) {
            blendMode27 = BlendMode.SRC_OVER;
            return blendMode27;
        }
        if (p(i5, 4)) {
            blendMode26 = BlendMode.DST_OVER;
            return blendMode26;
        }
        if (p(i5, 5)) {
            blendMode25 = BlendMode.SRC_IN;
            return blendMode25;
        }
        if (p(i5, 6)) {
            blendMode24 = BlendMode.DST_IN;
            return blendMode24;
        }
        if (p(i5, 7)) {
            blendMode23 = BlendMode.SRC_OUT;
            return blendMode23;
        }
        if (p(i5, 8)) {
            blendMode22 = BlendMode.DST_OUT;
            return blendMode22;
        }
        if (p(i5, 9)) {
            blendMode21 = BlendMode.SRC_ATOP;
            return blendMode21;
        }
        if (p(i5, 10)) {
            blendMode20 = BlendMode.DST_ATOP;
            return blendMode20;
        }
        if (p(i5, 11)) {
            blendMode19 = BlendMode.XOR;
            return blendMode19;
        }
        if (p(i5, 12)) {
            blendMode18 = BlendMode.PLUS;
            return blendMode18;
        }
        if (p(i5, 13)) {
            blendMode17 = BlendMode.MODULATE;
            return blendMode17;
        }
        if (p(i5, 14)) {
            blendMode16 = BlendMode.SCREEN;
            return blendMode16;
        }
        if (p(i5, 15)) {
            blendMode15 = BlendMode.OVERLAY;
            return blendMode15;
        }
        if (p(i5, 16)) {
            blendMode14 = BlendMode.DARKEN;
            return blendMode14;
        }
        if (p(i5, 17)) {
            blendMode13 = BlendMode.LIGHTEN;
            return blendMode13;
        }
        if (p(i5, 18)) {
            blendMode12 = BlendMode.COLOR_DODGE;
            return blendMode12;
        }
        if (p(i5, 19)) {
            blendMode11 = BlendMode.COLOR_BURN;
            return blendMode11;
        }
        if (p(i5, 20)) {
            blendMode10 = BlendMode.HARD_LIGHT;
            return blendMode10;
        }
        if (p(i5, 21)) {
            blendMode9 = BlendMode.SOFT_LIGHT;
            return blendMode9;
        }
        if (p(i5, 22)) {
            blendMode8 = BlendMode.DIFFERENCE;
            return blendMode8;
        }
        if (p(i5, 23)) {
            blendMode7 = BlendMode.EXCLUSION;
            return blendMode7;
        }
        if (p(i5, 24)) {
            blendMode6 = BlendMode.MULTIPLY;
            return blendMode6;
        }
        if (p(i5, 25)) {
            blendMode5 = BlendMode.HUE;
            return blendMode5;
        }
        if (p(i5, 26)) {
            blendMode4 = BlendMode.SATURATION;
            return blendMode4;
        }
        if (p(i5, 27)) {
            blendMode3 = BlendMode.COLOR;
            return blendMode3;
        }
        if (p(i5, 28)) {
            blendMode2 = BlendMode.LUMINOSITY;
            return blendMode2;
        }
        blendMode = BlendMode.SRC_OVER;
        return blendMode;
    }

    public static final Rect C(T0.i iVar) {
        return new Rect(iVar.f7200a, iVar.f7201b, iVar.f7202c, iVar.f7203d);
    }

    public static final Rect D(C0700d c0700d) {
        return new Rect((int) c0700d.f9517a, (int) c0700d.f9518b, (int) c0700d.f9519c, (int) c0700d.f9520d);
    }

    public static final RectF E(C0700d c0700d) {
        return new RectF(c0700d.f9517a, c0700d.f9518b, c0700d.f9519c, c0700d.f9520d);
    }

    public static final Shader.TileMode F(int i5) {
        if (u(i5, 0)) {
            return Shader.TileMode.CLAMP;
        }
        if (u(i5, 1)) {
            return Shader.TileMode.REPEAT;
        }
        if (u(i5, 2)) {
            return Shader.TileMode.MIRROR;
        }
        if (u(i5, 3) && Build.VERSION.SDK_INT >= 31) {
            return W.f9650a.b();
        }
        return Shader.TileMode.CLAMP;
    }

    public static final int G(long j5) {
        float[] fArr = C0761d.f9800a;
        return (int) (C0743u.b(j5, C0761d.f9802c) >>> 32);
    }

    public static final Bitmap.Config H(int i5) {
        return C.a(i5, 0) ? Bitmap.Config.ARGB_8888 : C.a(i5, 1) ? Bitmap.Config.ALPHA_8 : C.a(i5, 2) ? Bitmap.Config.RGB_565 : C.a(i5, 3) ? Bitmap.Config.RGBA_F16 : C.a(i5, 4) ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }

    public static final C0700d I(RectF rectF) {
        return new C0700d(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public static final PorterDuff.Mode J(int i5) {
        return p(i5, 0) ? PorterDuff.Mode.CLEAR : p(i5, 1) ? PorterDuff.Mode.SRC : p(i5, 2) ? PorterDuff.Mode.DST : p(i5, 3) ? PorterDuff.Mode.SRC_OVER : p(i5, 4) ? PorterDuff.Mode.DST_OVER : p(i5, 5) ? PorterDuff.Mode.SRC_IN : p(i5, 6) ? PorterDuff.Mode.DST_IN : p(i5, 7) ? PorterDuff.Mode.SRC_OUT : p(i5, 8) ? PorterDuff.Mode.DST_OUT : p(i5, 9) ? PorterDuff.Mode.SRC_ATOP : p(i5, 10) ? PorterDuff.Mode.DST_ATOP : p(i5, 11) ? PorterDuff.Mode.XOR : p(i5, 12) ? PorterDuff.Mode.ADD : p(i5, 14) ? PorterDuff.Mode.SCREEN : p(i5, 15) ? PorterDuff.Mode.OVERLAY : p(i5, 16) ? PorterDuff.Mode.DARKEN : p(i5, 17) ? PorterDuff.Mode.LIGHTEN : p(i5, 13) ? PorterDuff.Mode.MULTIPLY : PorterDuff.Mode.SRC_OVER;
    }

    public static String K(int i5) {
        return u(i5, 0) ? "Clamp" : u(i5, 1) ? "Repeated" : u(i5, 2) ? "Mirror" : u(i5, 3) ? "Decal" : "Unknown";
    }

    public static final void L(List list, List list2) {
        if (list2 == null) {
            if (list.size() < 2) {
                throw new IllegalArgumentException("colors must have length of at least 2 if colorStops is omitted.");
            }
        } else if (list.size() != list2.size()) {
            throw new IllegalArgumentException("colors and colorStops arguments must have equal length.");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001c, code lost:
    
        if (r3 <= 1.0000008f) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000b, code lost:
    
        if (r3 >= (-8.34465E-7f)) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x000d, code lost:
    
        r3 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x000f, code lost:
    
        r3 = Float.NaN;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int M(float r3, float[] r4, int r5) {
        /*
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            r2 = 2143289344(0x7fc00000, float:NaN)
            if (r1 >= 0) goto L11
            r1 = -1251999744(0xffffffffb5600000, float:-8.34465E-7)
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 < 0) goto Lf
        Ld:
            r3 = r0
            goto L1f
        Lf:
            r3 = r2
            goto L1f
        L11:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto L1f
            r1 = 1065353223(0x3f800007, float:1.0000008)
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 > 0) goto Lf
            goto Ld
        L1f:
            r4[r5] = r3
            boolean r3 = java.lang.Float.isNaN(r3)
            r3 = r3 ^ 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: g0.L.M(float, float[], int):int");
    }

    public static final C0726c a(C0730g c0730g) {
        Canvas canvas = AbstractC0727d.f9659a;
        C0726c c0726c = new C0726c();
        c0726c.f9656a = new Canvas(l(c0730g));
        return c0726c;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long b(float r20, float r21, float r22, float r23, h0.AbstractC0760c r24) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g0.L.b(float, float, float, float, h0.c):long");
    }

    public static final long c(int i5) {
        long j5 = i5 << 32;
        int i6 = C0743u.f9688h;
        return j5;
    }

    public static final long d(long j5) {
        long j6 = j5 << 32;
        int i5 = C0743u.f9688h;
        return j6;
    }

    public static long e(int i5, int i6, int i7) {
        return c(((i5 & 255) << 16) | (-16777216) | ((i6 & 255) << 8) | (i7 & 255));
    }

    public static C0730g f(int i5, int i6, int i7) {
        C0774q c0774q = C0761d.f9802c;
        H(i7);
        return new C0730g(AbstractC0734k.b(i5, i6, i7, true, c0774q));
    }

    public static final x1.q g() {
        return new x1.q(new Paint(7));
    }

    public static final C0732i h() {
        return new C0732i(new Path());
    }

    public static final long i(float f5, float f6) {
        long floatToRawIntBits = (Float.floatToRawIntBits(f6) & 4294967295L) | (Float.floatToRawIntBits(f5) << 32);
        int i5 = X.f9652c;
        return floatToRawIntBits;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long j(float r18, float r19, float r20, float r21, h0.AbstractC0760c r22) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g0.L.j(float, float, float, float, h0.c):long");
    }

    public static final float k(float[] fArr, int i5, float[] fArr2, int i6) {
        int i7 = i5 * 4;
        return (fArr[i7 + 3] * fArr2[12 + i6]) + (fArr[i7 + 2] * fArr2[8 + i6]) + (fArr[i7 + 1] * fArr2[4 + i6]) + (fArr[i7] * fArr2[i6]);
    }

    public static final Bitmap l(C0730g c0730g) {
        if (c0730g instanceof C0730g) {
            return c0730g.f9664a;
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
    }

    public static final long m(long j5, long j6) {
        float f5;
        float f6;
        long b5 = C0743u.b(j5, C0743u.g(j6));
        float e5 = C0743u.e(j6);
        float e6 = C0743u.e(b5);
        float f7 = 1.0f - e6;
        float f8 = (e5 * f7) + e6;
        float i5 = C0743u.i(b5);
        float i6 = C0743u.i(j6);
        float f9 = 0.0f;
        if (f8 == 0.0f) {
            f5 = 0.0f;
        } else {
            f5 = (((i6 * e5) * f7) + (i5 * e6)) / f8;
        }
        float h5 = C0743u.h(b5);
        float h6 = C0743u.h(j6);
        if (f8 == 0.0f) {
            f6 = 0.0f;
        } else {
            f6 = (((h6 * e5) * f7) + (h5 * e6)) / f8;
        }
        float f10 = C0743u.f(b5);
        float f11 = C0743u.f(j6);
        if (f8 != 0.0f) {
            f9 = (((f11 * e5) * f7) + (f10 * e6)) / f8;
        }
        return j(f5, f6, f9, f8, C0743u.g(j6));
    }

    public static void n(InterfaceC0811d interfaceC0811d, I i5, long j5) {
        J j6;
        C0814g c0814g = C0814g.f9978a;
        if (i5 instanceof G) {
            C0700d c0700d = ((G) i5).f9592a;
            interfaceC0811d.r0(j5, e3.d.r(c0700d.f9517a, c0700d.f9518b), AbstractC0691c.i(c0700d.d(), c0700d.c()), 1.0f, c0814g, null, 3);
            return;
        }
        if (i5 instanceof H) {
            H h5 = (H) i5;
            j6 = h5.f9594b;
            if (j6 == null) {
                C0701e c0701e = h5.f9593a;
                float b5 = AbstractC0697a.b(c0701e.f9528h);
                interfaceC0811d.p(j5, e3.d.r(c0701e.f9521a, c0701e.f9522b), AbstractC0691c.i(c0701e.b(), c0701e.a()), AbstractC0672c.b(b5, b5), c0814g, 1.0f, null, 3);
                return;
            }
        } else {
            if (!(i5 instanceof F)) {
                throw new RuntimeException();
            }
            j6 = ((F) i5).f9591a;
        }
        interfaceC0811d.V(j6, j5, 1.0f, c0814g, null, 3);
    }

    public static void o(Canvas canvas, boolean z4) {
        Method method;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 29) {
            C0742t.f9681a.a(canvas, z4);
            return;
        }
        if (!f9602d) {
            try {
                if (i5 == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    f9600b = (Method) declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    f9601c = (Method) declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    f9600b = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    f9601c = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method2 = f9600b;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = f9601c;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            f9602d = true;
        }
        if (z4) {
            try {
                Method method4 = f9600b;
                if (method4 != null) {
                    method4.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z4 || (method = f9601c) == null) {
            return;
        }
        method.invoke(canvas, null);
    }

    public static final boolean p(int i5, int i6) {
        return i5 == i6;
    }

    public static final boolean q(int i5, int i6) {
        return i5 == i6;
    }

    public static final boolean r(int i5, int i6) {
        return i5 == i6;
    }

    public static final boolean s(int i5, int i6) {
        return i5 == i6;
    }

    public static final boolean t(int i5, int i6) {
        return i5 == i6;
    }

    public static final boolean u(int i5, int i6) {
        return i5 == i6;
    }

    public static long v() {
        return C0743u.f9682b;
    }

    public static final long w(long j5, long j6, float f5) {
        C0769l c0769l = C0761d.f9819t;
        long b5 = C0743u.b(j5, c0769l);
        long b6 = C0743u.b(j6, c0769l);
        float e5 = C0743u.e(b5);
        float i5 = C0743u.i(b5);
        float h5 = C0743u.h(b5);
        float f6 = C0743u.f(b5);
        float e6 = C0743u.e(b6);
        float i6 = C0743u.i(b6);
        float h6 = C0743u.h(b6);
        float f7 = C0743u.f(b6);
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        if (f5 > 1.0f) {
            f5 = 1.0f;
        }
        return C0743u.b(j(E3.a.Z(i5, i6, f5), E3.a.Z(h5, h6, f5), E3.a.Z(f6, f7, f5), E3.a.Z(e5, e6, f5), c0769l), C0743u.g(j6));
    }

    public static final float x(long j5) {
        AbstractC0760c g5 = C0743u.g(j5);
        if (!AbstractC0759b.a(g5.f9798b, AbstractC0759b.f9792a)) {
            throw new IllegalArgumentException("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) AbstractC0759b.b(g5.f9798b)));
        }
        double i5 = C0743u.i(j5);
        C0770m c0770m = ((C0774q) g5).f9860p;
        double g6 = c0770m.g(i5);
        float g7 = (float) ((c0770m.g(C0743u.f(j5)) * 0.0722d) + (c0770m.g(C0743u.h(j5)) * 0.7152d) + (g6 * 0.2126d));
        if (g7 < 0.0f) {
            g7 = 0.0f;
        }
        if (g7 > 1.0f) {
            return 1.0f;
        }
        return g7;
    }

    public static final int[] y(List list) {
        int size = list.size();
        int[] iArr = new int[size];
        for (int i5 = 0; i5 < size; i5++) {
            iArr[i5] = G(((C0743u) list.get(i5)).f9689a);
        }
        return iArr;
    }

    public static final void z(Matrix matrix, float[] fArr) {
        float f5 = fArr[0];
        float f6 = fArr[1];
        float f7 = fArr[2];
        float f8 = fArr[3];
        float f9 = fArr[4];
        float f10 = fArr[5];
        float f11 = fArr[6];
        float f12 = fArr[7];
        float f13 = fArr[8];
        float f14 = fArr[12];
        float f15 = fArr[13];
        float f16 = fArr[15];
        fArr[0] = f5;
        fArr[1] = f9;
        fArr[2] = f14;
        fArr[3] = f6;
        fArr[4] = f10;
        fArr[5] = f15;
        fArr[6] = f8;
        fArr[7] = f12;
        fArr[8] = f16;
        matrix.setValues(fArr);
        fArr[0] = f5;
        fArr[1] = f6;
        fArr[2] = f7;
        fArr[3] = f8;
        fArr[4] = f9;
        fArr[5] = f10;
        fArr[6] = f11;
        fArr[7] = f12;
        fArr[8] = f13;
    }
}
