package E3;

import B1.s;
import B2.C0043g;
import B2.C0049m;
import C.C0086m;
import C.K;
import C2.C0108a;
import C3.x;
import F0.m;
import F2.g;
import H0.C0200a;
import H0.J;
import N.C0346d;
import N.C0372q;
import N.C0373q0;
import N.C0374r0;
import T0.d;
import T0.l;
import T0.n;
import U0.b;
import V.f;
import Z.o;
import Z3.c;
import a4.f0;
import android.content.Context;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC0515j;
import androidx.lifecycle.O;
import androidx.lifecycle.V;
import b3.i;
import b3.j;
import b3.k;
import com.liuli.music.R;
import f0.C0699c;
import f0.C0700d;
import g0.C0743u;
import g0.L;
import g0.U;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import m0.AbstractC1017F;
import m0.C1024d;
import m0.C1025e;
import o3.u;
import p3.AbstractC1306n;
import p3.AbstractC1307o;
import p3.C1314v;
import q1.AbstractC1359b;
import r1.C1380a;
import s1.AbstractC1483b;
import w0.AbstractC1629X;
import w0.InterfaceC1650t;

/* loaded from: classes.dex */
public abstract class a implements c, Z3.a {

    /* renamed from: a, reason: collision with root package name */
    public static C1025e f2020a;

    /* renamed from: b, reason: collision with root package name */
    public static C1025e f2021b;

    /* renamed from: c, reason: collision with root package name */
    public static C1025e f2022c;

    /* renamed from: d, reason: collision with root package name */
    public static C1025e f2023d;

    /* renamed from: e, reason: collision with root package name */
    public static C1025e f2024e;

    /* renamed from: f, reason: collision with root package name */
    public static C1025e f2025f;

    /* renamed from: g, reason: collision with root package name */
    public static C1025e f2026g;

    /* renamed from: h, reason: collision with root package name */
    public static C1025e f2027h;

    /* renamed from: i, reason: collision with root package name */
    public static C1025e f2028i;

    public static final d D(Context context) {
        float f5 = context.getResources().getConfiguration().fontScale;
        float f6 = context.getResources().getDisplayMetrics().density;
        U0.a a5 = b.a(f5);
        if (a5 == null) {
            a5 = new l(f5);
        }
        return new d(f6, f5, a5);
    }

