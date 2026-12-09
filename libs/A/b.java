package A;

import B2.B;
import B2.C;
import B2.M;
import C.C0081j0;
import C.N0;
import C3.l;
import C3.m;
import E.v;
import F.h;
import F.k;
import J.C0216a;
import J.C0217b;
import K.D1;
import N.C0351f0;
import N.C0357i0;
import N.C0363l0;
import N.C0372q;
import N.C0388y0;
import N.EnumC0376s0;
import N.P;
import N.Q;
import N.Y;
import N.Z;
import N3.InterfaceC0401f;
import N3.InterfaceC0417w;
import P.d;
import W0.u;
import X.w;
import a.AbstractC0474a;
import a3.C0480a;
import android.content.Context;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.J;
import androidx.lifecycle.V;
import f0.C0702f;
import java.util.List;
import java.util.concurrent.CancellationException;
import m.C0987A;
import m.x;
import m0.C1019H;
import o3.z;
import p.AbstractC1244d;
import p.C1245d0;
import p.v0;
import p3.AbstractC1307o;
import r.C1377k;
import r.n;
import s.EnumC1418c0;
import v.AbstractC1557c;
import w0.InterfaceC1650t;
import y0.AbstractC1753f;

/* loaded from: classes.dex */
public final class b extends m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f4o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f5p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i5, Object obj) {
        super(0);
        this.f4o = i5;
        this.f5p = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [N.Q, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object[]] */
    @Override // B3.a
    public final Object a() {
        B3.a aVar;
        InterfaceC0401f u4;
        Object[] objArr;
        int i5;
        Object[] objArr2;
        int i6;
        switch (this.f4o) {
            case 0:
                ((c) this.f5p).f7V.invoke(Boolean.valueOf(!r0.f6U));
                return z.f13166a;
            case 1:
                M m2 = (M) this.f5p;
                m2.getClass();
                l.f(m2.f494a, "context");
                l.f(m2.f515v, "navigatorProvider");
                return new Object();
            case 2:
                String str = (String) this.f5p;
                l.f(str, "uriPattern");
                return new B(str);
            case 3:
                ((n) this.f5p).f14041a.setValue(C1377k.f14039a);
                return z.f13166a;
            case 4:
                return ((C0081j0) this.f5p).d();
            case AbstractC1557c.f15657f /* 5 */:
                return new N0((EnumC1418c0) this.f5p, 0.0f);
            case AbstractC1557c.f15655d /* 6 */:
                return AbstractC0474a.g((Context) this.f5p);
            case 7:
                Object systemService = ((View) ((v) this.f5p).f1834o).getContext().getSystemService("input_method");
                l.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                return (InputMethodManager) systemService;
            case 8:
                return new BaseInputConnection(((E.B) this.f5p).f1770a, false);
            case AbstractC1557c.f15654c /* 9 */:
                h hVar = (h) this.f5p;
                hVar.f2094P = null;
                AbstractC1753f.o(hVar);
                AbstractC1753f.n(hVar);
                AbstractC1753f.m(hVar);
                return Boolean.TRUE;
            case AbstractC1557c.f15656e /* 10 */:
                k kVar = (k) this.f5p;
                kVar.f2110L = null;
                AbstractC1753f.o(kVar);
                AbstractC1753f.n(kVar);
                AbstractC1753f.m(kVar);
                return Boolean.TRUE;
            case 11:
                ((C0216a) this.f5p).f3269w.setValue(Boolean.valueOf(!((Boolean) r0.f3269w.getValue()).booleanValue()));
                return z.f13166a;
            case 12:
                AbstractC1753f.m((C0217b) this.f5p);
                return z.f13166a;
            case 13:
                return this.f5p;
            case 14:
                return Float.valueOf(((T0.b) this.f5p).B(125));
            case 15:
                D1 d12 = (D1) this.f5p;
                if (!((Boolean) d12.f3503x.getValue()).booleanValue() && (aVar = d12.f3494o) != null) {
                    aVar.a();
                }
                return z.f13166a;
            case 16:
                throw null;
            case 17:
                C0363l0 c0363l0 = (C0363l0) this.f5p;
                x xVar = new x(c0363l0.f5645a.size());
                List list = c0363l0.f5645a;
                int size = list.size();
                for (int i7 = 0; i7 < size; i7++) {
                    ?? r6 = (Q) list.get(i7);
                    Object obj = r6.f5565b;
                    int i8 = r6.f5564a;
                    Object p4 = obj != null ? new P(Integer.valueOf(i8), r6.f5565b) : Integer.valueOf(i8);
                    int d5 = xVar.d(p4);
                    boolean z4 = d5 < 0;
                    Object obj2 = z4 ? null : xVar.f11632c[d5];
                    if (obj2 != null) {
                        if (!(obj2 instanceof List) || ((obj2 instanceof D3.a) && !(obj2 instanceof D3.c))) {
                            r6 = AbstractC1307o.Y(obj2, r6);
                        } else {
                            List b5 = C3.z.b(obj2);
                            b5.add(r6);
                            r6 = b5;
                        }
                    }
                    if (z4) {
                        int i9 = ~d5;
                        xVar.f11631b[i9] = p4;
                        xVar.f11632c[i9] = r6;
                    } else {
                        xVar.f11632c[d5] = r6;
                    }
                }
                return new Z(xVar);
            case 18:
                C0388y0 c0388y0 = (C0388y0) this.f5p;
                synchronized (c0388y0.f5794b) {
                    u4 = c0388y0.u();
                    if (((EnumC0376s0) c0388y0.f5810r.getValue()).compareTo(EnumC0376s0.f5720o) <= 0) {
                        Throwable th = c0388y0.f5796d;
                        CancellationException cancellationException = new CancellationException("Recomposer shutdown; frame clock awaiter will never resume");
                        cancellationException.initCause(th);
                        throw cancellationException;
                    }
                }
                if (u4 != null) {
                    u4.resumeWith(z.f13166a);
                }
                return z.f13166a;
            case 19:
                Object systemService2 = ((View) ((C) this.f5p).f450o).getContext().getSystemService("input_method");
                l.d(systemService2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                return (InputMethodManager) systemService2;
            case 20:
                return new BaseInputConnection(((N0.B) this.f5p).f5821a, false);
            case 21:
                R0.b bVar = (R0.b) this.f5p;
                if (((C0702f) bVar.f6923c.getValue()).f9529a != 9205357640488583168L) {
                    C0357i0 c0357i0 = bVar.f6923c;
                    if (!C0702f.e(((C0702f) c0357i0.getValue()).f9529a)) {
                        return bVar.f6921a.b(((C0702f) c0357i0.getValue()).f9529a);
                    }
                }
                return null;
            case 22:
                W.b bVar2 = (W.b) this.f5p;
                W.l lVar = bVar2.f7522n;
                Object obj3 = bVar2.f7525q;
                if (obj3 != null) {
                    return lVar.f(bVar2, obj3);
                }
                throw new IllegalArgumentException("Value should be initialized".toString());
            case 23:
                u uVar = (u) this.f5p;
                InterfaceC1650t i10 = u.i(uVar);
                if (i10 == null || !i10.J()) {
                    i10 = null;
                }
                return Boolean.valueOf((i10 == null || uVar.m0getPopupContentSizebOM6tXw() == null) ? false : true);
            case 24:
                break;
            case 25:
                return new C0480a((a3.b) this.f5p);
            case 26:
                return J.k((V) this.f5p);
            case 27:
                C1019H c1019h = (C1019H) this.f5p;
                int i11 = c1019h.f11683x;
                C0351f0 c0351f0 = c1019h.f11680u;
                if (i11 == c0351f0.j()) {
                    c0351f0.k(c0351f0.j() + 1);
                }
                return z.f13166a;
            case 28:
                return Float.valueOf(AbstractC1244d.n(((InterfaceC0417w) this.f5p).o()));
            default:
                C1245d0 c1245d0 = (C1245d0) this.f5p;
                v0 v0Var = c1245d0.f13358e;
                c1245d0.f13359f = v0Var != null ? ((Number) v0Var.f13543m.getValue()).longValue() : 0L;
                return z.f13166a;
        }
        do {
            X.x xVar2 = (X.x) this.f5p;
            synchronized (xVar2.f7793f) {
                if (!xVar2.f7790c) {
                    xVar2.f7790c = true;
                    try {
                        d dVar = xVar2.f7793f;
                        int i12 = dVar.f6367p;
                        if (i12 > 0) {
                            Object[] objArr3 = dVar.f6365n;
                            int i13 = 0;
                            while (true) {
                                w wVar = (w) objArr3[i13];
                                C0987A c0987a = wVar.f7782g;
                                Object[] objArr4 = c0987a.f11533b;
                                long[] jArr = c0987a.f11532a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i14 = 0;
                                    while (true) {
                                        long j5 = jArr[i14];
                                        i5 = i12;
                                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i15 = 8;
                                            int i16 = 8 - ((~(i14 - length)) >>> 31);
                                            int i17 = 0;
                                            while (i17 < i16) {
                                                if ((j5 & 255) < 128) {
                                                    objArr2 = objArr3;
                                                    wVar.f7776a.invoke(objArr4[(i14 << 3) + i17]);
                                                    i6 = 8;
                                                } else {
                                                    objArr2 = objArr3;
                                                    i6 = i15;
                                                }
                                                j5 >>= i6;
                                                i17++;
                                                i15 = i6;
                                                objArr3 = objArr2;
                                            }
                                            objArr = objArr3;
                                            if (i16 == i15) {
                                            }
                                        } else {
                                            objArr = objArr3;
                                        }
                                        if (i14 != length) {
                                            i14++;
                                            i12 = i5;
                                            objArr3 = objArr;
                                        }
                                    }
                                } else {
                                    objArr = objArr3;
                                    i5 = i12;
                                }
                                c0987a.b();
                                i13++;
                                int i18 = i5;
                                if (i13 < i18) {
                                    i12 = i18;
                                    objArr3 = objArr;
                                }
                            }
                        }
                        xVar2.f7790c = false;
                    } catch (Throwable th2) {
                        xVar2.f7790c = false;
                        throw th2;
                    }
                }
            }
        } while (X.x.a((X.x) this.f5p));
        return z.f13166a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(C0372q c0372q, Y y2) {
        super(0);
        this.f4o = 16;
        this.f5p = c0372q;
    }
}
