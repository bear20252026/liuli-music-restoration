package N;

import A2.C0032v;
import O.C0421a;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import m.C0987A;
import m.C1011p;

/* renamed from: N.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0381v implements r {

    /* renamed from: A, reason: collision with root package name */
    public C0032v f5741A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f5742B;

    /* renamed from: C, reason: collision with root package name */
    public C0381v f5743C;

    /* renamed from: D, reason: collision with root package name */
    public int f5744D;

    /* renamed from: E, reason: collision with root package name */
    public final B2.e0 f5745E;

    /* renamed from: F, reason: collision with root package name */
    public final C0372q f5746F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f5747G;

    /* renamed from: n, reason: collision with root package name */
    public final AbstractC0375s f5748n;

    /* renamed from: o, reason: collision with root package name */
    public final InterfaceC0348e f5749o;

    /* renamed from: p, reason: collision with root package name */
    public final AtomicReference f5750p = new AtomicReference(null);

    /* renamed from: q, reason: collision with root package name */
    public final Object f5751q = new Object();

    /* renamed from: r, reason: collision with root package name */
    public final m.z f5752r;

    /* renamed from: s, reason: collision with root package name */
    public final E0 f5753s;

    /* renamed from: t, reason: collision with root package name */
    public final C0032v f5754t;

    /* renamed from: u, reason: collision with root package name */
    public final C0987A f5755u;

    /* renamed from: v, reason: collision with root package name */
    public final C0987A f5756v;

    /* renamed from: w, reason: collision with root package name */
    public final C0032v f5757w;

    /* renamed from: x, reason: collision with root package name */
    public final C0421a f5758x;

    /* renamed from: y, reason: collision with root package name */
    public final C0421a f5759y;

    /* renamed from: z, reason: collision with root package name */
    public final C0032v f5760z;

    /* JADX WARN: Type inference failed for: r0v1, types: [B2.e0, java.lang.Object] */
    public C0381v(AbstractC0375s abstractC0375s, y0.q0 q0Var) {
        this.f5748n = abstractC0375s;
        this.f5749o = q0Var;
        m.z zVar = new m.z(new C0987A());
        this.f5752r = zVar;
        E0 e02 = new E0();
        if (abstractC0375s.c()) {
            e02.f5498w = new C1011p();
        }
        if (abstractC0375s.e()) {
            e02.d();
        }
        this.f5753s = e02;
        this.f5754t = new C0032v(20);
        this.f5755u = new C0987A();
        this.f5756v = new C0987A();
        this.f5757w = new C0032v(20);
        C0421a c0421a = new C0421a();
        this.f5758x = c0421a;
        C0421a c0421a2 = new C0421a();
        this.f5759y = c0421a2;
        this.f5760z = new C0032v(20);
        this.f5741A = new C0032v(20);
        ?? obj = new Object();
        obj.f579a = false;
        this.f5745E = obj;
        C0372q c0372q = new C0372q(q0Var, abstractC0375s, e02, zVar, c0421a, c0421a2, this);
        abstractC0375s.l(c0372q);
        this.f5746F = c0372q;
        boolean z4 = abstractC0375s instanceof C0388y0;
        int i5 = AbstractC0358j.f5635a;
    }

    public final void A(Object obj) {
        synchronized (this.f5751q) {
            try {
                t(obj);
                Object e5 = ((m.x) this.f5757w.f311n).e(obj);
                if (e5 != null) {
                    if (e5 instanceof C0987A) {
                        C0987A c0987a = (C0987A) e5;
                        Object[] objArr = c0987a.f11533b;
                        long[] jArr = c0987a.f11532a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i5 = 0;
                            while (true) {
                                long j5 = jArr[i5];
                                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                                    for (int i7 = 0; i7 < i6; i7++) {
                                        if ((255 & j5) < 128) {
                                            t((F) objArr[(i5 << 3) + i7]);
                                        }
                                        j5 >>= 8;
                                    }
                                    if (i6 != 8) {
                                        break;
                                    }
                                }
                                if (i5 == length) {
                                    break;
                                } else {
                                    i5++;
                                }
                            }
                        }
                    } else {
                        t((F) e5);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // N.r
    public final void a() {
        synchronized (this.f5751q) {
            try {
                C0372q c0372q = this.f5746F;
                if (!(!c0372q.f5670E)) {
                    C0346d.b0("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                    throw null;
                }
                if (!this.f5747G) {
                    this.f5747G = true;
                    int i5 = AbstractC0358j.f5635a;
                    C0421a c0421a = c0372q.f5674K;
                    if (c0421a != null) {
                        g(c0421a);
                    }
                    boolean z4 = this.f5753s.f5490o > 0;
                    if (z4 || (!this.f5752r.f11540n.g())) {
                        C0379u c0379u = new C0379u(this.f5752r);
                        if (z4) {
                            this.f5749o.getClass();
                            G0 g5 = this.f5753s.g();
                            try {
                                C0346d.V(g5, c0379u);
                                g5.e(true);
                                this.f5749o.clear();
                                this.f5749o.d();
                                c0379u.e();
                            } catch (Throwable th) {
                                g5.e(false);
                                throw th;
                            }
                        }
                        c0379u.d();
                    }
                    C0372q c0372q2 = this.f5746F;
                    c0372q2.getClass();
                    Trace.beginSection("Compose:Composer.dispose");
                    try {
                        c0372q2.f5681b.o(c0372q2);
                        c0372q2.f5669D.f4874n.clear();
                        c0372q2.f5697r.clear();
                        c0372q2.f5684e.f6141o.I();
                        c0372q2.f5700u = null;
                        c0372q2.f5680a.clear();
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        this.f5748n.p(this);
    }

    public final void b() {
        this.f5750p.set(null);
        this.f5758x.f6141o.I();
        this.f5759y.f6141o.I();
        m.z zVar = this.f5752r;
        if (!zVar.f11540n.g()) {
            new ArrayList();
            new ArrayList();
            new ArrayList();
            new ArrayList();
            if (!zVar.f11540n.g()) {
                Trace.beginSection("Compose:abandons");
                try {
                    Iterator it = zVar.iterator();
                    while (((J3.l) ((J3.i) it).f3405o).hasNext()) {
                        z0 z0Var = (z0) ((J3.l) ((J3.i) it).f3405o).next();
                        ((J3.i) it).remove();
                        z0Var.b();
                    }
                } finally {
                    Trace.endSection();
                }
            }
        }
    }

    public final void c(Object obj, boolean z4) {
        int i5;
        Object e5 = ((m.x) this.f5754t.f311n).e(obj);
        if (e5 == null) {
            return;
        }
        boolean z5 = e5 instanceof C0987A;
        C0987A c0987a = this.f5755u;
        C0987A c0987a2 = this.f5756v;
        C0032v c0032v = this.f5760z;
        if (!z5) {
            C0374r0 c0374r0 = (C0374r0) e5;
            if (c0032v.B(obj, c0374r0) || c0374r0.c(obj) == 1) {
                return;
            }
            if (c0374r0.f5718g == null || z4) {
                c0987a.a(c0374r0);
                return;
            } else {
                c0987a2.a(c0374r0);
                return;
            }
        }
        C0987A c0987a3 = (C0987A) e5;
        Object[] objArr = c0987a3.f11533b;
        long[] jArr = c0987a3.f11532a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i6 = 0;
        while (true) {
            long j5 = jArr[i6];
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8;
                int i8 = 8 - ((~(i6 - length)) >>> 31);
                int i9 = 0;
                while (i9 < i8) {
                    if ((j5 & 255) < 128) {
                        C0374r0 c0374r02 = (C0374r0) objArr[(i6 << 3) + i9];
                        if (!c0032v.B(obj, c0374r02) && c0374r02.c(obj) != 1) {
                            if (c0374r02.f5718g == null || z4) {
                                c0987a.a(c0374r02);
                            } else {
                                c0987a2.a(c0374r02);
                            }
                        }
                        i5 = 8;
                    } else {
                        i5 = i7;
                    }
                    j5 >>= i5;
                    i9++;
                    i7 = i5;
                }
                if (i8 != i7) {
                    return;
                }
            }
            if (i6 == length) {
                return;
            } else {
                i6++;
            }
        }
    }

    @Override // N.r
    public final void d(B3.e eVar) {
        l((V.a) eVar);
    }

    public final void e(Set set, boolean z4) {
        C0032v c0032v;
        int i5;
        long[] jArr;
        String str;
        long[] jArr2;
        int i6;
        int i7;
        String str2;
        int i8;
        boolean c5;
        Object[] objArr;
        String str3;
        Object[] objArr2;
        String str4;
        long[] jArr3;
        int i9;
        String str5;
        long[] jArr4;
        int i10;
        int i11;
        long j5;
        boolean z5;
        long[] jArr5;
        Object[] objArr3;
        long[] jArr6;
        Object[] objArr4;
        Object[] objArr5;
        C0032v c0032v2;
        Object[] objArr6;
        C0032v c0032v3;
        int i12;
        int i13;
        int i14;
        boolean z6 = set instanceof P.f;
        C0032v c0032v4 = this.f5757w;
        char c6 = 7;
        long j6 = -9187201950435737472L;
        int i15 = 8;
        if (z6) {
            C0987A c0987a = ((P.f) set).f6378n;
            Object[] objArr7 = c0987a.f11533b;
            long[] jArr7 = c0987a.f11532a;
            int length = jArr7.length - 2;
            if (length >= 0) {
                int i16 = 0;
                while (true) {
                    long j7 = jArr7[i16];
                    if ((((~j7) << c6) & j7 & j6) != j6) {
                        int i17 = 8 - ((~(i16 - length)) >>> 31);
                        int i18 = 0;
                        while (i18 < i17) {
                            if ((j7 & 255) < 128) {
                                Object obj = objArr7[(i16 << 3) + i18];
                                if (obj instanceof C0374r0) {
                                    ((C0374r0) obj).c(null);
                                } else {
                                    c(obj, z4);
                                    Object e5 = ((m.x) c0032v4.f311n).e(obj);
                                    if (e5 != null) {
                                        if (e5 instanceof C0987A) {
                                            C0987A c0987a2 = (C0987A) e5;
                                            Object[] objArr8 = c0987a2.f11533b;
                                            long[] jArr8 = c0987a2.f11532a;
                                            int length2 = jArr8.length - 2;
                                            if (length2 >= 0) {
                                                objArr6 = objArr7;
                                                c0032v3 = c0032v4;
                                                int i19 = 0;
                                                while (true) {
                                                    long j8 = jArr8[i19];
                                                    i12 = i17;
                                                    i13 = i18;
                                                    if ((((~j8) << c6) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i20 = 8 - ((~(i19 - length2)) >>> 31);
                                                        for (int i21 = 0; i21 < i20; i21++) {
                                                            if ((j8 & 255) < 128) {
                                                                c((F) objArr8[(i19 << 3) + i21], z4);
                                                            }
                                                            j8 >>= 8;
                                                        }
                                                        if (i20 != 8) {
                                                            break;
                                                        }
                                                    }
                                                    if (i19 == length2) {
                                                        break;
                                                    }
                                                    i19++;
                                                    i17 = i12;
                                                    i18 = i13;
                                                    c6 = 7;
                                                }
                                            }
                                        } else {
                                            objArr6 = objArr7;
                                            c0032v3 = c0032v4;
                                            i12 = i17;
                                            i13 = i18;
                                            c((F) e5, z4);
                                        }
                                        i14 = 8;
                                    }
                                }
                                objArr6 = objArr7;
                                c0032v3 = c0032v4;
                                i12 = i17;
                                i13 = i18;
                                i14 = 8;
                            } else {
                                objArr6 = objArr7;
                                c0032v3 = c0032v4;
                                i12 = i17;
                                i13 = i18;
                                i14 = i15;
                            }
                            j7 >>= i14;
                            i18 = i13 + 1;
                            i15 = i14;
                            c0032v4 = c0032v3;
                            i17 = i12;
                            c6 = 7;
                            objArr7 = objArr6;
                        }
                        objArr5 = objArr7;
                        c0032v2 = c0032v4;
                        if (i17 != i15) {
                            break;
                        }
                    } else {
                        objArr5 = objArr7;
                        c0032v2 = c0032v4;
                    }
                    if (i16 == length) {
                        break;
                    }
                    i16++;
                    objArr7 = objArr5;
                    c0032v4 = c0032v2;
                    c6 = 7;
                    j6 = -9187201950435737472L;
                    i15 = 8;
                }
            }
        } else {
            C0032v c0032v5 = c0032v4;
            for (Object obj2 : set) {
                if (obj2 instanceof C0374r0) {
                    ((C0374r0) obj2).c(null);
                    c0032v = c0032v5;
                } else {
                    c(obj2, z4);
                    c0032v = c0032v5;
                    Object e6 = ((m.x) c0032v.f311n).e(obj2);
                    if (e6 != null) {
                        if (e6 instanceof C0987A) {
                            C0987A c0987a3 = (C0987A) e6;
                            Object[] objArr9 = c0987a3.f11533b;
                            long[] jArr9 = c0987a3.f11532a;
                            int length3 = jArr9.length - 2;
                            if (length3 >= 0) {
                                while (true) {
                                    long j9 = jArr9[i5];
                                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i22 = 8 - ((~(i5 - length3)) >>> 31);
                                        for (int i23 = 0; i23 < i22; i23++) {
                                            if ((j9 & 255) < 128) {
                                                c((F) objArr9[(i5 << 3) + i23], z4);
                                            }
                                            j9 >>= 8;
                                        }
                                        if (i22 != 8) {
                                            break;
                                        }
                                    }
                                    i5 = i5 != length3 ? i5 + 1 : 0;
                                }
                            }
                        } else {
                            c((F) e6, z4);
                        }
                    }
                }
                c0032v5 = c0032v;
            }
        }
        String str6 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>";
        C0032v c0032v6 = this.f5754t;
        C0987A c0987a4 = this.f5755u;
        if (z4) {
            C0987A c0987a5 = this.f5756v;
            if (c0987a5.h()) {
                m.x xVar = (m.x) c0032v6.f311n;
                long[] jArr10 = xVar.f11630a;
                int length4 = jArr10.length - 2;
                if (length4 >= 0) {
                    int i24 = 0;
                    while (true) {
                        long j10 = jArr10[i24];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i25 = 8 - ((~(i24 - length4)) >>> 31);
                            int i26 = 0;
                            while (i26 < i25) {
                                if ((j10 & 255) < 128) {
                                    int i27 = (i24 << 3) + i26;
                                    Object obj3 = xVar.f11631b[i27];
                                    Object obj4 = xVar.f11632c[i27];
                                    if (obj4 instanceof C0987A) {
                                        C3.l.d(obj4, str6);
                                        C0987A c0987a6 = (C0987A) obj4;
                                        Object[] objArr10 = c0987a6.f11533b;
                                        long[] jArr11 = c0987a6.f11532a;
                                        jArr4 = jArr10;
                                        int length5 = jArr11.length - 2;
                                        str5 = str6;
                                        i10 = length4;
                                        i11 = i24;
                                        if (length5 >= 0) {
                                            int i28 = 0;
                                            while (true) {
                                                long j11 = jArr11[i28];
                                                j5 = j10;
                                                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i29 = 8 - ((~(i28 - length5)) >>> 31);
                                                    int i30 = 0;
                                                    while (i30 < i29) {
                                                        if ((j11 & 255) < 128) {
                                                            jArr6 = jArr11;
                                                            int i31 = (i28 << 3) + i30;
                                                            objArr4 = objArr10;
                                                            C0374r0 c0374r0 = (C0374r0) objArr10[i31];
                                                            if (c0987a5.c(c0374r0) || c0987a4.c(c0374r0)) {
                                                                c0987a6.k(i31);
                                                            }
                                                        } else {
                                                            jArr6 = jArr11;
                                                            objArr4 = objArr10;
                                                        }
                                                        j11 >>= 8;
                                                        i30++;
                                                        jArr11 = jArr6;
                                                        objArr10 = objArr4;
                                                    }
                                                    jArr5 = jArr11;
                                                    objArr3 = objArr10;
                                                    if (i29 != 8) {
                                                        break;
                                                    }
                                                } else {
                                                    jArr5 = jArr11;
                                                    objArr3 = objArr10;
                                                }
                                                if (i28 == length5) {
                                                    break;
                                                }
                                                i28++;
                                                j10 = j5;
                                                jArr11 = jArr5;
                                                objArr10 = objArr3;
                                            }
                                        } else {
                                            j5 = j10;
                                        }
                                        z5 = c0987a6.g();
                                    } else {
                                        str5 = str6;
                                        jArr4 = jArr10;
                                        i10 = length4;
                                        i11 = i24;
                                        j5 = j10;
                                        C3.l.d(obj4, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                        C0374r0 c0374r02 = (C0374r0) obj4;
                                        z5 = c0987a5.c(c0374r02) || c0987a4.c(c0374r02);
                                    }
                                    if (z5) {
                                        xVar.h(i27);
                                    }
                                } else {
                                    str5 = str6;
                                    jArr4 = jArr10;
                                    i10 = length4;
                                    i11 = i24;
                                    j5 = j10;
                                }
                                j10 = j5 >> 8;
                                i26++;
                                length4 = i10;
                                jArr10 = jArr4;
                                str6 = str5;
                                i24 = i11;
                            }
                            str4 = str6;
                            jArr3 = jArr10;
                            int i32 = length4;
                            int i33 = i24;
                            if (i25 != 8) {
                                break;
                            }
                            length4 = i32;
                            i9 = i33;
                        } else {
                            str4 = str6;
                            jArr3 = jArr10;
                            i9 = i24;
                        }
                        if (i9 == length4) {
                            break;
                        }
                        i24 = i9 + 1;
                        jArr10 = jArr3;
                        str6 = str4;
                    }
                }
                c0987a5.b();
                j();
                return;
            }
        }
        String str7 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>";
        if (c0987a4.h()) {
            m.x xVar2 = (m.x) c0032v6.f311n;
            long[] jArr12 = xVar2.f11630a;
            int length6 = jArr12.length - 2;
            if (length6 >= 0) {
                int i34 = 0;
                while (true) {
                    long j12 = jArr12[i34];
                    if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i35 = 8 - ((~(i34 - length6)) >>> 31);
                        int i36 = 0;
                        while (i36 < i35) {
                            if ((j12 & 255) < 128) {
                                int i37 = (i34 << 3) + i36;
                                Object obj5 = xVar2.f11631b[i37];
                                Object obj6 = xVar2.f11632c[i37];
                                if (obj6 instanceof C0987A) {
                                    String str8 = str7;
                                    C3.l.d(obj6, str8);
                                    C0987A c0987a7 = (C0987A) obj6;
                                    Object[] objArr11 = c0987a7.f11533b;
                                    long[] jArr13 = c0987a7.f11532a;
                                    int length7 = jArr13.length - 2;
                                    jArr2 = jArr12;
                                    i6 = i34;
                                    i8 = i36;
                                    if (length7 >= 0) {
                                        int i38 = 0;
                                        while (true) {
                                            long j13 = jArr13[i38];
                                            long[] jArr14 = jArr13;
                                            i7 = i35;
                                            if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int i39 = 8 - ((~(i38 - length7)) >>> 31);
                                                int i40 = 0;
                                                while (i40 < i39) {
                                                    if ((j13 & 255) < 128) {
                                                        str3 = str8;
                                                        int i41 = (i38 << 3) + i40;
                                                        objArr2 = objArr11;
                                                        if (c0987a4.c((C0374r0) objArr11[i41])) {
                                                            c0987a7.k(i41);
                                                        }
                                                    } else {
                                                        str3 = str8;
                                                        objArr2 = objArr11;
                                                    }
                                                    j13 >>= 8;
                                                    i40++;
                                                    str8 = str3;
                                                    objArr11 = objArr2;
                                                }
                                                str2 = str8;
                                                objArr = objArr11;
                                                if (i39 != 8) {
                                                    break;
                                                }
                                            } else {
                                                str2 = str8;
                                                objArr = objArr11;
                                            }
                                            if (i38 == length7) {
                                                break;
                                            }
                                            i38++;
                                            i35 = i7;
                                            jArr13 = jArr14;
                                            str8 = str2;
                                            objArr11 = objArr;
                                        }
                                    } else {
                                        str2 = str8;
                                        i7 = i35;
                                    }
                                    c5 = c0987a7.g();
                                } else {
                                    jArr2 = jArr12;
                                    i6 = i34;
                                    i7 = i35;
                                    str2 = str7;
                                    i8 = i36;
                                    C3.l.d(obj6, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                    c5 = c0987a4.c((C0374r0) obj6);
                                }
                                if (c5) {
                                    xVar2.h(i37);
                                }
                            } else {
                                jArr2 = jArr12;
                                i6 = i34;
                                i7 = i35;
                                str2 = str7;
                                i8 = i36;
                            }
                            j12 >>= 8;
                            i36 = i8 + 1;
                            i34 = i6;
                            jArr12 = jArr2;
                            i35 = i7;
                            str7 = str2;
                        }
                        jArr = jArr12;
                        int i42 = i34;
                        str = str7;
                        if (i35 != 8) {
                            break;
                        } else {
                            i34 = i42;
                        }
                    } else {
                        jArr = jArr12;
                        str = str7;
                    }
                    if (i34 == length6) {
                        break;
                    }
                    i34++;
                    jArr12 = jArr;
                    str7 = str;
                }
            }
            j();
            c0987a4.b();
        }
    }

    public final void f() {
        synchronized (this.f5751q) {
            try {
                g(this.f5758x);
                o();
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.f5752r.f11540n.g()) {
                            m.z zVar = this.f5752r;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!zVar.f11540n.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = zVar.iterator();
                                    while (((J3.l) ((J3.i) it).f3405o).hasNext()) {
                                        z0 z0Var = (z0) ((J3.l) ((J3.i) it).f3405o).next();
                                        ((J3.i) it).remove();
                                        z0Var.b();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                } catch (Exception e5) {
                    b();
                    throw e5;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0208  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(O.C0421a r32) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: N.C0381v.g(O.a):void");
    }

    public final void h() {
        synchronized (this.f5751q) {
            try {
                if (this.f5759y.f6141o.L()) {
                    g(this.f5759y);
                }
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.f5752r.f11540n.g()) {
                            m.z zVar = this.f5752r;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!zVar.f11540n.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = zVar.iterator();
                                    while (((J3.l) ((J3.i) it).f3405o).hasNext()) {
                                        z0 z0Var = (z0) ((J3.l) ((J3.i) it).f3405o).next();
                                        ((J3.i) it).remove();
                                        z0Var.b();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e5) {
                        b();
                        throw e5;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public final void i() {
        synchronized (this.f5751q) {
            try {
                this.f5746F.f5700u = null;
                if (!this.f5752r.f11540n.g()) {
                    m.z zVar = this.f5752r;
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!zVar.f11540n.g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = zVar.iterator();
                            while (((J3.l) ((J3.i) it).f3405o).hasNext()) {
                                z0 z0Var = (z0) ((J3.l) ((J3.i) it).f3405o).next();
                                ((J3.i) it).remove();
                                z0Var.b();
                            }
                            Trace.endSection();
                        } finally {
                        }
                    }
                }
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.f5752r.f11540n.g()) {
                            m.z zVar2 = this.f5752r;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!zVar2.f11540n.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it2 = zVar2.iterator();
                                    while (((J3.l) ((J3.i) it2).f3405o).hasNext()) {
                                        z0 z0Var2 = (z0) ((J3.l) ((J3.i) it2).f3405o).next();
                                        ((J3.i) it2).remove();
                                        z0Var2.b();
                                    }
                                    Trace.endSection();
                                } finally {
                                }
                            }
                        }
                        throw th;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } catch (Exception e5) {
                    b();
                    throw e5;
                }
            }
        }
    }

    public final void j() {
        long[] jArr;
        long[] jArr2;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z4;
        Object[] objArr;
        long[] jArr3;
        Object[] objArr2;
        long[] jArr4;
        C0381v c0381v = this;
        m.x xVar = (m.x) c0381v.f5757w.f311n;
        long[] jArr5 = xVar.f11630a;
        int length = jArr5.length - 2;
        long j5 = 255;
        char c5 = 7;
        long j6 = -9187201950435737472L;
        int i9 = 8;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j7 = jArr5[i10];
                if ((((~j7) << c5) & j7 & j6) != j6) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j7 & j5) < 128) {
                            int i13 = (i10 << 3) + i12;
                            Object obj = xVar.f11631b[i13];
                            Object obj2 = xVar.f11632c[i13];
                            boolean z5 = obj2 instanceof C0987A;
                            C0032v c0032v = c0381v.f5754t;
                            if (z5) {
                                C3.l.d(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
                                C0987A c0987a = (C0987A) obj2;
                                Object[] objArr3 = c0987a.f11533b;
                                long[] jArr6 = c0987a.f11532a;
                                int length2 = jArr6.length - 2;
                                jArr2 = jArr5;
                                i5 = length;
                                if (length2 >= 0) {
                                    int i14 = 0;
                                    while (true) {
                                        long j8 = jArr6[i14];
                                        i6 = i11;
                                        i7 = i12;
                                        if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i15 = 8 - ((~(i14 - length2)) >>> 31);
                                            int i16 = 0;
                                            while (i16 < i15) {
                                                if ((j8 & 255) < 128) {
                                                    jArr4 = jArr6;
                                                    int i17 = (i14 << 3) + i16;
                                                    objArr2 = objArr3;
                                                    if (!((m.x) c0032v.f311n).b((F) objArr3[i17])) {
                                                        c0987a.k(i17);
                                                    }
                                                } else {
                                                    objArr2 = objArr3;
                                                    jArr4 = jArr6;
                                                }
                                                j8 >>= 8;
                                                i16++;
                                                jArr6 = jArr4;
                                                objArr3 = objArr2;
                                            }
                                            objArr = objArr3;
                                            jArr3 = jArr6;
                                            if (i15 != 8) {
                                                break;
                                            }
                                        } else {
                                            objArr = objArr3;
                                            jArr3 = jArr6;
                                        }
                                        if (i14 == length2) {
                                            break;
                                        }
                                        i14++;
                                        i11 = i6;
                                        i12 = i7;
                                        jArr6 = jArr3;
                                        objArr3 = objArr;
                                    }
                                } else {
                                    i6 = i11;
                                    i7 = i12;
                                }
                                z4 = c0987a.g();
                            } else {
                                jArr2 = jArr5;
                                i5 = length;
                                i6 = i11;
                                i7 = i12;
                                C3.l.d(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                z4 = !((m.x) c0032v.f311n).b((F) obj2);
                            }
                            if (z4) {
                                xVar.h(i13);
                            }
                            i8 = 8;
                        } else {
                            jArr2 = jArr5;
                            i5 = length;
                            i6 = i11;
                            i7 = i12;
                            i8 = i9;
                        }
                        j7 >>= i8;
                        i12 = i7 + 1;
                        i9 = i8;
                        jArr5 = jArr2;
                        length = i5;
                        i11 = i6;
                        j5 = 255;
                        c0381v = this;
                    }
                    jArr = jArr5;
                    int i18 = length;
                    if (i11 != i9) {
                        break;
                    } else {
                        length = i18;
                    }
                } else {
                    jArr = jArr5;
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                c0381v = this;
                jArr5 = jArr;
                j5 = 255;
                c5 = 7;
                j6 = -9187201950435737472L;
                i9 = 8;
            }
        }
        C0987A c0987a2 = this.f5756v;
        if (!c0987a2.h()) {
            return;
        }
        Object[] objArr4 = c0987a2.f11533b;
        long[] jArr7 = c0987a2.f11532a;
        int length3 = jArr7.length - 2;
        if (length3 < 0) {
            return;
        }
        int i19 = 0;
        while (true) {
            long j9 = jArr7[i19];
            if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i20 = 8 - ((~(i19 - length3)) >>> 31);
                for (int i21 = 0; i21 < i20; i21++) {
                    if ((j9 & 255) < 128) {
                        int i22 = (i19 << 3) + i21;
                        if (!(((C0374r0) objArr4[i22]).f5718g != null)) {
                            c0987a2.k(i22);
                        }
                    }
                    j9 >>= 8;
                }
                if (i20 != 8) {
                    return;
                }
            }
            if (i19 == length3) {
                return;
            } else {
                i19++;
            }
        }
    }

    public final void k(V.a aVar) {
        try {
            synchronized (this.f5751q) {
                n();
                C0032v c0032v = this.f5741A;
                this.f5741A = new C0032v(20);
                try {
                    u();
                    C0372q c0372q = this.f5746F;
                    if (!c0372q.f5684e.f6141o.K()) {
                        C0346d.y("Expected applyChanges() to have been called");
                        throw null;
                    }
                    c0372q.o(c0032v, aVar);
                } catch (Exception e5) {
                    this.f5741A = c0032v;
                    throw e5;
                }
            }
        } catch (Throwable th) {
            try {
                if (!this.f5752r.f11540n.g()) {
                    m.z zVar = this.f5752r;
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!zVar.f11540n.g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = zVar.iterator();
                            while (((J3.l) ((J3.i) it).f3405o).hasNext()) {
                                z0 z0Var = (z0) ((J3.l) ((J3.i) it).f3405o).next();
                                ((J3.i) it).remove();
                                z0Var.b();
                            }
                            Trace.endSection();
                        } catch (Throwable th2) {
                            Trace.endSection();
                            throw th2;
                        }
                    }
                }
                throw th;
            } catch (Exception e6) {
                b();
                throw e6;
            }
        }
    }

    public final void l(V.a aVar) {
        if (!this.f5747G) {
            this.f5748n.a(this, aVar);
        } else {
            C0346d.b0("The composition is disposed");
            throw null;
        }
    }

    public final void m() {
        synchronized (this.f5751q) {
            try {
                boolean z4 = this.f5753s.f5490o > 0;
                try {
                    if (!z4) {
                        if (!this.f5752r.f11540n.g()) {
                        }
                        ((m.x) this.f5754t.f311n).a();
                        ((m.x) this.f5757w.f311n).a();
                        ((m.x) this.f5741A.f311n).a();
                        this.f5758x.f6141o.I();
                        this.f5759y.f6141o.I();
                        C0372q c0372q = this.f5746F;
                        c0372q.f5669D.f4874n.clear();
                        c0372q.f5697r.clear();
                        c0372q.f5684e.f6141o.I();
                        c0372q.f5700u = null;
                    }
                    C0379u c0379u = new C0379u(this.f5752r);
                    if (z4) {
                        this.f5749o.getClass();
                        G0 g5 = this.f5753s.g();
                        try {
                            C0346d.D(g5, c0379u);
                            g5.e(true);
                            this.f5749o.d();
                            c0379u.e();
                        } catch (Throwable th) {
                            g5.e(false);
                            throw th;
                        }
                    }
                    c0379u.d();
                    Trace.endSection();
                    ((m.x) this.f5754t.f311n).a();
                    ((m.x) this.f5757w.f311n).a();
                    ((m.x) this.f5741A.f311n).a();
                    this.f5758x.f6141o.I();
                    this.f5759y.f6141o.I();
                    C0372q c0372q2 = this.f5746F;
                    c0372q2.f5669D.f4874n.clear();
                    c0372q2.f5697r.clear();
                    c0372q2.f5684e.f6141o.I();
                    c0372q2.f5700u = null;
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
                Trace.beginSection("Compose:deactivate");
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void n() {
        AtomicReference atomicReference = this.f5750p;
        Object obj = C0346d.f5616g;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                C0346d.z("pending composition has not been applied");
                throw null;
            }
            if (andSet instanceof Set) {
                e((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                C0346d.z("corrupt pendingModifications drain: " + atomicReference);
                throw null;
            }
            for (Set set : (Set[]) andSet) {
                e(set, true);
            }
        }
    }

    public final void o() {
        AtomicReference atomicReference = this.f5750p;
        Object andSet = atomicReference.getAndSet(null);
        if (C3.l.a(andSet, C0346d.f5616g)) {
            return;
        }
        if (andSet instanceof Set) {
            e((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                e(set, false);
            }
            return;
        }
        if (andSet == null) {
            C0346d.z("calling recordModificationsOf and applyChanges concurrently is not supported");
            throw null;
        }
        C0346d.z("corrupt pendingModifications drain: " + atomicReference);
        throw null;
    }

    public final void p(ArrayList arrayList) {
        int size = arrayList.size();
        boolean z4 = false;
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                z4 = true;
                break;
            }
            ((Y) ((o3.j) arrayList.get(i5)).f13145n).getClass();
            if (!C3.l.a(null, this)) {
                break;
            } else {
                i5++;
            }
        }
        C0346d.W(z4);
        try {
            C0372q c0372q = this.f5746F;
            c0372q.getClass();
            try {
                c0372q.E(arrayList);
                c0372q.j();
            } catch (Throwable th) {
                c0372q.a();
                throw th;
            }
        } catch (Throwable th2) {
            m.z zVar = this.f5752r;
            try {
                if (!zVar.f11540n.g()) {
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!zVar.f11540n.g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = zVar.iterator();
                            while (((J3.l) ((J3.i) it).f3405o).hasNext()) {
                                z0 z0Var = (z0) ((J3.l) ((J3.i) it).f3405o).next();
                                ((J3.i) it).remove();
                                z0Var.b();
                            }
                            Trace.endSection();
                        } catch (Throwable th3) {
                            Trace.endSection();
                            throw th3;
                        }
                    }
                }
                throw th2;
            } catch (Exception e5) {
                b();
                throw e5;
            }
        }
    }

    public final int q(C0374r0 c0374r0, Object obj) {
        C0381v c0381v;
        int i5 = c0374r0.f5712a;
        if ((i5 & 2) != 0) {
            c0374r0.f5712a = i5 | 4;
        }
        C0344c c0344c = c0374r0.f5714c;
        if (c0344c != null && c0344c.a()) {
            if (!this.f5753s.h(c0344c)) {
                synchronized (this.f5751q) {
                    c0381v = this.f5743C;
                }
                if (c0381v != null) {
                    C0372q c0372q = c0381v.f5746F;
                    if (c0372q.f5670E && c0372q.d0(c0374r0, obj)) {
                        return 4;
                    }
                }
                return 1;
            }
            if (c0374r0.f5715d != null) {
                return s(c0374r0, c0344c, obj);
            }
        }
        return 1;
    }

    public final void r() {
        C0381v c0381v;
        synchronized (this.f5751q) {
            try {
                for (Object obj : this.f5753s.f5491p) {
                    C0374r0 c0374r0 = obj instanceof C0374r0 ? (C0374r0) obj : null;
                    if (c0374r0 != null && (c0381v = c0374r0.f5713b) != null) {
                        c0381v.q(c0374r0, null);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int s(C0374r0 c0374r0, C0344c c0344c, Object obj) {
        C0381v c0381v;
        int i5;
        synchronized (this.f5751q) {
            try {
                C0381v c0381v2 = this.f5743C;
                if (c0381v2 != null) {
                    E0 e02 = this.f5753s;
                    int i6 = this.f5744D;
                    if (!(!e02.f5494s)) {
                        C0346d.y("Writer is active");
                        throw null;
                    }
                    if (i6 < 0 || i6 >= e02.f5490o) {
                        C0346d.y("Invalid group index");
                        throw null;
                    }
                    if (e02.h(c0344c)) {
                        int j5 = C0346d.j(e02.f5489n, i6) + i6;
                        int i7 = c0344c.f5608a;
                        c0381v = (i6 <= i7 && i7 < j5) ? c0381v2 : null;
                    }
                    c0381v2 = null;
                }
                if (c0381v == null) {
                    C0372q c0372q = this.f5746F;
                    if (c0372q.f5670E && c0372q.d0(c0374r0, obj)) {
                        return 4;
                    }
                    u();
                    if (obj == null) {
                        ((m.x) this.f5741A.f311n).i(c0374r0, V.f5594r);
                    } else if (obj instanceof F) {
                        Object e5 = ((m.x) this.f5741A.f311n).e(c0374r0);
                        if (e5 != null) {
                            if (e5 instanceof C0987A) {
                                C0987A c0987a = (C0987A) e5;
                                Object[] objArr = c0987a.f11533b;
                                long[] jArr = c0987a.f11532a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i8 = 0;
                                    loop0: while (true) {
                                        long j6 = jArr[i8];
                                        if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i9 = 8;
                                            int i10 = 8 - ((~(i8 - length)) >>> 31);
                                            int i11 = 0;
                                            while (i11 < i10) {
                                                if ((j6 & 255) >= 128) {
                                                    i5 = i9;
                                                } else {
                                                    if (objArr[(i8 << 3) + i11] == V.f5594r) {
                                                        break loop0;
                                                    }
                                                    i5 = 8;
                                                }
                                                j6 >>= i5;
                                                i11++;
                                                i9 = i5;
                                            }
                                            if (i10 != i9) {
                                                break;
                                            }
                                        }
                                        if (i8 == length) {
                                            break;
                                        }
                                        i8++;
                                    }
                                }
                            } else if (e5 == V.f5594r) {
                            }
                        }
                        this.f5741A.l(c0374r0, obj);
                    } else {
                        ((m.x) this.f5741A.f311n).i(c0374r0, V.f5594r);
                    }
                }
                if (c0381v != null) {
                    return c0381v.s(c0374r0, c0344c, obj);
                }
                this.f5748n.i(this);
                return this.f5746F.f5670E ? 3 : 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void t(Object obj) {
        Object e5 = ((m.x) this.f5754t.f311n).e(obj);
        if (e5 == null) {
            return;
        }
        boolean z4 = e5 instanceof C0987A;
        C0032v c0032v = this.f5760z;
        if (!z4) {
            C0374r0 c0374r0 = (C0374r0) e5;
            if (c0374r0.c(obj) == 4) {
                c0032v.l(obj, c0374r0);
                return;
            }
            return;
        }
        C0987A c0987a = (C0987A) e5;
        Object[] objArr = c0987a.f11533b;
        long[] jArr = c0987a.f11532a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i5 = 0;
        while (true) {
            long j5 = jArr[i5];
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i6 = 8 - ((~(i5 - length)) >>> 31);
                for (int i7 = 0; i7 < i6; i7++) {
                    if ((255 & j5) < 128) {
                        C0374r0 c0374r02 = (C0374r0) objArr[(i5 << 3) + i7];
                        if (c0374r02.c(obj) == 4) {
                            c0032v.l(obj, c0374r02);
                        }
                    }
                    j5 >>= 8;
                }
                if (i6 != 8) {
                    return;
                }
            }
            if (i5 == length) {
                return;
            } else {
                i5++;
            }
        }
    }

    public final void u() {
        if (this.f5745E.f579a) {
            return;
        }
        this.f5748n.getClass();
        C3.l.a(null, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005a, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean v(java.util.Set r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            boolean r2 = r1 instanceof P.f
            A2.v r3 = r0.f5757w
            A2.v r4 = r0.f5754t
            r5 = 0
            r6 = 1
            if (r2 == 0) goto L66
            P.f r1 = (P.f) r1
            m.A r1 = r1.f6378n
            java.lang.Object[] r2 = r1.f11533b
            long[] r1 = r1.f11532a
            int r7 = r1.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto L8b
            r8 = r5
        L1c:
            r9 = r1[r8]
            long r11 = ~r9
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L61
            int r11 = r8 - r7
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = r5
        L36:
            if (r13 >= r11) goto L5f
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.32E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L5b
            int r14 = r8 << 3
            int r14 = r14 + r13
            r14 = r2[r14]
            java.lang.Object r15 = r4.f311n
            m.x r15 = (m.x) r15
            boolean r15 = r15.b(r14)
            if (r15 != 0) goto L5a
            java.lang.Object r15 = r3.f311n
            m.x r15 = (m.x) r15
            boolean r14 = r15.b(r14)
            if (r14 == 0) goto L5b
        L5a:
            return r6
        L5b:
            long r9 = r9 >> r12
            int r13 = r13 + 1
            goto L36
        L5f:
            if (r11 != r12) goto L8b
        L61:
            if (r8 == r7) goto L8b
            int r8 = r8 + 1
            goto L1c
        L66:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L6c:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L8b
            java.lang.Object r2 = r1.next()
            java.lang.Object r7 = r4.f311n
            m.x r7 = (m.x) r7
            boolean r7 = r7.b(r2)
            if (r7 != 0) goto L8a
            java.lang.Object r7 = r3.f311n
            m.x r7 = (m.x) r7
            boolean r2 = r7.b(r2)
            if (r2 == 0) goto L6c
        L8a:
            return r6
        L8b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: N.C0381v.v(java.util.Set):boolean");
    }

    public final boolean w() {
        boolean H;
        synchronized (this.f5751q) {
            try {
                n();
                try {
                    C0032v c0032v = this.f5741A;
                    this.f5741A = new C0032v(20);
                    try {
                        u();
                        H = this.f5746F.H(c0032v);
                        if (!H) {
                            o();
                        }
                    } catch (Exception e5) {
                        this.f5741A = c0032v;
                        throw e5;
                    }
                } catch (Throwable th) {
                    try {
                        if (!this.f5752r.f11540n.g()) {
                            m.z zVar = this.f5752r;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!zVar.f11540n.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = zVar.iterator();
                                    while (((J3.l) ((J3.i) it).f3405o).hasNext()) {
                                        z0 z0Var = (z0) ((J3.l) ((J3.i) it).f3405o).next();
                                        ((J3.i) it).remove();
                                        z0Var.b();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e6) {
                        b();
                        throw e6;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return H;
    }

    public final void x() {
        this.f5742B = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.Set[]] */
    public final void y(P.f fVar) {
        P.f fVar2;
        while (true) {
            Object obj = this.f5750p.get();
            if (obj == null ? true : obj.equals(C0346d.f5616g)) {
                fVar2 = fVar;
            } else if (obj instanceof Set) {
                fVar2 = new Set[]{obj, fVar};
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.f5750p).toString());
                }
                C3.l.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.collections.Set<kotlin.Any>>");
                Set[] setArr = (Set[]) obj;
                C3.l.f(setArr, "<this>");
                int length = setArr.length;
                ?? copyOf = Arrays.copyOf(setArr, length + 1);
                copyOf[length] = fVar;
                fVar2 = copyOf;
            }
            AtomicReference atomicReference = this.f5750p;
            while (!atomicReference.compareAndSet(obj, fVar2)) {
                if (atomicReference.get() != obj) {
                    break;
                }
            }
            if (obj == null) {
                synchronized (this.f5751q) {
                    o();
                }
                return;
            }
            return;
        }
    }

    public final void z(Object obj) {
        C0374r0 A4;
        boolean z4;
        boolean z5;
        int i5;
        int i6;
        C0372q c0372q = this.f5746F;
        if (c0372q.f5705z <= 0 && (A4 = c0372q.A()) != null) {
            boolean z6 = true;
            int i7 = A4.f5712a | 1;
            A4.f5712a = i7;
            if ((i7 & 32) == 0) {
                m.u uVar = A4.f5717f;
                if (uVar == null) {
                    uVar = new m.u();
                    A4.f5717f = uVar;
                }
                int i8 = A4.f5716e;
                int b5 = uVar.b(obj);
                if (b5 < 0) {
                    b5 = ~b5;
                    i6 = -1;
                } else {
                    i6 = uVar.f11618c[b5];
                }
                uVar.f11617b[b5] = obj;
                uVar.f11618c[b5] = i8;
                if (i6 == A4.f5716e) {
                    return;
                }
            }
            if (obj instanceof X.C) {
                ((X.C) obj).i(1);
            }
            this.f5754t.l(obj, A4);
            if (obj instanceof F) {
                F f5 = (F) obj;
                E k5 = f5.k();
                C0032v c0032v = this.f5757w;
                c0032v.C(obj);
                m.u uVar2 = k5.f5486e;
                Object[] objArr = uVar2.f11617b;
                long[] jArr = uVar2.f11616a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i9 = 0;
                    while (true) {
                        long j5 = jArr[i9];
                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i10 = 8;
                            int i11 = 8 - ((~(i9 - length)) >>> 31);
                            int i12 = 0;
                            while (i12 < i11) {
                                if ((j5 & 255) < 128) {
                                    X.B b6 = (X.B) objArr[(i9 << 3) + i12];
                                    if (b6 instanceof X.C) {
                                        z5 = true;
                                        ((X.C) b6).i(1);
                                    } else {
                                        z5 = true;
                                    }
                                    c0032v.l(b6, obj);
                                    i5 = 8;
                                } else {
                                    z5 = z6;
                                    i5 = i10;
                                }
                                j5 >>= i5;
                                i12++;
                                i10 = i5;
                                z6 = z5;
                            }
                            z4 = z6;
                            if (i11 != i10) {
                                break;
                            }
                        } else {
                            z4 = z6;
                        }
                        if (i9 == length) {
                            break;
                        }
                        i9++;
                        z6 = z4;
                    }
                }
                Object obj2 = k5.f5487f;
                m.x xVar = A4.f5718g;
                if (xVar == null) {
                    xVar = new m.x();
                    A4.f5718g = xVar;
                }
                xVar.i(f5, obj2);
            }
        }
    }
}