    public static final void E(C0049m c0049m, W.c cVar, V.a aVar, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(-1579360880);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.i(c0049m) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.i(cVar) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.i(aVar) ? 256 : 128;
        }
        if ((i6 & 147) == 146 && c0372q.D()) {
            c0372q.S();
        } else {
            C0346d.b(new C0373q0[]{AbstractC1483b.f14683a.a(c0049m), AbstractC1359b.f13959a.a(c0049m), AndroidCompositionLocals_androidKt.f8493e.a(c0049m)}, f.b(-52928304, new C2.l(cVar, 1, aVar), c0372q), c0372q, 56);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new K(i5, 1, c0049m, cVar, aVar);
        }
    }

    public static C0200a F(String str, J j5, long j6, T0.b bVar, M0.d dVar, List list, int i5, int i6) {
        int i7 = i6 & 32;
        C1314v c1314v = C1314v.f13647n;
        return new C0200a(new P0.d(str, j5, i7 != 0 ? c1314v : list, c1314v, dVar, bVar), i5, false, j6);
    }

    public static final void G(W.c cVar, V.a aVar, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(1211832233);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.i(cVar) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.i(aVar) ? 32 : 16;
        }
        if ((i6 & 19) == 18 && c0372q.D()) {
            c0372q.S();
        } else {
            c0372q.Y(1729797275);
            V a5 = AbstractC1483b.a(c0372q);
            if (a5 == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
            }
            O R4 = e4.l.R(x.a(C0108a.class), a5, null, null, a5 instanceof InterfaceC0515j ? ((InterfaceC0515j) a5).d() : C1380a.f14064b, c0372q);
            c0372q.q(false);
            C0108a c0108a = (C0108a) R4;
            c0108a.f1192d = new WeakReference(cVar);
            cVar.a(c0108a.f1191c, aVar, c0372q, ((i6 << 6) & 896) | (i6 & 112));
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0086m(cVar, aVar, i5, 2);
        }
    }

    public static final o H(o oVar, float f5) {
        return f5 == 1.0f ? oVar : androidx.compose.ui.graphics.a.b(oVar, f5, 0.0f, 0.0f, null, true, 126971);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [p3.v] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    public static final boolean I(ArrayList arrayList) {
        ?? r02;
        long j5;
        if (arrayList.size() < 2) {
            return true;
        }
        if (arrayList.size() == 0 || arrayList.size() == 1) {
            r02 = C1314v.f13647n;
        } else {
            r02 = new ArrayList();
            Object obj = arrayList.get(0);
            int V4 = AbstractC1307o.V(arrayList);
            int i5 = 0;
            while (i5 < V4) {
                i5++;
                Object obj2 = arrayList.get(i5);
                m mVar = (m) obj2;
                m mVar2 = (m) obj;
                r02.add(new C0699c(e3.d.r(Math.abs(C0699c.d(mVar2.e().b()) - C0699c.d(mVar.e().b())), Math.abs(C0699c.e(mVar2.e().b()) - C0699c.e(mVar.e().b())))));
                obj = obj2;
            }
        }
        if (r02.size() == 1) {
            j5 = ((C0699c) AbstractC1306n.m0(r02)).f9515a;
        } else {
            if (r02.isEmpty()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object m02 = AbstractC1306n.m0(r02);
            int V5 = AbstractC1307o.V(r02);
            if (1 <= V5) {
                int i6 = 1;
                while (true) {
                    m02 = new C0699c(C0699c.h(((C0699c) m02).f9515a, ((C0699c) r02.get(i6)).f9515a));
                    if (i6 == V5) {
                        break;
                    }
                    i6++;
                }
            }
            j5 = ((C0699c) m02).f9515a;
        }
        return C0699c.e(j5) < C0699c.d(j5);
    }

    public static final boolean J(C0700d c0700d, float f5, float f6) {
        return f5 <= c0700d.f9519c && c0700d.f9517a <= f5 && f6 <= c0700d.f9520d && c0700d.f9518b <= f6;
    }

    public static final boolean N(int i5, int i6) {
        return i5 == i6;
    }

    public static final float O(float f5) {
        float intBitsToFloat = Float.intBitsToFloat(((int) ((Float.floatToRawIntBits(f5) & 8589934591L) / 3)) + 709952852);
        float f6 = intBitsToFloat - ((intBitsToFloat - (f5 / (intBitsToFloat * intBitsToFloat))) * 0.33333334f);
        return f6 - ((f6 - (f5 / (f6 * f6))) * 0.33333334f);
    }

    public static final F2.f P(View view) {
        C3.l.f(view, "<this>");
        return (F2.f) J3.m.u0(J3.m.w0(J3.m.v0(view, g.f2492p), g.f2493q));
    }

    public static final C1025e Q() {
        C1025e c1025e = f2022c;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("Rounded.Delete", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i5 = AbstractC1017F.f11676a;
        U u4 = new U(C0743u.f9682b);
        L1.c b5 = s.b(6.0f, 19.0f);
        b5.l(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        b5.o(8.0f);
        b5.l(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        b5.v(9.0f);
        b5.l(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        b5.n(8.0f);
        b5.l(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        b5.w(10.0f);
        b5.j();
        b5.r(18.0f, 4.0f);
        b5.o(-2.5f);
        b5.q(-0.71f, -0.71f);
        b5.l(-0.18f, -0.18f, -0.44f, -0.29f, -0.7f, -0.29f);
        b5.n(9.91f);
        b5.l(-0.26f, 0.0f, -0.52f, 0.11f, -0.7f, 0.29f);
        b5.p(8.5f, 4.0f);
        b5.n(6.0f);
        b5.l(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        b5.t(0.45f, 1.0f, 1.0f, 1.0f);
        b5.o(12.0f);
        b5.l(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        b5.t(-0.45f, -1.0f, -1.0f, -1.0f);
        b5.j();
        C1024d.a(c1024d, b5.f4874n, u4);
        C1025e b6 = c1024d.b();
        f2022c = b6;
        return b6;
    }

    public static final C1025e R() {
        C1025e c1025e = f2023d;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("Rounded.ExpandLess", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i5 = AbstractC1017F.f11676a;
        U u4 = new U(C0743u.f9682b);
        L1.c cVar = new L1.c(3);
        cVar.r(11.29f, 8.71f);
        cVar.p(6.7f, 13.3f);
        cVar.l(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        cVar.l(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        cVar.p(12.0f, 10.83f);
        cVar.q(3.88f, 3.88f);
        cVar.l(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        cVar.l(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        cVar.p(12.7f, 8.71f);
        cVar.l(-0.38f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        cVar.j();
        C1024d.a(c1024d, cVar.f4874n, u4);
        C1025e b5 = c1024d.b();
        f2023d = b5;
        return b5;
    }

    public static final C1025e S() {
        C1025e c1025e = f2026g;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("Rounded.PlayCircleFilled", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i5 = AbstractC1017F.f11676a;
        U u4 = new U(C0743u.f9682b);
        L1.c b5 = s.b(12.0f, 2.0f);
        b5.k(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        b5.t(4.48f, 10.0f, 10.0f, 10.0f);
        b5.t(10.0f, -4.48f, 10.0f, -10.0f);
        b5.s(17.52f, 2.0f, 12.0f, 2.0f);
        b5.j();
        b5.r(10.0f, 15.5f);
        b5.w(-7.0f);
        b5.l(0.0f, -0.41f, 0.47f, -0.65f, 0.8f, -0.4f);
        b5.q(4.67f, 3.5f);
        b5.l(0.27f, 0.2f, 0.27f, 0.6f, 0.0f, 0.8f);
        b5.q(-4.67f, 3.5f);
        b5.l(-0.33f, 0.25f, -0.8f, 0.01f, -0.8f, -0.4f);
        b5.j();
        C1024d.a(c1024d, b5.f4874n, u4);
        C1025e b6 = c1024d.b();
        f2026g = b6;
        return b6;
    }

    public static final C1025e T() {
        C1025e c1025e = f2027h;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("Rounded.Settings", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i5 = AbstractC1017F.f11676a;
        U u4 = new U(C0743u.f9682b);
        L1.c b5 = s.b(19.5f, 12.0f);
        b5.l(0.0f, -0.23f, -0.01f, -0.45f, -0.03f, -0.68f);
        b5.q(1.86f, -1.41f);
        b5.l(0.4f, -0.3f, 0.51f, -0.86f, 0.26f, -1.3f);
        b5.q(-1.87f, -3.23f);
        b5.l(-0.25f, -0.44f, -0.79f, -0.62f, -1.25f, -0.42f);
        b5.q(-2.15f, 0.91f);
        b5.l(-0.37f, -0.26f, -0.76f, -0.49f, -1.17f, -0.68f);
        b5.q(-0.29f, -2.31f);
        b5.k(14.8f, 2.38f, 14.37f, 2.0f, 13.87f, 2.0f);
        b5.o(-3.73f);
        b5.k(9.63f, 2.0f, 9.2f, 2.38f, 9.14f, 2.88f);
        b5.p(8.85f, 5.19f);
        b5.l(-0.41f, 0.19f, -0.8f, 0.42f, -1.17f, 0.68f);
        b5.p(5.53f, 4.96f);
        b5.l(-0.46f, -0.2f, -1.0f, -0.02f, -1.25f, 0.42f);
        b5.p(2.41f, 8.62f);
        b5.l(-0.25f, 0.44f, -0.14f, 0.99f, 0.26f, 1.3f);
        b5.q(1.86f, 1.41f);
        b5.k(4.51f, 11.55f, 4.5f, 11.77f, 4.5f, 12.0f);
        b5.t(0.01f, 0.45f, 0.03f, 0.68f);
        b5.q(-1.86f, 1.41f);
        b5.l(-0.4f, 0.3f, -0.51f, 0.86f, -0.26f, 1.3f);
        b5.q(1.87f, 3.23f);
        b5.l(0.25f, 0.44f, 0.79f, 0.62f, 1.25f, 0.42f);
        b5.q(2.15f, -0.91f);
        b5.l(0.37f, 0.26f, 0.76f, 0.49f, 1.17f, 0.68f);
        b5.q(0.29f, 2.31f);
        b5.k(9.2f, 21.62f, 9.63f, 22.0f, 10.13f, 22.0f);
        b5.o(3.73f);
        b5.l(0.5f, 0.0f, 0.93f, -0.38f, 0.99f, -0.88f);
        b5.q(0.29f, -2.31f);
        b5.l(0.41f, -0.19f, 0.8f, -0.42f, 1.17f, -0.68f);
        b5.q(2.15f, 0.91f);
        b5.l(0.46f, 0.2f, 1.0f, 0.02f, 1.25f, -0.42f);
        b5.q(1.87f, -3.23f);
        b5.l(0.25f, -0.44f, 0.14f, -0.99f, -0.26f, -1.3f);
        b5.q(-1.86f, -1.41f);
        b5.k(19.49f, 12.45f, 19.5f, 12.23f, 19.5f, 12.0f);
        b5.j();
        b5.r(12.04f, 15.5f);
        b5.l(-1.93f, 0.0f, -3.5f, -1.57f, -3.5f, -3.5f);
        b5.t(1.57f, -3.5f, 3.5f, -3.5f);
        b5.t(3.5f, 1.57f, 3.5f, 3.5f);
        b5.s(13.97f, 15.5f, 12.04f, 15.5f);
        b5.j();
        C1024d.a(c1024d, b5.f4874n, u4);
        C1025e b6 = c1024d.b();
        f2027h = b6;
        return b6;
    }

    public static final long U(double d5) {
        return d0((float) d5, 4294967296L);
    }

    public static final long V(int i5) {
        return d0(i5, 4294967296L);
    }

    public static final C1025e W() {
        C1025e c1025e = f2028i;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("Rounded.Style", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i5 = AbstractC1017F.f11676a;
        U u4 = new U(C0743u.f9682b);
        L1.c cVar = new L1.c(3);
        cVar.r(2.53f, 19.65f);
        cVar.q(1.34f, 0.56f);
        cVar.w(-9.03f);
        cVar.q(-2.43f, 5.86f);
        cVar.l(-0.41f, 1.02f, 0.08f, 2.19f, 1.09f, 2.61f);
        cVar.j();
        cVar.r(22.03f, 15.95f);
        cVar.p(17.07f, 3.98f);
        cVar.l(-0.31f, -0.75f, -1.04f, -1.21f, -1.81f, -1.23f);
        cVar.l(-0.26f, 0.0f, -0.53f, 0.04f, -0.79f, 0.15f);
        cVar.p(7.1f, 5.95f);
        cVar.l(-0.75f, 0.31f, -1.21f, 1.03f, -1.23f, 1.8f);
        cVar.l(-0.01f, 0.27f, 0.04f, 0.54f, 0.15f, 0.8f);
        cVar.q(4.96f, 11.97f);
        cVar.l(0.31f, 0.76f, 1.05f, 1.22f, 1.83f, 1.23f);
        cVar.l(0.26f, 0.0f, 0.52f, -0.05f, 0.77f, -0.15f);
        cVar.q(7.36f, -3.05f);
        cVar.l(1.02f, -0.42f, 1.51f, -1.59f, 1.09f, -2.6f);
        cVar.j();
        cVar.r(7.88f, 8.75f);
        cVar.l(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        cVar.t(0.45f, -1.0f, 1.0f, -1.0f);
        cVar.t(1.0f, 0.45f, 1.0f, 1.0f);
        cVar.t(-0.45f, 1.0f, -1.0f, 1.0f);
        cVar.j();
        cVar.r(5.88f, 19.75f);
        cVar.l(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        cVar.o(1.45f);
        cVar.q(-3.45f, -8.34f);
        cVar.w(6.34f);
        cVar.j();
        C1024d.a(c1024d, cVar.f4874n, u4);
        C1025e b5 = c1024d.b();
        f2028i = b5;
        return b5;
    }

    public static boolean X(int i5) {
        int type = Character.getType(i5);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static final boolean Y(long j5) {
        n[] nVarArr = T0.m.f7209b;
        return (j5 & 1095216660480L) == 0;
    }

    public static final float Z(float f5, float f6, float f7) {
        return (f7 * f6) + ((1 - f7) * f5);
    }

    public static final int a0(float f5, int i5, int i6) {
        return i5 + ((int) Math.round((i6 - i5) * f5));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [b3.i, b3.k, java.lang.Object] */
    public static i b0(i iVar) {
        if ((iVar instanceof k) || (iVar instanceof j)) {
            return iVar;
        }
        if (iVar instanceof Serializable) {
            return new j(iVar);
        }
        ?? obj = new Object();
        obj.f8687n = iVar;
        return obj;
    }

    public static final ArrayList c0(Map map, B3.c cVar) {
        C3.l.f(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            C0043g c0043g = (C0043g) entry.getValue();
            Boolean bool = c0043g != null ? Boolean.FALSE : null;
            C3.l.c(bool);
            if (!bool.booleanValue() && !c0043g.f585b) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set keySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : keySet) {
            if (((Boolean) cVar.invoke((String) obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final long d0(float f5, long j5) {
        long floatToIntBits = j5 | (Float.floatToIntBits(f5) & 4294967295L);
        n[] nVarArr = T0.m.f7209b;
        return floatToIntBits;
    }

    public static final float e0(long j5, float f5, T0.b bVar) {
        float c5;
        long b5 = T0.m.b(j5);
        if (n.a(b5, 4294967296L)) {
            if (bVar.r() <= 1.05d) {
                return bVar.j0(j5);
            }
            c5 = T0.m.c(j5) / T0.m.c(bVar.s0(f5));
        } else {
            if (!n.a(b5, 8589934592L)) {
                return Float.NaN;
            }
            c5 = T0.m.c(j5);
        }
        return c5 * f5;
    }

    public static int f0(double d5) {
        if (Double.isNaN(d5)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        if (d5 > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d5 < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d5);
    }

    public static int g0(float f5) {
        if (Float.isNaN(f5)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f5);
    }

    public static long h0(double d5) {
        if (Double.isNaN(d5)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(d5);
    }

    public static final void i0(View view, F2.f fVar) {
        C3.l.f(view, "<this>");
        view.setTag(R.id.view_tree_saved_state_registry_owner, fVar);
    }

    public static final void j0(Spannable spannable, long j5, int i5, int i6) {
        if (j5 != 16) {
            spannable.setSpan(new ForegroundColorSpan(L.G(j5)), i5, i6, 33);
        }
    }

    public static final void k0(Spannable spannable, long j5, T0.b bVar, int i5, int i6) {
        long b5 = T0.m.b(j5);
        if (n.a(b5, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(g0(bVar.j0(j5)), false), i5, i6, 33);
        } else if (n.a(b5, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(T0.m.c(j5)), i5, i6, 33);
        }
    }

    public static final o3.s l0(String str) {
        int i5;
        android.support.v4.media.session.b.h(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i6 = 0;
        char charAt = str.charAt(0);
        if (C3.l.g(charAt, 48) < 0) {
            i5 = 1;
            if (length == 1 || charAt != '+') {
                return null;
            }
        } else {
            i5 = 0;
        }
        int i7 = 119304647;
        while (i5 < length) {
            int digit = Character.digit((int) str.charAt(i5), 10);
            if (digit < 0) {
                return null;
            }
            if (Integer.compareUnsigned(i6, i7) > 0) {
                if (i7 == 119304647) {
                    i7 = Integer.divideUnsigned(-1, 10);
                    if (Integer.compareUnsigned(i6, i7) > 0) {
                    }
                }
                return null;
            }
            int i8 = i6 * 10;
            int i9 = digit + i8;
            if (Integer.compareUnsigned(i9, i8) < 0) {
                return null;
            }
            i5++;
            i6 = i9;
        }
        return new o3.s(i6);
    }

    public static final u m0(String str) {
        C3.l.f(str, "<this>");
        android.support.v4.media.session.b.h(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i5 = 0;
        char charAt = str.charAt(0);
        if (C3.l.g(charAt, 48) < 0) {
            i5 = 1;
            if (length == 1 || charAt != '+') {
                return null;
            }
        }
        long j5 = 10;
        long j6 = 0;
        long j7 = 512409557603043100L;
        while (i5 < length) {
            int digit = Character.digit((int) str.charAt(i5), 10);
            if (digit < 0) {
                return null;
            }
            if (Long.compareUnsigned(j6, j7) > 0) {
                if (j7 != 512409557603043100L) {
                    return null;
                }
                j7 = Long.divideUnsigned(-1L, j5);
                if (Long.compareUnsigned(j6, j7) > 0) {
                    return null;
                }
            }
            long j8 = j6 * j5;
            long j9 = (digit & 4294967295L) + j8;
            if (Long.compareUnsigned(j9, j8) < 0) {
                return null;
            }
            i5++;
            j6 = j9;
        }
        return new u(j6);
    }

    public static final C0700d n0(InterfaceC1650t interfaceC1650t) {
        C0700d e5 = AbstractC1629X.e(interfaceC1650t);
        long f5 = interfaceC1650t.f(e3.d.r(e5.f9517a, e5.f9518b));
        long f6 = interfaceC1650t.f(e3.d.r(e5.f9519c, e5.f9520d));
        return new C0700d(C0699c.d(f5), C0699c.e(f5), C0699c.d(f6), C0699c.e(f6));
    }

    @Override // Z3.a
    public byte A(Y3.g gVar, int i5) {
        C3.l.f(gVar, "descriptor");
        return v();
    }

    @Override // Z3.c
    public double B() {
        M();
        throw null;
    }

    @Override // Z3.c
    public c C(Y3.g gVar) {
        C3.l.f(gVar, "descriptor");
        return this;
    }

    public u1.L K(Z1.a aVar) {
        ByteBuffer byteBuffer = aVar.f1142r;
        byteBuffer.getClass();
        x1.c.d(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return L(aVar, byteBuffer);
    }

    public abstract u1.L L(Z1.a aVar, ByteBuffer byteBuffer);

    public void M() {
        throw new IllegalArgumentException(x.a(getClass()) + " can't retrieve untyped values");
    }

    @Override // Z3.a
    public void a(Y3.g gVar) {
        C3.l.f(gVar, "descriptor");
    }

    @Override // Z3.c
    public Z3.a c(Y3.g gVar) {
        C3.l.f(gVar, "descriptor");
        return this;
    }

    @Override // Z3.a
    public short d(Y3.g gVar, int i5) {
        C3.l.f(gVar, "descriptor");
        return w();
    }

    @Override // Z3.a
    public long e(Y3.g gVar, int i5) {
        C3.l.f(gVar, "descriptor");
        return f();
    }

    @Override // Z3.c
    public abstract long f();

    @Override // Z3.a
    public float g(Y3.g gVar, int i5) {
        C3.l.f(gVar, "descriptor");
        return y();
    }

    @Override // Z3.c
    public int h(Y3.g gVar) {
        C3.l.f(gVar, "enumDescriptor");
        M();
        throw null;
    }

    @Override // Z3.c
    public boolean i() {
        M();
        throw null;
    }

    @Override // Z3.c
    public boolean j() {
        return true;
    }

    @Override // Z3.c
    public char k() {
        M();
        throw null;
    }

    @Override // Z3.a
    public char l(Y3.g gVar, int i5) {
        C3.l.f(gVar, "descriptor");
        return k();
    }

    @Override // Z3.a
    public String m(Y3.g gVar, int i5) {
        C3.l.f(gVar, "descriptor");
        return x();
    }

    @Override // Z3.a
    public Object n(Y3.g gVar, int i5, String str) {
        f0 f0Var = f0.f8120a;
        C3.l.f(gVar, "descriptor");
        f0.f8121b.getClass();
        if (j()) {
            return u(f0Var);
        }
        return null;
    }

    @Override // Z3.a
    public double o(Y3.g gVar, int i5) {
        C3.l.f(gVar, "descriptor");
        return B();
    }

    @Override // Z3.a
    public c p(Y3.g gVar, int i5) {
        C3.l.f(gVar, "descriptor");
        return C(gVar.k(i5));
    }

    @Override // Z3.a
    public int q(Y3.g gVar, int i5) {
        C3.l.f(gVar, "descriptor");
        return s();
    }

    @Override // Z3.a
    public Object r(Y3.g gVar, int i5, W3.a aVar, Object obj) {
        C3.l.f(gVar, "descriptor");
        C3.l.f(aVar, "deserializer");
        return u(aVar);
    }

    @Override // Z3.c
    public abstract int s();

    @Override // Z3.c
    public Object u(W3.a aVar) {
        C3.l.f(aVar, "deserializer");
        return aVar.deserialize(this);
    }

    @Override // Z3.c
    public abstract byte v();

    @Override // Z3.c
    public abstract short w();

    @Override // Z3.c
    public String x() {
        M();
        throw null;
    }

    @Override // Z3.c
    public float y() {
        M();
        throw null;
    }

    @Override // Z3.a
    public boolean z(Y3.g gVar, int i5) {
        C3.l.f(gVar, "descriptor");
        return i();
    }
}
