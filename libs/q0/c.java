package q0;

import B1.s;
import B2.C0041e;
import B2.C0042f;
import B2.C0043g;
import B2.C0044h;
import B2.C0049m;
import B2.C0057v;
import B2.F;
import B2.V;
import B2.W;
import B2.X;
import B2.Y;
import B2.Z;
import C.C0074g;
import C.C0081j0;
import C.C0086m;
import C.R0;
import C.S;
import C2.m;
import C2.p;
import C2.q;
import C3.l;
import C3.x;
import C3.z;
import F0.i;
import H0.E;
import H0.G;
import H0.I;
import H0.n;
import J0.f;
import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.C0374r0;
import N.InterfaceC0341a0;
import P3.g;
import P3.j;
import P3.k;
import P3.r;
import S0.h;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import androidx.lifecycle.C0526v;
import androidx.lifecycle.EnumC0520o;
import androidx.lifecycle.InterfaceC0524t;
import d.C0625C;
import e1.AbstractC0671b;
import e4.AbstractC0691c;
import f0.C0699c;
import f0.C0700d;
import g.C0713a;
import g0.C0743u;
import g0.U;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import m0.AbstractC1017F;
import m0.C1024d;
import m0.C1025e;
import m0.C1029i;
import m0.C1030j;
import m0.C1032l;
import m0.C1033m;
import m0.C1038r;
import m0.t;
import m0.y;
import p3.AbstractC1306n;
import p3.AbstractC1307o;
import w0.InterfaceC1650t;
import y0.AbstractC1753f;
import y0.AbstractC1760m;
import y0.D;
import y0.InterfaceC1759l;
import y0.l0;
import z0.AbstractC1845t0;
import z0.O0;

/* loaded from: classes.dex */
public abstract class c implements f {

    /* renamed from: n, reason: collision with root package name */
    public static C1025e f13947n;

    /* renamed from: o, reason: collision with root package name */
    public static C1025e f13948o;

    /* renamed from: p, reason: collision with root package name */
    public static C1025e f13949p;

    /* renamed from: q, reason: collision with root package name */
    public static C1025e f13950q;

    /* renamed from: r, reason: collision with root package name */
    public static C1025e f13951r;

    /* renamed from: s, reason: collision with root package name */
    public static C1025e f13952s;

    /* renamed from: t, reason: collision with root package name */
    public static C1025e f13953t;

    /* renamed from: u, reason: collision with root package name */
    public static C1025e f13954u;

    /* renamed from: v, reason: collision with root package name */
    public static C1025e f13955v;

