package E1;

import A1.C0008i;
import K1.A;
import java.util.HashMap;
import java.util.Random;
import u1.d0;
import u1.f0;
import u1.g0;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: h, reason: collision with root package name */
    public static final C0008i f1937h = new C0008i(2);

    /* renamed from: i, reason: collision with root package name */
    public static final Random f1938i = new Random();

    /* renamed from: d, reason: collision with root package name */
    public j f1942d;

    /* renamed from: f, reason: collision with root package name */
    public String f1944f;

    /* renamed from: a, reason: collision with root package name */
    public final f0 f1939a = new f0();

    /* renamed from: b, reason: collision with root package name */
    public final d0 f1940b = new d0();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f1941c = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public g0 f1943e = g0.f15224a;

    /* renamed from: g, reason: collision with root package name */
    public long f1945g = -1;

    public final void a(g gVar) {
        long j5 = gVar.f1932c;
        if (j5 != -1) {
            this.f1945g = j5;
        }
        this.f1944f = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0041, code lost:
    
        if (r13 != (-1)) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0097 A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final E1.g b(int r16, K1.A r17) {
        /*
            r15 = this;
            r0 = r15
            r1 = r16
            r2 = r17
            java.util.HashMap r3 = r0.f1941c
            java.util.Collection r4 = r3.values()
            java.util.Iterator r4 = r4.iterator()
            r5 = 0
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L15:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto L9b
            java.lang.Object r8 = r4.next()
            E1.g r8 = (E1.g) r8
            long r9 = r8.f1932c
            r11 = -1
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 != 0) goto L51
            int r9 = r8.f1931b
            if (r1 != r9) goto L51
            if (r2 == 0) goto L51
            E1.h r9 = r8.f1936g
            java.util.HashMap r10 = r9.f1941c
            java.lang.String r13 = r9.f1944f
            java.lang.Object r10 = r10.get(r13)
            E1.g r10 = (E1.g) r10
            if (r10 == 0) goto L44
            long r13 = r10.f1932c
            int r10 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r10 == 0) goto L44
            goto L49
        L44:
            long r9 = r9.f1945g
            r13 = 1
            long r13 = r13 + r9
        L49:
            long r9 = r2.f4335d
            int r13 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r13 < 0) goto L51
            r8.f1932c = r9
        L51:
            K1.A r9 = r8.f1933d
            if (r2 != 0) goto L5a
            int r10 = r8.f1931b
            if (r1 != r10) goto L15
            goto L7d
        L5a:
            long r13 = r2.f4335d
            if (r9 != 0) goto L6b
            boolean r10 = r17.b()
            if (r10 != 0) goto L15
            long r11 = r8.f1932c
            int r10 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r10 != 0) goto L15
            goto L7d
        L6b:
            long r10 = r9.f4335d
            int r10 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            if (r10 != 0) goto L15
            int r10 = r2.f4333b
            int r11 = r9.f4333b
            if (r10 != r11) goto L15
            int r10 = r2.f4334c
            int r11 = r9.f4334c
            if (r10 != r11) goto L15
        L7d:
            long r10 = r8.f1932c
            r12 = -1
            int r12 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r12 == 0) goto L97
            int r12 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r12 >= 0) goto L8a
            goto L97
        L8a:
            if (r12 != 0) goto L15
            int r10 = x1.y.f16720a
            K1.A r10 = r5.f1933d
            if (r10 == 0) goto L15
            if (r9 == 0) goto L15
            r5 = r8
            goto L15
        L97:
            r5 = r8
            r6 = r10
            goto L15
        L9b:
            if (r5 != 0) goto Lad
            A1.i r4 = E1.h.f1937h
            java.lang.Object r4 = r4.get()
            java.lang.String r4 = (java.lang.String) r4
            E1.g r5 = new E1.g
            r5.<init>(r15, r4, r1, r2)
            r3.put(r4, r5)
        Lad:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: E1.h.b(int, K1.A):E1.g");
    }

    public final synchronized String c(g0 g0Var, A a5) {
        return b(g0Var.h(a5.f4332a, this.f1940b).f15169c, a5).f1930a;
    }

    public final void d(a aVar) {
        A a5;
        boolean q5 = aVar.f1904b.q();
        HashMap hashMap = this.f1941c;
        if (q5) {
            String str = this.f1944f;
            if (str != null) {
                g gVar = (g) hashMap.get(str);
                gVar.getClass();
                a(gVar);
                return;
            }
            return;
        }
        g gVar2 = (g) hashMap.get(this.f1944f);
        int i5 = aVar.f1905c;
        A a6 = aVar.f1906d;
        this.f1944f = b(i5, a6).f1930a;
        e(aVar);
        if (a6 == null || !a6.b()) {
            return;
        }
        long j5 = a6.f4335d;
        if (gVar2 != null && gVar2.f1932c == j5 && (a5 = gVar2.f1933d) != null && a5.f4333b == a6.f4333b && a5.f4334c == a6.f4334c) {
            return;
        }
        b(i5, new A(j5, a6.f4332a));
        this.f1942d.getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0034 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036 A[Catch: all -> 0x0050, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:8:0x0010, B:10:0x0014, B:12:0x0024, B:19:0x0036, B:21:0x0042, B:23:0x0048, B:27:0x002b, B:29:0x0053, B:31:0x005f, B:32:0x0063, B:34:0x0068, B:36:0x006e, B:38:0x0085, B:39:0x00b3, B:41:0x00b7, B:42:0x00be, B:44:0x00c8, B:46:0x00cc, B:48:0x00d9, B:51:0x00e0), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void e(E1.a r10) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: E1.h.e(E1.a):void");
    }
}
