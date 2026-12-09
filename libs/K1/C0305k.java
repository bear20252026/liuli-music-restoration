package K1;

import c3.AbstractC0582K;
import c3.C0579H;
import java.util.List;

/* renamed from: K1.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0305k implements Y {

    /* renamed from: n, reason: collision with root package name */
    public final c3.f0 f4571n;

    /* renamed from: o, reason: collision with root package name */
    public long f4572o;

    public C0305k(List list, List list2) {
        C0579H j5 = AbstractC0582K.j();
        x1.c.d(list.size() == list2.size());
        for (int i5 = 0; i5 < list.size(); i5++) {
            j5.a(new C0304j((Y) list.get(i5), (List) list2.get(i5)));
        }
        this.f4571n = j5.h();
        this.f4572o = -9223372036854775807L;
    }

    @Override // K1.Y
    public final boolean c() {
        int i5 = 0;
        while (true) {
            c3.f0 f0Var = this.f4571n;
            if (i5 >= f0Var.size()) {
                return false;
            }
            if (((C0304j) f0Var.get(i5)).c()) {
                return true;
            }
            i5++;
        }
    }

    @Override // K1.Y
    public final long f() {
        int i5 = 0;
        long j5 = Long.MAX_VALUE;
        while (true) {
            c3.f0 f0Var = this.f4571n;
            if (i5 >= f0Var.size()) {
                break;
            }
            long f5 = ((C0304j) f0Var.get(i5)).f();
            if (f5 != Long.MIN_VALUE) {
                j5 = Math.min(j5, f5);
            }
            i5++;
        }
        if (j5 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j5;
    }

    @Override // K1.Y
    public final boolean h(D1.X x4) {
        boolean z4;
        boolean z5 = false;
        do {
            long f5 = f();
            if (f5 == Long.MIN_VALUE) {
                break;
            }
            int i5 = 0;
            z4 = false;
            while (true) {
                c3.f0 f0Var = this.f4571n;
                if (i5 >= f0Var.size()) {
                    break;
                }
                long f6 = ((C0304j) f0Var.get(i5)).f();
                boolean z6 = f6 != Long.MIN_VALUE && f6 <= x4.f1474a;
                if (f6 == f5 || z6) {
                    z4 |= ((C0304j) f0Var.get(i5)).h(x4);
                }
                i5++;
            }
            z5 |= z4;
        } while (z4);
        return z5;
    }

    @Override // K1.Y
    public final long l() {
        int i5 = 0;
        long j5 = Long.MAX_VALUE;
        long j6 = Long.MAX_VALUE;
        while (true) {
            c3.f0 f0Var = this.f4571n;
            if (i5 >= f0Var.size()) {
                break;
            }
            C0304j c0304j = (C0304j) f0Var.get(i5);
            long l5 = c0304j.l();
            if ((c0304j.a().contains(1) || c0304j.a().contains(2) || c0304j.a().contains(4)) && l5 != Long.MIN_VALUE) {
                j5 = Math.min(j5, l5);
            }
            if (l5 != Long.MIN_VALUE) {
                j6 = Math.min(j6, l5);
            }
            i5++;
        }
        if (j5 != Long.MAX_VALUE) {
            this.f4572o = j5;
            return j5;
        }
        if (j6 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j7 = this.f4572o;
        return j7 != -9223372036854775807L ? j7 : j6;
    }

    @Override // K1.Y
    public final void p(long j5) {
        int i5 = 0;
        while (true) {
            c3.f0 f0Var = this.f4571n;
            if (i5 >= f0Var.size()) {
                return;
            }
            ((C0304j) f0Var.get(i5)).p(j5);
            i5++;
        }
    }
}
