package q;

import K.C1;
import N.C0361k0;
import N.InterfaceC0341a0;
import N.V0;
import android.content.Context;
import android.view.Choreographer;
import android.view.View;
import android.view.inputmethod.InputConnection;
import androidx.lifecycle.EnumC0520o;
import f0.C0699c;
import g0.AbstractC0739p;
import h1.AbstractC0797m;
import h1.AbstractC0803t;
import i0.InterfaceC0811d;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import java.util.List;
import m1.C1055p;
import p3.AbstractC1304l;
import p3.C1305m;
import s.AbstractC1412Q;
import s.C1415b;
import s.C1429i;
import s.C1450t;
import s.C1454v;
import s.EnumC1418c0;
import s.g1;
import t0.C1498a;
import t0.C1500c;
import v.AbstractC1557c;
import v.RunnableC1551C;
import w0.AbstractC1623Q;
import w0.AbstractC1624S;
import x.C1695P;
import y.C1745j;
import y0.AbstractC1753f;
import z0.AbstractC1819g0;
import z0.C1804Q;
import z0.C1828l;
import z0.C1841r0;
import z0.ComponentCallbacks2C1800M;
import z0.ComponentCallbacks2C1801N;
import z0.O0;
import z0.j1;
import z0.k1;

/* loaded from: classes.dex */
public final class r extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f13877o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f13878p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f13879q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(Object obj, int i5, Object obj2) {
        super(1);
        this.f13877o = i5;
        this.f13879q = obj;
        this.f13878p = obj2;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        InputConnection inputConnection;
        r rVar = this;
        int i5 = 1;
        switch (rVar.f13877o) {
            case 0:
                y0.F f5 = (y0.F) obj;
                f5.b();
                InterfaceC0811d.y(f5, ((g0.F) rVar.f13879q).f9591a, (AbstractC0739p) rVar.f13878p, 0.0f, null, 60);
                return o3.z.f13166a;
            case 1:
                y0.F f6 = (y0.F) obj;
                f6.b();
                InterfaceC0811d.y(f6, (g0.J) rVar.f13879q, (AbstractC0739p) rVar.f13878p, 0.0f, null, 60);
                return o3.z.f13166a;
            case 2:
                ((u.l) rVar.f13879q).b((u.k) rVar.f13878p);
                return o3.z.f13166a;
            case 3:
                m0 m0Var = (m0) rVar.f13878p;
                AbstractC1623Q.i((AbstractC1623Q) obj, (AbstractC1624S) rVar.f13879q, E3.a.g0(m0Var.R0() * (-((Number) m0Var.f13840K.d()).floatValue())), 0, null, 12);
                return o3.z.f13166a;
            case 4:
                ((C1415b) rVar.f13879q).f14401a.m((C1429i) rVar.f13878p);
                return o3.z.f13166a;
            case AbstractC1557c.f15657f /* 5 */:
                C1500c c1500c = (C1500c) rVar.f13879q;
                e3.d.B(c1500c, (s0.q) obj);
                V0 v0 = AbstractC1819g0.f17546q;
                AbstractC1412Q abstractC1412Q = (AbstractC1412Q) rVar.f13878p;
                float a5 = ((O0) AbstractC1753f.i(abstractC1412Q, v0)).a();
                long x4 = J2.a.x(a5, a5);
                if (T0.o.b(x4) <= 0.0f || T0.o.c(x4) <= 0.0f) {
                    e3.d.Y("maximumVelocity should be a positive value. You specified=" + ((Object) T0.o.g(x4)));
                    throw null;
                }
                float b5 = T0.o.b(x4);
                C1055p c1055p = c1500c.f14792a;
                float b6 = c1055p.b(b5);
                float c5 = T0.o.c(x4);
                C1055p c1055p2 = c1500c.f14793b;
                long x5 = J2.a.x(b6, c1055p2.b(c5));
                AbstractC1304l.O(0, r0.length, null, (C1498a[]) c1055p.f11864e);
                c1055p.f11863d = 0;
                AbstractC1304l.O(0, r6.length, null, (C1498a[]) c1055p2.f11864e);
                c1055p2.f11863d = 0;
                c1500c.f14794c = 0L;
                P3.k kVar = abstractC1412Q.f14348G;
                if (kVar != null) {
                    s.S s5 = s.T.f14359a;
                    kVar.p(new C1454v(J2.a.x(Float.isNaN(T0.o.b(x5)) ? 0.0f : T0.o.b(x5), Float.isNaN(T0.o.c(x5)) ? 0.0f : T0.o.c(x5))));
                }
                return o3.z.f13166a;
            case AbstractC1557c.f15655d /* 6 */:
                long j5 = ((C1450t) obj).f14545a;
                s.X x6 = (s.X) rVar.f13878p;
                long i6 = C0699c.i(x6.f14383P ? -1.0f : 1.0f, j5);
                EnumC1418c0 enumC1418c0 = x6.f14379L;
                s.S s6 = s.T.f14359a;
                ((C1) rVar.f13879q).a(enumC1418c0 == EnumC1418c0.f14418n ? C0699c.e(i6) : C0699c.d(i6));
                return o3.z.f13166a;
            case 7:
                long j6 = ((C1450t) obj).f14545a;
                long a6 = ((s.F0) rVar.f13878p).f14257d == EnumC1418c0.f14419o ? C0699c.a(j6, 0.0f, 1) : C0699c.a(j6, 0.0f, 2);
                s.F0 f02 = ((s.C0) rVar.f13879q).f14232a;
                f02.f14260g = 1;
                u0 u0Var = f02.f14255b;
                if (u0Var == null || !(f02.f14254a.c() || f02.f14254a.a())) {
                    s.F0.a(f02, f02.f14261h, a6, 1);
                } else {
                    u0Var.a(a6, f02.f14260g, f02.f14263j);
                }
                return o3.z.f13166a;
            case 8:
                ((Number) obj).longValue();
                g1 g1Var = (g1) rVar.f13879q;
                float f7 = g1Var.f14468e;
                g1Var.f14468e = 0.0f;
                ((B3.c) rVar.f13878p).invoke(Float.valueOf(f7));
                return o3.z.f13166a;
            case AbstractC1557c.f15654c /* 9 */:
                v.Y y2 = (v.Y) rVar.f13879q;
                int i7 = y2.f15642t;
                View view = (View) rVar.f13878p;
                if (i7 == 0) {
                    int i8 = AbstractC0803t.f9936a;
                    RunnableC1551C runnableC1551C = y2.f15643u;
                    AbstractC0797m.u(view, runnableC1551C);
                    if (view.isAttachedToWindow()) {
                        view.requestApplyInsets();
                    }
                    view.addOnAttachStateChangeListener(runnableC1551C);
                    AbstractC0803t.a(view, runnableC1551C);
                }
                y2.f15642t++;
                return new C.C0(y2, 7, view);
            case AbstractC1557c.f15656e /* 10 */:
                C1695P c1695p = (C1695P) rVar.f13879q;
                LinkedHashSet linkedHashSet = c1695p.f16562c;
                Object obj2 = rVar.f13878p;
                linkedHashSet.remove(obj2);
                return new C.C0(c1695p, 8, obj2);
            case 11:
                AbstractC1623Q abstractC1623Q = (AbstractC1623Q) obj;
                List list = (List) rVar.f13879q;
                int size = list.size();
                int i9 = 0;
                while (i9 < size) {
                    C1745j c1745j = (C1745j) list.get(i9);
                    if (c1745j.f16887n == Integer.MIN_VALUE) {
                        throw new IllegalArgumentException("position() should be called first".toString());
                    }
                    List list2 = c1745j.f16876c;
                    int size2 = list2.size();
                    for (int i10 = 0; i10 < size2; i10++) {
                        AbstractC1624S abstractC1624S = (AbstractC1624S) list2.get(i10);
                        int i11 = i10 * 2;
                        int[] iArr = c1745j.f16885l;
                        long a7 = m4.l.a(iArr[i11], iArr[i11 + 1]);
                        boolean z4 = c1745j.f16882i;
                        boolean z5 = c1745j.f16883j;
                        if (z4) {
                            a7 = m4.l.a(z5 ? (int) (a7 >> 32) : (c1745j.f16887n - ((int) (a7 >> 32))) - (z5 ? abstractC1624S.f16035o : abstractC1624S.f16034n), z5 ? (c1745j.f16887n - ((int) (a7 & 4294967295L))) - (z5 ? abstractC1624S.f16035o : abstractC1624S.f16034n) : (int) (a7 & 4294967295L));
                        }
                        long c6 = T0.h.c(a7, c1745j.f16877d);
                        if (z5) {
                            AbstractC1623Q.j(abstractC1623Q, abstractC1624S, c6);
                        } else {
                            AbstractC1623Q.h(abstractC1623Q, abstractC1624S, c6);
                        }
                    }
                    i9++;
                    rVar = this;
                }
                ((InterfaceC0341a0) rVar.f13878p).getValue();
                return o3.z.f13166a;
            case 12:
                Context context = (Context) rVar.f13879q;
                Context applicationContext = context.getApplicationContext();
                ComponentCallbacks2C1800M componentCallbacks2C1800M = (ComponentCallbacks2C1800M) rVar.f13878p;
                applicationContext.registerComponentCallbacks(componentCallbacks2C1800M);
                return new C.C0(context, 9, componentCallbacks2C1800M);
            case 13:
                Context context2 = (Context) rVar.f13879q;
                Context applicationContext2 = context2.getApplicationContext();
                ComponentCallbacks2C1801N componentCallbacks2C1801N = (ComponentCallbacks2C1801N) rVar.f13878p;
                applicationContext2.registerComponentCallbacks(componentCallbacks2C1801N);
                return new C.C0(context2, 10, componentCallbacks2C1801N);
            case 14:
                return new C1841r0((E.B) rVar.f13879q, new C1305m(16, (C1804Q) rVar.f13878p));
            case 15:
                C1841r0 c1841r0 = (C1841r0) rVar.f13879q;
                synchronized (c1841r0.f17624c) {
                    try {
                        c1841r0.f17626e = true;
                        P.d dVar = c1841r0.f17625d;
                        int i12 = dVar.f6367p;
                        if (i12 > 0) {
                            Object[] objArr = dVar.f6365n;
                            int i13 = 0;
                            do {
                                N0.p pVar = (N0.p) ((WeakReference) objArr[i13]).get();
                                if (pVar != null && (inputConnection = pVar.f5890b) != null) {
                                    pVar.a(inputConnection);
                                    pVar.f5890b = null;
                                }
                                i13++;
                            } while (i13 < i12);
                        }
                        c1841r0.f17625d.g();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                ((C1804Q) rVar.f13878p).f17423o.f5909a.g();
                return o3.z.f13166a;
            case 16:
                z0.V v4 = (z0.V) rVar.f13879q;
                Choreographer.FrameCallback frameCallback = (Choreographer.FrameCallback) rVar.f13878p;
                synchronized (v4.f17457r) {
                    v4.f17459t.remove(frameCallback);
                }
                return o3.z.f13166a;
            case 17:
                ((Choreographer) ((C0361k0) rVar.f13879q).f5642o).removeFrameCallback((Choreographer.FrameCallback) rVar.f13878p);
                return o3.z.f13166a;
            default:
                C1828l c1828l = (C1828l) obj;
                k1 k1Var = (k1) rVar.f13879q;
                if (!k1Var.f17568p) {
                    androidx.lifecycle.J f8 = c1828l.f17571a.f();
                    B3.e eVar = (B3.e) rVar.f13878p;
                    k1Var.f17570r = eVar;
                    if (k1Var.f17569q == null) {
                        k1Var.f17569q = f8;
                        f8.a(k1Var);
                    } else if (f8.j().compareTo(EnumC0520o.f8579p) >= 0) {
                        k1Var.f17567o.d(new V.a(-2000640158, new j1(k1Var, eVar, i5), true));
                    }
                }
                return o3.z.f13166a;
        }
    }
}
