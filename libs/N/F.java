package N;

import X.AbstractC0472g;

/* loaded from: classes.dex */
public final class F extends X.C implements U0 {

    /* renamed from: o, reason: collision with root package name */
    public final B3.a f5499o;

    /* renamed from: p, reason: collision with root package name */
    public final L0 f5500p;

    /* renamed from: q, reason: collision with root package name */
    public E f5501q = new E();

    public F(B3.a aVar, L0 l02) {
        this.f5499o = aVar;
        this.f5500p = l02;
    }

    @Override // X.B
    public final X.D a() {
        return this.f5501q;
    }

    @Override // X.B
    public final void e(X.D d5) {
        C3.l.d(d5, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>");
        this.f5501q = (E) d5;
    }

    @Override // N.U0
    public final Object getValue() {
        B3.c f5 = X.n.k().f();
        if (f5 != null) {
            f5.invoke(this);
        }
        AbstractC0472g k5 = X.n.k();
        return j((E) X.n.j(this.f5501q, k5), k5, true, this.f5499o).f5487f;
    }

    /* JADX WARN: Finally extract failed */
    public final E j(E e5, AbstractC0472g abstractC0472g, boolean z4, B3.a aVar) {
        int i5;
        L0 l02;
        int i6;
        E e6 = e5;
        if (e6.c(this, abstractC0472g)) {
            if (z4) {
                P.d E4 = C0346d.E();
                int i7 = E4.f6367p;
                if (i7 > 0) {
                    Object[] objArr = E4.f6365n;
                    int i8 = 0;
                    do {
                        ((C0370p) objArr[i8]).b();
                        i8++;
                    } while (i8 < i7);
                }
                try {
                    m.u uVar = e6.f5486e;
                    B2.C c5 = M0.f5545a;
                    V.b bVar = (V.b) c5.H();
                    if (bVar == null) {
                        bVar = new V.b(0);
                        c5.V(bVar);
                    }
                    int i9 = bVar.f7324a;
                    Object[] objArr2 = uVar.f11617b;
                    int[] iArr = uVar.f11618c;
                    long[] jArr = uVar.f11616a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i10 = 0;
                        while (true) {
                            long j5 = jArr[i10];
                            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i11 = 8;
                                int i12 = 8 - ((~(i10 - length)) >>> 31);
                                int i13 = 0;
                                while (i13 < i12) {
                                    if ((j5 & 255) < 128) {
                                        int i14 = (i10 << 3) + i13;
                                        X.B b5 = (X.B) objArr2[i14];
                                        bVar.f7324a = i9 + iArr[i14];
                                        B3.c f5 = abstractC0472g.f();
                                        if (f5 != null) {
                                            f5.invoke(b5);
                                        }
                                        i6 = 8;
                                    } else {
                                        i6 = i11;
                                    }
                                    j5 >>= i6;
                                    i13++;
                                    i11 = i6;
                                }
                                if (i12 != i11) {
                                    break;
                                }
                            }
                            if (i10 == length) {
                                break;
                            }
                            i10++;
                        }
                    }
                    bVar.f7324a = i9;
                    int i15 = E4.f6367p;
                    if (i15 > 0) {
                        Object[] objArr3 = E4.f6365n;
                        int i16 = 0;
                        do {
                            ((C0370p) objArr3[i16]).a();
                            i16++;
                        } while (i16 < i15);
                    }
                } catch (Throwable th) {
                    int i17 = E4.f6367p;
                    if (i17 > 0) {
                        Object[] objArr4 = E4.f6365n;
                        int i18 = 0;
                        do {
                            ((C0370p) objArr4[i18]).a();
                            i18++;
                        } while (i18 < i17);
                    }
                    throw th;
                }
            }
            return e6;
        }
        m.u uVar2 = new m.u();
        B2.C c6 = M0.f5545a;
        V.b bVar2 = (V.b) c6.H();
        if (bVar2 == null) {
            i5 = 0;
            bVar2 = new V.b(0);
            c6.V(bVar2);
        } else {
            i5 = 0;
        }
        V.b bVar3 = bVar2;
        int i19 = bVar3.f7324a;
        P.d E5 = C0346d.E();
        int i20 = E5.f6367p;
        if (i20 > 0) {
            Object[] objArr5 = E5.f6365n;
            int i21 = i5;
            do {
                ((C0370p) objArr5[i21]).b();
                i21++;
            } while (i21 < i20);
        }
        try {
            bVar3.f7324a = i19 + 1;
            Object e7 = X.t.e(aVar, new C.Y(i19, 2, this, bVar3, uVar2));
            bVar3.f7324a = i19;
            int i22 = E5.f6367p;
            if (i22 > 0) {
                Object[] objArr6 = E5.f6365n;
                do {
                    ((C0370p) objArr6[i5]).a();
                    i5++;
                } while (i5 < i22);
            }
            Object obj = X.n.f7749b;
            synchronized (obj) {
                try {
                    AbstractC0472g k5 = X.n.k();
                    Object obj2 = e6.f5487f;
                    if (obj2 == E.f5483h || (l02 = this.f5500p) == null || !l02.a(e7, obj2)) {
                        E e8 = this.f5501q;
                        synchronized (obj) {
                            X.D m2 = X.n.m(e8, this);
                            m2.a(e8);
                            m2.f7685a = k5.d();
                            e6 = (E) m2;
                            e6.f5486e = uVar2;
                            e6.f5488g = e6.d(this, k5);
                            e6.f5487f = e7;
                        }
                        return e6;
                    }
                    e6.f5486e = uVar2;
                    e6.f5488g = e6.d(this, k5);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            V.b bVar4 = (V.b) M0.f5545a.H();
            if (bVar4 != null && bVar4.f7324a == 0) {
                X.n.k().m();
                synchronized (obj) {
                    AbstractC0472g k6 = X.n.k();
                    e6.f5484c = k6.d();
                    e6.f5485d = k6.h();
                }
            }
            return e6;
        } catch (Throwable th3) {
            int i23 = E5.f6367p;
            if (i23 > 0) {
                Object[] objArr7 = E5.f6365n;
                do {
                    ((C0370p) objArr7[i5]).a();
                    i5++;
                } while (i5 < i23);
            }
            throw th3;
        }
    }

    public final E k() {
        AbstractC0472g k5 = X.n.k();
        return j((E) X.n.j(this.f5501q, k5), k5, false, this.f5499o);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DerivedState(value=");
        E e5 = (E) X.n.i(this.f5501q);
        sb.append(e5.c(this, X.n.k()) ? String.valueOf(e5.f5487f) : "<Not calculated>");
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }
}
