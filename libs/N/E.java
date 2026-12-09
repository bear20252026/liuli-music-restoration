package N;

import X.AbstractC0472g;
import m.AbstractC0988B;

/* loaded from: classes.dex */
public final class E extends X.D {

    /* renamed from: h, reason: collision with root package name */
    public static final Object f5483h = new Object();

    /* renamed from: c, reason: collision with root package name */
    public int f5484c;

    /* renamed from: d, reason: collision with root package name */
    public int f5485d;

    /* renamed from: e, reason: collision with root package name */
    public m.u f5486e;

    /* renamed from: f, reason: collision with root package name */
    public Object f5487f;

    /* renamed from: g, reason: collision with root package name */
    public int f5488g;

    public E() {
        m.u uVar = AbstractC0988B.f11537a;
        C3.l.d(uVar, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
        this.f5486e = uVar;
        this.f5487f = f5483h;
    }

    @Override // X.D
    public final void a(X.D d5) {
        C3.l.d(d5, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
        E e5 = (E) d5;
        this.f5486e = e5.f5486e;
        this.f5487f = e5.f5487f;
        this.f5488g = e5.f5488g;
    }

    @Override // X.D
    public final X.D b() {
        return new E();
    }

    public final boolean c(F f5, AbstractC0472g abstractC0472g) {
        boolean z4;
        boolean z5;
        Object obj = X.n.f7749b;
        synchronized (obj) {
            z4 = true;
            if (this.f5484c == abstractC0472g.d()) {
                if (this.f5485d == abstractC0472g.h()) {
                    z5 = false;
                }
            }
            z5 = true;
        }
        if (this.f5487f == f5483h || (z5 && this.f5488g != d(f5, abstractC0472g))) {
            z4 = false;
        }
        if (z4 && z5) {
            synchronized (obj) {
                this.f5484c = abstractC0472g.d();
                this.f5485d = abstractC0472g.h();
            }
        }
        return z4;
    }

    public final int d(F f5, AbstractC0472g abstractC0472g) {
        m.u uVar;
        int i5;
        int i6;
        int i7;
        int i8;
        X.D j5;
        synchronized (X.n.f7749b) {
            uVar = this.f5486e;
        }
        char c5 = 7;
        if (uVar.f11620e == 0) {
            return 7;
        }
        P.d E4 = C0346d.E();
        int i9 = E4.f6367p;
        int i10 = 1;
        if (i9 > 0) {
            Object[] objArr = E4.f6365n;
            int i11 = 0;
            do {
                ((C0370p) objArr[i11]).b();
                i11++;
            } while (i11 < i9);
        }
        try {
            Object[] objArr2 = uVar.f11617b;
            int[] iArr = uVar.f11618c;
            long[] jArr = uVar.f11616a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i12 = 7;
                int i13 = 0;
                while (true) {
                    long j6 = jArr[i13];
                    if ((((~j6) << c5) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i14 = 8;
                        int i15 = 8 - ((~(i13 - length)) >>> 31);
                        int i16 = 0;
                        while (i16 < i15) {
                            if ((j6 & 255) < 128) {
                                int i17 = (i13 << 3) + i16;
                                X.B b5 = (X.B) objArr2[i17];
                                if (iArr[i17] == i10) {
                                    if (b5 instanceof F) {
                                        F f6 = (F) b5;
                                        i5 = 0;
                                        try {
                                            j5 = f6.j((E) X.n.j(f6.f5501q, abstractC0472g), abstractC0472g, false, f6.f5499o);
                                        } catch (Throwable th) {
                                            th = th;
                                            int i18 = E4.f6367p;
                                            if (i18 > 0) {
                                                Object[] objArr3 = E4.f6365n;
                                                int i19 = i5;
                                                do {
                                                    ((C0370p) objArr3[i19]).a();
                                                    i19++;
                                                } while (i19 < i18);
                                            }
                                            throw th;
                                        }
                                    } else {
                                        i5 = 0;
                                        j5 = X.n.j(b5.a(), abstractC0472g);
                                    }
                                    i12 = (((i12 * 31) + System.identityHashCode(j5)) * 31) + j5.f7685a;
                                }
                                i8 = 8;
                            } else {
                                i8 = i14;
                            }
                            j6 >>= i8;
                            i16++;
                            i14 = i8;
                            i10 = 1;
                        }
                        i6 = 0;
                        if (i15 != i14) {
                            break;
                        }
                    } else {
                        i6 = 0;
                    }
                    if (i13 == length) {
                        break;
                    }
                    i13++;
                    c5 = 7;
                    i10 = 1;
                }
                i7 = i12;
            } else {
                i6 = 0;
                i7 = 7;
            }
            int i20 = E4.f6367p;
            if (i20 <= 0) {
                return i7;
            }
            Object[] objArr4 = E4.f6365n;
            int i21 = i6;
            do {
                ((C0370p) objArr4[i21]).a();
                i21++;
            } while (i21 < i20);
            return i7;
        } catch (Throwable th2) {
            th = th2;
            i5 = 0;
        }
    }
}
