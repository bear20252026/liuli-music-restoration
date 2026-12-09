package J2;

import B1.s;
import B2.C;
import B2.C0041e;
import B2.C0043g;
import B2.C0058w;
import B2.C0059x;
import B2.J;
import B2.d0;
import B3.e;
import C2.i;
import C2.j;
import C3.f;
import C3.l;
import C3.x;
import C3.z;
import E.v;
import G.K;
import G.L;
import H0.I;
import K.C0226b;
import K3.o;
import N.C0346d;
import N.C0372q;
import N.C0374r0;
import N.G0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import N0.y;
import W.m;
import a.AbstractC0474a;
import a4.B;
import a4.f0;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.view.inputmethod.ExtractedText;
import b4.n;
import b4.r;
import d0.C0635a;
import e3.g;
import f1.AbstractC0703a;
import g0.C0743u;
import g0.U;
import java.io.ByteArrayInputStream;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import m0.AbstractC1017F;
import m0.C1024d;
import m0.C1025e;
import o1.C1217c;
import o1.C1221g;
import p3.AbstractC1287A;
import p3.C1314v;
import r1.C1380a;
import u1.N;
import v.AbstractC1557c;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* loaded from: classes.dex */
public abstract class a implements Z3.d, Z3.b {

    /* renamed from: a, reason: collision with root package name */
    public static C1025e f3366a;

    /* renamed from: b, reason: collision with root package name */
    public static C1025e f3367b;

    /* renamed from: c, reason: collision with root package name */
    public static C1025e f3368c;

    /* renamed from: d, reason: collision with root package name */
    public static C1025e f3369d;

    /* renamed from: e, reason: collision with root package name */
    public static C1025e f3370e;

    /* renamed from: f, reason: collision with root package name */
    public static C1025e f3371f;

    /* renamed from: g, reason: collision with root package name */
    public static C1025e f3372g;

    /* renamed from: h, reason: collision with root package name */
    public static C1025e f3373h;

    /* renamed from: i, reason: collision with root package name */
    public static C1025e f3374i;

    public static final int A(int i5) {
        if (i5 < 8191) {
            return 262142;
        }
        if (i5 < 32767) {
            return 65534;
        }
        if (i5 < 65535) {
            return 32766;
        }
        if (i5 < 262143) {
            return 8190;
        }
        throw new IllegalArgumentException(s.g("Can't represent a size of ", i5, " in Constraints"));
    }

