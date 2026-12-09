package Q3;

import N3.C0400e;
import N3.C0403h;
import R3.AbstractC0462b;
import R3.AbstractC0463c;
import R3.AbstractC0464d;
import java.util.Arrays;
import s3.InterfaceC1488d;
import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public class F extends AbstractC0462b implements y, InterfaceC0444e, R3.v {

    /* renamed from: r, reason: collision with root package name */
    public final int f6770r;

    /* renamed from: s, reason: collision with root package name */
    public final int f6771s;

    /* renamed from: t, reason: collision with root package name */
    public final P3.a f6772t;

    /* renamed from: u, reason: collision with root package name */
    public Object[] f6773u;

    /* renamed from: v, reason: collision with root package name */
    public long f6774v;

    /* renamed from: w, reason: collision with root package name */
    public long f6775w;

    /* renamed from: x, reason: collision with root package name */
    public int f6776x;

    /* renamed from: y, reason: collision with root package name */
    public int f6777y;

    public F(int i5, int i6, P3.a aVar) {
        this.f6770r = i5;
        this.f6771s = i6;
        this.f6772t = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0081 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:14:0x0031, B:18:0x0079, B:20:0x0081, B:28:0x0094, B:31:0x009b, B:32:0x009f, B:34:0x00a0, B:40:0x004b), top: B:7:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Type inference failed for: r5v1, types: [R3.b] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [Q3.F] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [Q3.f] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2, types: [R3.d] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [Q3.G] */
    /* JADX WARN: Type inference failed for: r9v8, types: [Q3.G] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00ae -> B:15:0x0034). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m(Q3.F r8, Q3.InterfaceC0445f r9, s3.InterfaceC1488d r10) {
        /*
            boolean r0 = r10 instanceof Q3.E
            if (r0 == 0) goto L13
            r0 = r10
            Q3.E r0 = (Q3.E) r0
            int r1 = r0.f6769t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6769t = r1
            goto L18
        L13:
            Q3.E r0 = new Q3.E
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f6767r
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f6769t
            r3 = 3
            r4 = 2
            if (r2 == 0) goto L5e
            r8 = 1
            if (r2 == r8) goto L4f
            if (r2 == r4) goto L43
            if (r2 != r3) goto L3b
            N3.Y r8 = r0.f6766q
            Q3.G r9 = r0.f6765p
            Q3.f r2 = r0.f6764o
            Q3.F r5 = r0.f6763n
            e3.d.a0(r10)     // Catch: java.lang.Throwable -> L38
        L34:
            r10 = r2
            r2 = r8
            r8 = r5
            goto L76
        L38:
            r8 = move-exception
            goto Lb4
        L3b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L43:
            N3.Y r8 = r0.f6766q
            Q3.G r9 = r0.f6765p
            Q3.f r2 = r0.f6764o
            Q3.F r5 = r0.f6763n
            e3.d.a0(r10)     // Catch: java.lang.Throwable -> L38
            goto L79
        L4f:
            Q3.G r9 = r0.f6765p
            Q3.f r8 = r0.f6764o
            Q3.F r2 = r0.f6763n
            e3.d.a0(r10)     // Catch: java.lang.Throwable -> L5b
            r10 = r8
            r8 = r2
            goto L6a
        L5b:
            r8 = move-exception
            r5 = r2
            goto Lb4
        L5e:
            e3.d.a0(r10)
            R3.d r10 = r8.c()
            Q3.G r10 = (Q3.G) r10
            r7 = r10
            r10 = r9
            r9 = r7
        L6a:
            s3.i r2 = r0.getContext()     // Catch: java.lang.Throwable -> Lb1
            N3.t r5 = N3.C0414t.f6098o     // Catch: java.lang.Throwable -> Lb1
            s3.g r2 = r2.i(r5)     // Catch: java.lang.Throwable -> Lb1
            N3.Y r2 = (N3.Y) r2     // Catch: java.lang.Throwable -> Lb1
        L76:
            r5 = r8
            r8 = r2
            r2 = r10
        L79:
            java.lang.Object r10 = r5.u(r9)     // Catch: java.lang.Throwable -> L38
            Q1.n r6 = Q3.AbstractC0448i.f6835c     // Catch: java.lang.Throwable -> L38
            if (r10 != r6) goto L92
            r0.f6763n = r5     // Catch: java.lang.Throwable -> L38
            r0.f6764o = r2     // Catch: java.lang.Throwable -> L38
            r0.f6765p = r9     // Catch: java.lang.Throwable -> L38
            r0.f6766q = r8     // Catch: java.lang.Throwable -> L38
            r0.f6769t = r4     // Catch: java.lang.Throwable -> L38
            java.lang.Object r10 = r5.k(r9, r0)     // Catch: java.lang.Throwable -> L38
            if (r10 != r1) goto L79
            return
        L92:
            if (r8 == 0) goto La0
            boolean r6 = r8.b()     // Catch: java.lang.Throwable -> L38
            if (r6 == 0) goto L9b
            goto La0
        L9b:
            java.util.concurrent.CancellationException r8 = r8.C()     // Catch: java.lang.Throwable -> L38
            throw r8     // Catch: java.lang.Throwable -> L38
        La0:
            r0.f6763n = r5     // Catch: java.lang.Throwable -> L38
            r0.f6764o = r2     // Catch: java.lang.Throwable -> L38
            r0.f6765p = r9     // Catch: java.lang.Throwable -> L38
            r0.f6766q = r8     // Catch: java.lang.Throwable -> L38
            r0.f6769t = r3     // Catch: java.lang.Throwable -> L38
            java.lang.Object r10 = r2.g(r10, r0)     // Catch: java.lang.Throwable -> L38
            if (r10 != r1) goto L34
            return
        Lb1:
            r10 = move-exception
            r5 = r8
            r8 = r10
        Lb4:
            r5.i(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Q3.F.m(Q3.F, Q3.f, s3.d):void");
    }

    @Override // Q3.InterfaceC0444e
    public final Object a(InterfaceC0445f interfaceC0445f, InterfaceC1488d interfaceC1488d) {
        m(this, interfaceC0445f, interfaceC1488d);
        return t3.a.f14864n;
    }

    @Override // R3.v
    public final InterfaceC0444e b(InterfaceC1493i interfaceC1493i, int i5, P3.a aVar) {
        return AbstractC0448i.j(this, interfaceC1493i, i5, aVar);
    }

    @Override // Q3.y
    public final void d() {
        synchronized (this) {
            v(q() + this.f6776x, this.f6775w, q() + this.f6776x, q() + this.f6776x + this.f6777y);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [R3.d, java.lang.Object, Q3.G] */
    @Override // R3.AbstractC0462b
    public final AbstractC0464d e() {
        ?? obj = new Object();
        obj.f6778a = -1L;
        return obj;
    }

    @Override // Q3.y
    public final boolean f(Object obj) {
        int i5;
        boolean z4;
        InterfaceC1488d[] interfaceC1488dArr = AbstractC0463c.f6958a;
        synchronized (this) {
            if (s(obj)) {
                interfaceC1488dArr = p(interfaceC1488dArr);
                z4 = true;
            } else {
                z4 = false;
            }
        }
        for (InterfaceC1488d interfaceC1488d : interfaceC1488dArr) {
            if (interfaceC1488d != null) {
                interfaceC1488d.resumeWith(o3.z.f13166a);
            }
        }
        return z4;
    }

    @Override // Q3.InterfaceC0445f
    public final Object g(Object obj, InterfaceC1488d interfaceC1488d) {
        InterfaceC1488d[] interfaceC1488dArr;
        D d5;
        if (f(obj)) {
            return o3.z.f13166a;
        }
        C0403h c0403h = new C0403h(1, e4.l.F(interfaceC1488d));
        c0403h.t();
        InterfaceC1488d[] interfaceC1488dArr2 = AbstractC0463c.f6958a;
        synchronized (this) {
            try {
                if (s(obj)) {
                    c0403h.resumeWith(o3.z.f13166a);
                    interfaceC1488dArr = p(interfaceC1488dArr2);
                    d5 = null;
                } else {
                    D d6 = new D(this, this.f6776x + this.f6777y + q(), obj, c0403h);
                    o(d6);
                    this.f6777y++;
                    if (this.f6771s == 0) {
                        interfaceC1488dArr2 = p(interfaceC1488dArr2);
                    }
                    interfaceC1488dArr = interfaceC1488dArr2;
                    d5 = d6;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (d5 != null) {
            c0403h.x(new C0400e(1, d5));
        }
        for (InterfaceC1488d interfaceC1488d2 : interfaceC1488dArr) {
            if (interfaceC1488d2 != null) {
                interfaceC1488d2.resumeWith(o3.z.f13166a);
            }
        }
        Object s5 = c0403h.s();
        t3.a aVar = t3.a.f14864n;
        if (s5 != aVar) {
            s5 = o3.z.f13166a;
        }
        return s5 == aVar ? s5 : o3.z.f13166a;
    }

    @Override // R3.AbstractC0462b
    public final AbstractC0464d[] h() {
        return new G[2];
    }

    public final Object k(G g5, E e5) {
        C0403h c0403h = new C0403h(1, e4.l.F(e5));
        c0403h.t();
        synchronized (this) {
            if (t(g5) < 0) {
                g5.f6779b = c0403h;
            } else {
                c0403h.resumeWith(o3.z.f13166a);
            }
        }
        Object s5 = c0403h.s();
        return s5 == t3.a.f14864n ? s5 : o3.z.f13166a;
    }

    public final void l() {
        if (this.f6771s != 0 || this.f6777y > 1) {
            Object[] objArr = this.f6773u;
            C3.l.c(objArr);
            while (this.f6777y > 0) {
                long q5 = q();
                int i5 = this.f6776x;
                int i6 = this.f6777y;
                if (objArr[((int) ((q5 + (i5 + i6)) - 1)) & (objArr.length - 1)] != AbstractC0448i.f6835c) {
                    return;
                }
                this.f6777y = i6 - 1;
                AbstractC0448i.d(objArr, q() + this.f6776x + this.f6777y, null);
            }
        }
    }

    public final void n() {
        AbstractC0464d[] abstractC0464dArr;
        Object[] objArr = this.f6773u;
        C3.l.c(objArr);
        AbstractC0448i.d(objArr, q(), null);
        this.f6776x--;
        long q5 = q() + 1;
        if (this.f6774v < q5) {
            this.f6774v = q5;
        }
        if (this.f6775w < q5) {
            if (this.f6955o != 0 && (abstractC0464dArr = this.f6954n) != null) {
                for (AbstractC0464d abstractC0464d : abstractC0464dArr) {
                    if (abstractC0464d != null) {
                        G g5 = (G) abstractC0464d;
                        long j5 = g5.f6778a;
                        if (j5 >= 0 && j5 < q5) {
                            g5.f6778a = q5;
                        }
                    }
                }
            }
            this.f6775w = q5;
        }
    }

    public final void o(Object obj) {
        int i5 = this.f6776x + this.f6777y;
        Object[] objArr = this.f6773u;
        if (objArr == null) {
            objArr = r(null, 0, 2);
        } else if (i5 >= objArr.length) {
            objArr = r(objArr, i5, objArr.length * 2);
        }
        AbstractC0448i.d(objArr, q() + i5, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object[], java.lang.Object] */
    public final InterfaceC1488d[] p(InterfaceC1488d[] interfaceC1488dArr) {
        AbstractC0464d[] abstractC0464dArr;
        G g5;
        C0403h c0403h;
        int length = interfaceC1488dArr.length;
        if (this.f6955o != 0 && (abstractC0464dArr = this.f6954n) != null) {
            int length2 = abstractC0464dArr.length;
            int i5 = 0;
            interfaceC1488dArr = interfaceC1488dArr;
            while (i5 < length2) {
                AbstractC0464d abstractC0464d = abstractC0464dArr[i5];
                if (abstractC0464d != null && (c0403h = (g5 = (G) abstractC0464d).f6779b) != null && t(g5) >= 0) {
                    int length3 = interfaceC1488dArr.length;
                    interfaceC1488dArr = interfaceC1488dArr;
                    if (length >= length3) {
                        ?? copyOf = Arrays.copyOf(interfaceC1488dArr, Math.max(2, interfaceC1488dArr.length * 2));
                        C3.l.e(copyOf, "copyOf(...)");
                        interfaceC1488dArr = copyOf;
                    }
                    interfaceC1488dArr[length] = c0403h;
                    g5.f6779b = null;
                    length++;
                }
                i5++;
                interfaceC1488dArr = interfaceC1488dArr;
            }
        }
        return interfaceC1488dArr;
    }

    public final long q() {
        return Math.min(this.f6775w, this.f6774v);
    }

    public final Object[] r(Object[] objArr, int i5, int i6) {
        if (i6 <= 0) {
            throw new IllegalStateException("Buffer size overflow".toString());
        }
        Object[] objArr2 = new Object[i6];
        this.f6773u = objArr2;
        if (objArr == null) {
            return objArr2;
        }
        long q5 = q();
        for (int i7 = 0; i7 < i5; i7++) {
            long j5 = i7 + q5;
            AbstractC0448i.d(objArr2, j5, objArr[((int) j5) & (objArr.length - 1)]);
        }
        return objArr2;
    }

    public final boolean s(Object obj) {
        int i5 = this.f6955o;
        int i6 = this.f6770r;
        if (i5 == 0) {
            if (i6 != 0) {
                o(obj);
                int i7 = this.f6776x + 1;
                this.f6776x = i7;
                if (i7 > i6) {
                    n();
                }
                this.f6775w = q() + this.f6776x;
            }
            return true;
        }
        int i8 = this.f6776x;
        int i9 = this.f6771s;
        if (i8 >= i9 && this.f6775w <= this.f6774v) {
            int ordinal = this.f6772t.ordinal();
            if (ordinal == 0) {
                return false;
            }
            if (ordinal != 1) {
                if (ordinal == 2) {
                    return true;
                }
                throw new RuntimeException();
            }
        }
        o(obj);
        int i10 = this.f6776x + 1;
        this.f6776x = i10;
        if (i10 > i9) {
            n();
        }
        long q5 = q() + this.f6776x;
        long j5 = this.f6774v;
        if (((int) (q5 - j5)) > i6) {
            v(j5 + 1, this.f6775w, q() + this.f6776x, q() + this.f6776x + this.f6777y);
        }
        return true;
    }

    public final long t(G g5) {
        long j5 = g5.f6778a;
        if (j5 < q() + this.f6776x) {
            return j5;
        }
        if (this.f6771s <= 0 && j5 <= q() && this.f6777y != 0) {
            return j5;
        }
        return -1L;
    }

    public final Object u(G g5) {
        Object obj;
        InterfaceC1488d[] interfaceC1488dArr = AbstractC0463c.f6958a;
        synchronized (this) {
            try {
                long t4 = t(g5);
                if (t4 < 0) {
                    obj = AbstractC0448i.f6835c;
                } else {
                    long j5 = g5.f6778a;
                    Object[] objArr = this.f6773u;
                    C3.l.c(objArr);
                    Object obj2 = objArr[((int) t4) & (objArr.length - 1)];
                    if (obj2 instanceof D) {
                        obj2 = ((D) obj2).f6761p;
                    }
                    g5.f6778a = t4 + 1;
                    Object obj3 = obj2;
                    interfaceC1488dArr = w(j5);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (InterfaceC1488d interfaceC1488d : interfaceC1488dArr) {
            if (interfaceC1488d != null) {
                interfaceC1488d.resumeWith(o3.z.f13166a);
            }
        }
        return obj;
    }

    public final void v(long j5, long j6, long j7, long j8) {
        long min = Math.min(j6, j5);
        for (long q5 = q(); q5 < min; q5++) {
            Object[] objArr = this.f6773u;
            C3.l.c(objArr);
            AbstractC0448i.d(objArr, q5, null);
        }
        this.f6774v = j5;
        this.f6775w = j6;
        this.f6776x = (int) (j7 - min);
        this.f6777y = (int) (j8 - j7);
    }

    public final InterfaceC1488d[] w(long j5) {
        long j6;
        long j7;
        InterfaceC1488d[] interfaceC1488dArr;
        long j8;
        AbstractC0464d[] abstractC0464dArr;
        long j9 = this.f6775w;
        InterfaceC1488d[] interfaceC1488dArr2 = AbstractC0463c.f6958a;
        if (j5 > j9) {
            return interfaceC1488dArr2;
        }
        long q5 = q();
        long j10 = this.f6776x + q5;
        int i5 = this.f6771s;
        if (i5 == 0 && this.f6777y > 0) {
            j10++;
        }
        if (this.f6955o != 0 && (abstractC0464dArr = this.f6954n) != null) {
            for (AbstractC0464d abstractC0464d : abstractC0464dArr) {
                if (abstractC0464d != null) {
                    long j11 = ((G) abstractC0464d).f6778a;
                    if (j11 >= 0 && j11 < j10) {
                        j10 = j11;
                    }
                }
            }
        }
        if (j10 <= this.f6775w) {
            return interfaceC1488dArr2;
        }
        long q6 = q() + this.f6776x;
        int min = this.f6955o > 0 ? Math.min(this.f6777y, i5 - ((int) (q6 - j10))) : this.f6777y;
        long j12 = this.f6777y + q6;
        Q1.n nVar = AbstractC0448i.f6835c;
        if (min > 0) {
            InterfaceC1488d[] interfaceC1488dArr3 = new InterfaceC1488d[min];
            Object[] objArr = this.f6773u;
            C3.l.c(objArr);
            long j13 = q6;
            int i6 = 0;
            while (true) {
                if (q6 >= j12) {
                    j6 = j10;
                    j7 = j12;
                    break;
                }
                j6 = j10;
                Object obj = objArr[((int) q6) & (objArr.length - 1)];
                if (obj != nVar) {
                    C3.l.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    D d5 = (D) obj;
                    int i7 = i6 + 1;
                    j7 = j12;
                    interfaceC1488dArr3[i6] = d5.f6762q;
                    AbstractC0448i.d(objArr, q6, nVar);
                    AbstractC0448i.d(objArr, j13, d5.f6761p);
                    j8 = 1;
                    j13++;
                    if (i7 >= min) {
                        break;
                    }
                    i6 = i7;
                } else {
                    j7 = j12;
                    j8 = 1;
                }
                q6 += j8;
                j10 = j6;
                j12 = j7;
            }
            interfaceC1488dArr = interfaceC1488dArr3;
            q6 = j13;
        } else {
            j6 = j10;
            j7 = j12;
            interfaceC1488dArr = interfaceC1488dArr2;
        }
        int i8 = (int) (q6 - q5);
        long j14 = this.f6955o == 0 ? q6 : j6;
        long max = Math.max(this.f6774v, q6 - Math.min(this.f6770r, i8));
        if (i5 == 0 && max < j7) {
            Object[] objArr2 = this.f6773u;
            C3.l.c(objArr2);
            if (C3.l.a(objArr2[((int) max) & (objArr2.length - 1)], nVar)) {
                q6++;
                max++;
            }
        }
        v(max, j14, q6, j7);
        l();
        return (interfaceC1488dArr.length == 0) ^ true ? p(interfaceC1488dArr) : interfaceC1488dArr;
    }
}
