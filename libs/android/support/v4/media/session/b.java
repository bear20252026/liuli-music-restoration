package android.support.v4.media.session;

import B1.s;
import B2.C0038b;
import B2.C0049m;
import B2.C0055t;
import B2.J;
import B2.M;
import B2.c0;
import B3.e;
import C.AbstractC0073f0;
import C.C0090o;
import C2.A;
import C2.C;
import C2.D;
import C2.E;
import C2.F;
import C2.G;
import C2.H;
import C2.t;
import C2.v;
import C2.x;
import C3.l;
import H0.I;
import J3.m;
import N.C0346d;
import N.C0349e0;
import N.C0357i0;
import N.C0364m;
import N.C0372q;
import N.C0374r0;
import N.InterfaceC0341a0;
import N.U0;
import V.f;
import W.g;
import W.h;
import W.i;
import W.k;
import Z.o;
import a.AbstractC0474a;
import a4.a0;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Trace;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.util.Log;
import androidx.compose.ui.draw.ShadowGraphicsLayerElement;
import androidx.lifecycle.InterfaceC0524t;
import androidx.lifecycle.U;
import androidx.lifecycle.V;
import c0.C0560d;
import f0.C0699c;
import f1.AbstractC0703a;
import g0.B;
import g0.C0730g;
import g0.C0743u;
import g0.S;
import g0.r;
import i0.C0809b;
import j.C0837b;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import m0.AbstractC1017F;
import m0.C1024d;
import m0.C1025e;
import m4.d;
import o.C1212z;
import p.C1245d0;
import p.v0;
import p.x0;
import p.z0;
import p3.AbstractC1306n;
import q1.AbstractC1359b;
import s1.AbstractC1483b;
import x1.y;
import y0.AbstractC1753f;
import y0.C1766t;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static C0730g f8225a;

    /* renamed from: b, reason: collision with root package name */
    public static r f8226b;

    /* renamed from: c, reason: collision with root package name */
    public static C0809b f8227c;

    /* renamed from: d, reason: collision with root package name */
    public static C1025e f8228d;

    /* renamed from: e, reason: collision with root package name */
    public static long f8229e;

    /* renamed from: f, reason: collision with root package name */
    public static Method f8230f;

    /* renamed from: g, reason: collision with root package name */
    public static C1025e f8231g;

    /* renamed from: h, reason: collision with root package name */
    public static C1025e f8232h;

    /* renamed from: i, reason: collision with root package name */
    public static C1025e f8233i;

    /* renamed from: j, reason: collision with root package name */
    public static C1025e f8234j;

    /* renamed from: k, reason: collision with root package name */
    public static C1025e f8235k;

    /* renamed from: l, reason: collision with root package name */
    public static C1025e f8236l;

    /* renamed from: m, reason: collision with root package name */
    public static C1025e f8237m;

    /* renamed from: n, reason: collision with root package name */
    public static C1025e f8238n;

    public static Object A(Object obj) {
        int i5 = y.f16720a;
        if (i5 >= 21 && i5 < 23) {
            if (obj instanceof MediaBrowserCompat$MediaItem) {
                MediaBrowserCompat$MediaItem mediaBrowserCompat$MediaItem = (MediaBrowserCompat$MediaItem) obj;
                MediaDescriptionCompat mediaDescriptionCompat = mediaBrowserCompat$MediaItem.f8186o;
                return new MediaBrowserCompat$MediaItem(new MediaDescriptionCompat(mediaDescriptionCompat.f8187n, mediaDescriptionCompat.f8188o, mediaDescriptionCompat.f8189p, mediaDescriptionCompat.f8190q, mediaDescriptionCompat.f8191r, mediaDescriptionCompat.f8192s, mediaDescriptionCompat.f8193t, mediaDescriptionCompat.f8194u), mediaBrowserCompat$MediaItem.f8185n);
            }
            if (obj instanceof MediaDescriptionCompat) {
                MediaDescriptionCompat mediaDescriptionCompat2 = (MediaDescriptionCompat) obj;
                return new MediaDescriptionCompat(mediaDescriptionCompat2.f8187n, mediaDescriptionCompat2.f8188o, mediaDescriptionCompat2.f8189p, mediaDescriptionCompat2.f8190q, mediaDescriptionCompat2.f8191r, mediaDescriptionCompat2.f8192s, mediaDescriptionCompat2.f8193t, mediaDescriptionCompat2.f8194u);
            }
        }
        return obj;
    }

    public static final g B(C0372q c0372q) {
        c0372q.X(-796080049);
        g gVar = (g) AbstractC0474a.E(new Object[0], g.f7538d, h.f7542p, c0372q, 3072, 4);
        gVar.f7541c = (i) c0372q.l(k.f7548a);
        c0372q.q(false);
        return gVar;
    }

    public static o C(o oVar, float f5, S s5, long j5, long j6, int i5) {
        boolean z4 = Float.compare(f5, (float) 0) > 0;
        return (Float.compare(f5, (float) 0) > 0 || z4) ? oVar.i(new ShadowGraphicsLayerElement(f5, s5, z4, (i5 & 8) != 0 ? B.f9583a : j5, (i5 & 16) != 0 ? B.f9583a : j6)) : oVar;
    }

    public static String D(String str) {
        int length = str.length();
        int i5 = 0;
        while (i5 < length) {
            char charAt = str.charAt(i5);
            if (charAt >= 'A' && charAt <= 'Z') {
                char[] charArray = str.toCharArray();
                while (i5 < length) {
                    char c5 = charArray[i5];
                    if (c5 >= 'A' && c5 <= 'Z') {
                        charArray[i5] = (char) (c5 ^ ' ');
                    }
                    i5++;
                }
                return String.valueOf(charArray);
            }
            i5++;
        }
        return str;
    }

    public static String E(String str) {
        int length = str.length();
        int i5 = 0;
        while (i5 < length) {
            char charAt = str.charAt(i5);
            if (charAt >= 'a' && charAt <= 'z') {
                char[] charArray = str.toCharArray();
                while (i5 < length) {
                    char c5 = charArray[i5];
                    if (c5 >= 'a' && c5 <= 'z') {
                        charArray[i5] = (char) (c5 ^ ' ');
                    }
                    i5++;
                }
                return String.valueOf(charArray);
            }
            i5++;
        }
        return str;
    }

    public static Bundle F(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        bundle.setClassLoader(b.class.getClassLoader());
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    public static final long G(long j5, long j6) {
        int c5;
        int e5 = I.e(j5);
        int d5 = I.d(j5);
        if (I.e(j6) >= I.d(j5) || I.e(j5) >= I.d(j6)) {
            if (d5 > I.e(j6)) {
                e5 -= I.c(j6);
                c5 = I.c(j6);
                d5 -= c5;
            }
        } else if (I.e(j6) > I.e(j5) || I.d(j5) > I.d(j6)) {
            if (I.e(j5) > I.e(j6) || I.d(j6) > I.d(j5)) {
                int e6 = I.e(j6);
                if (e5 >= I.d(j6) || e6 > e5) {
                    d5 = I.e(j6);
                } else {
                    e5 = I.e(j6);
                    c5 = I.c(j6);
                }
            } else {
                c5 = I.c(j6);
            }
            d5 -= c5;
        } else {
            e5 = I.e(j6);
            d5 = e5;
        }
        return J2.a.w(e5, d5);
    }

    public static final long a(float f5, float f6) {
        return (Float.floatToRawIntBits(f6) & 4294967295L) | (Float.floatToRawIntBits(f5) << 32);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [boolean, int] */
    public static final void b(M m2, B2.I i5, o oVar, Z.c cVar, B3.c cVar2, B3.c cVar3, B3.c cVar4, B3.c cVar5, B3.c cVar6, C0372q c0372q, int i6) {
        int i7;
        C2.r rVar;
        ?? r7;
        C0349e0 c0349e0;
        int i8;
        Map map;
        InterfaceC0341a0 interfaceC0341a0;
        C0049m c0049m;
        C2.i iVar;
        int i9;
        B3.c cVar7;
        int i10;
        C2.r rVar2;
        Object obj;
        Map map2;
        Object obj2;
        c0372q.Z(-1964664536);
        if ((i6 & 6) == 0) {
            i7 = (c0372q.i(m2) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= c0372q.i(i5) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= c0372q.g(oVar) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= c0372q.g(cVar) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= c0372q.i(cVar2) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= c0372q.i(cVar3) ? 131072 : 65536;
        }
        if ((i6 & 1572864) == 0) {
            i7 |= c0372q.i(cVar4) ? 1048576 : 524288;
        }
        if ((i6 & 12582912) == 0) {
            i7 |= c0372q.i(cVar5) ? 8388608 : 4194304;
        }
        if ((i6 & 100663296) == 0) {
            i7 |= c0372q.i(cVar6) ? 67108864 : 33554432;
        }
        if ((i7 & 38347923) == 38347922 && c0372q.D()) {
            c0372q.S();
        } else {
            c0372q.U();
            if ((i6 & 1) != 0 && !c0372q.B()) {
                c0372q.S();
            }
            c0372q.r();
            InterfaceC0524t interfaceC0524t = (InterfaceC0524t) c0372q.l(AbstractC1359b.f13959a);
            V a5 = AbstractC1483b.a(c0372q);
            if (a5 == null) {
                throw new IllegalStateException("NavHost requires a ViewModelStoreOwner to be provided via LocalViewModelStoreOwner".toString());
            }
            U e5 = a5.e();
            m2.getClass();
            if (!l.a(m2.f509p, J2.a.e0(e5))) {
                if (!m2.f500g.isEmpty()) {
                    throw new IllegalStateException("ViewModelStore should be set before setGraph call".toString());
                }
                m2.f509p = J2.a.e0(e5);
            }
            m2.t(i5);
            c0 b5 = m2.f515v.b("composable");
            C2.i iVar2 = b5 instanceof C2.i ? (C2.i) b5 : null;
            if (iVar2 == null) {
                C0374r0 u4 = c0372q.u();
                if (u4 != null) {
                    u4.f5715d = new F(m2, i5, oVar, cVar, cVar2, cVar3, cVar4, cVar5, cVar6, i6, 1);
                    return;
                }
                return;
            }
            InterfaceC0341a0 w4 = C0346d.w(iVar2.b().f618e, c0372q);
            Object N4 = c0372q.N();
            N.V v4 = C0364m.f5651a;
            Object obj3 = N4;
            if (N4 == v4) {
                C0349e0 N5 = C0346d.N(0.0f);
                c0372q.h0(N5);
                obj3 = N5;
            }
            C0349e0 c0349e02 = (C0349e0) obj3;
            Object N6 = c0372q.N();
            Object obj4 = N6;
            if (N6 == v4) {
                C0357i0 Q4 = C0346d.Q(Boolean.FALSE, N.V.f5595s);
                c0372q.h0(Q4);
                obj4 = Q4;
            }
            InterfaceC0341a0 interfaceC0341a02 = (InterfaceC0341a0) obj4;
            boolean z4 = ((List) w4.getValue()).size() > 1;
            boolean g5 = c0372q.g(w4) | c0372q.g(iVar2);
            Object N7 = c0372q.N();
            Object obj5 = N7;
            if (g5 || N7 == v4) {
                v vVar = new v(iVar2, c0349e02, w4, interfaceC0341a02, null);
                c0372q.h0(vVar);
                obj5 = vVar;
            }
            m4.l.b(z4, (e) obj5, c0372q, 0);
            boolean i11 = c0372q.i(m2) | c0372q.i(interfaceC0524t);
            Object N8 = c0372q.N();
            Object obj6 = N8;
            if (i11 || N8 == v4) {
                C0055t c0055t = new C0055t(m2, interfaceC0524t);
                c0372q.h0(c0055t);
                obj6 = c0055t;
            }
            C0346d.c(interfaceC0524t, (B3.c) obj6, c0372q);
            g B4 = B(c0372q);
            InterfaceC0341a0 w5 = C0346d.w(m2.f503j, c0372q);
            Object N9 = c0372q.N();
            Object obj7 = N9;
            if (N9 == v4) {
                N.F F4 = C0346d.F(new C0090o(w5, 1));
                c0372q.h0(F4);
                obj7 = F4;
            }
            U0 u02 = (U0) obj7;
            C0049m c0049m2 = (C0049m) AbstractC1306n.u0((List) u02.getValue());
            Object N10 = c0372q.N();
            Object obj8 = N10;
            if (N10 == v4) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                c0372q.h0(linkedHashMap);
                obj8 = linkedHashMap;
            }
            Map map3 = (Map) obj8;
            c0372q.X(653353748);
            if (c0049m2 != null) {
                boolean g6 = c0372q.g(iVar2) | ((((i7 & 3670016) ^ 1572864) > 1048576 && c0372q.g(cVar4)) || (i7 & 1572864) == 1048576) | ((57344 & i7) == 16384);
                Object N11 = c0372q.N();
                if (g6 || N11 == v4) {
                    c0349e0 = c0349e02;
                    i8 = i7;
                    map = map3;
                    interfaceC0341a0 = w4;
                    c0049m = c0049m2;
                    iVar = iVar2;
                    G g7 = new G(iVar2, cVar4, cVar2, interfaceC0341a02, 0);
                    c0372q.h0(g7);
                    N11 = g7;
                } else {
                    i8 = i7;
                    c0049m = c0049m2;
                    iVar = iVar2;
                    c0349e0 = c0349e02;
                    interfaceC0341a0 = w4;
                    map = map3;
                }
                B3.c cVar8 = (B3.c) N11;
                int i12 = i8;
                boolean g8 = c0372q.g(iVar) | ((((29360128 & i12) ^ 12582912) > 8388608 && c0372q.g(cVar5)) || (i12 & 12582912) == 8388608) | ((458752 & i12) == 131072);
                Object N12 = c0372q.N();
                if (g8 || N12 == v4) {
                    i9 = i12;
                    cVar7 = cVar8;
                    G g9 = new G(iVar, cVar5, cVar3, interfaceC0341a02, 1);
                    c0372q.h0(g9);
                    N12 = g9;
                } else {
                    i9 = i12;
                    cVar7 = cVar8;
                }
                B3.c cVar9 = (B3.c) N12;
                boolean z5 = (234881024 & i9) == 67108864;
                Object N13 = c0372q.N();
                Object obj9 = N13;
                if (z5 || N13 == v4) {
                    H h5 = new H(0, cVar6);
                    c0372q.h0(h5);
                    obj9 = h5;
                }
                B3.c cVar10 = (B3.c) obj9;
                Boolean bool = Boolean.TRUE;
                boolean g10 = c0372q.g(iVar);
                Object N14 = c0372q.N();
                Object obj10 = N14;
                if (g10 || N14 == v4) {
                    C0055t c0055t2 = new C0055t(u02, 5, iVar);
                    c0372q.h0(c0055t2);
                    obj10 = c0055t2;
                }
                C0346d.c(bool, (B3.c) obj10, c0372q);
                Object N15 = c0372q.N();
                Object obj11 = N15;
                if (N15 == v4) {
                    C1245d0 c1245d0 = new C1245d0(c0049m);
                    c0372q.h0(c1245d0);
                    obj11 = c1245d0;
                }
                C1245d0 c1245d02 = (C1245d0) obj11;
                o3.g gVar = z0.f13560a;
                boolean g11 = c0372q.g(c1245d02);
                Object N16 = c0372q.N();
                Object obj12 = N16;
                if (g11 || N16 == v4) {
                    v0 v0Var = new v0(c1245d02, null, "entry");
                    c0372q.h0(v0Var);
                    obj12 = v0Var;
                }
                v0 v0Var2 = (v0) obj12;
                if (c1245d02 instanceof C1245d0) {
                    c0372q.X(1030413636);
                    Object value = c1245d02.f13356c.getValue();
                    Object value2 = c1245d02.f13355b.getValue();
                    boolean g12 = c0372q.g(c1245d02);
                    Object N17 = c0372q.N();
                    if (g12 || N17 == v4) {
                        i10 = i9;
                        x0 x0Var = new x0(c1245d02, null);
                        c0372q.h0(x0Var);
                        obj2 = x0Var;
                    } else {
                        i10 = i9;
                        obj2 = N17;
                    }
                    C0346d.f(value, value2, (e) obj2, c0372q);
                    c0372q.q(false);
                } else {
                    i10 = i9;
                    c0372q.X(1030875195);
                    v0Var2.a(c1245d02.f13355b.getValue(), c0372q, 0);
                    c0372q.q(false);
                }
                boolean g13 = c0372q.g(v0Var2);
                Object N18 = c0372q.N();
                Object obj13 = N18;
                if (g13 || N18 == v4) {
                    C1212z c1212z = new C1212z(v0Var2, 1);
                    c0372q.h0(c1212z);
                    obj13 = c1212z;
                }
                C0346d.c(v0Var2, (B3.c) obj13, c0372q);
                if (d(interfaceC0341a02)) {
                    c0372q.X(-1218592968);
                    Float valueOf = Float.valueOf(c0349e0.j());
                    InterfaceC0341a0 interfaceC0341a03 = interfaceC0341a0;
                    boolean g14 = c0372q.g(interfaceC0341a03) | c0372q.i(c1245d02);
                    Object N19 = c0372q.N();
                    Object obj14 = N19;
                    if (g14 || N19 == v4) {
                        x xVar = new x(c1245d02, interfaceC0341a03, c0349e0, null);
                        c0372q.h0(xVar);
                        obj14 = xVar;
                    }
                    C0346d.e((e) obj14, c0372q, valueOf);
                    c0372q.q(false);
                    map2 = map;
                    rVar2 = null;
                } else {
                    c0372q.X(-1218337931);
                    boolean i13 = c0372q.i(c1245d02) | c0372q.i(c0049m) | c0372q.g(v0Var2);
                    Object N20 = c0372q.N();
                    if (i13 || N20 == v4) {
                        rVar2 = null;
                        A a6 = new A(c1245d02, c0049m, v0Var2, null);
                        c0372q.h0(a6);
                        obj = a6;
                    } else {
                        rVar2 = null;
                        obj = N20;
                    }
                    C0346d.e((e) obj, c0372q, c0049m);
                    c0372q.q(false);
                    map2 = map;
                }
                boolean i14 = c0372q.i(map2) | c0372q.g(iVar) | c0372q.g(cVar7) | c0372q.g(cVar9) | c0372q.g(cVar10);
                Object N21 = c0372q.N();
                Object obj15 = N21;
                if (i14 || N21 == v4) {
                    C2.B b6 = new C2.B(map2, iVar, cVar7, cVar9, cVar10, u02, interfaceC0341a02);
                    c0372q.h0(b6);
                    obj15 = b6;
                }
                r7 = 0;
                rVar = rVar2;
                C2.i iVar3 = iVar;
                e3.g.b(v0Var2, oVar, (B3.c) obj15, cVar, C.f1163o, f.b(820763100, new D(B4, interfaceC0341a02, u02, false ? 1 : 0), c0372q), c0372q, ((i10 >> 3) & 112) | 221184 | (i10 & 7168));
                Object a7 = v0Var2.f13531a.a();
                Object value3 = v0Var2.f13534d.getValue();
                boolean g15 = c0372q.g(v0Var2) | c0372q.g(iVar3) | c0372q.i(map2);
                Object N22 = c0372q.N();
                Object obj16 = N22;
                if (g15 || N22 == v4) {
                    E e6 = new E(v0Var2, map2, u02, iVar3, null);
                    c0372q.h0(e6);
                    obj16 = e6;
                }
                C0346d.f(a7, value3, (e) obj16, c0372q);
            } else {
                rVar = null;
                r7 = 0;
            }
            c0372q.q(r7);
            c0 b7 = m2.f515v.b("dialog");
            C2.r rVar3 = b7 instanceof C2.r ? (C2.r) b7 : rVar;
            if (rVar3 == null) {
                C0374r0 u5 = c0372q.u();
                if (u5 != null) {
                    u5.f5715d = new F(m2, i5, oVar, cVar, cVar2, cVar3, cVar4, cVar5, cVar6, i6, 2);
                    return;
                }
                return;
            }
            q0.c.c(rVar3, c0372q, r7);
        }
        C0374r0 u6 = c0372q.u();
        if (u6 != null) {
            u6.f5715d = new F(m2, i5, oVar, cVar, cVar2, cVar3, cVar4, cVar5, cVar6, i6, 0);
        }
    }

    public static final void c(M m2, o oVar, Z.c cVar, String str, B3.c cVar2, B3.c cVar3, B3.c cVar4, B3.c cVar5, B3.c cVar6, B3.c cVar7, C0372q c0372q, int i5, int i6) {
        int i7;
        int i8;
        o oVar2;
        Z.c cVar8;
        String str2;
        B3.c cVar9;
        o oVar3;
        Z.c cVar10;
        B3.c cVar11;
        String str3;
        c0372q.Z(1840250294);
        if ((i5 & 6) == 0) {
            i7 = i5 | (c0372q.i(m2) ? 4 : 2);
        } else {
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= c0372q.g("home") ? 32 : 16;
        }
        int i9 = i7 | 28032;
        if ((i5 & 196608) == 0) {
            i9 |= c0372q.i(cVar2) ? 131072 : 65536;
        }
        if ((i5 & 1572864) == 0) {
            i9 |= c0372q.i(cVar3) ? 1048576 : 524288;
        }
        if ((i5 & 12582912) == 0) {
            i9 |= c0372q.i(cVar4) ? 8388608 : 4194304;
        }
        if ((i5 & 100663296) == 0) {
            i9 |= c0372q.i(cVar5) ? 67108864 : 33554432;
        }
        int i10 = i9 | 805306368;
        if ((i6 & 6) == 0) {
            i8 = i6 | (c0372q.i(cVar7) ? 4 : 2);
        } else {
            i8 = i6;
        }
        if ((306783379 & i10) == 306783378 && (i8 & 3) == 2 && c0372q.D()) {
            c0372q.S();
            oVar3 = oVar;
            cVar10 = cVar;
            str3 = str;
            cVar11 = cVar6;
        } else {
            c0372q.U();
            if ((i5 & 1) == 0 || c0372q.B()) {
                oVar2 = Z.l.f7932b;
                cVar8 = Z.b.f7908n;
                str2 = null;
                cVar9 = null;
            } else {
                c0372q.S();
                oVar2 = oVar;
                cVar8 = cVar;
                str2 = str;
                cVar9 = cVar6;
            }
            c0372q.r();
            boolean z4 = ((i10 & 112) == 32) | ((i10 & 57344) == 16384) | ((i8 & 14) == 4);
            Object N4 = c0372q.N();
            if (z4 || N4 == C0364m.f5651a) {
                J j5 = new J(m2.f515v, str2);
                cVar7.invoke(j5);
                N4 = j5.c();
                c0372q.h0(N4);
            }
            B2.I i11 = (B2.I) N4;
            int i12 = i10 & 8078;
            int i13 = i10 >> 3;
            b(m2, i11, oVar2, cVar8, cVar2, cVar3, cVar4, cVar5, cVar9, c0372q, (57344 & i13) | i12 | (458752 & i13) | (3670016 & i13) | (29360128 & i13) | (i13 & 234881024));
            oVar3 = oVar2;
            cVar10 = cVar8;
            cVar11 = cVar9;
            str3 = str2;
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new t(m2, oVar3, cVar10, str3, cVar2, cVar3, cVar4, cVar5, cVar11, cVar7, i5, i6);
        }
    }

    public static final boolean d(InterfaceC0341a0 interfaceC0341a0) {
        return ((Boolean) interfaceC0341a0.getValue()).booleanValue();
    }

    public static final boolean e(C0560d c0560d, long j5) {
        if (!c0560d.f7933n.f7945z) {
            return false;
        }
        C1766t c1766t = (C1766t) AbstractC1753f.t(c0560d).I.f5730c;
        if (!c1766t.X0().f7945z) {
            return false;
        }
        long j6 = c1766t.f16036p;
        long Z4 = c1766t.Z(0L);
        float d5 = C0699c.d(Z4);
        float e5 = C0699c.e(Z4);
        float f5 = ((int) (j6 >> 32)) + d5;
        float f6 = ((int) (j6 & 4294967295L)) + e5;
        float d6 = C0699c.d(j5);
        if (d5 > d6 || d6 > f5) {
            return false;
        }
        float e6 = C0699c.e(j5);
        return e5 <= e6 && e6 <= f6;
    }

    public static final void f(int i5, int i6) {
        if (i5 < 0 || i5 >= i6) {
            throw new IndexOutOfBoundsException(s.e(i5, i6, "index: ", ", size: "));
        }
    }

    public static final void g(int i5, int i6) {
        if (i5 < 0 || i5 > i6) {
            throw new IndexOutOfBoundsException(s.e(i5, i6, "index: ", ", size: "));
        }
    }

    public static void h(int i5) {
        if (2 > i5 || i5 >= 37) {
            StringBuilder j5 = AbstractC0703a.j("radix ", i5, " was not in valid range ");
            j5.append(new H3.b(2, 36, 1));
            throw new IllegalArgumentException(j5.toString());
        }
    }

    public static final void i(int i5, int i6, int i7) {
        if (i5 >= 0 && i6 <= i7) {
            if (i5 > i6) {
                throw new IllegalArgumentException(s.e(i5, i6, "fromIndex: ", " > toIndex: "));
            }
            return;
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i5 + ", toIndex: " + i6 + ", size: " + i7);
    }

    public static Parcelable j(Parcelable parcelable, Parcelable.Creator creator) {
        if (parcelable == null) {
            return null;
        }
        Parcelable parcelable2 = (Parcelable) A(parcelable);
        Parcel obtain = Parcel.obtain();
        try {
            parcelable2.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            return (Parcelable) A((Parcelable) creator.createFromParcel(obtain));
        } finally {
            obtain.recycle();
        }
    }

    public static final boolean k(char c5, char c6, boolean z4) {
        if (c5 == c6) {
            return true;
        }
        if (!z4) {
            return false;
        }
        char upperCase = Character.toUpperCase(c5);
        char upperCase2 = Character.toUpperCase(c6);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static final boolean l(int i5, int i6) {
        return i5 == i6;
    }

    public static boolean m(CharSequence charSequence, String str) {
        char c5;
        int length = charSequence.length();
        if (charSequence == str) {
            return true;
        }
        if (length != str.length()) {
            return false;
        }
        for (int i5 = 0; i5 < length; i5++) {
            if (charSequence.charAt(i5) != str.charAt(i5) && ((c5 = (char) ((r4 | ' ') - 97)) >= 26 || c5 != ((char) ((r5 | ' ') - 97)))) {
                return false;
            }
        }
        return true;
    }

    public static final long n(long j5, boolean z4, int i5, float f5) {
        int h5 = ((z4 || q0.c.q(i5, 2)) && T0.a.d(j5)) ? T0.a.h(j5) : Integer.MAX_VALUE;
        if (T0.a.j(j5) != h5) {
            h5 = d.q(AbstractC0073f0.k(f5), T0.a.j(j5), h5);
        }
        int g5 = T0.a.g(j5);
        int min = Math.min(0, 262142);
        int min2 = h5 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(h5, 262142);
        int A4 = J2.a.A(min2 == Integer.MAX_VALUE ? min : min2);
        return J2.a.s(min, min2, Math.min(A4, 0), g5 != Integer.MAX_VALUE ? Math.min(A4, g5) : Integer.MAX_VALUE);
    }

    public static B2.F o(B2.I i5) {
        Iterator it = m.v0(i5, C0038b.f568v).iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return (B2.F) next;
    }

    public static final int p(M0.k kVar, int i5) {
        boolean z4 = l.g(kVar.f5266n, M0.k.f5258o.f5266n) >= 0;
        boolean a5 = M0.i.a(i5, 1);
        if (a5 && z4) {
            return 3;
        }
        if (z4) {
            return 1;
        }
        return a5 ? 2 : 0;
    }

    public static final I3.b q(Y3.g gVar) {
        l.f(gVar, "<this>");
        if (gVar instanceof Y3.b) {
            return ((Y3.b) gVar).f7868b;
        }
        if (gVar instanceof a0) {
            return q(((a0) gVar).f8106a);
        }
        return null;
    }

    public static final C1025e r() {
        C1025e c1025e = f8231g;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("Rounded.Check", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i5 = AbstractC1017F.f11676a;
        g0.U u4 = new g0.U(C0743u.f9682b);
        L1.c cVar = new L1.c(3);
        cVar.r(9.0f, 16.17f);
        cVar.p(5.53f, 12.7f);
        cVar.l(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        cVar.l(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        cVar.q(4.18f, 4.18f);
        cVar.l(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        cVar.p(20.29f, 7.71f);
        cVar.l(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        cVar.l(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        cVar.p(9.0f, 16.17f);
        cVar.j();
        C1024d.a(c1024d, cVar.f4874n, u4);
        C1025e b5 = c1024d.b();
        f8231g = b5;
        return b5;
    }

    public static final C1025e s() {
        C1025e c1025e = f8232h;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("Rounded.DownloadDone", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i5 = AbstractC1017F.f11676a;
        g0.U u4 = new g0.U(C0743u.f9682b);
        L1.c cVar = new L1.c(3);
        cVar.r(6.0f, 18.0f);
        cVar.o(12.0f);
        cVar.l(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        cVar.t(-0.45f, 1.0f, -1.0f, 1.0f);
        cVar.p(6.0f, 20.0f);
        cVar.l(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        cVar.t(0.45f, -1.0f, 1.0f, -1.0f);
        cVar.j();
        cVar.r(11.01f, 13.9f);
        cVar.l(-0.78f, 0.77f, -2.04f, 0.77f, -2.82f, -0.01f);
        cVar.p(6.0f, 11.7f);
        cVar.l(-0.55f, -0.55f, -0.54f, -1.44f, 0.03f, -1.97f);
        cVar.l(0.54f, -0.52f, 1.4f, -0.5f, 1.92f, 0.02f);
        cVar.p(9.6f, 11.4f);
        cVar.q(6.43f, -6.43f);
        cVar.l(0.54f, -0.54f, 1.41f, -0.54f, 1.95f, 0.0f);
        cVar.q(0.04f, 0.04f);
        cVar.l(0.54f, 0.54f, 0.54f, 1.42f, -0.01f, 1.96f);
        cVar.q(-7.0f, 6.93f);
        cVar.j();
        C1024d.a(c1024d, cVar.f4874n, u4);
        C1025e b5 = c1024d.b();
        f8232h = b5;
        return b5;
    }

    public static final Drawable t(Context context, int i5) {
        Drawable c5 = C0837b.a().c(context, i5);
        if (c5 != null) {
            return c5;
        }
        throw new IllegalStateException(AbstractC0703a.g("Invalid resource ID: ", i5).toString());
    }

    public static final C1025e u() {
        C1025e c1025e = f8233i;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("Rounded.FavoriteBorder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i5 = AbstractC1017F.f11676a;
        g0.U u4 = new g0.U(C0743u.f9682b);
        L1.c b5 = s.b(19.66f, 3.99f);
        b5.l(-2.64f, -1.8f, -5.9f, -0.96f, -7.66f, 1.1f);
        b5.l(-1.76f, -2.06f, -5.02f, -2.91f, -7.66f, -1.1f);
        b5.l(-1.4f, 0.96f, -2.28f, 2.58f, -2.34f, 4.29f);
        b5.l(-0.14f, 3.88f, 3.3f, 6.99f, 8.55f, 11.76f);
        b5.q(0.1f, 0.09f);
        b5.l(0.76f, 0.69f, 1.93f, 0.69f, 2.69f, -0.01f);
        b5.q(0.11f, -0.1f);
        b5.l(5.25f, -4.76f, 8.68f, -7.87f, 8.55f, -11.75f);
        b5.l(-0.06f, -1.7f, -0.94f, -3.32f, -2.34f, -4.28f);
        b5.j();
        b5.r(12.1f, 18.55f);
        b5.q(-0.1f, 0.1f);
        b5.q(-0.1f, -0.1f);
        b5.k(7.14f, 14.24f, 4.0f, 11.39f, 4.0f, 8.5f);
        b5.k(4.0f, 6.5f, 5.5f, 5.0f, 7.5f, 5.0f);
        b5.l(1.54f, 0.0f, 3.04f, 0.99f, 3.57f, 2.36f);
        b5.o(1.87f);
        b5.k(13.46f, 5.99f, 14.96f, 5.0f, 16.5f, 5.0f);
        b5.l(2.0f, 0.0f, 3.5f, 1.5f, 3.5f, 3.5f);
        b5.l(0.0f, 2.89f, -3.14f, 5.74f, -7.9f, 10.05f);
        b5.j();
        C1024d.a(c1024d, b5.f4874n, u4);
        C1025e b6 = c1024d.b();
        f8233i = b6;
        return b6;
    }

    public static final C1025e v() {
        C1025e c1025e = f8228d;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("AutoMirrored.Rounded.QueueMusic", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i5 = AbstractC1017F.f11676a;
        g0.U u4 = new g0.U(C0743u.f9682b);
        L1.c cVar = new L1.c(3);
        cVar.r(14.0f, 6.0f);
        cVar.p(4.0f, 6.0f);
        cVar.l(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        cVar.t(0.45f, 1.0f, 1.0f, 1.0f);
        cVar.o(10.0f);
        cVar.l(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        cVar.t(-0.45f, -1.0f, -1.0f, -1.0f);
        cVar.j();
        cVar.r(14.0f, 10.0f);
        cVar.p(4.0f, 10.0f);
        cVar.l(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        cVar.t(0.45f, 1.0f, 1.0f, 1.0f);
        cVar.o(10.0f);
        cVar.l(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        cVar.t(-0.45f, -1.0f, -1.0f, -1.0f);
        cVar.j();
        cVar.r(4.0f, 16.0f);
        cVar.o(6.0f);
        cVar.l(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        cVar.t(-0.45f, -1.0f, -1.0f, -1.0f);
        cVar.p(4.0f, 14.0f);
        cVar.l(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        cVar.t(0.45f, 1.0f, 1.0f, 1.0f);
        cVar.j();
        cVar.r(19.0f, 6.0f);
        cVar.l(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        cVar.w(6.18f);
        cVar.l(-0.31f, -0.11f, -0.65f, -0.18f, -1.0f, -0.18f);
        cVar.l(-1.84f, 0.0f, -3.28f, 1.64f, -2.95f, 3.54f);
        cVar.l(0.21f, 1.21f, 1.2f, 2.2f, 2.41f, 2.41f);
        cVar.l(1.9f, 0.33f, 3.54f, -1.11f, 3.54f, -2.95f);
        cVar.p(19.0f, 8.0f);
        cVar.o(2.0f);
        cVar.l(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        cVar.t(-0.45f, -1.0f, -1.0f, -1.0f);
        cVar.o(-2.0f);
        cVar.j();
        C1024d.a(c1024d, cVar.f4874n, u4);
        C1025e b5 = c1024d.b();
        f8228d = b5;
        return b5;
    }

    public static final C1025e w() {
        C1025e c1025e = f8236l;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("Rounded.Refresh", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i5 = AbstractC1017F.f11676a;
        g0.U u4 = new g0.U(C0743u.f9682b);
        L1.c b5 = s.b(17.65f, 6.35f);
        b5.l(-1.63f, -1.63f, -3.94f, -2.57f, -6.48f, -2.31f);
        b5.l(-3.67f, 0.37f, -6.69f, 3.35f, -7.1f, 7.02f);
        b5.k(3.52f, 15.91f, 7.27f, 20.0f, 12.0f, 20.0f);
        b5.l(3.19f, 0.0f, 5.93f, -1.87f, 7.21f, -4.56f);
        b5.l(0.32f, -0.67f, -0.16f, -1.44f, -0.9f, -1.44f);
        b5.l(-0.37f, 0.0f, -0.72f, 0.2f, -0.88f, 0.53f);
        b5.l(-1.13f, 2.43f, -3.84f, 3.97f, -6.8f, 3.31f);
        b5.l(-2.22f, -0.49f, -4.01f, -2.3f, -4.48f, -4.52f);
        b5.k(5.31f, 9.44f, 8.26f, 6.0f, 12.0f, 6.0f);
        b5.l(1.66f, 0.0f, 3.14f, 0.69f, 4.22f, 1.78f);
        b5.q(-1.51f, 1.51f);
        b5.l(-0.63f, 0.63f, -0.19f, 1.71f, 0.7f, 1.71f);
        b5.n(19.0f);
        b5.l(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        b5.v(6.41f);
        b5.l(0.0f, -0.89f, -1.08f, -1.34f, -1.71f, -0.71f);
        b5.q(-0.64f, 0.65f);
        b5.j();
        C1024d.a(c1024d, b5.f4874n, u4);
        C1025e b6 = c1024d.b();
        f8236l = b6;
        return b6;
    }

    public static final C1025e x() {
        C1025e c1025e = f8237m;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("Rounded.SkipNext", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i5 = AbstractC1017F.f11676a;
        g0.U u4 = new g0.U(C0743u.f9682b);
        L1.c cVar = new L1.c(3);
        cVar.r(7.58f, 16.89f);
        cVar.q(5.77f, -4.07f);
        cVar.l(0.56f, -0.4f, 0.56f, -1.24f, 0.0f, -1.63f);
        cVar.p(7.58f, 7.11f);
        cVar.k(6.91f, 6.65f, 6.0f, 7.12f, 6.0f, 7.93f);
        cVar.w(8.14f);
        cVar.l(0.0f, 0.81f, 0.91f, 1.28f, 1.58f, 0.82f);
        cVar.j();
        cVar.r(16.0f, 7.0f);
        cVar.w(10.0f);
        cVar.l(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        cVar.t(1.0f, -0.45f, 1.0f, -1.0f);
        cVar.v(7.0f);
        cVar.l(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        cVar.t(-1.0f, 0.45f, -1.0f, 1.0f);
        cVar.j();
        C1024d.a(c1024d, cVar.f4874n, u4);
        C1025e b5 = c1024d.b();
        f8237m = b5;
        return b5;
    }

    public static boolean y() {
        try {
            if (f8230f == null) {
                return A2.M.v();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (f8230f == null) {
                f8229e = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f8230f = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f8230f.invoke(null, Long.valueOf(f8229e))).booleanValue();
        } catch (Exception e5) {
            if (!(e5 instanceof InvocationTargetException)) {
                Log.v("Trace", "Unable to call isTagEnabled via reflection", e5);
                return false;
            }
            Throwable cause = e5.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static boolean z(char c5) {
        return Character.isWhitespace(c5) || Character.isSpaceChar(c5);
    }
}