    public static final long B(String str) {
        L3.c cVar;
        long R4;
        char charAt;
        int length = str.length();
        if (length == 0) {
            throw new IllegalArgumentException("The string is empty");
        }
        int i5 = L3.a.f4994q;
        char charAt2 = str.charAt(0);
        int i6 = (charAt2 == '+' || charAt2 == '-') ? 1 : 0;
        boolean z4 = (i6 > 0) && o.F0(str, '-');
        if (length <= i6) {
            throw new IllegalArgumentException("No components");
        }
        if (str.charAt(i6) != 'P') {
            throw new IllegalArgumentException();
        }
        int i7 = i6 + 1;
        if (i7 == length) {
            throw new IllegalArgumentException();
        }
        L3.c cVar2 = null;
        long j5 = 0;
        boolean z5 = false;
        while (i7 < length) {
            if (str.charAt(i7) != 'T') {
                int i8 = i7;
                while (i8 < str.length() && (('0' <= (charAt = str.charAt(i8)) && charAt < ':') || o.k0("+-.", charAt))) {
                    i8++;
                }
                String substring = str.substring(i7, i8);
                l.e(substring, "substring(...)");
                if (substring.length() == 0) {
                    throw new IllegalArgumentException();
                }
                int length2 = substring.length() + i7;
                if (length2 < 0 || length2 >= str.length()) {
                    throw new IllegalArgumentException("Missing unit for value ".concat(substring));
                }
                char charAt3 = str.charAt(length2);
                int i9 = length2 + 1;
                if (z5) {
                    if (charAt3 == 'H') {
                        cVar = L3.c.f5001s;
                    } else if (charAt3 == 'M') {
                        cVar = L3.c.f5000r;
                    } else {
                        if (charAt3 != 'S') {
                            throw new IllegalArgumentException("Invalid duration ISO time unit: " + charAt3);
                        }
                        cVar = L3.c.f4999q;
                    }
                } else {
                    if (charAt3 != 'D') {
                        throw new IllegalArgumentException("Invalid or unsupported duration ISO non-time unit: " + charAt3);
                    }
                    cVar = L3.c.f5002t;
                }
                if (cVar2 != null && cVar2.compareTo(cVar) <= 0) {
                    throw new IllegalArgumentException("Unexpected order of duration components");
                }
                int r02 = o.r0(substring, '.', 0, false, 6);
                if (cVar != L3.c.f4999q || r02 <= 0) {
                    j5 = L3.a.e(j5, s0(m0(substring), cVar));
                } else {
                    String substring2 = substring.substring(0, r02);
                    l.e(substring2, "substring(...)");
                    long e5 = L3.a.e(j5, s0(m0(substring2), cVar));
                    String substring3 = substring.substring(r02);
                    l.e(substring3, "substring(...)");
                    double parseDouble = Double.parseDouble(substring3);
                    double r5 = AbstractC0474a.r(parseDouble, cVar, L3.c.f4997o);
                    if (!(!Double.isNaN(r5))) {
                        throw new IllegalArgumentException("Duration value cannot be NaN.".toString());
                    }
                    long h02 = E3.a.h0(r5);
                    if (-4611686018426999999L > h02 || h02 >= 4611686018427000000L) {
                        R4 = R(E3.a.h0(AbstractC0474a.r(parseDouble, cVar, L3.c.f4998p)));
                    } else {
                        R4 = h02 << 1;
                        int i10 = L3.a.f4994q;
                        int i11 = L3.b.f4996a;
                    }
                    j5 = L3.a.e(e5, R4);
                }
                cVar2 = cVar;
                i7 = i9;
            } else {
                if (z5 || (i7 = i7 + 1) == length) {
                    throw new IllegalArgumentException();
                }
                z5 = true;
            }
        }
        if (!z4) {
            return j5;
        }
        long j6 = ((-(j5 >> 1)) << 1) + (((int) j5) & 1);
        int i12 = L3.b.f4996a;
        return j6;
    }

    public static final ExtractedText C(y yVar) {
        ExtractedText extractedText = new ExtractedText();
        String str = yVar.f5906a.f2873a;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j5 = yVar.f5907b;
        extractedText.selectionStart = I.e(j5);
        extractedText.selectionEnd = I.d(j5);
        extractedText.flags = !o.k0(yVar.f5906a.f2873a, '\n') ? 1 : 0;
        return extractedText;
    }

    public static final int D(int i5) {
        if (i5 < 8191) {
            return 13;
        }
        if (i5 < 32767) {
            return 15;
        }
        if (i5 < 65535) {
            return 16;
        }
        return i5 < 262143 ? 18 : 255;
    }

    public static Z.o E(float f5) {
        Z.l lVar = Z.l.f7932b;
        float f6 = 0;
        if (Float.compare(f5, f6) > 0) {
            Float.compare(f5, f6);
        }
        return androidx.compose.ui.graphics.a.a(lVar, new C0635a(f5, f5, 0, true));
    }

    public static final long I(long j5, int i5) {
        int i6 = I.f2847c;
        int i7 = (int) (j5 >> 32);
        int q5 = m4.d.q(i7, 0, i5);
        int i8 = (int) (4294967295L & j5);
        int q6 = m4.d.q(i8, 0, i5);
        return (q5 == i7 && q6 == i8) ? j5 : w(q5, q6);
    }

