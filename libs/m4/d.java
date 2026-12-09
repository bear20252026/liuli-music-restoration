package m4;

import B1.s;
import B2.C0042f;
import B2.C0045i;
import B2.O;
import B2.P;
import B2.Q;
import C.C0076h;
import C.K;
import C.L;
import G.C0185n;
import G.C0186o;
import G.C0187p;
import G.C0189s;
import G.C0190t;
import G.InterfaceC0181j;
import H0.G;
import H0.I;
import H0.J;
import K.C0290x0;
import K3.o;
import K3.v;
import N.C0346d;
import N.C0364m;
import N.C0368o;
import N.C0372q;
import N.C0374r0;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import N.V;
import W0.p;
import W0.q;
import W0.r;
import a.AbstractC0474a;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.ExtractedText;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC0524t;
import d.C0625C;
import d.InterfaceC0626D;
import e.AbstractC0653f;
import e.C0650c;
import f1.AbstractC0703a;
import f1.C0705c;
import g0.C0743u;
import g0.U;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import m0.AbstractC1017F;
import m0.C1024d;
import m0.C1025e;
import p3.AbstractC1291E;
import p3.AbstractC1304l;
import x1.y;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;
import z0.AbstractC1819g0;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static C1025e f12662a;

    /* renamed from: b, reason: collision with root package name */
    public static C1025e f12663b;

    /* renamed from: c, reason: collision with root package name */
    public static C1025e f12664c;

    /* renamed from: d, reason: collision with root package name */
    public static C1025e f12665d;

    /* renamed from: e, reason: collision with root package name */
    public static C1025e f12666e;

    /* renamed from: f, reason: collision with root package name */
    public static C1025e f12667f;

    /* renamed from: g, reason: collision with root package name */
    public static C1025e f12668g;

    /* renamed from: h, reason: collision with root package name */
    public static C1025e f12669h;

    /* renamed from: i, reason: collision with root package name */
    public static C1025e f12670i;

    /* renamed from: j, reason: collision with root package name */
    public static Constructor f12671j;

    /* renamed from: k, reason: collision with root package name */
    public static Method f12672k;

    /* renamed from: l, reason: collision with root package name */
    public static Method f12673l;

    public d() {
        new ConcurrentHashMap();
    }

    public static F.b B(F.b bVar, T0.k kVar, J j5, T0.b bVar2, M0.d dVar) {
        if (bVar != null && kVar == bVar.f2032a && C3.l.a(j5, bVar.f2033b) && bVar2.a() == bVar.f2034c.a() && dVar == bVar.f2035d) {
            return bVar;
        }
        F.b bVar3 = F.b.f2031h;
        if (bVar3 != null && kVar == bVar3.f2032a && C3.l.a(j5, bVar3.f2033b) && bVar2.a() == bVar3.f2034c.a() && dVar == bVar3.f2035d) {
            return bVar3;
        }
        F.b bVar4 = new F.b(kVar, AbstractC0474a.F(j5, kVar), new T0.c(bVar2.a(), bVar2.r()), dVar);
        F.b.f2031h = bVar4;
        return bVar4;
    }

    public static final C1025e C() {
        C1025e c1025e = f12663b;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("Rounded.Close", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i5 = AbstractC1017F.f11676a;
        U u4 = new U(C0743u.f9682b);
        L1.c b5 = s.b(18.3f, 5.71f);
        b5.l(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        b5.p(12.0f, 10.59f);
        b5.p(7.11f, 5.7f);
        b5.l(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        b5.l(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        b5.p(10.59f, 12.0f);
        b5.p(5.7f, 16.89f);
        b5.l(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        b5.l(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        b5.p(12.0f, 13.41f);
        b5.q(4.89f, 4.89f);
        b5.l(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        b5.l(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        b5.p(13.41f, 12.0f);
        b5.q(4.89f, -4.89f);
        b5.l(0.38f, -0.38f, 0.38f, -1.02f, 0.0f, -1.4f);
        b5.j();
        C1024d.a(c1024d, b5.f4874n, u4);
        C1025e b6 = c1024d.b();
        f12663b = b6;
        return b6;
    }

    public static final C1025e D() {
        C1025e c1025e = f12664c;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("Rounded.Download", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i5 = AbstractC1017F.f11676a;
        U u4 = new U(C0743u.f9682b);
        L1.c cVar = new L1.c(3);
        cVar.r(16.59f, 9.0f);
        cVar.n(15.0f);
        cVar.v(4.0f);
        cVar.l(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        cVar.o(-4.0f);
        cVar.l(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        cVar.w(5.0f);
        cVar.n(7.41f);
        cVar.l(-0.89f, 0.0f, -1.34f, 1.08f, -0.71f, 1.71f);
        cVar.q(4.59f, 4.59f);
        cVar.l(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        cVar.q(4.59f, -4.59f);
        cVar.l(0.63f, -0.63f, 0.19f, -1.71f, -0.7f, -1.71f);
        cVar.j();
        cVar.r(5.0f, 19.0f);
        cVar.l(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        cVar.o(12.0f);
        cVar.l(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        cVar.t(-0.45f, -1.0f, -1.0f, -1.0f);
        cVar.n(6.0f);
        cVar.l(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        cVar.j();
        C1024d.a(c1024d, cVar.f4874n, u4);
        C1025e b5 = c1024d.b();
        f12664c = b5;
        return b5;
    }

    public static final C1025e E() {
        C1025e c1025e = f12665d;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("Rounded.Favorite", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i5 = AbstractC1017F.f11676a;
        U u4 = new U(C0743u.f9682b);
        L1.c b5 = s.b(13.35f, 20.13f);
        b5.l(-0.76f, 0.69f, -1.93f, 0.69f, -2.69f, -0.01f);
        b5.q(-0.11f, -0.1f);
        b5.k(5.3f, 15.27f, 1.87f, 12.16f, 2.0f, 8.28f);
        b5.l(0.06f, -1.7f, 0.93f, -3.33f, 2.34f, -4.29f);
        b5.l(2.64f, -1.8f, 5.9f, -0.96f, 7.66f, 1.1f);
        b5.l(1.76f, -2.06f, 5.02f, -2.91f, 7.66f, -1.1f);
        b5.l(1.41f, 0.96f, 2.28f, 2.59f, 2.34f, 4.29f);
        b5.l(0.14f, 3.88f, -3.3f, 6.99f, -8.55f, 11.76f);
        b5.q(-0.1f, 0.09f);
        b5.j();
        C1024d.a(c1024d, b5.f4874n, u4);
        C1025e b6 = c1024d.b();
        f12665d = b6;
        return b6;
    }

    public static final C1025e F() {
        C1025e c1025e = f12666e;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("Rounded.KeyboardArrowDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i5 = AbstractC1017F.f11676a;
        U u4 = new U(C0743u.f9682b);
        L1.c cVar = new L1.c(3);
        cVar.r(8.12f, 9.29f);
        cVar.p(12.0f, 13.17f);
        cVar.q(3.88f, -3.88f);
        cVar.l(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        cVar.l(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        cVar.q(-4.59f, 4.59f);
        cVar.l(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        cVar.p(6.7f, 10.7f);
        cVar.l(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        cVar.l(0.39f, -0.38f, 1.03f, -0.39f, 1.42f, 0.0f);
        cVar.j();
        C1024d.a(c1024d, cVar.f4874n, u4);
        C1025e b5 = c1024d.b();
        f12666e = b5;
        return b5;
    }

    public static final C1025e G() {
        C1025e c1025e = f12667f;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("Rounded.Pause", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i5 = AbstractC1017F.f11676a;
        U u4 = new U(C0743u.f9682b);
        L1.c b5 = s.b(8.0f, 19.0f);
        b5.l(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        b5.p(10.0f, 7.0f);
        b5.l(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        b5.t(-2.0f, 0.9f, -2.0f, 2.0f);
        b5.w(10.0f);
        b5.l(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        b5.j();
        b5.r(14.0f, 7.0f);
        b5.w(10.0f);
        b5.l(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        b5.t(2.0f, -0.9f, 2.0f, -2.0f);
        b5.p(18.0f, 7.0f);
        b5.l(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        b5.t(-2.0f, 0.9f, -2.0f, 2.0f);
        b5.j();
        C1024d.a(c1024d, b5.f4874n, u4);
        C1025e b6 = c1024d.b();
        f12667f = b6;
        return b6;
    }

    public static final C1025e H() {
        C1025e c1025e = f12669h;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("Rounded.SkipPrevious", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i5 = AbstractC1017F.f11676a;
        U u4 = new U(C0743u.f9682b);
        L1.c b5 = s.b(7.0f, 6.0f);
        b5.l(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        b5.w(10.0f);
        b5.l(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        b5.t(-1.0f, -0.45f, -1.0f, -1.0f);
        b5.p(6.0f, 7.0f);
        b5.l(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        b5.j();
        b5.r(10.66f, 12.82f);
        b5.q(5.77f, 4.07f);
        b5.l(0.66f, 0.47f, 1.58f, -0.01f, 1.58f, -0.82f);
        b5.p(18.01f, 7.93f);
        b5.l(0.0f, -0.81f, -0.91f, -1.28f, -1.58f, -0.82f);
        b5.q(-5.77f, 4.07f);
        b5.l(-0.57f, 0.4f, -0.57f, 1.24f, 0.0f, 1.64f);
        b5.j();
        C1024d.a(c1024d, b5.f4874n, u4);
        C1025e b6 = c1024d.b();
        f12669h = b6;
        return b6;
    }

    public static boolean I(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    public static boolean J(Throwable th) {
        return y.f16720a == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/NotProvisionedException;.<init>(");
    }

    public static boolean K(Throwable th) {
        return y.f16720a == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/ResourceBusyException;.<init>(");
    }

    public static boolean L() {
        return e.f12674d;
    }

    public static final P M(B3.c cVar) {
        Q q5 = new Q();
        cVar.invoke(q5);
        boolean z4 = q5.f541b;
        O o5 = q5.f540a;
        o5.f520a = z4;
        o5.f521b = q5.f542c;
        int i5 = q5.f543d;
        boolean z5 = q5.f544e;
        o5.f522c = i5;
        o5.f523d = null;
        o5.f524e = false;
        o5.f525f = z5;
        return o5.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final l0.AbstractC0944b N(int r52, N.C0372q r53) {
        /*
            Method dump skipped, instructions count: 1670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m4.d.N(int, N.q):l0.b");
    }

    public static void O() {
        if (f12671j == null || f12672k == null || f12673l == null) {
            Class<?> cls = Class.forName("androidx.media3.effect.ScaleAndRotateTransformation$Builder");
            f12671j = cls.getConstructor(null);
            f12672k = cls.getMethod("setRotationDegrees", Float.TYPE);
            f12673l = cls.getMethod("build", null);
        }
    }

    public static H3.b P(H3.d dVar, int i5) {
        C3.l.f(dVar, "<this>");
        boolean z4 = i5 > 0;
        Integer valueOf = Integer.valueOf(i5);
        if (z4) {
            if (dVar.f3026p <= 0) {
                i5 = -i5;
            }
            return new H3.b(dVar.f3024n, dVar.f3025o, i5);
        }
        throw new IllegalArgumentException("Step must be positive, was: " + valueOf + '.');
    }

    public static final void Q(String str) {
        throw new IllegalArgumentException(str);
    }

    public static final ExtractedText R(N0.y yVar) {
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

    /* JADX WARN: Type inference failed for: r0v1, types: [H3.d, H3.b] */
    public static H3.d S(int i5, int i6) {
        if (i6 > Integer.MIN_VALUE) {
            return new H3.b(i5, i6 - 1, 1);
        }
        H3.d dVar = H3.d.f3031q;
        return H3.d.f3031q;
    }

    public static final void a(boolean z4, B3.a aVar, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(-361453782);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.h(z4) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.g(aVar) ? 32 : 16;
        }
        if ((i6 & 19) == 18 && c0372q.D()) {
            c0372q.S();
        } else {
            InterfaceC0341a0 U4 = C0346d.U(aVar, c0372q);
            c0372q.Y(-971159753);
            Object N4 = c0372q.N();
            V v4 = C0364m.f5651a;
            if (N4 == v4) {
                N4 = new C0650c(U4, z4);
                c0372q.h0(N4);
            }
            C0650c c0650c = (C0650c) N4;
            c0372q.q(false);
            c0372q.Y(-971159481);
            boolean g5 = c0372q.g(c0650c) | c0372q.h(z4);
            Object N5 = c0372q.N();
            if (g5 || N5 == v4) {
                N5 = new A.a(1, c0650c, z4);
                c0372q.h0(N5);
            }
            c0372q.q(false);
            C0346d.g((B3.a) N5, c0372q);
            InterfaceC0626D a5 = AbstractC0653f.a(c0372q);
            if (a5 == null) {
                throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner".toString());
            }
            C0625C a6 = a5.a();
            InterfaceC0524t interfaceC0524t = (InterfaceC0524t) c0372q.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            c0372q.Y(-971159120);
            boolean g6 = c0372q.g(a6) | c0372q.g(interfaceC0524t) | c0372q.g(c0650c);
            Object N6 = c0372q.N();
            if (g6 || N6 == v4) {
                N6 = new C0076h(a6, interfaceC0524t, c0650c, 8);
                c0372q.h0(N6);
            }
            c0372q.q(false);
            C0346d.d(interfaceC0524t, a6, (B3.c) N6, c0372q);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new L(z4, aVar, i5, 1);
        }
    }

    public static final void b(B3.a aVar, q qVar, V.a aVar2, C0372q c0372q, int i5) {
        int i6;
        int i7;
        int i8;
        Object obj;
        c0372q.Z(-2032877254);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.i(aVar) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.g(qVar) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.i(aVar2) ? 256 : 128;
        }
        int i9 = i6;
        if ((i9 & 147) == 146 && c0372q.D()) {
            c0372q.S();
        } else {
            View view = (View) c0372q.l(AndroidCompositionLocals_androidKt.f8494f);
            T0.b bVar = (T0.b) c0372q.l(AbstractC1819g0.f17535f);
            T0.k kVar = (T0.k) c0372q.l(AbstractC1819g0.f17541l);
            C0368o T3 = C0346d.T(c0372q);
            InterfaceC0341a0 U4 = C0346d.U(aVar2, c0372q);
            UUID uuid = (UUID) AbstractC0474a.E(new Object[0], null, W0.c.f7559p, c0372q, 3072, 6);
            boolean g5 = c0372q.g(view) | c0372q.g(bVar);
            Object N4 = c0372q.N();
            Object obj2 = C0364m.f5651a;
            if (g5 || N4 == obj2) {
                i7 = i9;
                i8 = 32;
                r rVar = new r(aVar, qVar, view, kVar, bVar, uuid);
                V.a aVar3 = new V.a(488261145, new C0290x0(2, U4), true);
                p pVar = rVar.f7600t;
                pVar.setParentCompositionContext(T3);
                pVar.f7591w.setValue(aVar3);
                pVar.f7593y = true;
                pVar.c();
                c0372q.h0(rVar);
                obj = rVar;
            } else {
                i7 = i9;
                i8 = 32;
                obj = N4;
            }
            r rVar2 = (r) obj;
            boolean i10 = c0372q.i(rVar2);
            Object N5 = c0372q.N();
            if (i10 || N5 == obj2) {
                N5 = new W0.a(rVar2, 0);
                c0372q.h0(N5);
            }
            C0346d.c(rVar2, (B3.c) N5, c0372q);
            boolean i11 = c0372q.i(rVar2) | ((i7 & 14) == 4) | ((i7 & 112) == i8) | c0372q.g(kVar);
            Object N6 = c0372q.N();
            if (i11 || N6 == obj2) {
                N6 = new C.J(rVar2, aVar, qVar, kVar, 3);
                c0372q.h0(N6);
            }
            C0346d.g((B3.a) N6, c0372q);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new K(i5, 5, aVar, qVar, aVar2);
        }
    }

    public static final void c(Z.o oVar, V.a aVar, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(-1177876616);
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
            W0.d dVar = W0.d.f7563b;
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
            C0346d.Y(C1756i.f17174e, c0372q, dVar);
            C0346d.Y(C1756i.f17173d, c0372q, n5);
            C1755h c1755h = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i7))) {
                AbstractC0703a.l(i7, c0372q, i7, c1755h);
            }
            C0346d.Y(C1756i.f17172c, c0372q, d5);
            aVar.invoke(c0372q, Integer.valueOf((i8 >> 6) & 14));
            c0372q.q(true);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new G.L(oVar, aVar, i5, 1);
        }
    }

    public static final C0187p d(C0042f c0042f, InterfaceC0181j interfaceC0181j) {
        boolean z4 = c0042f.j() == 1;
        C0185n c0185n = (C0185n) c0042f.f583q;
        return new C0187p(g(c0185n, z4, true, interfaceC0181j), g(c0185n, z4, false, interfaceC0181j), z4);
    }

    public static final boolean e(String str) {
        for (int i5 = 0; i5 < str.length(); i5++) {
            char charAt = str.charAt(i5);
            if (C3.l.g(charAt, 128) >= 0 || Character.isLetter(charAt)) {
                return true;
            }
        }
        return false;
    }

    public static final C0186o f(C0042f c0042f, C0185n c0185n, C0186o c0186o) {
        boolean z4 = c0042f.f581o;
        int i5 = c0185n.f2638c;
        int i6 = c0185n.f2637b;
        int i7 = z4 ? i6 : i5;
        o3.h hVar = o3.h.f13143o;
        o3.g t4 = AbstractC1291E.t(hVar, new C0190t(c0185n, i7));
        o3.g t5 = AbstractC1291E.t(hVar, new C0189s(c0185n, i7, z4 ? i5 : i6, c0042f, t4));
        if (1 != c0186o.f2643c) {
            return (C0186o) t5.getValue();
        }
        int i8 = c0185n.f2639d;
        if (i7 == i8) {
            return c0186o;
        }
        G g5 = (G) c0185n.f2640e;
        if (((Number) t4.getValue()).intValue() != g5.e(i8)) {
            return (C0186o) t5.getValue();
        }
        int i9 = c0186o.f2642b;
        long k5 = g5.k(i9);
        if (i8 != -1) {
            if (i7 != i8) {
                if (!(z4 ^ (i6 >= i5 && i6 > i5))) {
                }
            }
            return c0185n.b(i7);
        }
        int i10 = I.f2847c;
        return (i9 == ((int) (k5 >> 32)) || i9 == ((int) (4294967295L & k5))) ? (C0186o) t5.getValue() : c0185n.b(i7);
    }

    public static final C0186o g(C0185n c0185n, boolean z4, boolean z5, InterfaceC0181j interfaceC0181j) {
        long j5;
        long a5 = interfaceC0181j.a(c0185n, z5 ? c0185n.f2637b : c0185n.f2638c);
        if (z4 ^ z5) {
            int i5 = I.f2847c;
            j5 = a5 >> 32;
        } else {
            int i6 = I.f2847c;
            j5 = 4294967295L & a5;
        }
        return c0185n.b((int) j5);
    }

    public static final Y3.h h(String str, l lVar, Y3.g[] gVarArr, B3.c cVar) {
        C3.l.f(str, "serialName");
        C3.l.f(cVar, "builder");
        if (!(!o.u0(str))) {
            throw new IllegalArgumentException("Blank serial names are prohibited".toString());
        }
        if (!(!lVar.equals(Y3.k.f7898m))) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead".toString());
        }
        Y3.a aVar = new Y3.a(str);
        cVar.invoke(aVar);
        return new Y3.h(str, lVar, aVar.f7862c.size(), AbstractC1304l.U(gVarArr), aVar);
    }

    public static final C0186o j(C0186o c0186o, C0185n c0185n, int i5) {
        S0.h a5 = ((G) c0185n.f2640e).a(i5);
        long j5 = c0186o.f2643c;
        c0186o.getClass();
        return new C0186o(a5, i5, j5);
    }

    public static float k(float f5, float f6) {
        return f5 < f6 ? f6 : f5;
    }

    public static long l(long j5) {
        if (j5 < 0) {
            return 0L;
        }
        return j5;
    }

    public static Comparable m(T0.e eVar, T0.e eVar2) {
        return eVar.compareTo(eVar2) < 0 ? eVar2 : eVar;
    }

    public static float n(float f5, float f6) {
        return f5 > f6 ? f6 : f5;
    }

    public static double o(double d5, double d6, double d7) {
        if (d6 <= d7) {
            return d5 < d6 ? d6 : d5 > d7 ? d7 : d5;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d7 + " is less than minimum " + d6 + '.');
    }

    public static float p(float f5, float f6, float f7) {
        if (f6 <= f7) {
            return f5 < f6 ? f6 : f5 > f7 ? f7 : f5;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f7 + " is less than minimum " + f6 + '.');
    }

    public static int q(int i5, int i6, int i7) {
        if (i6 <= i7) {
            return i5 < i6 ? i6 : i5 > i7 ? i7 : i5;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i7 + " is less than minimum " + i6 + '.');
    }

    public static long r(long j5, long j6, long j7) {
        if (j6 <= j7) {
            return j5 < j6 ? j6 : j5 > j7 ? j7 : j5;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j7 + " is less than minimum " + j6 + '.');
    }

    public static Comparable s(T0.e eVar, T0.e eVar2, T0.e eVar3) {
        if (eVar2.compareTo(eVar3) <= 0) {
            return eVar.compareTo(eVar2) < 0 ? eVar2 : eVar.compareTo(eVar3) > 0 ? eVar3 : eVar;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + eVar3 + " is less than minimum " + eVar2 + '.');
    }

    public static Comparable t(Float f5, H3.a aVar) {
        if (aVar.a()) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: " + aVar + '.');
        }
        float f6 = aVar.f3022a;
        if (H3.a.b(f5, Float.valueOf(f6)) && !H3.a.b(Float.valueOf(f6), f5)) {
            return Float.valueOf(f6);
        }
        float f7 = aVar.f3023b;
        return (!H3.a.b(Float.valueOf(f7), f5) || H3.a.b(f5, Float.valueOf(f7))) ? f5 : Float.valueOf(f7);
    }

    public static e4.q u(e4.q qVar, e4.q qVar2) {
        L1.c cVar = new L1.c(2);
        int size = qVar.size();
        for (int i5 = 0; i5 < size; i5++) {
            String d5 = qVar.d(i5);
            String g5 = qVar.g(i5);
            if ((!"Warning".equalsIgnoreCase(d5) || !v.g0(false, g5, "1")) && ("Content-Length".equalsIgnoreCase(d5) || "Content-Encoding".equalsIgnoreCase(d5) || "Content-Type".equalsIgnoreCase(d5) || !I(d5) || qVar2.a(d5) == null)) {
                cVar.g(d5, g5);
            }
        }
        int size2 = qVar2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            String d6 = qVar2.d(i6);
            if (!"Content-Length".equalsIgnoreCase(d6) && !"Content-Encoding".equalsIgnoreCase(d6) && !"Content-Type".equalsIgnoreCase(d6) && I(d6)) {
                cVar.g(d6, qVar2.g(i6));
            }
        }
        return cVar.i();
    }

    public static final M0.e v(Context context) {
        return new M0.e(new C0045i(context), new M0.a(Build.VERSION.SDK_INT >= 31 ? M0.l.f5267a.a(context) : 0));
    }

    public static final void x(r4.n nVar, r4.y yVar) {
        try {
            IOException iOException = null;
            for (r4.y yVar2 : nVar.g(yVar)) {
                try {
                    if (nVar.h(yVar2).f14163b) {
                        x(nVar, yVar2);
                    }
                    nVar.d(yVar2);
                } catch (IOException e5) {
                    if (iOException == null) {
                        iOException = e5;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    public static boolean y(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static final boolean z(int i5, int i6) {
        return i5 == i6;
    }

    public C0705c A(C0705c[] c0705cArr) {
        C0705c c0705c = null;
        int i5 = Integer.MAX_VALUE;
        for (C0705c c0705c2 : c0705cArr) {
            int abs = (c0705c2.f9534d ? 1 : 0) + (Math.abs(c0705c2.f9533c - 400) * 2);
            if (c0705c == null || i5 > abs) {
                c0705c = c0705c2;
                i5 = abs;
            }
        }
        return c0705c;
    }

    public abstract Typeface w(Context context, C0705c[] c0705cArr);
}
