package C;

import G.C0188q;
import K.C0240f1;
import K.C0254k0;
import K.EnumC0243g1;
import N.C0346d;
import N.C0372q;
import N.C0388y0;
import N.EnumC0376s0;
import N3.AbstractC0419y;
import N3.InterfaceC0401f;
import android.graphics.RectF;
import f0.C0699c;
import j0.C0839b;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import m.C0987A;
import o.C1172K;
import o.EnumC1162A;
import p3.AbstractC1306n;
import p3.AbstractC1307o;
import s.C1455v0;
import s.C1459x0;
import v.AbstractC1557c;
import y0.C1752e;
import z0.AbstractC1806a;
import z0.C1842s;

/* renamed from: C.p0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0093p0 extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f977o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f978p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0093p0(int i5, Object obj) {
        super(2);
        this.f977o = i5;
        this.f978p = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        int i5;
        int i6;
        Collection x02;
        long j5 = 255;
        long j6 = -9187201950435737472L;
        char c5 = 7;
        InterfaceC0401f interfaceC0401f = null;
        switch (this.f977o) {
            case 0:
                ((InterfaceC0100t0) this.f978p).e(((C0699c) obj2).f9515a);
                return o3.z.f13166a;
            case 1:
                return Boolean.valueOf(((C0188q) this.f978p).n(g0.L.I((RectF) obj), g0.L.I((RectF) obj2)));
            case 2:
                long j7 = ((T0.j) obj).f7204a;
                float g5 = T0.a.g(((T0.a) obj2).f7189a);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                EnumC0243g1 enumC0243g1 = EnumC0243g1.f3942n;
                linkedHashMap.put(enumC0243g1, Float.valueOf(g5));
                int i7 = (int) (j7 & 4294967295L);
                float f5 = i7;
                float f6 = g5 / 2;
                EnumC0243g1 enumC0243g12 = EnumC0243g1.f3944p;
                C0240f1 c0240f1 = (C0240f1) this.f978p;
                if (f5 > f6 && !c0240f1.f3934a) {
                    linkedHashMap.put(enumC0243g12, Float.valueOf(g5 / 2.0f));
                }
                EnumC0243g1 enumC0243g13 = EnumC0243g1.f3943o;
                if (i7 != 0) {
                    linkedHashMap.put(enumC0243g13, Float.valueOf(Math.max(0.0f, g5 - f5)));
                }
                L.B b5 = new L.B(linkedHashMap);
                int ordinal = ((EnumC0243g1) c0240f1.f3936c.f4832h.getValue()).ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1 && ordinal != 2) {
                        throw new RuntimeException();
                    }
                    if (linkedHashMap.containsKey(enumC0243g12)) {
                        enumC0243g1 = enumC0243g12;
                    } else if (linkedHashMap.containsKey(enumC0243g13)) {
                        enumC0243g1 = enumC0243g13;
                    }
                }
                return new o3.j(b5, enumC0243g1);
            case 3:
                C0372q c0372q = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) != 2) {
                    throw null;
                }
                if (!c0372q.D()) {
                    throw null;
                }
                c0372q.S();
                return o3.z.f13166a;
            case 4:
                Set set = (Set) obj;
                C0388y0 c0388y0 = (C0388y0) this.f978p;
                synchronized (c0388y0.f5794b) {
                    try {
                        if (((EnumC0376s0) c0388y0.f5810r.getValue()).compareTo(EnumC0376s0.f5723r) >= 0) {
                            C0987A c0987a = c0388y0.f5799g;
                            if (set instanceof P.f) {
                                C0987A c0987a2 = ((P.f) set).f6378n;
                                Object[] objArr = c0987a2.f11533b;
                                long[] jArr = c0987a2.f11532a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i8 = 0;
                                    while (true) {
                                        long j8 = jArr[i8];
                                        if ((((~j8) << c5) & j8 & j6) != j6) {
                                            int i9 = 8 - ((~(i8 - length)) >>> 31);
                                            for (int i10 = 0; i10 < i9; i10++) {
                                                if ((j8 & 255) < 128) {
                                                    Object obj3 = objArr[(i8 << 3) + i10];
                                                    if (!(obj3 instanceof X.C) || ((X.C) obj3).h(1)) {
                                                        c0987a.a(obj3);
                                                    }
                                                }
                                                j8 >>= 8;
                                            }
                                            i5 = 1;
                                            if (i9 == 8) {
                                            }
                                        } else {
                                            i5 = 1;
                                        }
                                        if (i8 != length) {
                                            i8 += i5;
                                            j6 = -9187201950435737472L;
                                            c5 = 7;
                                        }
                                    }
                                }
                            } else {
                                for (Object obj4 : set) {
                                    if (!(obj4 instanceof X.C) || ((X.C) obj4).h(1)) {
                                        c0987a.a(obj4);
                                    }
                                }
                            }
                            interfaceC0401f = c0388y0.u();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (interfaceC0401f != null) {
                    interfaceC0401f.resumeWith(o3.z.f13166a);
                }
                return o3.z.f13166a;
            case AbstractC1557c.f15657f /* 5 */:
                Set set2 = (Set) obj;
                if (!(set2 instanceof P.f)) {
                    Set set3 = set2;
                    if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                        for (Object obj5 : set3) {
                            if ((obj5 instanceof X.C) && !((X.C) obj5).h(4)) {
                            }
                            ((P3.k) this.f978p).p(set2);
                        }
                    }
                    return o3.z.f13166a;
                }
                C0987A c0987a3 = ((P.f) set2).f6378n;
                Object[] objArr2 = c0987a3.f11533b;
                long[] jArr2 = c0987a3.f11532a;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i11 = 0;
                    while (true) {
                        long j9 = jArr2[i11];
                        Object[] objArr3 = objArr2;
                        if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i12 = 8 - ((~(i11 - length2)) >>> 31);
                            int i13 = 0;
                            while (i13 < i12) {
                                if ((j9 & j5) < 128) {
                                    Object obj6 = objArr3[(i11 << 3) + i13];
                                    if ((obj6 instanceof X.C) && !((X.C) obj6).h(4)) {
                                    }
                                }
                                j9 >>= 8;
                                i13++;
                                j5 = 255;
                            }
                            i6 = 1;
                            if (i12 != 8) {
                            }
                        } else {
                            i6 = 1;
                        }
                        if (i11 != length2) {
                            i11 += i6;
                            objArr2 = objArr3;
                            j5 = 255;
                        }
                    }
                    ((P3.k) this.f978p).p(set2);
                }
                return o3.z.f13166a;
            case AbstractC1557c.f15655d /* 6 */:
                Collection collection = (Set) obj;
                while (true) {
                    X.x xVar = (X.x) this.f978p;
                    AtomicReference atomicReference = xVar.f7789b;
                    Object obj7 = atomicReference.get();
                    if (obj7 == null) {
                        x02 = collection;
                    } else if (obj7 instanceof Set) {
                        x02 = AbstractC1307o.W(obj7, collection);
                    } else {
                        if (!(obj7 instanceof List)) {
                            C0346d.z("Unexpected notification");
                            throw null;
                        }
                        x02 = AbstractC1306n.x0((Collection) obj7, e4.l.G(collection));
                    }
                    while (!atomicReference.compareAndSet(obj7, x02)) {
                        if (atomicReference.get() != obj7) {
                            break;
                        }
                    }
                    if (X.x.a(xVar)) {
                        xVar.f7788a.invoke(new A.b(24, xVar));
                    }
                    return o3.z.f13166a;
                    break;
                }
            case 7:
                Z.o oVar = (Z.o) obj;
                Z.o oVar2 = (Z.m) obj2;
                if (oVar2 instanceof Z.j) {
                    B3.f fVar = ((Z.j) oVar2).f7930f;
                    C3.l.d(fVar, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function3<androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, kotlin.Int, androidx.compose.ui.Modifier>");
                    C3.z.d(3, fVar);
                    Z.l lVar = Z.l.f7932b;
                    C0372q c0372q2 = (C0372q) this.f978p;
                    oVar2 = Z.a.c(c0372q2, (Z.o) fVar.c(lVar, c0372q2, 0));
                }
                return oVar.i(oVar2);
            case 8:
                EnumC1162A enumC1162A = (EnumC1162A) obj;
                EnumC1162A enumC1162A2 = (EnumC1162A) obj2;
                EnumC1162A enumC1162A3 = EnumC1162A.f12803p;
                return Boolean.valueOf(enumC1162A == enumC1162A3 && enumC1162A2 == enumC1162A3 && !((C1172K) this.f978p).f12843a.f12886e);
            case AbstractC1557c.f15654c /* 9 */:
                float floatValue = ((Number) obj2).floatValue();
                ((s0.q) obj).a();
                ((C3.t) this.f978p).f1298n = floatValue;
                return o3.z.f13166a;
            case AbstractC1557c.f15656e /* 10 */:
                float floatValue2 = ((Number) obj).floatValue();
                float floatValue3 = ((Number) obj2).floatValue();
                C1459x0 c1459x0 = (C1459x0) this.f978p;
                AbstractC0419y.s(c1459x0.D0(), null, null, new C1455v0(c1459x0, floatValue2, floatValue3, null), 3);
                return Boolean.TRUE;
            case 11:
                return new T0.h(m4.l.a(0, ((Z.f) this.f978p).a(0, (int) (((T0.j) obj).f7204a & 4294967295L))));
            case 12:
                return new T0.h(((Z.c) this.f978p).a(0L, ((T0.j) obj).f7204a, (T0.k) obj2));
            case 13:
                return new T0.h(m4.l.a(((Z.e) this.f978p).a(0, (int) (((T0.j) obj).f7204a >> 32), (T0.k) obj2), 0));
            case 14:
                int intValue = ((Number) obj2).intValue();
                y.D d5 = (y.D) this.f978p;
                d5.f16810r.k(d5.i(intValue));
                return o3.z.f13166a;
            case 15:
                g0.r rVar = (g0.r) obj;
                C0839b c0839b = (C0839b) obj2;
                y0.Y y2 = (y0.Y) this.f978p;
                if (y2.f17128y.F()) {
                    y0.g0 snapshotObserver = ((C1842s) y0.G.a(y2.f17128y)).getSnapshotObserver();
                    g0.O o5 = y0.Y.f17106T;
                    snapshotObserver.a(y2, C1752e.f17143r, new C0254k0(y2, rVar, c0839b, 9));
                    y2.f17125Q = false;
                } else {
                    y2.f17125Q = true;
                }
                return o3.z.f13166a;
            default:
                C0372q c0372q3 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q3.D()) {
                    c0372q3.S();
                } else {
                    ((AbstractC1806a) this.f978p).a(0, c0372q3);
                }
                return o3.z.f13166a;
        }
    }
}
