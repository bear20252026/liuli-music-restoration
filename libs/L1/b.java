package L1;

import G.C0188q;
import c3.AbstractC0582K;
import c3.C0573B;
import c3.C0579H;
import c3.C0613q;
import c3.c0;
import c3.f0;
import c3.m0;
import java.util.ArrayList;
import n2.C1146a;

/* loaded from: classes.dex */
public final class b implements a {

    /* renamed from: o, reason: collision with root package name */
    public static final C0573B f4872o;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f4873n = new ArrayList();

    static {
        c0 c0Var = c0.f8845n;
        C0188q c0188q = new C0188q(12);
        c0Var.getClass();
        C0613q c0613q = new C0613q(c0188q, c0Var);
        m0 m0Var = m0.f8894n;
        C0188q c0188q2 = new C0188q(13);
        m0Var.getClass();
        f4872o = new C0573B(c0613q, new C0613q(c0188q2, m0Var));
    }

    @Override // L1.a
    public final AbstractC0582K a(long j5) {
        ArrayList arrayList = this.f4873n;
        if (!arrayList.isEmpty()) {
            if (j5 >= ((C1146a) arrayList.get(0)).f12719b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    C1146a c1146a = (C1146a) arrayList.get(i5);
                    if (j5 >= c1146a.f12719b && j5 < c1146a.f12721d) {
                        arrayList2.add(c1146a);
                    }
                    if (j5 < c1146a.f12719b) {
                        break;
                    }
                }
                f0 r5 = AbstractC0582K.r(f4872o, arrayList2);
                C0579H j6 = AbstractC0582K.j();
                for (int i6 = 0; i6 < r5.size(); i6++) {
                    j6.e(((C1146a) r5.get(i6)).f12718a);
                }
                return j6.h();
            }
        }
        return AbstractC0582K.n();
    }

    @Override // L1.a
    public final long b(long j5) {
        int i5 = 0;
        long j6 = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.f4873n;
            if (i5 >= arrayList.size()) {
                break;
            }
            long j7 = ((C1146a) arrayList.get(i5)).f12719b;
            long j8 = ((C1146a) arrayList.get(i5)).f12721d;
            if (j5 < j7) {
                j6 = j6 == -9223372036854775807L ? j7 : Math.min(j6, j7);
            } else {
                if (j5 < j8) {
                    j6 = j6 == -9223372036854775807L ? j8 : Math.min(j6, j8);
                }
                i5++;
            }
        }
        if (j6 != -9223372036854775807L) {
            return j6;
        }
        return Long.MIN_VALUE;
    }

    @Override // L1.a
    public final long c(long j5) {
        ArrayList arrayList = this.f4873n;
        if (arrayList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j5 < ((C1146a) arrayList.get(0)).f12719b) {
            return -9223372036854775807L;
        }
        long j6 = ((C1146a) arrayList.get(0)).f12719b;
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            long j7 = ((C1146a) arrayList.get(i5)).f12719b;
            long j8 = ((C1146a) arrayList.get(i5)).f12721d;
            if (j8 > j5) {
                if (j7 > j5) {
                    break;
                }
                j6 = Math.max(j6, j7);
            } else {
                j6 = Math.max(j6, j8);
            }
        }
        return j6;
    }

    @Override // L1.a
    public final void clear() {
        this.f4873n.clear();
    }

    @Override // L1.a
    public final boolean d(C1146a c1146a, long j5) {
        long j6 = c1146a.f12719b;
        x1.c.d(j6 != -9223372036854775807L);
        x1.c.d(c1146a.f12720c != -9223372036854775807L);
        boolean z4 = j6 <= j5 && j5 < c1146a.f12721d;
        ArrayList arrayList = this.f4873n;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j6 >= ((C1146a) arrayList.get(size)).f12719b) {
                arrayList.add(size + 1, c1146a);
                return z4;
            }
        }
        arrayList.add(0, c1146a);
        return z4;
    }

    @Override // L1.a
    public final void e(long j5) {
        int i5 = 0;
        while (true) {
            ArrayList arrayList = this.f4873n;
            if (i5 >= arrayList.size()) {
                return;
            }
            long j6 = ((C1146a) arrayList.get(i5)).f12719b;
            if (j5 > j6 && j5 > ((C1146a) arrayList.get(i5)).f12721d) {
                arrayList.remove(i5);
                i5--;
            } else if (j5 < j6) {
                return;
            }
            i5++;
        }
    }
}