    public static void J(J j5, String str, List list, V.a aVar, int i5) {
        int i6 = i5 & 2;
        C1314v c1314v = C1314v.f13647n;
        if (i6 != 0) {
            list = c1314v;
        }
        d0 d0Var = j5.f484g;
        d0Var.getClass();
        j jVar = new j((i) d0Var.b(m4.l.w(i.class)), str, aVar);
        for (C0041e c0041e : list) {
            String str2 = c0041e.f577a;
            l.f(str2, "name");
            C0043g c0043g = c0041e.f578b;
            l.f(c0043g, "argument");
            jVar.f473d.put(str2, c0043g);
        }
        jVar.f1206i = null;
        jVar.f1207j = null;
        jVar.f1208k = null;
        jVar.f1209l = null;
        jVar.f1210m = null;
        j5.f486i.add(jVar.a());
    }

    public static final long K(long j5, long j6) {
        return q0.c.d(m4.d.q((int) (j6 >> 32), T0.a.j(j5), T0.a.h(j5)), m4.d.q((int) (j6 & 4294967295L), T0.a.i(j5), T0.a.g(j5)));
    }

    public static final long L(long j5, long j6) {
        return s(m4.d.q(T0.a.j(j6), T0.a.j(j5), T0.a.h(j5)), m4.d.q(T0.a.h(j6), T0.a.j(j5), T0.a.h(j5)), m4.d.q(T0.a.i(j6), T0.a.i(j5), T0.a.g(j5)), m4.d.q(T0.a.g(j6), T0.a.i(j5), T0.a.g(j5)));
    }

    public static final int M(long j5, int i5) {
        return m4.d.q(i5, T0.a.i(j5), T0.a.g(j5));
    }

    public static final int N(long j5, int i5) {
        return m4.d.q(i5, T0.a.j(j5), T0.a.h(j5));
    }

    public static final long O(int i5, int i6, int i7, int i8) {
        int i9 = i8 == Integer.MAX_VALUE ? i7 : i8;
        int D4 = D(i9);
        int i10 = i6 == Integer.MAX_VALUE ? i5 : i6;
        int D5 = D(i10);
        if (D4 + D5 > 31) {
            throw new IllegalArgumentException("Can't represent a width of " + i10 + " and height of " + i9 + " in Constraints");
        }
        int i11 = i6 + 1;
        int i12 = i11 & (~(i11 >> 31));
        int i13 = i8 + 1;
        int i14 = i13 & (~(i13 >> 31));
        int i15 = 0;
        if (D5 != 13) {
            if (D5 == 18) {
                i15 = 3;
            } else if (D5 == 15) {
                i15 = 1;
            } else if (D5 == 16) {
                i15 = 2;
            }
        }
        int i16 = (((i15 & 2) >> 1) * 3) + ((i15 & 1) << 1);
        return (i12 << 33) | i15 | (i5 << 2) | (i7 << (i16 + 15)) | (i14 << (i16 + 46));
    }

