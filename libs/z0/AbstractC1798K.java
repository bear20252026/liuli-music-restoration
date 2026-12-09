package z0;

import android.graphics.Rect;
import android.graphics.Region;
import android.os.Binder;
import android.os.Build;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.View;
import f0.AbstractC0697a;
import f0.C0698b;
import f0.C0700d;
import f0.C0701e;
import f0.C0702f;
import f1.AbstractC0703a;
import g0.C0732i;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import m.AbstractC1004i;
import m.C1011p;
import o3.InterfaceC1230e;
import w0.AbstractC1629X;
import w0.InterfaceC1650t;
import y0.AbstractC1753f;
import y0.InterfaceC1759l;

/* renamed from: z0.K, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1798K implements N0 {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f17380b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static final Class[] f17381c = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    /* renamed from: d, reason: collision with root package name */
    public static final C0700d f17382d = new C0700d(0.0f, 0.0f, 10.0f, 10.0f);

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f17383e = 0;

    public static final boolean j(F0.m mVar) {
        F0.i i5 = mVar.i();
        return !i5.f2153n.containsKey(F0.p.f2197i);
    }

    public static final boolean k(F0.m mVar) {
        return mVar.f2162c.f16952E == T0.k.f7206o;
    }

    public static final boolean l(Object obj) {
        if (obj instanceof X.p) {
            X.p pVar = (X.p) obj;
            if (pVar.g() != N.V.f5592p && pVar.g() != N.V.f5595s && pVar.g() != N.V.f5593q) {
                return false;
            }
            Object value = pVar.getValue();
            if (value == null) {
                return true;
            }
            return l(value);
        }
        if ((obj instanceof InterfaceC1230e) && (obj instanceof Serializable)) {
            return false;
        }
        Class[] clsArr = f17381c;
        for (int i5 = 0; i5 < 7; i5++) {
            if (clsArr[i5].isInstance(obj)) {
                return true;
            }
        }
        return false;
    }

    public static final float m(float[] fArr, int i5, float[] fArr2, int i6) {
        int i7 = i5 * 4;
        return (fArr[i7 + 3] * fArr2[12 + i6]) + (fArr[i7 + 2] * fArr2[8 + i6]) + (fArr[i7 + 1] * fArr2[4 + i6]) + (fArr[i7] * fArr2[i6]);
    }

    public static final C1011p n(F0.n nVar) {
        F0.m a5 = nVar.a();
        C1011p c1011p = AbstractC1004i.f11570a;
        C1011p c1011p2 = new C1011p();
        y0.D d5 = a5.f2162c;
        if (d5.F() && d5.E()) {
            C0700d e5 = a5.e();
            o(new Region(Math.round(e5.f9517a), Math.round(e5.f9518b), Math.round(e5.f9519c), Math.round(e5.f9520d)), a5, c1011p2, a5, new Region());
        }
        return c1011p2;
    }

    /* JADX WARN: Type inference failed for: r9v10, types: [f0.b, java.lang.Object] */
    public static final void o(Region region, F0.m mVar, C1011p c1011p, F0.m mVar2, Region region2) {
        y0.D d5;
        InterfaceC1759l E4;
        boolean F4 = mVar2.f2162c.F();
        y0.D d6 = mVar2.f2162c;
        boolean z4 = (F4 && d6.E()) ? false : true;
        boolean isEmpty = region.isEmpty();
        int i5 = mVar.f2166g;
        int i6 = mVar2.f2166g;
        if (!isEmpty || i6 == i5) {
            if (!z4 || mVar2.f2164e) {
                F0.i iVar = mVar2.f2163d;
                boolean z5 = iVar.f2154o;
                InterfaceC1759l interfaceC1759l = mVar2.f2160a;
                if (z5 && (E4 = q0.c.E(d6)) != null) {
                    interfaceC1759l = E4;
                }
                Z.n nVar = ((Z.n) interfaceC1759l).f7933n;
                Object obj = iVar.f2153n.get(F0.h.f2128b);
                if (obj == null) {
                    obj = null;
                }
                boolean z6 = obj != null;
                boolean z7 = nVar.f7933n.f7945z;
                C0700d c0700d = C0700d.f9516e;
                if (z7) {
                    if (z6) {
                        y0.Y r5 = AbstractC1753f.r(nVar, 8);
                        if (r5.X0().f7945z) {
                            InterfaceC1650t g5 = AbstractC1629X.g(r5);
                            C0698b c0698b = r5.f17121M;
                            C0698b c0698b2 = c0698b;
                            if (c0698b == null) {
                                ?? obj2 = new Object();
                                obj2.f9511a = 0.0f;
                                obj2.f9512b = 0.0f;
                                obj2.f9513c = 0.0f;
                                obj2.f9514d = 0.0f;
                                r5.f17121M = obj2;
                                c0698b2 = obj2;
                            }
                            long N02 = r5.N0(r5.W0());
                            c0698b2.f9511a = -C0702f.d(N02);
                            c0698b2.f9512b = -C0702f.b(N02);
                            c0698b2.f9513c = C0702f.d(N02) + r5.h0();
                            c0698b2.f9514d = C0702f.b(N02) + ((int) (r5.f16036p & 4294967295L));
                            y0.Y y2 = r5;
                            while (true) {
                                if (y2 == g5) {
                                    c0700d = new C0700d(c0698b2.f9511a, c0698b2.f9512b, c0698b2.f9513c, c0698b2.f9514d);
                                    break;
                                }
                                y2.m1(c0698b2, false, true);
                                if (c0698b2.b()) {
                                    break;
                                }
                                y0.Y y4 = y2.f17112B;
                                C3.l.c(y4);
                                y2 = y4;
                            }
                        }
                    } else {
                        y0.Y r6 = AbstractC1753f.r(nVar, 8);
                        c0700d = AbstractC1629X.g(r6).N(r6, true);
                    }
                }
                int round = Math.round(c0700d.f9517a);
                int round2 = Math.round(c0700d.f9518b);
                int round3 = Math.round(c0700d.f9519c);
                int round4 = Math.round(c0700d.f9520d);
                region2.set(round, round2, round3, round4);
                if (i6 == i5) {
                    i6 = -1;
                }
                if (!region2.op(region, Region.Op.INTERSECT)) {
                    if (mVar2.f2164e) {
                        F0.m j5 = mVar2.j();
                        C0700d e5 = (j5 == null || (d5 = j5.f2162c) == null || !d5.F()) ? f17382d : j5.e();
                        c1011p.i(i6, new J0(mVar2, new Rect(Math.round(e5.f9517a), Math.round(e5.f9518b), Math.round(e5.f9519c), Math.round(e5.f9520d))));
                        return;
                    } else {
                        if (i6 == -1) {
                            c1011p.i(i6, new J0(mVar2, region2.getBounds()));
                            return;
                        }
                        return;
                    }
                }
                c1011p.i(i6, new J0(mVar2, region2.getBounds()));
                List h5 = F0.m.h(mVar2, true, 4);
                for (int size = h5.size() - 1; -1 < size; size--) {
                    o(region, mVar, c1011p, (F0.m) h5.get(size), region2);
                }
                if (r(mVar2)) {
                    region.op(round, round2, round3, round4, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    public static final H0.G p(F0.i iVar) {
        B3.c cVar;
        ArrayList arrayList = new ArrayList();
        F0.t tVar = F0.h.f2127a;
        F0.a aVar = (F0.a) m4.l.x(iVar, F0.h.f2127a);
        if (aVar == null || (cVar = (B3.c) aVar.f2112b) == null || !((Boolean) cVar.invoke(arrayList)).booleanValue()) {
            return null;
        }
        return (H0.G) arrayList.get(0);
    }

    public static final boolean q(float[] fArr, float[] fArr2) {
        float f5 = fArr[0];
        float f6 = fArr[1];
        float f7 = fArr[2];
        float f8 = fArr[3];
        float f9 = fArr[4];
        float f10 = fArr[5];
        float f11 = fArr[6];
        float f12 = fArr[7];
        float f13 = fArr[8];
        float f14 = fArr[9];
        float f15 = fArr[10];
        float f16 = fArr[11];
        float f17 = fArr[12];
        float f18 = fArr[13];
        float f19 = fArr[14];
        float f20 = fArr[15];
        float f21 = (f5 * f10) - (f6 * f9);
        float f22 = (f5 * f11) - (f7 * f9);
        float f23 = (f5 * f12) - (f8 * f9);
        float f24 = (f6 * f11) - (f7 * f10);
        float f25 = (f6 * f12) - (f8 * f10);
        float f26 = (f7 * f12) - (f8 * f11);
        float f27 = (f13 * f18) - (f14 * f17);
        float f28 = (f13 * f19) - (f15 * f17);
        float f29 = (f13 * f20) - (f16 * f17);
        float f30 = (f14 * f19) - (f15 * f18);
        float f31 = (f14 * f20) - (f16 * f18);
        float f32 = (f15 * f20) - (f16 * f19);
        float f33 = (f26 * f27) + (((f24 * f29) + ((f23 * f30) + ((f21 * f32) - (f22 * f31)))) - (f25 * f28));
        if (f33 == 0.0f) {
            return false;
        }
        float f34 = 1.0f / f33;
        fArr2[0] = ((f12 * f30) + ((f10 * f32) - (f11 * f31))) * f34;
        fArr2[1] = (((f7 * f31) + ((-f6) * f32)) - (f8 * f30)) * f34;
        fArr2[2] = ((f20 * f24) + ((f18 * f26) - (f19 * f25))) * f34;
        fArr2[3] = (((f15 * f25) + ((-f14) * f26)) - (f16 * f24)) * f34;
        float f35 = -f9;
        fArr2[4] = (((f11 * f29) + (f35 * f32)) - (f12 * f28)) * f34;
        fArr2[5] = ((f8 * f28) + ((f32 * f5) - (f7 * f29))) * f34;
        float f36 = -f17;
        fArr2[6] = (((f19 * f23) + (f36 * f26)) - (f20 * f22)) * f34;
        fArr2[7] = ((f16 * f22) + ((f26 * f13) - (f15 * f23))) * f34;
        fArr2[8] = ((f12 * f27) + ((f9 * f31) - (f10 * f29))) * f34;
        fArr2[9] = (((f29 * f6) + ((-f5) * f31)) - (f8 * f27)) * f34;
        fArr2[10] = ((f20 * f21) + ((f17 * f25) - (f18 * f23))) * f34;
        fArr2[11] = (((f23 * f14) + ((-f13) * f25)) - (f16 * f21)) * f34;
        fArr2[12] = (((f10 * f28) + (f35 * f30)) - (f11 * f27)) * f34;
        fArr2[13] = ((f7 * f27) + ((f5 * f30) - (f6 * f28))) * f34;
        fArr2[14] = (((f18 * f22) + (f36 * f24)) - (f19 * f21)) * f34;
        fArr2[15] = ((f15 * f21) + ((f13 * f24) - (f14 * f22))) * f34;
        return true;
    }

    public static final boolean r(F0.m mVar) {
        F0.i iVar = mVar.f2163d;
        if (!iVar.f2154o) {
            Set keySet = iVar.f2153n.keySet();
            if (!(keySet instanceof Collection) || !keySet.isEmpty()) {
                Iterator it = keySet.iterator();
                while (it.hasNext()) {
                    if (((F0.t) it.next()).f2221c) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static final boolean s(g0.I i5, float f5, float f6, g0.J j5, g0.J j6) {
        boolean u4;
        if (!(i5 instanceof g0.G)) {
            if (!(i5 instanceof g0.H)) {
                if (i5 instanceof g0.F) {
                    return t(((g0.F) i5).f9591a, f5, f6, j5, j6);
                }
                throw new RuntimeException();
            }
            C0701e c0701e = ((g0.H) i5).f9593a;
            if (f5 < c0701e.f9521a) {
                return false;
            }
            float f7 = c0701e.f9523c;
            if (f5 >= f7) {
                return false;
            }
            float f8 = c0701e.f9522b;
            if (f6 < f8) {
                return false;
            }
            float f9 = c0701e.f9524d;
            if (f6 >= f9) {
                return false;
            }
            long j7 = c0701e.f9525e;
            float b5 = AbstractC0697a.b(j7);
            long j8 = c0701e.f9526f;
            if (AbstractC0697a.b(j8) + b5 <= c0701e.b()) {
                long j9 = c0701e.f9528h;
                float b6 = AbstractC0697a.b(j9);
                long j10 = c0701e.f9527g;
                if (AbstractC0697a.b(j10) + b6 <= c0701e.b()) {
                    if (AbstractC0697a.c(j9) + AbstractC0697a.c(j7) <= c0701e.a()) {
                        if (AbstractC0697a.c(j10) + AbstractC0697a.c(j8) <= c0701e.a()) {
                            float b7 = AbstractC0697a.b(j7);
                            float f10 = c0701e.f9521a;
                            float f11 = b7 + f10;
                            float c5 = AbstractC0697a.c(j7) + f8;
                            float b8 = f7 - AbstractC0697a.b(j8);
                            float c6 = AbstractC0697a.c(j8) + f8;
                            float b9 = f7 - AbstractC0697a.b(j10);
                            float c7 = f9 - AbstractC0697a.c(j10);
                            float c8 = f9 - AbstractC0697a.c(j9);
                            float b10 = f10 + AbstractC0697a.b(j9);
                            if (f5 < f11 && f6 < c5) {
                                u4 = u(f5, f6, c0701e.f9525e, f11, c5);
                            } else if (f5 < b10 && f6 > c8) {
                                u4 = u(f5, f6, c0701e.f9528h, b10, c8);
                            } else if (f5 > b8 && f6 < c6) {
                                u4 = u(f5, f6, c0701e.f9526f, b8, c6);
                            } else if (f5 > b9 && f6 > c7) {
                                u4 = u(f5, f6, c0701e.f9527g, b9, c7);
                            }
                            return u4;
                        }
                    }
                }
            }
            g0.J h5 = j6 == null ? g0.L.h() : j6;
            g0.J.b(h5, c0701e);
            return t(h5, f5, f6, j5, j6);
        }
        C0700d c0700d = ((g0.G) i5).f9592a;
        if (c0700d.f9517a > f5 || f5 >= c0700d.f9519c || c0700d.f9518b > f6 || f6 >= c0700d.f9520d) {
            return false;
        }
        return true;
    }

    public static final boolean t(g0.J j5, float f5, float f6, g0.J j6, g0.J j7) {
        C0700d c0700d = new C0700d(f5 - 0.005f, f6 - 0.005f, f5 + 0.005f, f6 + 0.005f);
        if (j6 == null) {
            j6 = g0.L.h();
        }
        g0.J.a(j6, c0700d);
        if (j7 == null) {
            j7 = g0.L.h();
        }
        C0732i c0732i = (C0732i) j7;
        c0732i.e(j5, j6, 1);
        boolean isEmpty = c0732i.f9667a.isEmpty();
        c0732i.f();
        ((C0732i) j6).f();
        return !isEmpty;
    }

    public static final boolean u(float f5, float f6, long j5, float f7, float f8) {
        float f9 = f5 - f7;
        float f10 = f6 - f8;
        float b5 = AbstractC0697a.b(j5);
        float c5 = AbstractC0697a.c(j5);
        return ((f10 * f10) / (c5 * c5)) + ((f9 * f9) / (b5 * b5)) <= 1.0f;
    }

    public static final void v(float[] fArr, float[] fArr2) {
        float m2 = m(fArr2, 0, fArr, 0);
        float m5 = m(fArr2, 0, fArr, 1);
        float m6 = m(fArr2, 0, fArr, 2);
        float m7 = m(fArr2, 0, fArr, 3);
        float m8 = m(fArr2, 1, fArr, 0);
        float m9 = m(fArr2, 1, fArr, 1);
        float m10 = m(fArr2, 1, fArr, 2);
        float m11 = m(fArr2, 1, fArr, 3);
        float m12 = m(fArr2, 2, fArr, 0);
        float m13 = m(fArr2, 2, fArr, 1);
        float m14 = m(fArr2, 2, fArr, 2);
        float m15 = m(fArr2, 2, fArr, 3);
        float m16 = m(fArr2, 3, fArr, 0);
        float m17 = m(fArr2, 3, fArr, 1);
        float m18 = m(fArr2, 3, fArr, 2);
        float m19 = m(fArr2, 3, fArr, 3);
        fArr[0] = m2;
        fArr[1] = m5;
        fArr[2] = m6;
        fArr[3] = m7;
        fArr[4] = m8;
        fArr[5] = m9;
        fArr[6] = m10;
        fArr[7] = m11;
        fArr[8] = m12;
        fArr[9] = m13;
        fArr[10] = m14;
        fArr[11] = m15;
        fArr[12] = m16;
        fArr[13] = m17;
        fArr[14] = m18;
        fArr[15] = m19;
    }

    public static final void w(Z z4, int i5) {
        Object obj;
        Iterator<T> it = z4.getLayoutNodeToHolder().entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((y0.D) ((Map.Entry) obj).getKey()).f16966o == i5) {
                    break;
                }
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry != null) {
            AbstractC0703a.p(entry.getValue());
        }
    }

    public static final String x(Object obj) {
        return (obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName()) + '@' + String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1));
    }

    public static final String y(int i5) {
        if (F0.f.a(i5, 0)) {
            return "android.widget.Button";
        }
        if (F0.f.a(i5, 1)) {
            return "android.widget.CheckBox";
        }
        if (F0.f.a(i5, 3)) {
            return "android.widget.RadioButton";
        }
        if (F0.f.a(i5, 5)) {
            return "android.widget.ImageView";
        }
        if (F0.f.a(i5, 6)) {
            return "android.widget.Spinner";
        }
        return null;
    }

    public static void z(View view) {
        try {
            if (!Q0.f17429F) {
                Q0.f17429F = true;
                if (Build.VERSION.SDK_INT < 28) {
                    Q0.f17427D = View.class.getDeclaredMethod("updateDisplayListIfDirty", null);
                    Q0.f17428E = View.class.getDeclaredField("mRecreateDisplayList");
                } else {
                    Q0.f17427D = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass()).invoke(View.class, "updateDisplayListIfDirty", new Class[0]);
                    Q0.f17428E = (Field) Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(View.class, "mRecreateDisplayList");
                }
                Method method = Q0.f17427D;
                if (method != null) {
                    method.setAccessible(true);
                }
                Field field = Q0.f17428E;
                if (field != null) {
                    field.setAccessible(true);
                }
            }
            Field field2 = Q0.f17428E;
            if (field2 != null) {
                field2.setBoolean(view, true);
            }
            Method method2 = Q0.f17427D;
            if (method2 != null) {
                method2.invoke(view, null);
            }
        } catch (Throwable unused) {
            Q0.f17430G = true;
        }
    }
}
