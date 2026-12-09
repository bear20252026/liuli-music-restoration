package l2;

import Q1.C0439k;
import java.io.EOFException;
import u1.N;
import x1.r;

/* renamed from: l2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0950e {

    /* renamed from: a, reason: collision with root package name */
    public int f11044a;

    /* renamed from: b, reason: collision with root package name */
    public long f11045b;

    /* renamed from: c, reason: collision with root package name */
    public int f11046c;

    /* renamed from: d, reason: collision with root package name */
    public int f11047d;

    /* renamed from: e, reason: collision with root package name */
    public int f11048e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f11049f = new int[255];

    /* renamed from: g, reason: collision with root package name */
    public final r f11050g = new r(255);

    public final boolean a(C0439k c0439k, boolean z4) {
        boolean z5;
        boolean z6;
        this.f11044a = 0;
        this.f11045b = 0L;
        this.f11046c = 0;
        this.f11047d = 0;
        this.f11048e = 0;
        r rVar = this.f11050g;
        rVar.D(27);
        try {
            z5 = c0439k.i(rVar.f16706a, 0, 27, z4);
        } catch (EOFException e5) {
            if (!z4) {
                throw e5;
            }
            z5 = false;
        }
        if (!z5 || rVar.w() != 1332176723) {
            return false;
        }
        if (rVar.u() != 0) {
            if (z4) {
                return false;
            }
            throw N.b("unsupported bit stream revision");
        }
        this.f11044a = rVar.u();
        this.f11045b = rVar.j();
        rVar.l();
        rVar.l();
        rVar.l();
        int u4 = rVar.u();
        this.f11046c = u4;
        this.f11047d = u4 + 27;
        rVar.D(u4);
        try {
            z6 = c0439k.i(rVar.f16706a, 0, this.f11046c, z4);
        } catch (EOFException e6) {
            if (!z4) {
                throw e6;
            }
            z6 = false;
        }
        if (!z6) {
            return false;
        }
        for (int i5 = 0; i5 < this.f11046c; i5++) {
            int u5 = rVar.u();
            this.f11049f[i5] = u5;
            this.f11048e += u5;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0046, code lost:
    
        if (r11 == (-1)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004c, code lost:
    
        if (r10.f6622q >= r11) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0056, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (r10.s(1) == (-1)) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b(Q1.C0439k r10, long r11) {
        /*
            r9 = this;
            long r0 = r10.f6622q
            long r2 = r10.j()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            r2 = 1
            if (r0 != 0) goto Le
            r0 = r2
            goto Lf
        Le:
            r0 = r1
        Lf:
            x1.c.d(r0)
            x1.r r0 = r9.f11050g
            r3 = 4
            r0.D(r3)
        L18:
            r4 = -1
            int r4 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r4 == 0) goto L27
            long r5 = r10.f6622q
            r7 = 4
            long r5 = r5 + r7
            int r5 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r5 >= 0) goto L46
        L27:
            byte[] r5 = r0.f16706a
            boolean r5 = r10.i(r5, r1, r3, r2)     // Catch: java.io.EOFException -> L2e
            goto L2f
        L2e:
            r5 = r1
        L2f:
            if (r5 == 0) goto L46
            r0.G(r1)
            long r4 = r0.w()
            r6 = 1332176723(0x4f676753, double:6.58182753E-315)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L42
            r10.f6624s = r1
            return r2
        L42:
            r10.f(r2)
            goto L18
        L46:
            if (r4 == 0) goto L4e
            long r5 = r10.f6622q
            int r0 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r0 >= 0) goto L56
        L4e:
            int r0 = r10.s(r2)
            r3 = -1
            if (r0 == r3) goto L56
            goto L46
        L56:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: l2.C0950e.b(Q1.k, long):boolean");
    }
}