    public static Bitmap P(byte[] bArr, int i5, BitmapFactory.Options options) {
        int i6 = 0;
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, i5, options);
        if (decodeByteArray == null) {
            throw N.a(new IllegalStateException(), "Could not decode image data");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            C1221g c1221g = new C1221g(byteArrayInputStream);
            byteArrayInputStream.close();
            C1217c c5 = c1221g.c("Orientation");
            int i7 = 1;
            if (c5 != null) {
                try {
                    i7 = c5.e(c1221g.f13037f);
                } catch (NumberFormatException unused) {
                }
            }
            switch (i7) {
                case 3:
                case 4:
                    i6 = 180;
                    break;
                case AbstractC1557c.f15657f /* 5 */:
                case 8:
                    i6 = 270;
                    break;
                case AbstractC1557c.f15655d /* 6 */:
                case 7:
                    i6 = 90;
                    break;
            }
            if (i6 == 0) {
                return decodeByteArray;
            }
            Matrix matrix = new Matrix();
            matrix.postRotate(i6);
            return Bitmap.createBitmap(decodeByteArray, 0, 0, decodeByteArray.getWidth(), decodeByteArray.getHeight(), matrix, false);
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static final long Q(long j5) {
        long j6 = (j5 << 1) + 1;
        int i5 = L3.a.f4994q;
        int i6 = L3.b.f4996a;
        return j6;
    }

    public static final long R(long j5) {
        if (-4611686018426L > j5 || j5 >= 4611686018427L) {
            return Q(m4.d.r(j5, -4611686018427387903L, 4611686018427387903L));
        }
        long j6 = (j5 * 1000000) << 1;
        int i5 = L3.a.f4994q;
        int i6 = L3.b.f4996a;
        return j6;
    }

    public static final int b0(Bitmap bitmap) {
        int i5 = 1;
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (Exception unused) {
                int height = bitmap.getHeight() * bitmap.getWidth();
                Bitmap.Config config = bitmap.getConfig();
                if (config != Bitmap.Config.ALPHA_8) {
                    i5 = 2;
                    if (config != Bitmap.Config.RGB_565 && config != Bitmap.Config.ARGB_4444) {
                        i5 = config == Bitmap.Config.RGBA_F16 ? 8 : 4;
                    }
                }
                return height * i5;
            }
        }
        throw new IllegalStateException(("Cannot obtain size for recycled bitmap: " + bitmap + " [" + bitmap.getWidth() + " x " + bitmap.getHeight() + "] + " + bitmap.getConfig()).toString());
    }

