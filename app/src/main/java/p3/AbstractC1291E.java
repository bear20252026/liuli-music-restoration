/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】启动页与通用工具（首次启动提示、返回栈等）
 * 【判断依据】界面文案 "琉璃音乐" "第一次打开要多等一会儿，之后都会秒开哦" "上一页"
 * 【原始类名】p3.AbstractC1291E
 */
package p3;

import C.C0086m;
import G.C0188q;
import K.O1;
import N.C0346d;
import N.C0351f0;
import N.C0364m;
import N.C0372q;
import N.C0374r0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import N.V;
import Q1.C0439k;
import a.AbstractC0474a;
import android.content.Context;
import android.content.Intent;
import android.graphics.Path;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import androidx.compose.foundation.layout.FillElement;
import com.liuli.music.R;
import com.liuli.music.data.LoadStage;
import com.liuli.music.data.SearchPage;
import e1.AvatarComponents;
import e1.AbstractC0673d;
import e4.PlaylistImportScreen;
import f0.C0699c;
import f0.C0702f;
import f1.AbstractC0703a;
import g0.C0732i;
import g0.C0743u;
import g0.L;
import g0.U;
import h1.AbstractC0803t;
import h1.C0792h;
import h1.C0802s;
import i0.C0814g;
import i0.C0815h;
import i0.InterfaceC0811d;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.IDN;
import java.net.InetAddress;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import k3.MainScreen;
import k3.C0911a;
import l3.C0962d;
import l3.C0963e;
import l3.C0964f;
import l3.C0965g;
import l3.C0972n;
import m0.AbstractC1017F;
import m0.C1024d;
import m0.C1025e;
import m3.T1;
import n1.AbstractC1145c;
import n1.C1144b;
import n3.AppTheme;
import n3.C1159d;
import p.AbstractC1232A;
import p.AbstractC1244d;
import p.G;
import p.J;
import p3.AbstractC1291E;
import p3.AbstractC1307o;
import s.EnumC1418c0;
import u1.N;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1569o;
import v.AbstractC1573t;
import v.C1561g;
import v.C1575v;
import v.P;
import v.Q;
import w0.InterfaceC1616J;
import x.C1724y;
import x.InterfaceC1725z;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* renamed from: p3.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1291E {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f13620a = false;

    /* renamed from: b, reason: collision with root package name */
    public static Method f13621b;

    public static Set A(Object... objArr) {
        int length = objArr.length;
        if (length == 0) {
            return C1316x.f13649n;
        }
        if (length == 1) {
            Set singleton = Collections.singleton(objArr[0]);
            C3.l.e(singleton, "singleton(...)");
            return singleton;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC1288B.F(objArr.length));
        for (Object obj : objArr) {
            linkedHashSet.add(obj);
        }
        return linkedHashSet;
    }

    public static N1.i B(int i5, C0439k c0439k, x1.r rVar) {
        N1.i a5 = N1.i.a(c0439k, rVar);
        while (true) {
            int i6 = a5.f5944a;
            if (i6 == i5) {
                return a5;
            }
            AbstractC0703a.q("Ignoring unknown WAV chunk: ", i6, "WavHeaderReader");
            long j5 = a5.f5945b;
            long j6 = 8 + j5;
            if (j5 % 2 != 0) {
                j6 = 9 + j5;
            }
            if (j6 > 2147483647L) {
                throw N.b("Chunk is too large (~2GB+) to skip; id: " + i6);
            }
            c0439k.f((int) j6);
            a5 = N1.i.a(c0439k, rVar);
        }
    }

    /* JADX WARN: Type inference failed for: r9v8, types: [r4.h, java.lang.Object] */
    public static final String C(String str) {
        C3.l.f(str, "<this>");
        int i5 = 0;
        int i6 = -1;
        if (!K3.o.l0(str, ":")) {
            try {
                String ascii = IDN.toASCII(str);
                C3.l.e(ascii, "toASCII(host)");
                Locale locale = Locale.US;
                C3.l.e(locale, "US");
                String lowerCase = ascii.toLowerCase(locale);
                C3.l.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (lowerCase.length() == 0) {
                    return null;
                }
                int length = lowerCase.length();
                for (int i7 = 0; i7 < length; i7++) {
                    char charAt = lowerCase.charAt(i7);
                    if (C3.l.g(charAt, 31) <= 0 || C3.l.g(charAt, 127) >= 0 || K3.o.r0(" #%/:?@[\\]", charAt, 0, false, 6) != -1) {
                        return null;
                    }
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress m2 = (K3.v.g0(false, str, "[") && K3.v.Y(false, str, "]")) ? m(1, str.length() - 1, str) : m(0, str.length(), str);
        if (m2 == null) {
            return null;
        }
        byte[] address = m2.getAddress();
        if (address.length != 16) {
            if (address.length == 4) {
                return m2.getHostAddress();
            }
            throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
        }
        int i8 = 0;
        int i9 = 0;
        while (i8 < address.length) {
            int i10 = i8;
            while (i10 < 16 && address[i10] == 0 && address[i10 + 1] == 0) {
                i10 += 2;
            }
            int i11 = i10 - i8;
            if (i11 > i9 && i11 >= 4) {
                i6 = i8;
                i9 = i11;
            }
            i8 = i10 + 2;
        }
        ?? obj = new Object();
        while (i5 < address.length) {
            if (i5 == i6) {
                obj.Q(58);
                i5 += i9;
                if (i5 == 16) {
                    obj.Q(58);
                }
            } else {
                if (i5 > 0) {
                    obj.Q(58);
                }
                byte b5 = address[i5];
                byte[] bArr = f4.b.f9556a;
                obj.T(((b5 & 255) << 8) | (address[i5 + 1] & 255));
                i5 += 2;
            }
        }
        return obj.A(obj.f14154o, K3.a.f4666a);
    }

    public static final String D(float f5) {
        if (Float.isNaN(f5)) {
            return "NaN";
        }
        if (Float.isInfinite(f5)) {
            return f5 < 0.0f ? "-Infinity" : "Infinity";
        }
        int max = Math.max(1, 0);
        float pow = (float) Math.pow(10.0f, max);
        float f6 = f5 * pow;
        int i5 = (int) f6;
        if (f6 - i5 >= 0.5f) {
            i5++;
        }
        float f7 = i5 / pow;
        return max > 0 ? String.valueOf(f7) : String.valueOf((int) f7);
    }

    public static final void a(LoadStage loadStage, Z.o oVar, C0372q c0372q, int i5) {
        int i6;
        G g5;
        Z.o oVar2;
        boolean z4;
        Z.o oVar3;
        LoadStage loadStage2;
        C3.l.f(loadStage, "stage");
        c0372q.Z(-1394095658);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(loadStage) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        int i7 = i6 | 48;
        if ((i7 & 19) == 18 && c0372q.D()) {
            c0372q.S();
            oVar3 = oVar;
            loadStage2 = loadStage;
        } else {
            Z.l lVar = Z.l.f7932b;
            final C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            J p4 = AbstractC1244d.p("cute", c0372q, 0);
            C0188q c0188q = AbstractC1232A.f13176b;
            final G g6 = AbstractC1244d.g(p4, 0.0f, 1.0f, AbstractC1244d.o(AbstractC1244d.r(900, 0, c0188q, 2), 0, 0L, 6), "bounce", c0372q, 29112, 0);
            float floatValue = ((Number) AbstractC1244d.g(p4, 0.0f, 1.0f, AbstractC1244d.o(AbstractC1244d.r(3200, 0, c0188q, 2), 0, 0L, 6), "blink", c0372q, 29112, 0).f13204q.getValue()).floatValue();
            final float f5 = (0.91f > floatValue || floatValue > 0.97f) ? 1.0f : 0.1f;
            final G g7 = AbstractC1244d.g(p4, 0.0f, 1.0f, AbstractC1244d.o(AbstractC1244d.r(2400, 0, c0188q, 2), 0, 0L, 6), "notes", c0372q, 29112, 0);
            final G g8 = AbstractC1244d.g(p4, -1.0f, 1.0f, AbstractC1244d.o(AbstractC1244d.r(1800, 0, AbstractC1232A.f13175a, 2), 2, 0L, 4), "sway", c0372q, 29064, 0);
            G g9 = AbstractC1244d.g(p4, 0.0f, 3.99f, AbstractC1244d.o(AbstractC1244d.r(1600, 0, c0188q, 2), 0, 0L, 6), "dots", c0372q, 29112, 0);
            FillElement fillElement = androidx.compose.foundation.layout.d.f8355c;
            InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7912r, false);
            int i8 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, fillElement);
            InterfaceC1757j.f17178l.getClass();
            B3.a aVar = C1756i.f17171b;
            boolean z5 = c0372q.f5680a instanceof InterfaceC0348e;
            if (!z5) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(aVar);
            } else {
                c0372q.k0();
            }
            C1755h c1755h = C1756i.f17174e;
            C0346d.Y(c1755h, c0372q, e5);
            C1755h c1755h2 = C1756i.f17173d;
            C0346d.Y(c1755h2, c0372q, n5);
            C1755h c1755h3 = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i8))) {
                AbstractC0703a.l(i8, c0372q, i8, c1755h3);
            }
            C1755h c1755h4 = C1756i.f17172c;
            C0346d.Y(c1755h4, c0372q, d5);
            e3.d.c(null, null, 0.0f, c0372q, 6, 6);
            C1575v a5 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7905A, c0372q, 48);
            int i9 = c0372q.f5679P;
            InterfaceC0365m0 n6 = c0372q.n();
            Z.o d6 = Z.a.d(c0372q, lVar);
            if (!z5) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(aVar);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h, c0372q, a5);
            C0346d.Y(c1755h2, c0372q, n6);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i9))) {
                AbstractC0703a.l(i9, c0372q, i9, c1755h3);
            }
            C0346d.Y(c1755h4, c0372q, d6);
            Z.o k5 = androidx.compose.foundation.layout.d.k(lVar, 220);
            c0372q.X(-1841205912);
            boolean g10 = c0372q.g(g6) | c0372q.d(f5) | c0372q.g(g7) | c0372q.g(g8) | c0372q.g(c1159d);
            Object N4 = c0372q.N();
            Object obj = C0364m.f5651a;
            if (g10 || N4 == obj) {
                g5 = g9;
                oVar2 = k5;
                z4 = z5;
                N4 = new B3.c() { // from class: l3.c
                    @Override // B3.c
                    public final Object invoke(Object obj2) {
                        long j5;
                        InterfaceC0811d interfaceC0811d = (InterfaceC0811d) obj2;
                        C3.l.f(interfaceC0811d, "$this$Canvas");
                        float floatValue2 = ((Number) g6.getValue()).floatValue();
                        float floatValue3 = ((Number) g7.getValue()).floatValue();
                        float floatValue4 = ((Number) g8.getValue()).floatValue();
                        C1159d c1159d2 = c1159d;
                        long j6 = c1159d2.f12769b;
                        float d7 = C0702f.d(interfaceC0811d.d());
                        float b5 = C0702f.b(interfaceC0811d.d());
                        float sin = (float) Math.sin(floatValue2 * 3.141592653589793d);
                        float f6 = 1.0f;
                        float p5 = (floatValue2 < 0.12f || floatValue2 > 0.88f) ? 1.0f - (m4.d.p(1.0f - (4 * sin), 0.0f, 1.0f) * 0.18f) : 1.0f;
                        float f7 = (2.0f - p5) * 0.46f * d7;
                        float f8 = 0.4f * d7 * p5;
                        float f9 = b5 * 0.8f;
                        float f10 = 2;
                        float f11 = (floatValue4 * 4.0f) + (d7 / f10);
                        float f12 = f9 - ((sin * b5) * 0.16f);
                        float f13 = 1.0f - (sin * 0.45f);
                        float f14 = f12 - f8;
                        interfaceC0811d.m0(C0743u.c(0.18f, C0743u.f9682b), e3.d.r(f11 - ((f7 * 0.45f) * f13), f9 - 6.0f), PlaylistImportScreen.i(f7 * 0.9f * f13, 14.0f), 1.0f, C0814g.f9978a, null, 3);
                        int i10 = 0;
                        while (i10 < 3) {
                            float f15 = ((i10 / 3.0f) + floatValue3) % f6;
                            float sin2 = (((float) Math.sin(f15 * f10 * 3.141592653589793d)) * 10.0f) + ((i10 - 1) * d7 * 0.22f) + f11;
                            float f16 = f14;
                            float f17 = (f16 - 10.0f) - ((f15 * b5) * 0.3f);
                            float f18 = (f6 - f15) * 0.9f;
                            long r5 = e3.d.r(sin2, f17);
                            float f19 = d7 * 0.05f;
                            float f20 = floatValue3;
                            long c5 = C0743u.c(f18, i10 == 1 ? j6 : c1159d2.f12770c);
                            B2.C H = interfaceC0811d.H();
                            float f21 = f10;
                            long P4 = H.P();
                            H.I().n();
                            try {
                                ((C0792h) H.f450o).u(-12.0f, r5);
                                int i11 = i10;
                                interfaceC0811d.m0(c5, e3.d.r(C0699c.d(r5) - f19, C0699c.e(r5) - (0.6f * f19)), PlaylistImportScreen.i(1.6f * f19, 1.2f * f19), 1.0f, C0814g.f9978a, null, 3);
                                float f22 = 0.5f * f19;
                                float f23 = 2.6f * f19;
                                float f24 = f19 * 0.28f;
                                float f25 = f11;
                                long j7 = j6;
                                C1159d c1159d3 = c1159d2;
                                j5 = P4;
                                try {
                                    interfaceC0811d.I(c5, e3.d.r(C0699c.d(r5) + f22, C0699c.e(r5)), e3.d.r(C0699c.d(r5) + f22, C0699c.e(r5) - f23), f24, (r22 & 16) != 0 ? 0 : 0, 1.0f, null, 3);
                                    interfaceC0811d.I(c5, e3.d.r(C0699c.d(r5) + f22, C0699c.e(r5) - f23), e3.d.r((1.4f * f19) + C0699c.d(r5), C0699c.e(r5) - (f19 * 2.0f)), f24, (r22 & 16) != 0 ? 0 : 0, 1.0f, null, 3);
                                    H.I().m();
                                    H.b0(j5);
                                    i10 = i11 + 1;
                                    floatValue3 = f20;
                                    f6 = 1.0f;
                                    c1159d2 = c1159d3;
                                    f10 = f21;
                                    f14 = f16;
                                    f11 = f25;
                                    j6 = j7;
                                } catch (Throwable th) {
                                    th = th;
                                    AbstractC0703a.o(H, j5);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                j5 = P4;
                            }
                        }
                        float f26 = f11;
                        float f27 = f10;
                        long j8 = j6;
                        float f28 = f14;
                        C0732i h5 = g0.L.h();
                        float f29 = f7 / f27;
                        float f30 = f26 - f29;
                        Path path = h5.f9667a;
                        path.moveTo(f30, f12);
                        float f31 = (f8 * 0.15f) + f28;
                        float f32 = f7 * 0.3f;
                        h5.c(f30, f31, f26 - f32, f28, f26, f28);
                        float f33 = f26 + f29;
                        h5.c(f26 + f32, f28, f33, f31, f33, f12);
                        path.close();
                        InterfaceC0811d.y(interfaceC0811d, h5, d.F.G(AbstractC1307o.W(new C0743u(g0.L.d(4294967295L)), new C0743u(g0.L.d(4294044927L))), f28, f12, 8), 0.0f, null, 60);
                        InterfaceC0811d.s(interfaceC0811d, h5, C0743u.c(0.6f, C0743u.f9683c), new C0815h(2.0f, 0.0f, 0, 0, 30), 52);
                        C0732i h6 = g0.L.h();
                        float f34 = 0.48f * f7;
                        float f35 = f26 - f34;
                        float f36 = (0.45f * f8) + f28;
                        h6.f9667a.moveTo(f35, f36);
                        float f37 = f28 - (0.25f * f8);
                        float f38 = f26 + f34;
                        h6.c(f35, f37, f38, f37, f38, f36);
                        InterfaceC0811d.s(interfaceC0811d, h6, j8, new C0815h(d7 * 0.025f, 0.0f, 1, 0, 26), 52);
                        float f39 = f8 * 0.32f;
                        float f40 = f28 + f39;
                        float f41 = f7 * 0.14f;
                        InterfaceC0811d.C0(interfaceC0811d, j8, e3.d.r(f26 - (0.56f * f7), f40), PlaylistImportScreen.i(f41, f39), AvatarComponents.b(12.0f, 12.0f), 240);
                        InterfaceC0811d.C0(interfaceC0811d, j8, e3.d.r((0.42f * f7) + f26, f40), PlaylistImportScreen.i(f41, f39), AvatarComponents.b(12.0f, 12.0f), 240);
                        float f42 = (f8 * 0.52f) + f28;
                        float f43 = 0.026f * d7;
                        Iterator it = AbstractC1307o.W(Float.valueOf(-0.15f), Float.valueOf(0.15f)).iterator();
                        while (it.hasNext()) {
                            float floatValue5 = ((Number) it.next()).floatValue();
                            long d8 = g0.L.d(4282003792L);
                            float f44 = (floatValue5 * f7) + f26;
                            float f45 = f5;
                            float f46 = f43 * f27;
                            interfaceC0811d.m0(d8, e3.d.r(f44 - f43, f42 - (f43 * f45)), PlaylistImportScreen.i(f46, f46 * f45), 1.0f, C0814g.f9978a, null, 3);
                            if (f45 > 0.5f) {
                                float f47 = f43 * 0.3f;
                                interfaceC0811d.R(C0743u.f9683c, f43 * 0.35f, (r19 & 4) != 0 ? interfaceC0811d.Y() : e3.d.r(f44 + f47, f42 - f47), 1.0f, (r19 & 16) != 0 ? C0814g.f9978a : null, null, 3);
                            }
                        }
                        float f48 = f7 * 0.31f;
                        float f49 = (0.8f * f43) + f42;
                        float f50 = d7 * 0.07f;
                        float f51 = d7 * 0.035f;
                        interfaceC0811d.m0(g0.L.c(1728024504), e3.d.r(f26 - f48, f49), PlaylistImportScreen.i(f50, f51), 1.0f, C0814g.f9978a, null, 3);
                        interfaceC0811d.m0(g0.L.c(1728024504), e3.d.r((f26 + f48) - f50, f49), PlaylistImportScreen.i(f50, f51), 1.0f, C0814g.f9978a, null, 3);
                        C0732i h7 = g0.L.h();
                        float f52 = d7 * 0.02f;
                        float f53 = (1.4f * f43) + f42;
                        Path path2 = h7.f9667a;
                        path2.moveTo(f26 - f52, f53);
                        path2.quadTo(f26, (f43 * 2.6f) + f42, f26 + f52, f53);
                        InterfaceC0811d.s(interfaceC0811d, h7, g0.L.d(4282003792L), new C0815h(2.5f, 0.0f, 1, 0, 26), 52);
                        return o3.z.f13166a;
                    }
                };
                c0372q.h0(N4);
            } else {
                z4 = z5;
                g5 = g9;
                oVar2 = k5;
            }
            c0372q.q(false);
            e3.f.a(oVar2, (B3.c) N4, c0372q, 6);
            AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.f(lVar, 8));
            G g11 = g5;
            O1.b("琉璃音乐", null, c1159d.f12771d, E3.a.V(24), null, M0.k.f5264u, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 199686, 0, 131026);
            AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.f(lVar, 10));
            Q a6 = P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q, 48);
            int i10 = c0372q.f5679P;
            InterfaceC0365m0 n7 = c0372q.n();
            Z.o d7 = Z.a.d(c0372q, lVar);
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(aVar);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h, c0372q, a6);
            C0346d.Y(c1755h2, c0372q, n7);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i10))) {
                AbstractC0703a.l(i10, c0372q, i10, c1755h3);
            }
            C0346d.Y(c1755h4, c0372q, d7);
            String text = loadStage.getText();
            c0372q.X(-513304324);
            Object N5 = c0372q.N();
            if (N5 == obj) {
                N5 = new C0962d(0);
                c0372q.h0(N5);
            }
            c0372q.q(false);
            e3.g.a(text, null, (B3.c) N5, null, "stage", null, V.f.b(-1175419552, new C0965g(c1159d), c0372q), c0372q, 1597824, 42);
            float f6 = 18;
            O1.b(K3.v.c0((int) ((Number) g11.f13204q.getValue()).floatValue(), "."), androidx.compose.foundation.layout.d.n(lVar, f6), c1159d.f12772e, E3.a.V(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3120, 0, 131056);
            c0372q.q(true);
            AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.f(lVar, 6));
            O1.b("第一次打开要多等一会儿，之后都会秒开哦", null, c1159d.f12773f, E3.a.V(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3078, 0, 131058);
            oVar3 = lVar;
            AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.f(oVar3, f6));
            loadStage2 = loadStage;
            f(loadStage2, c0372q, i7 & 14);
            c0372q.q(true);
            c0372q.q(true);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0911a(loadStage2, oVar3, i5, 2);
        }
    }

    public static final void b(final String str, final C1025e c1025e, final boolean z4, final boolean z5, final B3.a aVar, C0372q c0372q, final int i5) {
        int i6;
        Z.l lVar;
        c0372q.Z(-1229888414);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(str) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.g(c1025e) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.h(z4) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= c0372q.h(z5) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i6 |= c0372q.i(aVar) ? 16384 : 8192;
        }
        int i7 = i6;
        if ((i7 & 9363) == 9362 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            long c5 = z4 ? c1159d.f12771d : C0743u.c(0.4f, c1159d.f12773f);
            Z.l lVar2 = Z.l.f7932b;
            Z.o k5 = androidx.compose.foundation.layout.a.k(e3.d.F(androidx.compose.foundation.a.b(AbstractC0474a.n(lVar2, B.e.a()), z4 ? c1159d.f12775h : c1159d.f12774g, L.f9599a), z4, aVar), 14, 8);
            Q a5 = P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q, 48);
            int i8 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, k5);
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n = C1756i.f17171b;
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
            C0346d.Y(C1756i.f17174e, c0372q, a5);
            C0346d.Y(C1756i.f17173d, c0372q, n5);
            C1755h c1755h = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i8))) {
                AbstractC0703a.l(i8, c0372q, i8, c1755h);
            }
            C0346d.Y(C1756i.f17172c, c0372q, d5);
            c0372q.X(1103154138);
            if (z5) {
                lVar = lVar2;
                K.L.a(c1025e, null, androidx.compose.foundation.layout.d.k(lVar2, 18), c5, c0372q, ((i7 >> 3) & 14) | 432, 0);
            } else {
                lVar = lVar2;
            }
            c0372q.q(false);
            O1.b(str, null, c5, E3.a.V(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, (i7 & 14) | 3072, 0, 131058);
            c0372q.X(1103158267);
            if (!z5) {
                K.L.a(c1025e, null, androidx.compose.foundation.layout.d.k(lVar, 18), c5, c0372q, ((i7 >> 3) & 14) | 432, 0);
            }
            c0372q.q(false);
            c0372q.q(true);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new B3.e() { // from class: m3.F1
                @Override // B3.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    AbstractC1291E.b(str, c1025e, z4, z5, aVar, (C0372q) obj, C0346d.c0(i5 | 1));
                    return o3.z.f13166a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(final T1 t12, C0372q c0372q, int i5) {
        int i6;
        Integer num;
        String str;
        boolean z4;
        final int i7 = 1;
        c0372q.Z(461357785);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.i(t12) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i6 & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            SearchPage searchPage = (SearchPage) t12.f12177f.getValue();
            if (searchPage != null) {
                int total = (searchPage.getTotal() + 19) / 20;
                if (total < 1) {
                    total = 1;
                }
                num = Integer.valueOf(total);
            } else {
                num = null;
            }
            Z.l lVar = Z.l.f7932b;
            float f5 = 16;
            Z.o j5 = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.d.d(lVar, 1.0f), f5);
            Q a5 = P.a(AbstractC1564j.f15678e, Z.b.f7918x, c0372q, 54);
            int i8 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, j5);
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n = C1756i.f17171b;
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
            C0346d.Y(C1756i.f17174e, c0372q, a5);
            C0346d.Y(C1756i.f17173d, c0372q, n5);
            C1755h c1755h = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i8))) {
                AbstractC0703a.l(i8, c0372q, i8, c1755h);
            }
            C0346d.Y(C1756i.f17172c, c0372q, d5);
            C1025e c1025e = E3.a.f2020a;
            if (c1025e == null) {
                C1024d c1024d = new C1024d("AutoMirrored.Rounded.NavigateBefore", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                int i9 = AbstractC1017F.f11676a;
                U u4 = new U(C0743u.f9682b);
                L1.c b5 = B1.s.b(14.91f, 6.71f);
                b5.l(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                b5.p(8.91f, 11.3f);
                b5.l(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                b5.q(4.59f, 4.59f);
                b5.l(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                b5.l(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
                b5.p(11.03f, 12.0f);
                b5.q(3.88f, -3.88f);
                b5.l(0.38f, -0.39f, 0.38f, -1.03f, 0.0f, -1.41f);
                b5.j();
                C1024d.a(c1024d, b5.f4874n, u4);
                c1025e = c1024d.b();
                E3.a.f2020a = c1025e;
            }
            C1025e c1025e2 = c1025e;
            C0351f0 c0351f0 = t12.f12176e;
            boolean z5 = c0351f0.j() > 1 && !t12.g();
            c0372q.X(265246218);
            boolean i10 = c0372q.i(t12);
            Object N4 = c0372q.N();
            V v4 = C0364m.f5651a;
            if (i10 || N4 == v4) {
                N4 = new B3.a() { // from class: m3.E1
                    @Override // B3.a
                    public final Object a() {
                        switch (i7) {
                            case 0:
                                T1 t13 = t12;
                                int j6 = t13.f12176e.j() + 1;
                                if (j6 >= 1 && !t13.g()) {
                                    t13.f12176e.k(j6);
                                    t13.h();
                                }
                                return o3.z.f13166a;
                            default:
                                T1 t14 = t12;
                                int j7 = t14.f12176e.j() - 1;
                                if (j7 >= 1 && !t14.g()) {
                                    t14.f12176e.k(j7);
                                    t14.h();
                                }
                                return o3.z.f13166a;
                        }
                    }
                };
                c0372q.h0(N4);
            }
            c0372q.q(false);
            b("上一页", c1025e2, z5, true, (B3.a) N4, c0372q, 3078);
            int j6 = c0351f0.j();
            if (num == null || (str = AbstractC0703a.g(" / ", num.intValue())) == null) {
                str = "";
            }
            O1.b("第 " + j6 + " 页" + str, androidx.compose.foundation.layout.a.l(lVar, f5, 0.0f, 2), c1159d.f12772e, E3.a.V(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3120, 0, 131056);
            boolean z6 = (searchPage != null ? searchPage.getHasMore() : false) || ((String) t12.f12179h.getValue()) != null;
            C1025e c1025e3 = J2.a.f3366a;
            if (c1025e3 == null) {
                C1024d c1024d2 = new C1024d("AutoMirrored.Rounded.NavigateNext", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                int i11 = AbstractC1017F.f11676a;
                U u5 = new U(C0743u.f9682b);
                L1.c b6 = B1.s.b(9.31f, 6.71f);
                b6.l(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                b6.p(13.19f, 12.0f);
                b6.q(-3.88f, 3.88f);
                b6.l(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                b6.l(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                b6.q(4.59f, -4.59f);
                b6.l(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
                b6.p(10.72f, 6.7f);
                b6.l(-0.38f, -0.38f, -1.02f, -0.38f, -1.41f, 0.01f);
                b6.j();
                C1024d.a(c1024d2, b6.f4874n, u5);
                c1025e3 = c1024d2.b();
                J2.a.f3366a = c1025e3;
            }
            C1025e c1025e4 = c1025e3;
            boolean z7 = z6 && !t12.g();
            c0372q.X(265259018);
            boolean i12 = c0372q.i(t12);
            Object N5 = c0372q.N();
            if (i12 || N5 == v4) {
                z4 = false;
                final Object[] objArr = 0 == true ? 1 : 0;
                N5 = new B3.a() { // from class: m3.E1
                    @Override // B3.a
                    public final Object a() {
                        switch (objArr) {
                            case 0:
                                T1 t13 = t12;
                                int j62 = t13.f12176e.j() + 1;
                                if (j62 >= 1 && !t13.g()) {
                                    t13.f12176e.k(j62);
                                    t13.h();
                                }
                                return o3.z.f13166a;
                            default:
                                T1 t14 = t12;
                                int j7 = t14.f12176e.j() - 1;
                                if (j7 >= 1 && !t14.g()) {
                                    t14.f12176e.k(j7);
                                    t14.h();
                                }
                                return o3.z.f13166a;
                        }
                    }
                };
                c0372q.h0(N5);
            } else {
                z4 = false;
            }
            c0372q.q(z4);
            b("下一页", c1025e4, z7, false, (B3.a) N5, c0372q, 3078);
            c0372q.q(true);
        }
        C0374r0 u6 = c0372q.u();
        if (u6 != null) {
            u6.f5715d = new C0964f(i5, 3, t12);
        }
    }

    public static final void d(List list, List list2, B3.c cVar, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(980839751);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.i(list) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.i(list2) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.i(cVar) ? 256 : 128;
        }
        if ((i6 & 147) == 146 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            v.L c5 = androidx.compose.foundation.layout.a.c(0.0f, 0.0f, 0.0f, ((T0.e) c0372q.l(MainScreen.f10702a)).f7195n + 16, 7);
            c0372q.X(379457580);
            boolean i7 = ((i6 & 896) == 256) | c0372q.i(list) | c0372q.g(c1159d) | c0372q.i(list2);
            Object N4 = c0372q.N();
            if (i7 || N4 == C0364m.f5651a) {
                com.liuli.music.data.source.b bVar = new com.liuli.music.data.source.b(list, list2, c1159d, cVar, 5);
                c0372q.h0(bVar);
                N4 = bVar;
            }
            c0372q.q(false);
            e3.g.f(null, null, c5, false, null, null, null, false, (B3.c) N4, c0372q, 0, 251);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0972n(i5, 4, list, list2, cVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0200, code lost:
    
        if (C3.l.a(r44.N(), java.lang.Integer.valueOf(r3)) == false) goto L59;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(java.lang.String r43, N.C0372q r44, int r45) {
        /*
            Method dump skipped, instructions count: 1430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p3.AbstractC1291E.e(java.lang.String, N.q, int):void");
    }

    public static final void f(LoadStage loadStage, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(-1272696245);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(loadStage) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i6 & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            int a5 = ((AbstractC1293a) LoadStage.getEntries()).a() - 1;
            float f5 = 6;
            C1561g g5 = AbstractC1564j.g(f5);
            Z.l lVar = Z.l.f7932b;
            Q a6 = P.a(g5, Z.b.f7917w, c0372q, 6);
            int i7 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, lVar);
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n = C1756i.f17171b;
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
            C0346d.Y(C1756i.f17174e, c0372q, a6);
            C0346d.Y(C1756i.f17173d, c0372q, n5);
            C1755h c1755h = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i7))) {
                AbstractC0703a.l(i7, c0372q, i7, c1755h);
            }
            C0346d.Y(C1756i.f17172c, c0372q, d5);
            c0372q.X(900500059);
            int i8 = 0;
            while (i8 < a5) {
                boolean z4 = i8 <= loadStage.ordinal();
                Z.o l5 = androidx.compose.foundation.layout.d.l(lVar, 22, f5);
                c0372q.X(900504172);
                boolean h5 = c0372q.h(z4) | c0372q.g(c1159d);
                Object N4 = c0372q.N();
                if (h5 || N4 == C0364m.f5651a) {
                    N4 = new C0963e(0, c1159d, z4);
                    c0372q.h0(N4);
                }
                c0372q.q(false);
                e3.f.a(l5, (B3.c) N4, c0372q, 6);
                i8++;
            }
            c0372q.q(false);
            c0372q.q(true);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0964f(i5, 0, loadStage);
        }
    }

    public static final void g(InterfaceC1725z interfaceC1725z, Object obj, int i5, Object obj2, C0372q c0372q, int i6) {
        int i7;
        c0372q.Z(1439843069);
        if ((i6 & 6) == 0) {
            i7 = (c0372q.g(interfaceC1725z) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= c0372q.g(obj) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= c0372q.e(i5) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= c0372q.g(obj2) ? 2048 : 1024;
        }
        if ((i7 & 1171) == 1170 && c0372q.D()) {
            c0372q.S();
        } else {
            ((W.c) obj).a(obj2, V.f.b(980966366, new C0086m(i5, obj2, interfaceC1725z), c0372q), c0372q, 48);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C1724y(interfaceC1725z, obj, i5, obj2, i6);
        }
    }

    public static boolean h(C0439k c0439k) {
        x1.r rVar = new x1.r(8);
        int i5 = N1.i.a(c0439k, rVar).f5944a;
        if (i5 != 1380533830 && i5 != 1380333108) {
            return false;
        }
        c0439k.i(rVar.f16706a, 0, 4, false);
        rVar.G(0);
        int g5 = rVar.g();
        if (g5 == 1463899717) {
            return true;
        }
        x1.c.n("WavHeaderReader", "Unsupported form type: " + g5);
        return false;
    }

    public static void i(String str) {
        if (str.length() <= 0) {
            throw new IllegalArgumentException("name is empty".toString());
        }
        int length = str.length();
        for (int i5 = 0; i5 < length; i5++) {
            char charAt = str.charAt(i5);
            if ('!' > charAt || charAt >= 127) {
                throw new IllegalArgumentException(f4.b.i("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i5), str).toString());
            }
        }
    }

    public static void j(String str, String str2) {
        int length = str.length();
        for (int i5 = 0; i5 < length; i5++) {
            char charAt = str.charAt(i5);
            if (charAt != '\t' && (' ' > charAt || charAt >= 127)) {
                StringBuilder sb = new StringBuilder();
                sb.append(f4.b.i("Unexpected char %#04x at %d in %s value", Integer.valueOf(charAt), Integer.valueOf(i5), str2));
                sb.append(f4.b.q(str2) ? "" : ": ".concat(str));
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }

    public static int k(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static Handler l(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return AbstractC0673d.a(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException e5) {
            e = e5;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InstantiationException e6) {
            e = e6;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (NoSuchMethodException e7) {
            e = e7;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InvocationTargetException e8) {
            Throwable cause = e8.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d5, code lost:
    
        if (r7 == r0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d7, code lost:
    
        if (r8 != (-1)) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d9, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00da, code lost:
    
        r1 = r7 - r8;
        java.lang.System.arraycopy(r3, r8, r3, 16 - r1, r1);
        java.util.Arrays.fill(r3, r8, (16 - r7) + r8, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ec, code lost:
    
        return java.net.InetAddress.getByAddress(r3);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a7  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.net.InetAddress m(int r17, int r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p3.AbstractC1291E.m(int, int, java.lang.String):java.net.InetAddress");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, h1.s] */
    public static boolean n(View view, KeyEvent keyEvent) {
        WeakReference weakReference;
        ArrayList arrayList;
        int size;
        int indexOfKey;
        int i5 = AbstractC0803t.f9936a;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList2 = C0802s.f9932d;
        C0802s c0802s = (C0802s) view.getTag(R.id.tag_unhandled_key_event_manager);
        C0802s c0802s2 = c0802s;
        if (c0802s == null) {
            ?? obj = new Object();
            obj.f9933a = null;
            obj.f9934b = null;
            obj.f9935c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, obj);
            c0802s2 = obj;
        }
        WeakReference weakReference2 = c0802s2.f9935c;
        if (weakReference2 != null && weakReference2.get() == keyEvent) {
            return false;
        }
        c0802s2.f9935c = new WeakReference(keyEvent);
        if (c0802s2.f9934b == null) {
            c0802s2.f9934b = new SparseArray();
        }
        SparseArray sparseArray = c0802s2.f9934b;
        if (keyEvent.getAction() != 1 || (indexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) < 0) {
            weakReference = null;
        } else {
            weakReference = (WeakReference) sparseArray.valueAt(indexOfKey);
            sparseArray.removeAt(indexOfKey);
        }
        if (weakReference == null) {
            weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
        }
        if (weakReference == null) {
            return false;
        }
        View view2 = (View) weakReference.get();
        if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
            return true;
        }
        AbstractC0703a.p(arrayList.get(size));
        throw null;
    }

    public static final float o(y.D d5) {
        return d5.k().f16926e == EnumC1418c0.f14419o ? C0699c.d(d5.o()) : C0699c.e(d5.o());
    }

    public static final boolean p(int i5, int i6) {
        return i5 == i6;
    }

    public static int q(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return -1;
        }
        if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
            return 0;
        }
        if (lastPathSegment.endsWith(".ac4")) {
            return 1;
        }
        if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
            return 2;
        }
        if (lastPathSegment.endsWith(".amr")) {
            return 3;
        }
        if (lastPathSegment.endsWith(".flac")) {
            return 4;
        }
        if (lastPathSegment.endsWith(".flv")) {
            return 5;
        }
        if (lastPathSegment.endsWith(".mid") || lastPathSegment.endsWith(".midi") || lastPathSegment.endsWith(".smf")) {
            return 15;
        }
        if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
            return 6;
        }
        if (lastPathSegment.endsWith(".mp3")) {
            return 7;
        }
        if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
            return 8;
        }
        if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
            return 9;
        }
        if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
            return 10;
        }
        if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
            return 11;
        }
        if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
            return 12;
        }
        if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
            return 13;
        }
        if (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) {
            return 14;
        }
        if (lastPathSegment.endsWith(".avi")) {
            return 16;
        }
        if (lastPathSegment.endsWith(".png")) {
            return 17;
        }
        if (lastPathSegment.endsWith(".webp")) {
            return 18;
        }
        if (lastPathSegment.endsWith(".bmp") || lastPathSegment.endsWith(".dib")) {
            return 19;
        }
        if (lastPathSegment.endsWith(".heic") || lastPathSegment.endsWith(".heif")) {
            return 20;
        }
        return lastPathSegment.endsWith(".avif") ? 21 : -1;
    }

    public static boolean r(Context context) {
        C3.l.f(context, "ctx");
        Object systemService = context.getSystemService("power");
        PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
        if (powerManager == null) {
            return false;
        }
        return powerManager.isIgnoringBatteryOptimizations(context.getPackageName());
    }

    public static final boolean s(y.D d5) {
        boolean z4 = d5.k().f16929h;
        return (((o(d5) > 0.0f ? 1 : (o(d5) == 0.0f ? 0 : -1)) > 0) && z4) || (o(d5) <= 0.0f && !z4);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [o3.n, java.lang.Object, o3.g] */
    /* JADX WARN: Type inference failed for: r2v5, types: [o3.A, java.lang.Object, o3.g] */
    public static o3.g t(o3.h hVar, B3.a aVar) {
        int ordinal = hVar.ordinal();
        if (ordinal == 0) {
            return new o3.o(aVar);
        }
        o3.w wVar = o3.w.f13163a;
        if (ordinal == 1) {
            ?? obj = new Object();
            obj.f13149n = aVar;
            obj.f13150o = wVar;
            return obj;
        }
        if (ordinal != 2) {
            throw new RuntimeException();
        }
        ?? obj2 = new Object();
        obj2.f13132n = aVar;
        obj2.f13133o = wVar;
        return obj2;
    }

    public static o3.o u(B3.a aVar) {
        C3.l.f(aVar, "initializer");
        return new o3.o(aVar);
    }

    public static e4.q v(String... strArr) {
        if (strArr.length % 2 != 0) {
            throw new IllegalArgumentException("Expected alternating header names and values".toString());
        }
        String[] strArr2 = (String[]) strArr.clone();
        int length = strArr2.length;
        int i5 = 0;
        for (int i6 = 0; i6 < length; i6++) {
            String str = strArr2[i6];
            if (str == null) {
                throw new IllegalArgumentException("Headers cannot be null".toString());
            }
            strArr2[i6] = K3.o.N0(str).toString();
        }
        int N4 = e3.d.N(0, strArr2.length - 1, 2);
        if (N4 >= 0) {
            while (true) {
                String str2 = strArr2[i5];
                String str3 = strArr2[i5 + 1];
                i(str2);
                j(str3, str2);
                if (i5 == N4) {
                    break;
                }
                i5 += 2;
            }
        }
        return new e4.q(strArr2);
    }

    public static void w(Context context) {
        C3.l.f(context, "ctx");
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + context.getPackageName()));
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (Throwable th) {
            e3.d.J(th);
        }
    }

    public static LinkedHashSet x(Set set, Object obj) {
        C3.l.f(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC1288B.F(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(obj);
        return linkedHashSet;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [n1.b, n1.c] */
    public static C1144b y(MappedByteBuffer mappedByteBuffer) {
        long j5;
        ByteBuffer duplicate = mappedByteBuffer.duplicate();
        duplicate.order(ByteOrder.BIG_ENDIAN);
        duplicate.position(duplicate.position() + 4);
        int i5 = duplicate.getShort() & 65535;
        if (i5 > 100) {
            throw new IOException("Cannot read metadata.");
        }
        duplicate.position(duplicate.position() + 6);
        int i6 = 0;
        while (true) {
            if (i6 >= i5) {
                j5 = -1;
                break;
            }
            int i7 = duplicate.getInt();
            duplicate.position(duplicate.position() + 4);
            j5 = duplicate.getInt() & 4294967295L;
            duplicate.position(duplicate.position() + 4);
            if (1835365473 == i7) {
                break;
            }
            i6++;
        }
        if (j5 != -1) {
            duplicate.position(duplicate.position() + ((int) (j5 - duplicate.position())));
            duplicate.position(duplicate.position() + 12);
            long j6 = duplicate.getInt() & 4294967295L;
            for (int i8 = 0; i8 < j6; i8++) {
                int i9 = duplicate.getInt();
                long j7 = duplicate.getInt() & 4294967295L;
                duplicate.getInt();
                if (1164798569 == i9 || 1701669481 == i9) {
                    duplicate.position((int) (j7 + j5));
                    ?? abstractC1145c = new AbstractC1145c();
                    duplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int position = duplicate.position() + duplicate.getInt(duplicate.position());
                    abstractC1145c.f12717q = duplicate;
                    abstractC1145c.f12714n = position;
                    int i10 = position - duplicate.getInt(position);
                    abstractC1145c.f12715o = i10;
                    abstractC1145c.f12716p = ((ByteBuffer) abstractC1145c.f12717q).getShort(i10);
                    return abstractC1145c;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    public static long z(x1.r rVar, int i5, int i6) {
        rVar.G(i5);
        if (rVar.a() < 5) {
            return -9223372036854775807L;
        }
        int g5 = rVar.g();
        if ((8388608 & g5) != 0 || ((2096896 & g5) >> 8) != i6 || (g5 & 32) == 0 || rVar.u() < 7 || rVar.a() < 7 || (rVar.u() & 16) != 16) {
            return -9223372036854775807L;
        }
        rVar.e(new byte[6], 0, 6);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }
}