    public static final C1025e A() {
        C1025e c1025e = f13951r;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("Rounded.GraphicEq", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i5 = AbstractC1017F.f11676a;
        U u4 = new U(C0743u.f9682b);
        L1.c b5 = s.b(8.0f, 18.0f);
        b5.l(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        b5.p(9.0f, 7.0f);
        b5.l(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        b5.t(-1.0f, 0.45f, -1.0f, 1.0f);
        b5.w(10.0f);
        b5.l(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        b5.j();
        b5.r(12.0f, 22.0f);
        b5.l(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        b5.p(13.0f, 3.0f);
        b5.l(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        b5.t(-1.0f, 0.45f, -1.0f, 1.0f);
        b5.w(18.0f);
        b5.l(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        b5.j();
        b5.r(4.0f, 14.0f);
        b5.l(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        b5.w(-2.0f);
        b5.l(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        b5.t(-1.0f, 0.45f, -1.0f, 1.0f);
        b5.w(2.0f);
        b5.l(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        b5.j();
        b5.r(16.0f, 18.0f);
        b5.l(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        b5.p(17.0f, 7.0f);
        b5.l(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        b5.t(-1.0f, 0.45f, -1.0f, 1.0f);
        b5.w(10.0f);
        b5.l(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        b5.j();
        b5.r(19.0f, 11.0f);
        b5.w(2.0f);
        b5.l(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        b5.t(1.0f, -0.45f, 1.0f, -1.0f);
        b5.w(-2.0f);
        b5.l(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        b5.t(-1.0f, 0.45f, -1.0f, 1.0f);
        b5.j();
        C1024d.a(c1024d, b5.f4874n, u4);
        C1025e b6 = c1024d.b();
        f13951r = b6;
        return b6;
    }

    public static final long B(KeyEvent keyEvent) {
        return e3.d.o(keyEvent.getKeyCode());
    }

    public static final C1025e C() {
        C1025e c1025e = f13947n;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("AutoMirrored.Rounded.KeyboardArrowRight", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i5 = AbstractC1017F.f11676a;
        U u4 = new U(C0743u.f9682b);
        L1.c cVar = new L1.c(3);
        cVar.r(9.29f, 15.88f);
        cVar.p(13.17f, 12.0f);
        cVar.p(9.29f, 8.12f);
        cVar.l(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        cVar.l(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        cVar.q(4.59f, 4.59f);
        cVar.l(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        cVar.p(10.7f, 17.3f);
        cVar.l(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        cVar.l(-0.38f, -0.39f, -0.39f, -1.03f, 0.0f, -1.42f);
        cVar.j();
        C1024d.a(c1024d, cVar.f4874n, u4);
        C1025e b5 = c1024d.b();
        f13947n = b5;
        return b5;
    }

    public static final int D(n nVar, long j5, O0 o02) {
        float f5 = o02 != null ? o02.f() : 0.0f;
        int c5 = nVar.c(C0699c.e(j5));
        if (C0699c.e(j5) < nVar.d(c5) - f5 || C0699c.e(j5) > nVar.b(c5) + f5 || C0699c.d(j5) < (-f5) || C0699c.d(j5) > nVar.f2899d + f5) {
            return -1;
        }
        return c5;
    }

    public static final l0 E(D d5) {
        Z.n nVar = (Z.n) d5.I.f5733f;
        Object obj = null;
        if ((nVar.f7936q & 8) != 0) {
            loop0: while (true) {
                if (nVar == null) {
                    break;
                }
                if ((nVar.f7935p & 8) != 0) {
                    Z.n nVar2 = nVar;
                    P.d dVar = null;
                    while (nVar2 != null) {
                        if (nVar2 instanceof l0) {
                            if (((l0) nVar2).q0()) {
                                obj = nVar2;
                                break loop0;
                            }
                        } else if ((nVar2.f7935p & 8) != 0 && (nVar2 instanceof AbstractC1760m)) {
                            int i5 = 0;
                            for (Z.n nVar3 = ((AbstractC1760m) nVar2).f17180B; nVar3 != null; nVar3 = nVar3.f7938s) {
                                if ((nVar3.f7935p & 8) != 0) {
                                    i5++;
                                    if (i5 == 1) {
                                        nVar2 = nVar3;
                                    } else {
                                        if (dVar == null) {
                                            dVar = new P.d(new Z.n[16]);
                                        }
                                        if (nVar2 != null) {
                                            dVar.b(nVar2);
                                            nVar2 = null;
                                        }
                                        dVar.b(nVar3);
                                    }
                                }
                            }
                            if (i5 == 1) {
                            }
                        }
                        nVar2 = AbstractC1753f.f(dVar);
                    }
                }
                if ((nVar.f7936q & 8) == 0) {
                    break;
                }
                nVar = nVar.f7938s;
            }
        }
        return (l0) obj;
    }

    public static Object F(String str, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 34) {
            return AbstractC0671b.a(bundle, str, C0713a.class);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (C0713a.class.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    public static Intent G(Context context, ComponentName componentName) {
        String H = H(context, componentName);
        if (H == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), H);
        return H(context, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    public static String H(Context context, ComponentName componentName) {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, Build.VERSION.SDK_INT >= 29 ? 269222528 : 787072);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    public static final C1025e I() {
        C1025e c1025e = f13953t;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("Rounded.PlayArrow", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i5 = AbstractC1017F.f11676a;
        U u4 = new U(C0743u.f9682b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new C1033m(8.0f, 6.82f));
        arrayList.add(new y(10.36f));
        arrayList.add(new C1038r(0.0f, 0.79f, 0.87f, 1.27f, 1.54f, 0.84f));
        arrayList.add(new t(8.14f, -5.18f));
        arrayList.add(new C1038r(0.62f, -0.39f, 0.62f, -1.29f, 0.0f, -1.69f));
        arrayList.add(new C1032l(9.54f, 5.98f));
        arrayList.add(new C1030j(8.87f, 5.55f, 8.0f, 6.03f, 8.0f, 6.82f));
        arrayList.add(C1029i.f11780c);
        C1024d.a(c1024d, arrayList, u4);
        C1025e b5 = c1024d.b();
        f13953t = b5;
        return b5;
    }

    public static final long J(C0081j0 c0081j0, C0700d c0700d, int i5) {
        G g5;
        R0 d5 = c0081j0.d();
        n nVar = (d5 == null || (g5 = d5.f800a) == null) ? null : g5.f2837b;
        InterfaceC1650t c5 = c0081j0.c();
        return (nVar == null || c5 == null) ? I.f2846b : nVar.f(c0700d.i(c5.C(0L)), i5, E.f2825b);
    }

    public static final C1025e K() {
        C1025e c1025e = f13954u;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("Rounded.Search", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i5 = AbstractC1017F.f11676a;
        U u4 = new U(C0743u.f9682b);
        L1.c cVar = new L1.c(3);
        cVar.r(15.5f, 14.0f);
        cVar.o(-0.79f);
        cVar.q(-0.28f, -0.27f);
        cVar.l(1.2f, -1.4f, 1.82f, -3.31f, 1.48f, -5.34f);
        cVar.l(-0.47f, -2.78f, -2.79f, -5.0f, -5.59f, -5.34f);
        cVar.l(-4.23f, -0.52f, -7.79f, 3.04f, -7.27f, 7.27f);
        cVar.l(0.34f, 2.8f, 2.56f, 5.12f, 5.34f, 5.59f);
        cVar.l(2.03f, 0.34f, 3.94f, -0.28f, 5.34f, -1.48f);
        cVar.q(0.27f, 0.28f);
        cVar.w(0.79f);
        cVar.q(4.25f, 4.25f);
        cVar.l(0.41f, 0.41f, 1.08f, 0.41f, 1.49f, 0.0f);
        cVar.l(0.41f, -0.41f, 0.41f, -1.08f, 0.0f, -1.49f);
        cVar.p(15.5f, 14.0f);
        cVar.j();
        cVar.r(9.5f, 14.0f);
        cVar.k(7.01f, 14.0f, 5.0f, 11.99f, 5.0f, 9.5f);
        cVar.s(7.01f, 5.0f, 9.5f, 5.0f);
        cVar.s(14.0f, 7.01f, 14.0f, 9.5f);
        cVar.s(11.99f, 14.0f, 9.5f, 14.0f);
        cVar.j();
        C1024d.a(c1024d, cVar.f4874n, u4);
        C1025e b5 = c1024d.b();
        f13954u = b5;
        return b5;
    }

    public static final h L(G g5, int i5) {
        if (g5.f2836a.f2826a.length() != 0) {
            int e5 = g5.e(i5);
            if ((i5 != 0 && e5 == g5.e(i5 - 1)) || (i5 != g5.f2836a.f2826a.f2873a.length() && e5 == g5.e(i5 + 1))) {
                return g5.a(i5);
            }
        }
        return g5.i(i5);
    }

    public static final int M(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }

    public static final boolean N(int i5) {
        int type = Character.getType(i5);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static final boolean O(int i5) {
        return Character.isWhitespace(i5) || i5 == 160;
    }

    public static final boolean P(int i5) {
        int type;
        return (!O(i5) || (type = Character.getType(i5)) == 14 || type == 13 || i5 == 10) ? false : true;
    }

    public static String Q(String str, Object... objArr) {
        int indexOf;
        String str2;
        int i5 = 0;
        for (int i6 = 0; i6 < objArr.length; i6++) {
            Object obj = objArr[i6];
            if (obj == null) {
                str2 = "null";
            } else {
                try {
                    str2 = obj.toString();
                } catch (Exception e5) {
                    String str3 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + str3, (Throwable) e5);
                    str2 = "<" + str3 + " threw " + e5.getClass().getName() + ">";
                }
            }
            objArr[i6] = str2;
        }
        StringBuilder sb = new StringBuilder((objArr.length * 16) + str.length());
        int i7 = 0;
        while (i5 < objArr.length && (indexOf = str.indexOf("%s", i7)) != -1) {
            sb.append((CharSequence) str, i7, indexOf);
            sb.append(objArr[i5]);
            i7 = indexOf + 2;
            i5++;
        }
        sb.append((CharSequence) str, i7, str.length());
        if (i5 < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i5]);
            for (int i8 = i5 + 1; i8 < objArr.length; i8++) {
                sb.append(", ");
                sb.append(objArr[i8]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static final C0041e R(String str, B3.c cVar) {
        Z y2;
        C0044h c0044h = new C0044h();
        cVar.invoke(c0044h);
        C0042f c0042f = c0044h.f587a;
        Z z4 = (Z) c0042f.f582p;
        if (z4 == null) {
            Object obj = c0042f.f583q;
            if (obj instanceof Integer) {
                z4 = Z.f552a;
            } else if (obj instanceof int[]) {
                z4 = Z.f553b;
            } else if (obj instanceof Long) {
                z4 = Z.f554c;
            } else if (obj instanceof long[]) {
                z4 = Z.f555d;
            } else if (obj instanceof Float) {
                z4 = Z.f556e;
            } else if (obj instanceof float[]) {
                z4 = Z.f557f;
            } else if (obj instanceof Boolean) {
                z4 = Z.f558g;
            } else if (obj instanceof boolean[]) {
                z4 = Z.f559h;
            } else if ((obj instanceof String) || obj == null) {
                z4 = Z.f560i;
            } else if ((obj instanceof Object[]) && (((Object[]) obj) instanceof String[])) {
                z4 = Z.f561j;
            } else {
                if (obj.getClass().isArray()) {
                    Class<?> componentType = obj.getClass().getComponentType();
                    l.c(componentType);
                    if (Parcelable.class.isAssignableFrom(componentType)) {
                        Class<?> componentType2 = obj.getClass().getComponentType();
                        l.d(componentType2, "null cannot be cast to non-null type java.lang.Class<android.os.Parcelable>");
                        y2 = new V(componentType2);
                        z4 = y2;
                    }
                }
                if (obj.getClass().isArray()) {
                    Class<?> componentType3 = obj.getClass().getComponentType();
                    l.c(componentType3);
                    if (Serializable.class.isAssignableFrom(componentType3)) {
                        Class<?> componentType4 = obj.getClass().getComponentType();
                        l.d(componentType4, "null cannot be cast to non-null type java.lang.Class<java.io.Serializable>");
                        y2 = new X(componentType4);
                        z4 = y2;
                    }
                }
                if (obj instanceof Parcelable) {
                    y2 = new W(obj.getClass());
                } else if (obj instanceof Enum) {
                    y2 = new B2.U(obj.getClass());
                } else {
                    if (!(obj instanceof Serializable)) {
                        throw new IllegalArgumentException("Object of type " + obj.getClass().getName() + " is not supported for navigation arguments.");
                    }
                    y2 = new Y(obj.getClass());
                }
                z4 = y2;
            }
        }
        return new C0041e(str, new C0043g(z4, (String) c0042f.f583q, c0042f.f581o));
    }

    public static final long U(long j5) {
        return AbstractC0691c.i((int) (j5 >> 32), (int) (j5 & 4294967295L));
    }

    public static g a(int i5, int i6, P3.a aVar) {
        g rVar;
        if ((i6 & 1) != 0) {
            i5 = 0;
        }
        if ((i6 & 2) != 0) {
            aVar = P3.a.f6448n;
        }
        if (i5 != -2) {
            if (i5 == -1) {
                if (aVar == P3.a.f6448n) {
                    return new r(1, P3.a.f6449o, null);
                }
                throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
            }
            if (i5 == 0) {
                rVar = aVar == P3.a.f6448n ? new g(0, null) : new r(1, aVar, null);
            } else {
                if (i5 != Integer.MAX_VALUE) {
                    return aVar == P3.a.f6448n ? new g(i5, null) : new r(i5, aVar, null);
                }
                rVar = new g(Integer.MAX_VALUE, null);
            }
        } else if (aVar == P3.a.f6448n) {
            k.f6498h.getClass();
            rVar = new g(j.f6497b, null);
        } else {
            rVar = new r(1, aVar, null);
        }
        return rVar;
    }

    public static final void c(C2.r rVar, C0372q c0372q, int i5) {
        c0372q.Z(294589392);
        int i6 = 4;
        int i7 = (i5 & 6) == 0 ? (c0372q.g(rVar) ? 4 : 2) | i5 : i5;
        if ((i7 & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            W.g B4 = android.support.v4.media.session.b.B(c0372q);
            InterfaceC0341a0 w4 = C0346d.w(rVar.b().f618e, c0372q);
            List list = (List) w4.getValue();
            boolean booleanValue = ((Boolean) c0372q.l(AbstractC1845t0.f17699a)).booleanValue();
            boolean g5 = c0372q.g(list);
            Object N4 = c0372q.N();
            Object obj = C0364m.f5651a;
            Object obj2 = N4;
            if (g5 || N4 == obj) {
                X.s sVar = new X.s();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list) {
                    C0049m c0049m = (C0049m) obj3;
                    if (booleanValue || c0049m.f603u.f8588g.compareTo(EnumC0520o.f8580q) >= 0) {
                        arrayList.add(obj3);
                    }
                }
                sVar.addAll(arrayList);
                c0372q.h0(sVar);
                obj2 = sVar;
            }
            X.s sVar2 = (X.s) obj2;
            boolean z4 = false;
            f(sVar2, (List) w4.getValue(), c0372q, 0);
            InterfaceC0341a0 w5 = C0346d.w(rVar.b().f619f, c0372q);
            Object N5 = c0372q.N();
            if (N5 == obj) {
                N5 = new X.s();
                c0372q.h0(N5);
            }
            X.s sVar3 = (X.s) N5;
            c0372q.X(1361037007);
            ListIterator listIterator = sVar2.listIterator();
            while (true) {
                X.y yVar = (X.y) listIterator;
                if (!yVar.hasNext()) {
                    break;
                }
                C0049m c0049m2 = (C0049m) yVar.next();
                F f5 = c0049m2.f597o;
                l.d(f5, "null cannot be cast to non-null type androidx.navigation.compose.DialogNavigator.Destination");
                q qVar = (q) f5;
                boolean i8 = c0372q.i(c0049m2) | ((i7 & 14) != i6 ? z4 : true);
                Object N6 = c0372q.N();
                if (i8 || N6 == obj) {
                    N6 = new C0074g(rVar, 2, c0049m2);
                    c0372q.h0(N6);
                }
                m4.d.b((B3.a) N6, qVar.f1233x, V.f.b(1129586364, new m(c0049m2, rVar, B4, sVar3, qVar), c0372q), c0372q, 384);
                i6 = 4;
                z4 = false;
            }
            boolean z5 = z4;
            c0372q.q(z5);
            Set set = (Set) w5.getValue();
            boolean g6 = c0372q.g(w5) | ((i7 & 14) == 4 ? true : z5);
            Object N7 = c0372q.N();
            if (g6 || N7 == obj) {
                N7 = new C2.n(w5, rVar, sVar3, null);
                c0372q.h0(N7);
            }
            C0346d.f(set, sVar3, (B3.e) N7, c0372q);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new S(i5, 1, rVar);
        }
    }

    public static final long d(int i5, int i6) {
        return (i6 & 4294967295L) | (i5 << 32);
    }

    public static final void f(X.s sVar, List list, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(1537894851);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.i(sVar) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.i(list) ? 32 : 16;
        }
        if ((i6 & 19) == 18 && c0372q.D()) {
            c0372q.S();
        } else {
            boolean booleanValue = ((Boolean) c0372q.l(AbstractC1845t0.f17699a)).booleanValue();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C0049m c0049m = (C0049m) it.next();
                C0526v c0526v = c0049m.f603u;
                boolean h5 = c0372q.h(booleanValue) | c0372q.i(sVar) | c0372q.i(c0049m);
                Object N4 = c0372q.N();
                if (h5 || N4 == C0364m.f5651a) {
                    N4 = new p(c0049m, sVar, booleanValue);
                    c0372q.h0(N4);
                }
                C0346d.c(c0526v, (B3.c) N4, c0372q);
            }
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0086m(sVar, list, i5, 1);
        }
    }

    public static final F0.m g(D d5, boolean z4) {
        Z.n nVar = (Z.n) d5.I.f5733f;
        InterfaceC1759l interfaceC1759l = null;
        if ((nVar.f7936q & 8) != 0) {
            loop0: while (true) {
                if (nVar == null) {
                    break;
                }
                if ((nVar.f7935p & 8) != 0) {
                    Z.n nVar2 = nVar;
                    P.d dVar = null;
                    while (nVar2 != null) {
                        if (nVar2 instanceof l0) {
                            interfaceC1759l = nVar2;
                            break loop0;
                        }
                        if ((nVar2.f7935p & 8) != 0 && (nVar2 instanceof AbstractC1760m)) {
                            int i5 = 0;
                            for (Z.n nVar3 = ((AbstractC1760m) nVar2).f17180B; nVar3 != null; nVar3 = nVar3.f7938s) {
                                if ((nVar3.f7935p & 8) != 0) {
                                    i5++;
                                    if (i5 == 1) {
                                        nVar2 = nVar3;
                                    } else {
                                        if (dVar == null) {
                                            dVar = new P.d(new Z.n[16]);
                                        }
                                        if (nVar2 != null) {
                                            dVar.b(nVar2);
                                            nVar2 = null;
                                        }
                                        dVar.b(nVar3);
                                    }
                                }
                            }
                            if (i5 == 1) {
                            }
                        }
                        nVar2 = AbstractC1753f.f(dVar);
                    }
                }
                if ((nVar.f7936q & 8) == 0) {
                    break;
                }
                nVar = nVar.f7938s;
            }
        }
        l.c(interfaceC1759l);
        Z.n nVar4 = ((Z.n) ((l0) interfaceC1759l)).f7933n;
        i o5 = d5.o();
        l.c(o5);
        return new F0.m(nVar4, z4, d5, o5);
    }

    public static final long i(C0081j0 c0081j0, C0700d c0700d, C0700d c0700d2, int i5) {
        long J4 = J(c0081j0, c0700d, i5);
        if (I.b(J4)) {
            return I.f2846b;
        }
        long J5 = J(c0081j0, c0700d2, i5);
        if (I.b(J5)) {
            return I.f2846b;
        }
        int i6 = (int) (J4 >> 32);
        int i7 = (int) (J5 & 4294967295L);
        return J2.a.w(Math.min(i6, i6), Math.max(i7, i7));
    }

    public static final boolean j(G g5, int i5) {
        int e5 = g5.e(i5);
        if (i5 == g5.h(e5) || i5 == g5.d(e5, false)) {
            if (g5.i(i5) == g5.a(i5)) {
                return false;
            }
        } else if (g5.a(i5) == g5.a(i5 - 1)) {
            return false;
        }
        return true;
    }

    public static void l(C0625C c0625c, InterfaceC0524t interfaceC0524t, B3.c cVar) {
        l.f(c0625c, "<this>");
        C0057v c0057v = new C0057v(cVar, true);
        if (interfaceC0524t != null) {
            c0625c.a(interfaceC0524t, c0057v);
        } else {
            c0625c.b(c0057v);
        }
    }

    public static void m(StringBuilder sb, Object obj, B3.c cVar) {
        if (cVar != null) {
            sb.append((CharSequence) cVar.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) String.valueOf(obj));
        }
    }

    public static final double n(int i5, int i6, int i7, int i8, W2.f fVar) {
        double d5 = i7 / i5;
        double d6 = i8 / i6;
        int ordinal = fVar.ordinal();
        if (ordinal == 0) {
            return Math.max(d5, d6);
        }
        if (ordinal == 1) {
            return Math.min(d5, d6);
        }
        throw new RuntimeException();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
    
        if (n(r9, r1, C3.l.a(r7, r2) ? r0.getWidth() : Z2.e.e(r7.f7673a, r8), C3.l.a(r7, r2) ? r0.getHeight() : Z2.e.e(r7.f7674b, r8), r8) == 1.0d) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap o(android.graphics.drawable.Drawable r5, android.graphics.Bitmap.Config r6, W2.g r7, W2.f r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.c.o(android.graphics.drawable.Drawable, android.graphics.Bitmap$Config, W2.g, W2.f, boolean):android.graphics.Bitmap");
    }

    public static final boolean p(int i5, int i6) {
        return i5 == i6;
    }

    public static final boolean q(int i5, int i6) {
        return i5 == i6;
    }

    public static String r(String str, List list) {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int size = list.size();
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            Object obj = list.get(i6);
            i5++;
            if (i5 > 1) {
                sb.append((CharSequence) str);
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb.append(((Character) obj).charValue());
            } else {
                sb.append((CharSequence) String.valueOf(obj));
            }
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static final int s(int i5, ArrayList arrayList) {
        int size = arrayList.size() - 1;
        int i6 = 0;
        while (i6 <= size) {
            int i7 = (i6 + size) >>> 1;
            H0.q qVar = (H0.q) arrayList.get(i7);
            char c5 = qVar.f2912b > i5 ? (char) 1 : qVar.f2913c <= i5 ? (char) 65535 : (char) 0;
            if (c5 < 0) {
                i6 = i7 + 1;
            } else {
                if (c5 <= 0) {
                    return i7;
                }
                size = i7 - 1;
            }
        }
        return -(i6 + 1);
    }

    public static final int t(int i5, List list) {
        int size = list.size() - 1;
        int i6 = 0;
        while (i6 <= size) {
            int i7 = (i6 + size) >>> 1;
            H0.q qVar = (H0.q) list.get(i7);
            char c5 = qVar.f2914d > i5 ? (char) 1 : qVar.f2915e <= i5 ? (char) 65535 : (char) 0;
            if (c5 < 0) {
                i6 = i7 + 1;
            } else {
                if (c5 <= 0) {
                    return i7;
                }
                size = i7 - 1;
            }
        }
        return -(i6 + 1);
    }

    public static final int u(List list, float f5) {
        if (f5 <= 0.0f) {
            return 0;
        }
        if (f5 >= ((H0.q) AbstractC1306n.t0(list)).f2917g) {
            return AbstractC1307o.V(list);
        }
        int size = list.size() - 1;
        int i5 = 0;
        while (i5 <= size) {
            int i6 = (i5 + size) >>> 1;
            H0.q qVar = (H0.q) list.get(i6);
            char c5 = qVar.f2916f > f5 ? (char) 1 : qVar.f2917g <= f5 ? (char) 65535 : (char) 0;
            if (c5 < 0) {
                i5 = i6 + 1;
            } else {
                if (c5 <= 0) {
                    return i6;
                }
                size = i6 - 1;
            }
        }
        return -(i5 + 1);
    }

    public static final void v(ArrayList arrayList, long j5, B3.c cVar) {
        int size = arrayList.size();
        for (int s5 = s(I.e(j5), arrayList); s5 < size; s5++) {
            H0.q qVar = (H0.q) arrayList.get(s5);
            if (qVar.f2912b >= I.d(j5)) {
                return;
            }
            if (qVar.f2912b != qVar.f2913c) {
                cVar.invoke(qVar);
            }
        }
    }

    public static final void w(W3.d dVar, Z3.a aVar, String str) {
        l.f(dVar, "<this>");
        l.f(aVar, "decoder");
        aVar.b().getClass();
        I3.b bVar = dVar.f7676a;
        l.f(bVar, "baseClass");
        z.e(1, null);
        a4.S.h(str, bVar);
        throw null;
    }

    public static final void x(W3.d dVar, Z3.d dVar2, Object obj) {
        l.f(dVar, "<this>");
        l.f(dVar2, "encoder");
        l.f(obj, "value");
        dVar2.b().getClass();
        I3.b bVar = dVar.f7676a;
        l.f(bVar, "baseClass");
        if (((C3.f) bVar).c(obj)) {
            z.e(1, null);
        }
        C3.f a5 = x.a(obj.getClass());
        String b5 = a5.b();
        if (b5 == null) {
            b5 = String.valueOf(a5);
        }
        a4.S.h(b5, bVar);
        throw null;
    }

    public static final C1025e y() {
        C1025e c1025e = f13948o;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("Rounded.Album", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i5 = AbstractC1017F.f11676a;
        U u4 = new U(C0743u.f9682b);
        L1.c b5 = s.b(12.0f, 2.0f);
        b5.k(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        b5.t(4.48f, 10.0f, 10.0f, 10.0f);
        b5.t(10.0f, -4.48f, 10.0f, -10.0f);
        b5.s(17.52f, 2.0f, 12.0f, 2.0f);
        b5.j();
        b5.r(12.0f, 16.5f);
        b5.l(-2.49f, 0.0f, -4.5f, -2.01f, -4.5f, -4.5f);
        b5.s(9.51f, 7.5f, 12.0f, 7.5f);
        b5.t(4.5f, 2.01f, 4.5f, 4.5f);
        b5.t(-2.01f, 4.5f, -4.5f, 4.5f);
        b5.j();
        b5.r(12.0f, 11.0f);
        b5.l(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        b5.t(0.45f, 1.0f, 1.0f, 1.0f);
        b5.t(1.0f, -0.45f, 1.0f, -1.0f);
        b5.t(-0.45f, -1.0f, -1.0f, -1.0f);
        b5.j();
        C1024d.a(c1024d, b5.f4874n, u4);
        C1025e b6 = c1024d.b();
        f13948o = b6;
        return b6;
    }

    public static final C1025e z() {
        C1025e c1025e = f13950q;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("Rounded.Equalizer", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i5 = AbstractC1017F.f11676a;
        U u4 = new U(C0743u.f9682b);
        L1.c b5 = s.b(12.0f, 20.0f);
        b5.l(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        b5.p(14.0f, 6.0f);
        b5.l(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        b5.t(-2.0f, 0.9f, -2.0f, 2.0f);
        b5.w(12.0f);
        b5.l(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        b5.j();
        b5.r(6.0f, 20.0f);
        b5.l(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        b5.w(-4.0f);
        b5.l(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        b5.t(-2.0f, 0.9f, -2.0f, 2.0f);
        b5.w(4.0f);
        b5.l(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        b5.j();
        b5.r(16.0f, 11.0f);
        b5.w(7.0f);
        b5.l(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        b5.t(2.0f, -0.9f, 2.0f, -2.0f);
        b5.w(-7.0f);
        b5.l(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        b5.t(-2.0f, 0.9f, -2.0f, 2.0f);
        b5.j();
        C1024d.a(c1024d, b5.f4874n, u4);
        C1025e b6 = c1024d.b();
        f13950q = b6;
        return b6;
    }

    public abstract int S(int i5);

    public abstract int T(int i5);

    @Override // J0.f
    public int b(int i5) {
        return T(i5);
    }

    @Override // J0.f
    public int e(int i5) {
        return S(i5);
    }

    @Override // J0.f
    public int h(int i5) {
        int S4 = S(i5);
        if (S4 == -1 || S(S4) == -1) {
            return -1;
        }
        return S4;
    }

    @Override // J0.f
    public int k(int i5) {
        int T3 = T(i5);
        if (T3 == -1 || T(T3) == -1) {
            return -1;
        }
        return T3;
    }
}
