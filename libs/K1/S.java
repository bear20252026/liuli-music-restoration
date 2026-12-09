package K1;

import Q1.C0439k;
import l2.InterfaceC0951f;

/* loaded from: classes.dex */
public final class S implements InterfaceC0951f {

    /* renamed from: n, reason: collision with root package name */
    public long f4439n;

    /* renamed from: o, reason: collision with root package name */
    public long f4440o;

    /* renamed from: p, reason: collision with root package name */
    public Object f4441p;

    /* renamed from: q, reason: collision with root package name */
    public Object f4442q;

    public S(long j5, int i5) {
        x1.c.i(((N1.a) this.f4441p) == null);
        this.f4439n = j5;
        this.f4440o = j5 + i5;
    }

    public static final long a(S s5, long j5, long j6) {
        s5.getClass();
        if (j6 == 0) {
            return j5;
        }
        long j7 = 4;
        return (j5 / j7) + ((j6 / j7) * 3);
    }

    @Override // l2.InterfaceC0951f
    public Q1.C c() {
        x1.c.i(this.f4439n != -1);
        return new Q1.t(0, this.f4439n, (Q1.u) this.f4441p);
    }

    @Override // l2.InterfaceC0951f
    public long h(C0439k c0439k) {
        long j5 = this.f4440o;
        if (j5 < 0) {
            return -1L;
        }
        long j6 = -(j5 + 2);
        this.f4440o = -1L;
        return j6;
    }

    @Override // l2.InterfaceC0951f
    public void j(long j5) {
        long[] jArr = (long[]) ((E.v) this.f4442q).f1834o;
        this.f4440o = jArr[x1.y.e(jArr, j5, true)];
    }

    public S(String str, byte[] bArr, long j5, long j6) {
        this.f4441p = str;
        this.f4442q = bArr;
        this.f4439n = j5;
        this.f4440o = j6;
    }
}