    public static final C1025e c0() {
        C1025e c1025e = f3369d;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("Rounded.ExpandMore", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i5 = AbstractC1017F.f11676a;
        U u4 = new U(C0743u.f9682b);
        L1.c cVar = new L1.c(3);
        cVar.r(15.88f, 9.29f);
        cVar.p(12.0f, 13.17f);
        cVar.p(8.12f, 9.29f);
        cVar.l(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        cVar.l(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        cVar.q(4.59f, 4.59f);
        cVar.l(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        cVar.q(4.59f, -4.59f);
        cVar.l(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        cVar.l(-0.39f, -0.38f, -1.03f, -0.39f, -1.42f, 0.0f);
        cVar.j();
        C1024d.a(c1024d, cVar.f4874n, u4);
        C1025e b5 = c1024d.b();
        f3369d = b5;
        return b5;
    }

    public static final C1025e d0() {
        C1025e c1025e = f3370e;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("Rounded.HighQuality", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i5 = AbstractC1017F.f11676a;
        U u4 = new U(C0743u.f9682b);
        L1.c cVar = new L1.c(3);
        cVar.r(19.0f, 4.0f);
        cVar.p(5.0f, 4.0f);
        cVar.l(-1.11f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        cVar.w(12.0f);
        cVar.l(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        cVar.o(14.0f);
        cVar.l(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        cVar.p(21.0f, 6.0f);
        cVar.l(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        cVar.j();
        cVar.r(10.25f, 15.0f);
        cVar.l(-0.41f, 0.0f, -0.75f, -0.34f, -0.75f, -0.75f);
        cVar.p(9.5f, 13.0f);
        cVar.o(-2.0f);
        cVar.w(1.25f);
        cVar.l(0.0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f);
        cVar.s(6.0f, 14.66f, 6.0f, 14.25f);
        cVar.w(-4.5f);
        cVar.l(0.0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f);
        cVar.t(0.75f, 0.34f, 0.75f, 0.75f);
        cVar.w(1.75f);
        cVar.o(2.0f);
        cVar.p(9.5f, 9.75f);
        cVar.l(0.0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f);
        cVar.t(0.75f, 0.34f, 0.75f, 0.75f);
        cVar.w(4.5f);
        cVar.l(0.0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f);
        cVar.j();
        cVar.r(18.0f, 14.0f);
        cVar.l(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        cVar.o(-0.75f);
        cVar.w(0.75f);
        cVar.l(0.0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f);
        cVar.t(-0.75f, -0.34f, -0.75f, -0.75f);
        cVar.p(14.75f, 15.0f);
        cVar.p(14.0f, 15.0f);
        cVar.l(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        cVar.w(-4.0f);
        cVar.l(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        cVar.o(3.0f);
        cVar.l(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        cVar.w(4.0f);
        cVar.j();
        cVar.r(14.5f, 13.5f);
        cVar.o(2.0f);
        cVar.w(-3.0f);
        cVar.o(-2.0f);
        cVar.w(3.0f);
        cVar.j();
        C1024d.a(c1024d, cVar.f4874n, u4);
        C1025e b5 = c1024d.b();
        f3370e = b5;
        return b5;
    }

    public static C0059x e0(androidx.lifecycle.U u4) {
        C1380a c1380a = C1380a.f14064b;
        C0058w c0058w = C0059x.f645c;
        l.f(c0058w, "factory");
        l.f(c1380a, "defaultCreationExtras");
        C c5 = new C(u4, c0058w, c1380a);
        f a5 = x.a(C0059x.class);
        String D4 = g.D(a5);
        if (D4 != null) {
            return (C0059x) c5.Q(a5, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(D4));
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels".toString());
    }

    public static final C1025e f0() {
        C1025e c1025e = f3374i;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("Rounded.Subtitles", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i5 = AbstractC1017F.f11676a;
        U u4 = new U(C0743u.f9682b);
        L1.c cVar = new L1.c(3);
        cVar.r(20.0f, 4.0f);
        cVar.p(4.0f, 4.0f);
        cVar.l(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        cVar.w(12.0f);
        cVar.l(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        cVar.o(16.0f);
        cVar.l(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        cVar.p(22.0f, 6.0f);
        cVar.l(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        cVar.j();
        cVar.r(5.0f, 12.0f);
        cVar.o(2.0f);
        cVar.l(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        cVar.t(-0.45f, 1.0f, -1.0f, 1.0f);
        cVar.p(5.0f, 14.0f);
        cVar.l(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        cVar.t(0.45f, -1.0f, 1.0f, -1.0f);
        cVar.j();
        cVar.r(13.0f, 18.0f);
        cVar.p(5.0f, 18.0f);
        cVar.l(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        cVar.t(0.45f, -1.0f, 1.0f, -1.0f);
        cVar.o(8.0f);
        cVar.l(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        cVar.t(-0.45f, 1.0f, -1.0f, 1.0f);
        cVar.j();
        cVar.r(19.0f, 18.0f);
        cVar.o(-2.0f);
        cVar.l(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        cVar.t(0.45f, -1.0f, 1.0f, -1.0f);
        cVar.o(2.0f);
        cVar.l(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        cVar.t(-0.45f, 1.0f, -1.0f, 1.0f);
        cVar.j();
        cVar.r(19.0f, 14.0f);
        cVar.o(-8.0f);
        cVar.l(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        cVar.t(0.45f, -1.0f, 1.0f, -1.0f);
        cVar.o(8.0f);
        cVar.l(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        cVar.t(-0.45f, 1.0f, -1.0f, 1.0f);
        cVar.j();
        C1024d.a(c1024d, cVar.f4874n, u4);
        C1025e b5 = c1024d.b();
        f3374i = b5;
        return b5;
    }

    public static final int g0(int i5, int i6) {
        return (i5 >> i6) & 31;
    }

    public static final boolean h0(long j5, long j6) {
        int j7 = T0.a.j(j5);
        int h5 = T0.a.h(j5);
        int i5 = (int) (j6 >> 32);
        if (j7 <= i5 && i5 <= h5) {
            int i6 = T0.a.i(j5);
            int g5 = T0.a.g(j5);
            int i7 = (int) (j6 & 4294967295L);
            if (i6 <= i7 && i7 <= g5) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [s3.d, J3.l, java.lang.Object] */
    public static J3.l i0(e eVar) {
        l.f(eVar, "block");
        ?? obj = new Object();
        obj.f3413p = e4.l.v(eVar, obj, obj);
        return obj;
    }

    public static final v j0(e eVar, B3.c cVar) {
        C0226b c0226b = new C0226b(eVar, 2);
        z.d(1, cVar);
        v vVar = m.f7549a;
        return new v(c0226b, 25, cVar);
    }

    public static final long k0(int i5, int i6, long j5) {
        int j6 = T0.a.j(j5) + i5;
        if (j6 < 0) {
            j6 = 0;
        }
        int h5 = T0.a.h(j5);
        if (h5 != Integer.MAX_VALUE && (h5 = h5 + i5) < 0) {
            h5 = 0;
        }
        int i7 = T0.a.i(j5) + i6;
        if (i7 < 0) {
            i7 = 0;
        }
        int g5 = T0.a.g(j5);
        if (g5 != Integer.MAX_VALUE) {
            int i8 = g5 + i6;
            g5 = i8 >= 0 ? i8 : 0;
        }
        return s(j6, h5, i7, g5);
    }

    public static /* synthetic */ long l0(int i5, int i6, int i7, long j5) {
        if ((i7 & 1) != 0) {
            i5 = 0;
        }
        if ((i7 & 2) != 0) {
            i6 = 0;
        }
        return k0(i5, i6, j5);
    }

    public static final long m0(String str) {
        int length = str.length();
        int i5 = (length <= 0 || !o.k0("+-", str.charAt(0))) ? 0 : 1;
        if (length - i5 > 16) {
            Iterable bVar = new H3.b(i5, o.p0(str), 1);
            if (!(bVar instanceof Collection) || !((Collection) bVar).isEmpty()) {
                Iterator it = bVar.iterator();
                while (((H3.c) it).f3029p) {
                    char charAt = str.charAt(((AbstractC1287A) it).a());
                    if ('0' <= charAt && charAt < ':') {
                    }
                }
            }
            return str.charAt(0) == '-' ? Long.MIN_VALUE : Long.MAX_VALUE;
        }
        if (K3.v.g0(false, str, "+")) {
            str = o.m0(1, str);
        }
        return Long.parseLong(str);
    }

    public static final void n0(G0 g02, InterfaceC0348e interfaceC0348e, int i5) {
        while (true) {
            int i6 = g02.f5528v;
            if (i5 > i6 && i5 < g02.f5527u) {
                return;
            }
            if (i6 == 0 && i5 == 0) {
                return;
            }
            g02.G();
            if (C0346d.m(g02.f5508b, g02.p(g02.f5528v))) {
                interfaceC0348e.h();
            }
            g02.i();
        }
    }

    public static final void o0(b4.y yVar, String str, Number number) {
        l.f(yVar, "<this>");
        B b5 = n.f8740a;
        yVar.a(new r(number, false), str);
    }

    public static final void p0(b4.y yVar, String str, String str2) {
        l.f(yVar, "<this>");
        yVar.a(n.a(str2), str);
    }

    public static final long s(int i5, int i6, int i7, int i8) {
        boolean z4 = false;
        if (!(i6 >= i5)) {
            m4.d.Q("maxWidth(" + i6 + ") must be >= than minWidth(" + i5 + ')');
            throw null;
        }
        if (!(i8 >= i7)) {
            m4.d.Q("maxHeight(" + i8 + ") must be >= than minHeight(" + i7 + ')');
            throw null;
        }
        if (i5 >= 0 && i7 >= 0) {
            z4 = true;
        }
        if (z4) {
            return O(i5, i6, i7, i8);
        }
        m4.d.Q("minWidth(" + i5 + ") and minHeight(" + i7 + ") must be >= 0");
        throw null;
    }

    public static final long s0(long j5, L3.c cVar) {
        l.f(cVar, "unit");
        L3.c cVar2 = L3.c.f4997o;
        l.f(cVar2, "sourceUnit");
        TimeUnit timeUnit = cVar.f5004n;
        TimeUnit timeUnit2 = cVar2.f5004n;
        long convert = timeUnit.convert(4611686018426999999L, timeUnit2);
        if ((-convert) > j5 || j5 > convert) {
            L3.c cVar3 = L3.c.f4998p;
            l.f(cVar3, "targetUnit");
            return Q(m4.d.r(cVar3.f5004n.convert(j5, timeUnit), -4611686018427387903L, 4611686018427387903L));
        }
        long convert2 = timeUnit2.convert(j5, timeUnit) << 1;
        int i5 = L3.a.f4994q;
        int i6 = L3.b.f4996a;
        return convert2;
    }

    public static /* synthetic */ long t(int i5, int i6, int i7) {
        if ((i7 & 2) != 0) {
            i5 = Integer.MAX_VALUE;
        }
        if ((i7 & 8) != 0) {
            i6 = Integer.MAX_VALUE;
        }
        return s(0, i5, 0, i6);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [F3.e, F3.f] */
    public static final F3.f u(int i5) {
        int i6 = i5 >> 31;
        int i7 = ~i5;
        ?? eVar = new F3.e();
        eVar.f2499p = i5;
        eVar.f2500q = i6;
        eVar.f2501r = 0;
        eVar.f2502s = 0;
        eVar.f2503t = i7;
        eVar.f2504u = (i5 << 10) ^ (i6 >>> 4);
        if ((i5 | i6 | i7) == 0) {
            throw new IllegalArgumentException("Initial state must have at least one non-zero element.".toString());
        }
        for (int i8 = 0; i8 < 64; i8++) {
            eVar.b();
        }
        return eVar;
    }

    public static final void v(Z.o oVar, V.a aVar, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(-2105228848);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(oVar) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.i(aVar) ? 32 : 16;
        }
        if ((i6 & 19) == 18 && c0372q.D()) {
            c0372q.S();
        } else {
            K k5 = K.f2536a;
            int i7 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, oVar);
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n = C1756i.f17171b;
            int i8 = (((((i6 << 3) & 112) | (((i6 >> 3) & 14) | 384)) << 6) & 896) | 6;
            if (!(c0372q.f5680a instanceof InterfaceC0348e)) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n);
            } else {
                c0372q.k0();
            }
            C0346d.Y(C1756i.f17174e, c0372q, k5);
            C0346d.Y(C1756i.f17173d, c0372q, n5);
            C1755h c1755h = C1756i.f17175f;
            if (c0372q.f5678O || !l.a(c0372q.N(), Integer.valueOf(i7))) {
                AbstractC0703a.l(i7, c0372q, i7, c1755h);
            }
            C0346d.Y(C1756i.f17172c, c0372q, d5);
            aVar.invoke(c0372q, Integer.valueOf((i8 >> 6) & 14));
            c0372q.q(true);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new L(oVar, aVar, i5, 0);
        }
    }

    public static final long w(int i5, int i6) {
        if (i5 < 0) {
            throw new IllegalArgumentException(("start cannot be negative. [start: " + i5 + ", end: " + i6 + ']').toString());
        }
        if (i6 >= 0) {
            long j5 = (i6 & 4294967295L) | (i5 << 32);
            int i7 = I.f2847c;
            return j5;
        }
        throw new IllegalArgumentException(("end cannot be negative. [start: " + i5 + ", end: " + i6 + ']').toString());
    }

    public static final long x(float f5, float f6) {
        return (Float.floatToRawIntBits(f6) & 4294967295L) | (Float.floatToRawIntBits(f5) << 32);
    }

    public static final void y(int i5, String str) {
        if (str.charAt(i5) == '-') {
            return;
        }
        throw new IllegalArgumentException(("Expected '-' (hyphen) at index 8, but was " + str.charAt(i5)).toString());
    }

    public static final void z(long j5, byte[] bArr, int i5, int i6) {
        int i7 = (i6 * 2) + i5;
        for (int i8 = 0; i8 < i6; i8++) {
            int i9 = K3.d.f4679a[(int) (255 & j5)];
            bArr[i7 - 1] = (byte) i9;
            i7 -= 2;
            bArr[i7] = (byte) (i9 >> 8);
            j5 >>= 8;
        }
    }

    public abstract boolean F(X0.g gVar, X0.c cVar, X0.c cVar2);

    public abstract boolean G(X0.g gVar, Object obj, Object obj2);

    public abstract boolean H(X0.g gVar, X0.f fVar, X0.f fVar2);

    public void S(Y3.g gVar, int i5, boolean z4) {
        l.f(gVar, "descriptor");
        T(gVar, i5);
        l(z4);
    }

    public abstract void T(Y3.g gVar, int i5);

    public void U(Y3.g gVar, int i5, float f5) {
        l.f(gVar, "descriptor");
        T(gVar, i5);
        n(f5);
    }

    public Z3.d V(Y3.g gVar, int i5) {
        l.f(gVar, "descriptor");
        T(gVar, i5);
        return j(gVar.k(i5));
    }

    public void W(int i5, int i6, Y3.g gVar) {
        l.f(gVar, "descriptor");
        T(gVar, i5);
        m(i6);
    }

    public void X(Y3.g gVar, int i5, long j5) {
        l.f(gVar, "descriptor");
        T(gVar, i5);
        p(j5);
    }

    public void Y(Y3.g gVar, int i5, W3.a aVar, Object obj) {
        l.f(gVar, "descriptor");
        l.f(aVar, "serializer");
        T(gVar, i5);
        e(aVar, obj);
    }

    public void Z(Y3.g gVar, int i5, String str) {
        l.f(gVar, "descriptor");
        l.f(str, "value");
        T(gVar, i5);
        r(str);
    }

    @Override // Z3.b
    public void a(Y3.g gVar) {
        l.f(gVar, "descriptor");
    }

    public void a0(Object obj) {
        l.f(obj, "value");
        throw new IllegalArgumentException("Non-serializable " + x.a(obj.getClass()) + " is not supported by " + x.a(getClass()) + " encoder");
    }

    @Override // Z3.d
    public Z3.b c(Y3.g gVar) {
        l.f(gVar, "descriptor");
        return this;
    }

    @Override // Z3.d
    public void e(W3.a aVar, Object obj) {
        l.f(aVar, "serializer");
        aVar.serialize(this, obj);
    }

    @Override // Z3.b
    public void f(Y3.g gVar, int i5, Object obj) {
        f0 f0Var = f0.f8120a;
        l.f(gVar, "descriptor");
        T(gVar, i5);
        f0.f8121b.getClass();
        if (obj == null) {
            d();
        } else {
            e(f0Var, obj);
        }
    }

    @Override // Z3.d
    public void g(Y3.g gVar, int i5) {
        l.f(gVar, "enumDescriptor");
        a0(Integer.valueOf(i5));
    }

    @Override // Z3.d
    public void h(double d5) {
        a0(Double.valueOf(d5));
    }

    @Override // Z3.d
    public void i(short s5) {
        a0(Short.valueOf(s5));
    }

    @Override // Z3.d
    public abstract Z3.d j(Y3.g gVar);

    @Override // Z3.d
    public void k(byte b5) {
        a0(Byte.valueOf(b5));
    }

    @Override // Z3.d
    public void l(boolean z4) {
        a0(Boolean.valueOf(z4));
    }

    @Override // Z3.d
    public void m(int i5) {
        a0(Integer.valueOf(i5));
    }

    @Override // Z3.d
    public void n(float f5) {
        a0(Float.valueOf(f5));
    }

    @Override // Z3.b
    public boolean o(Y3.g gVar) {
        l.f(gVar, "descriptor");
        return true;
    }

    @Override // Z3.d
    public void p(long j5) {
        a0(Long.valueOf(j5));
    }

    @Override // Z3.d
    public void q(char c5) {
        a0(Character.valueOf(c5));
    }

    public abstract void q0(X0.f fVar, X0.f fVar2);

    @Override // Z3.d
    public void r(String str) {
        l.f(str, "value");
        a0(str);
    }

    public abstract void r0(X0.f fVar, Thread thread);
}
