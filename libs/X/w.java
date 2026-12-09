package X;

import A2.C0032v;
import N.C0346d;
import N.C0370p;
import java.util.HashMap;
import m.C0987A;
import y0.f0;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final B3.c f7776a;

    /* renamed from: b, reason: collision with root package name */
    public Object f7777b;

    /* renamed from: c, reason: collision with root package name */
    public m.u f7778c;

    /* renamed from: j, reason: collision with root package name */
    public int f7785j;

    /* renamed from: d, reason: collision with root package name */
    public int f7779d = -1;

    /* renamed from: e, reason: collision with root package name */
    public final C0032v f7780e = new C0032v(20);

    /* renamed from: f, reason: collision with root package name */
    public final m.x f7781f = new m.x();

    /* renamed from: g, reason: collision with root package name */
    public final C0987A f7782g = new C0987A();

    /* renamed from: h, reason: collision with root package name */
    public final P.d f7783h = new P.d(new N.F[16]);

    /* renamed from: i, reason: collision with root package name */
    public final C0370p f7784i = new C0370p(1, this);

    /* renamed from: k, reason: collision with root package name */
    public final C0032v f7786k = new C0032v(20);

    /* renamed from: l, reason: collision with root package name */
    public final HashMap f7787l = new HashMap();

    public w(B3.c cVar) {
        this.f7776a = cVar;
    }

    public final void a(Object obj, B3.c cVar, B3.a aVar) {
        long[] jArr;
        long[] jArr2;
        int i5;
        Object obj2 = this.f7777b;
        m.u uVar = this.f7778c;
        int i6 = this.f7779d;
        this.f7777b = obj;
        this.f7778c = (m.u) this.f7781f.e(obj);
        if (this.f7779d == -1) {
            this.f7779d = n.k().d();
        }
        C0370p c0370p = this.f7784i;
        P.d E4 = C0346d.E();
        try {
            E4.b(c0370p);
            t.e(aVar, cVar);
            E4.n(E4.f6367p - 1);
            Object obj3 = this.f7777b;
            C3.l.c(obj3);
            int i7 = this.f7779d;
            m.u uVar2 = this.f7778c;
            if (uVar2 != null) {
                long[] jArr3 = uVar2.f11616a;
                int length = jArr3.length - 2;
                if (length >= 0) {
                    int i8 = 0;
                    while (true) {
                        long j5 = jArr3[i8];
                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i9 = 8;
                            int i10 = 8 - ((~(i8 - length)) >>> 31);
                            int i11 = 0;
                            while (i11 < i10) {
                                if ((j5 & 255) < 128) {
                                    int i12 = (i8 << 3) + i11;
                                    Object obj4 = uVar2.f11617b[i12];
                                    jArr2 = jArr3;
                                    boolean z4 = uVar2.f11618c[i12] != i7;
                                    if (z4) {
                                        d(obj3, obj4);
                                    }
                                    if (z4) {
                                        uVar2.e(i12);
                                    }
                                    i5 = 8;
                                } else {
                                    jArr2 = jArr3;
                                    i5 = i9;
                                }
                                j5 >>= i5;
                                i11++;
                                i9 = i5;
                                jArr3 = jArr2;
                            }
                            jArr = jArr3;
                            if (i10 != i9) {
                                break;
                            }
                        } else {
                            jArr = jArr3;
                        }
                        if (i8 == length) {
                            break;
                        }
                        i8++;
                        jArr3 = jArr;
                    }
                }
            }
            this.f7777b = obj2;
            this.f7778c = uVar;
            this.f7779d = i6;
        } catch (Throwable th) {
            E4.n(E4.f6367p - 1);
            throw th;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final boolean b(java.util.Set r46) {
        /*
            Method dump skipped, instructions count: 1856
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.w.b(java.util.Set):boolean");
    }

    public final void c(Object obj, int i5, Object obj2, m.u uVar) {
        int i6;
        if (this.f7785j > 0) {
            return;
        }
        int b5 = uVar.b(obj);
        if (b5 < 0) {
            b5 = ~b5;
            i6 = -1;
        } else {
            i6 = uVar.f11618c[b5];
        }
        uVar.f11617b[b5] = obj;
        uVar.f11618c[b5] = i5;
        if ((obj instanceof N.F) && i6 != i5) {
            N.E k5 = ((N.F) obj).k();
            this.f7787l.put(obj, k5.f5487f);
            m.u uVar2 = k5.f5486e;
            C0032v c0032v = this.f7786k;
            c0032v.C(obj);
            Object[] objArr = uVar2.f11617b;
            long[] jArr = uVar2.f11616a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i7 = 0;
                while (true) {
                    long j5 = jArr[i7];
                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i8 = 8 - ((~(i7 - length)) >>> 31);
                        for (int i9 = 0; i9 < i8; i9++) {
                            if ((j5 & 255) < 128) {
                                B b6 = (B) objArr[(i7 << 3) + i9];
                                if (b6 instanceof C) {
                                    ((C) b6).i(2);
                                }
                                c0032v.l(b6, obj);
                            }
                            j5 >>= 8;
                        }
                        if (i8 != 8) {
                            break;
                        }
                    }
                    if (i7 == length) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
        }
        if (i6 == -1) {
            if (obj instanceof C) {
                ((C) obj).i(2);
            }
            this.f7780e.l(obj, obj2);
        }
    }

    public final void d(Object obj, Object obj2) {
        C0032v c0032v = this.f7780e;
        c0032v.B(obj2, obj);
        if (!(obj2 instanceof N.F) || ((m.x) c0032v.f311n).b(obj2)) {
            return;
        }
        this.f7786k.C(obj2);
        this.f7787l.remove(obj2);
    }

    public final void e() {
        long[] jArr;
        int i5;
        long[] jArr2;
        int i6;
        long j5;
        int i7;
        char c5;
        long j6;
        int i8;
        long[] jArr3;
        long[] jArr4;
        m.x xVar = this.f7781f;
        long[] jArr5 = xVar.f11630a;
        int length = jArr5.length - 2;
        if (length < 0) {
            return;
        }
        int i9 = 0;
        while (true) {
            long j7 = jArr5[i9];
            char c6 = 7;
            long j8 = -9187201950435737472L;
            if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i10 = 8;
                int i11 = 8 - ((~(i9 - length)) >>> 31);
                int i12 = 0;
                while (i12 < i11) {
                    if ((j7 & 255) < 128) {
                        int i13 = (i9 << 3) + i12;
                        Object obj = xVar.f11631b[i13];
                        m.u uVar = (m.u) xVar.f11632c[i13];
                        C3.l.d(obj, "null cannot be cast to non-null type androidx.compose.ui.node.OwnerScope");
                        Boolean valueOf = Boolean.valueOf(!((f0) obj).D());
                        if (valueOf.booleanValue()) {
                            Object[] objArr = uVar.f11617b;
                            int[] iArr = uVar.f11618c;
                            long[] jArr6 = uVar.f11616a;
                            int length2 = jArr6.length - 2;
                            jArr2 = jArr5;
                            i6 = i9;
                            j5 = j7;
                            if (length2 >= 0) {
                                int i14 = 0;
                                while (true) {
                                    long j9 = jArr6[i14];
                                    i7 = i11;
                                    c5 = 7;
                                    j6 = -9187201950435737472L;
                                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i15 = 8 - ((~(i14 - length2)) >>> 31);
                                        int i16 = 0;
                                        while (i16 < i15) {
                                            if ((j9 & 255) < 128) {
                                                int i17 = (i14 << 3) + i16;
                                                jArr4 = jArr6;
                                                Object obj2 = objArr[i17];
                                                int i18 = iArr[i17];
                                                d(obj, obj2);
                                            } else {
                                                jArr4 = jArr6;
                                            }
                                            j9 >>= 8;
                                            i16++;
                                            jArr6 = jArr4;
                                        }
                                        jArr3 = jArr6;
                                        if (i15 != 8) {
                                            break;
                                        }
                                    } else {
                                        jArr3 = jArr6;
                                    }
                                    if (i14 == length2) {
                                        break;
                                    }
                                    i14++;
                                    i11 = i7;
                                    jArr6 = jArr3;
                                }
                            } else {
                                i7 = i11;
                                j6 = -9187201950435737472L;
                                c5 = 7;
                            }
                        } else {
                            jArr2 = jArr5;
                            i6 = i9;
                            j5 = j7;
                            i7 = i11;
                            c5 = c6;
                            j6 = j8;
                        }
                        if (valueOf.booleanValue()) {
                            xVar.h(i13);
                        }
                        i8 = 8;
                    } else {
                        jArr2 = jArr5;
                        i6 = i9;
                        j5 = j7;
                        i7 = i11;
                        c5 = c6;
                        j6 = j8;
                        i8 = i10;
                    }
                    j7 = j5 >> i8;
                    i12++;
                    i10 = i8;
                    j8 = j6;
                    c6 = c5;
                    jArr5 = jArr2;
                    i9 = i6;
                    i11 = i7;
                }
                jArr = jArr5;
                int i19 = i9;
                if (i11 != i10) {
                    return;
                } else {
                    i5 = i19;
                }
            } else {
                jArr = jArr5;
                i5 = i9;
            }
            if (i5 == length) {
                return;
            }
            i9 = i5 + 1;
            jArr5 = jArr;
        }
    }
}
