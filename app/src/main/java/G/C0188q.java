/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】G.C0188q
 */
package G;

import K1.InterfaceC0318y;
import android.graphics.Bitmap;
import b3.InterfaceC0546e;
import c3.AbstractC0582K;
import c3.AbstractC0614r;
import com.liuli.music.ui.MainActivity;
import f0.C0700d;
import g.InterfaceC0714b;
import h0.InterfaceC0766i;
import java.io.IOException;
import java.lang.reflect.Constructor;
import n2.C1146a;
import p.InterfaceC1274z;
import u1.h0;
import v.AbstractC1557c;

/* renamed from: G.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0188q implements G1.o, InterfaceC0546e, x1.e, Q1.r, InterfaceC0766i, InterfaceC0714b, InterfaceC1274z {

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f2647o = 0;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f2648n;

    public /* synthetic */ C0188q(int i5) {
        this.f2648n = i5;
    }

    public static Bitmap k(byte[] bArr, int i5) {
        try {
            return J2.a.P(bArr, i5, null);
        } catch (u1.N e5) {
            throw new Exception("Could not decode image data with BitmapFactory. (data.length = " + bArr.length + ", input length = " + i5 + ")", e5);
        } catch (IOException e6) {
            throw new Exception(e6);
        }
    }

    @Override // G1.o
    public void a() {
    }

    @Override // b3.InterfaceC0546e
    public Object apply(Object obj) {
        switch (this.f2648n) {
            case 8:
                return ((Q1.o) obj).b().getClass().getSimpleName();
            case AbstractC1557c.f15654c /* 9 */:
                return AbstractC0582K.k(AbstractC0614r.x(new C0188q(11), ((InterfaceC0318y) obj).i().f4563b));
            case 11:
                return Integer.valueOf(((h0) obj).f15237c);
            case 12:
                return Long.valueOf(((C1146a) obj).f12719b);
            case 13:
                return Long.valueOf(((C1146a) obj).f12720c);
            case 24:
                return (k2.q) obj;
            default:
                long j5 = ((C1146a) obj).f12719b;
                if (j5 == -9223372036854775807L) {
                    j5 = 0;
                }
                return Long.valueOf(j5);
        }
    }

    @Override // x1.e
    public void b(Object obj) {
        ((K1.U) obj).f4451b.a();
    }

    @Override // g.InterfaceC0714b
    public void d(Object obj) {
        ((Boolean) obj).booleanValue();
        int i5 = MainActivity.f9049K;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Q1.r
    public Q1.o[] e() {
        switch (this.f2648n) {
            case 17:
                return new Q1.o[]{new V1.b()};
            case 18:
                return new Q1.o[]{new W1.b()};
            case 25:
                return new Q1.o[]{new k2.m(16, n2.k.f12743j)};
            default:
                return new Q1.o[]{new Object()};
        }
    }

    @Override // p.InterfaceC1274z
    public float f(float f5) {
        return f5;
    }

    @Override // h0.InterfaceC0766i
    public double g(double d5) {
        double d6;
        switch (this.f2648n) {
            case 20:
                double d7 = d5 < 0.0d ? -d5 : d5;
                if (d7 >= 0.0031308049535603718d) {
                    d7 = Math.pow(d7, 0.4166666666666667d) - 0.05213270142180095d;
                    d6 = 0.9478672985781991d;
                } else {
                    d6 = 0.07739938080495357d;
                }
                return Math.copySign(d7 / d6, d5);
            case 21:
                double d8 = d5 < 0.0d ? -d5 : d5;
                return Math.copySign(d8 >= 0.04045d ? Math.pow((0.9478672985781991d * d8) + 0.05213270142180095d, 2.4d) : d8 * 0.07739938080495357d, d5);
            default:
                return d5;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0063, code lost:
    
        if (r2.f2642b == r5.f2642b) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008a, code lost:
    
        r2 = ((H0.G) r1.f2640e).f2836a.f2826a.f2873a;
        r3 = (G.C0187p) r11.f582p;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0098, code lost:
    
        if (r3 == null) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x009e, code lost:
    
        if (r2.length() != 0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a2, code lost:
    
        r2 = ((H0.G) r1.f2640e).f2836a.f2826a.f2873a;
        r4 = r2.length();
        r6 = false;
        r11 = r11.f581o;
        r9 = r1.f2637b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b8, code lost:
    
        if (r9 != 0) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ba, code lost:
    
        r2 = C.AbstractC0073f0.m(0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00be, code lost:
    
        if (r11 == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c0, code lost:
    
        r11 = G.C0187p.a(r0, m4.d.j(r0.f2644a, r1, r2), null, true, 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x011d, code lost:
    
        r0 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00cb, code lost:
    
        r11 = G.C0187p.a(r0, null, m4.d.j(r0.f2645b, r1, r2), false, 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d6, code lost:
    
        if (r9 != r4) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d8, code lost:
    
        r2 = C.AbstractC0073f0.p(r4, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00dc, code lost:
    
        if (r11 == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00de, code lost:
    
        r11 = G.C0187p.a(r0, m4.d.j(r0.f2644a, r1, r2), null, false, 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e9, code lost:
    
        r11 = G.C0187p.a(r0, null, m4.d.j(r0.f2645b, r1, r2), true, 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f6, code lost:
    
        if (r3.f2646c != true) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f8, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00fb, code lost:
    
        if ((r11 ^ r6) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00fd, code lost:
    
        r2 = C.AbstractC0073f0.p(r9, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0106, code lost:
    
        if (r11 == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0108, code lost:
    
        r11 = G.C0187p.a(r0, m4.d.j(r0.f2644a, r1, r2), null, r6, 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0113, code lost:
    
        r11 = G.C0187p.a(r0, null, m4.d.j(r0.f2645b, r1, r2), r6, 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0102, code lost:
    
        r2 = C.AbstractC0073f0.m(r9, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0086, code lost:
    
        if (((H0.G) r1.f2640e).f2836a.f2826a.f2873a.length() != r2.f2642b) goto L66;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public G.C0187p h(B2.C0042f r11) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: G.C0188q.h(B2.f):G.p");
    }

    public boolean l(int i5, int i6, int i7, int i8, int i9) {
        switch (this.f2648n) {
            case 19:
                return false;
            default:
                return (i6 == 67 && i7 == 79 && i8 == 77 && (i9 == 77 || i5 == 2)) || (i6 == 77 && i7 == 76 && i8 == 76 && (i9 == 84 || i5 == 2));
        }
    }

    public Constructor m() {
        switch (this.f2648n) {
            case 15:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(Q1.o.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(Q1.o.class).getConstructor(null);
        }
    }

    public boolean n(C0700d c0700d, C0700d c0700d2) {
        switch (this.f2648n) {
            case AbstractC1557c.f15657f /* 5 */:
                return c0700d.g(c0700d2);
            default:
                return c0700d2.a(c0700d.b());
        }
    }
}
