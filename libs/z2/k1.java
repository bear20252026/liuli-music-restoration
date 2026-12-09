package z2;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseBooleanArray;
import c3.AbstractC0582K;
import u1.C1527n;

/* loaded from: classes.dex */
public abstract class k1 {

    /* renamed from: a, reason: collision with root package name */
    public static final E.v f18117a = new E.v((Bundle) null);

    public static Object a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }

    public static Object b(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }

    public static void c(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }

    public static void d(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }

    public static boolean e(y1 y1Var, y1 y1Var2) {
        u1.W w4 = y1Var.f18304a;
        int i5 = w4.f15109b;
        u1.W w5 = y1Var2.f18304a;
        return i5 == w5.f15109b && w4.f15112e == w5.f15112e && w4.f15115h == w5.f15115h && w4.f15116i == w5.f15116i;
    }

    public static int f(long j5, long j6) {
        if (j5 == -9223372036854775807L || j6 == -9223372036854775807L) {
            return 0;
        }
        if (j6 == 0) {
            return 100;
        }
        return x1.y.i((int) ((j5 * 100) / j6), 0, 100);
    }

    public static long g(n1 n1Var, long j5, long j6, long j7) {
        boolean equals = n1Var.f18175c.equals(y1.f18293l);
        y1 y1Var = n1Var.f18175c;
        boolean z4 = equals || j6 < y1Var.f18306c;
        if (!n1Var.f18194v) {
            return (z4 || j5 == -9223372036854775807L) ? y1Var.f18304a.f15113f : j5;
        }
        if (!z4 && j5 != -9223372036854775807L) {
            return j5;
        }
        if (j7 == -9223372036854775807L) {
            j7 = SystemClock.elapsedRealtime() - y1Var.f18306c;
        }
        long j8 = y1Var.f18304a.f15113f + (((float) j7) * n1Var.f18179g.f15092a);
        long j9 = y1Var.f18307d;
        return j9 != -9223372036854775807L ? Math.min(j8, j9) : j8;
    }

    public static u1.T h(u1.T t4, u1.T t5) {
        if (t4 == null || t5 == null) {
            return u1.T.f15097b;
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i5 = 0; i5 < t4.e(); i5++) {
            C1527n c1527n = t4.f15099a;
            if (t5.a(c1527n.b(i5))) {
                int b5 = c1527n.b(i5);
                x1.c.i(!false);
                sparseBooleanArray.append(b5, true);
            }
        }
        x1.c.i(!false);
        return new u1.T(new C1527n(sparseBooleanArray));
    }

    public static Pair i(n1 n1Var, l1 l1Var, n1 n1Var2, l1 l1Var2, u1.T t4) {
        boolean z4 = l1Var2.f18121a;
        boolean z5 = l1Var2.f18122b;
        if (z4 && t4.a(17) && !l1Var.f18121a) {
            n1Var2 = n1Var2.l(n1Var.f18182j);
            l1Var2 = new l1(false, z5);
        }
        if (z5 && t4.a(30) && !l1Var.f18122b) {
            n1Var2 = n1Var2.b(n1Var.f18171D);
            l1Var2 = new l1(l1Var2.f18121a, false);
        }
        return new Pair(n1Var2, l1Var2);
    }

    public static void j(u1.X x4, C1914t0 c1914t0) {
        int i5 = c1914t0.f18240b;
        AbstractC0582K abstractC0582K = c1914t0.f18239a;
        if (i5 == -1) {
            if (x4.M0(20)) {
                x4.G0(abstractC0582K);
                return;
            } else {
                if (abstractC0582K.isEmpty()) {
                    return;
                }
                x4.A((u1.G) abstractC0582K.get(0));
                return;
            }
        }
        boolean M02 = x4.M0(20);
        long j5 = c1914t0.f18241c;
        if (M02) {
            x4.m(abstractC0582K, c1914t0.f18240b, j5);
        } else {
            if (abstractC0582K.isEmpty()) {
                return;
            }
            x4.t((u1.G) abstractC0582K.get(0), j5);
        }
    }
}
