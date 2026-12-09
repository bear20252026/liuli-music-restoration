package Q3;

import L2.C0337c;
import N3.AbstractC0396a;
import N3.AbstractC0419y;
import N3.C0412q;
import N3.EnumC0418x;
import N3.g0;
import R3.AbstractC0463c;
import f1.AbstractC0703a;
import s3.C1494j;
import s3.InterfaceC1488d;
import s3.InterfaceC1493i;

/* renamed from: Q3.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0448i {

    /* renamed from: a, reason: collision with root package name */
    public static final C0337c f6833a = new C0337c(3);

    /* renamed from: b, reason: collision with root package name */
    public static final C0412q f6834b = new C0412q(3);

    /* renamed from: c, reason: collision with root package name */
    public static final Q1.n f6835c = new Q1.n("NO_VALUE", 1);

    /* renamed from: d, reason: collision with root package name */
    public static final Q1.n f6836d = new Q1.n("NONE", 1);

    /* renamed from: e, reason: collision with root package name */
    public static final Q1.n f6837e = new Q1.n("PENDING", 1);

    public static F a(int i5, int i6, P3.a aVar, int i7) {
        if ((i7 & 1) != 0) {
            i5 = 0;
        }
        if ((i7 & 2) != 0) {
            i6 = 0;
        }
        if ((i7 & 4) != 0) {
            aVar = P3.a.f6448n;
        }
        if (i5 < 0) {
            throw new IllegalArgumentException(AbstractC0703a.g("replay cannot be negative, but was ", i5).toString());
        }
        if (i6 < 0) {
            throw new IllegalArgumentException(AbstractC0703a.g("extraBufferCapacity cannot be negative, but was ", i6).toString());
        }
        if (i5 <= 0 && i6 <= 0 && aVar != P3.a.f6448n) {
            throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + aVar).toString());
        }
        int i8 = i6 + i5;
        if (i8 < 0) {
            i8 = Integer.MAX_VALUE;
        }
        return new F(i5, i8, aVar);
    }

    public static final T b(Object obj) {
        if (obj == null) {
            obj = AbstractC0463c.f6959b;
        }
        return new T(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(Q3.V r5, K.w1 r6, java.lang.Throwable r7, s3.InterfaceC1488d r8) {
        /*
            boolean r0 = r8 instanceof Q3.C0449j
            if (r0 == 0) goto L13
            r0 = r8
            Q3.j r0 = (Q3.C0449j) r0
            int r1 = r0.f6840p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6840p = r1
            goto L18
        L13:
            Q3.j r0 = new Q3.j
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f6839o
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f6840p
            o3.z r3 = o3.z.f13166a
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            java.lang.Throwable r7 = r0.f6838n
            e3.d.a0(r8)     // Catch: java.lang.Throwable -> L2b
            goto L42
        L2b:
            r5 = move-exception
            goto L44
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            e3.d.a0(r8)
            r0.f6838n = r7     // Catch: java.lang.Throwable -> L2b
            r0.f6840p = r4     // Catch: java.lang.Throwable -> L2b
            r6.c(r5, r7, r0)     // Catch: java.lang.Throwable -> L2b
            if (r3 != r1) goto L42
            goto L43
        L42:
            r1 = r3
        L43:
            return r1
        L44:
            if (r7 == 0) goto L4b
            if (r7 == r5) goto L4b
            e1.AbstractC0672c.k(r5, r7)
        L4b:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Q3.AbstractC0448i.c(Q3.V, K.w1, java.lang.Throwable, s3.d):java.lang.Object");
    }

    public static final void d(Object[] objArr, long j5, Object obj) {
        objArr[((int) j5) & (objArr.length - 1)] = obj;
    }

    public static final Object e(InterfaceC0444e interfaceC0444e, B3.e eVar, InterfaceC1488d interfaceC1488d) {
        int i5 = AbstractC0455p.f6860a;
        C0454o c0454o = new C0454o(eVar, null, 0);
        C1494j c1494j = C1494j.f14697n;
        P3.a aVar = P3.a.f6448n;
        Object a5 = new R3.n(c0454o, interfaceC0444e, c1494j, -2, aVar).b(c1494j, 0, aVar).a(R3.x.f7012n, interfaceC1488d);
        t3.a aVar2 = t3.a.f14864n;
        o3.z zVar = o3.z.f13166a;
        if (a5 != aVar2) {
            a5 = zVar;
        }
        return a5 == aVar2 ? a5 : zVar;
    }

    public static final InterfaceC0444e f(InterfaceC0444e interfaceC0444e) {
        if (interfaceC0444e instanceof Q) {
            return interfaceC0444e;
        }
        C0337c c0337c = f6833a;
        C0412q c0412q = f6834b;
        if (interfaceC0444e instanceof C0443d) {
            C0443d c0443d = (C0443d) interfaceC0444e;
            if (c0443d.f6823o == c0337c && c0443d.f6824p == c0412q) {
                return interfaceC0444e;
            }
        }
        return new C0443d(interfaceC0444e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0066 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0073 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x002f, B:14:0x0056, B:19:0x006b, B:21:0x0073, B:32:0x0047, B:35:0x0052), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0085 -> B:13:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object g(Q3.InterfaceC0445f r7, P3.v r8, boolean r9, s3.InterfaceC1488d r10) {
        /*
            boolean r0 = r10 instanceof Q3.C0447h
            if (r0 == 0) goto L13
            r0 = r10
            Q3.h r0 = (Q3.C0447h) r0
            int r1 = r0.f6832s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6832s = r1
            goto L18
        L13:
            Q3.h r0 = new Q3.h
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f6831r
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f6832s
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4b
            if (r2 == r5) goto L3f
            if (r2 != r4) goto L37
            boolean r9 = r0.f6830q
            P3.c r7 = r0.f6829p
            P3.v r8 = r0.f6828o
            Q3.f r2 = r0.f6827n
            e3.d.a0(r10)     // Catch: java.lang.Throwable -> L35
        L32:
            r10 = r7
            r7 = r2
            goto L56
        L35:
            r7 = move-exception
            goto L90
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3f:
            boolean r9 = r0.f6830q
            P3.c r7 = r0.f6829p
            P3.v r8 = r0.f6828o
            Q3.f r2 = r0.f6827n
            e3.d.a0(r10)     // Catch: java.lang.Throwable -> L35
            goto L6b
        L4b:
            e3.d.a0(r10)
            boolean r10 = r7 instanceof Q3.V
            if (r10 != 0) goto Lab
            P3.c r10 = r8.iterator()     // Catch: java.lang.Throwable -> L35
        L56:
            r0.f6827n = r7     // Catch: java.lang.Throwable -> L35
            r0.f6828o = r8     // Catch: java.lang.Throwable -> L35
            r0.f6829p = r10     // Catch: java.lang.Throwable -> L35
            r0.f6830q = r9     // Catch: java.lang.Throwable -> L35
            r0.f6832s = r5     // Catch: java.lang.Throwable -> L35
            java.lang.Object r2 = r10.b(r0)     // Catch: java.lang.Throwable -> L35
            if (r2 != r1) goto L67
            return r1
        L67:
            r6 = r2
            r2 = r7
            r7 = r10
            r10 = r6
        L6b:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L35
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r10 == 0) goto L88
            java.lang.Object r10 = r7.c()     // Catch: java.lang.Throwable -> L35
            r0.f6827n = r2     // Catch: java.lang.Throwable -> L35
            r0.f6828o = r8     // Catch: java.lang.Throwable -> L35
            r0.f6829p = r7     // Catch: java.lang.Throwable -> L35
            r0.f6830q = r9     // Catch: java.lang.Throwable -> L35
            r0.f6832s = r4     // Catch: java.lang.Throwable -> L35
            java.lang.Object r10 = r2.g(r10, r0)     // Catch: java.lang.Throwable -> L35
            if (r10 != r1) goto L32
            return r1
        L88:
            if (r9 == 0) goto L8d
            r8.c(r3)
        L8d:
            o3.z r7 = o3.z.f13166a
            return r7
        L90:
            throw r7     // Catch: java.lang.Throwable -> L91
        L91:
            r10 = move-exception
            if (r9 == 0) goto Laa
            boolean r9 = r7 instanceof java.util.concurrent.CancellationException
            if (r9 == 0) goto L9b
            r3 = r7
            java.util.concurrent.CancellationException r3 = (java.util.concurrent.CancellationException) r3
        L9b:
            if (r3 != 0) goto La7
            java.util.concurrent.CancellationException r3 = new java.util.concurrent.CancellationException
            java.lang.String r9 = "Channel was consumed, consumer had failed"
            r3.<init>(r9)
            r3.initCause(r7)
        La7:
            r8.c(r3)
        Laa:
            throw r10
        Lab:
            Q3.V r7 = (Q3.V) r7
            java.lang.Throwable r7 = r7.f6811n
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: Q3.AbstractC0448i.g(Q3.f, P3.v, boolean, s3.d):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r8v2, types: [C3.w, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object h(Q3.InterfaceC0444e r6, B3.e r7, s3.InterfaceC1488d r8) {
        /*
            boolean r0 = r8 instanceof Q3.C0457s
            if (r0 == 0) goto L13
            r0 = r8
            Q3.s r0 = (Q3.C0457s) r0
            int r1 = r0.f6874r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6874r = r1
            goto L18
        L13:
            Q3.s r0 = new Q3.s
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f6873q
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f6874r
            Q1.n r3 = R3.AbstractC0463c.f6959b
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 != r4) goto L31
            C2.u r6 = r0.f6872p
            C3.w r7 = r0.f6871o
            B3.e r0 = r0.f6870n
            e3.d.a0(r8)     // Catch: R3.C0461a -> L2f
            goto L64
        L2f:
            r8 = move-exception
            goto L60
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            e3.d.a0(r8)
            C3.w r8 = new C3.w
            r8.<init>()
            r8.f1301n = r3
            C2.u r2 = new C2.u
            r5 = 5
            r2.<init>(r7, r5, r8)
            r0.f6870n = r7     // Catch: R3.C0461a -> L5b
            r0.f6871o = r8     // Catch: R3.C0461a -> L5b
            r0.f6872p = r2     // Catch: R3.C0461a -> L5b
            r0.f6874r = r4     // Catch: R3.C0461a -> L5b
            java.lang.Object r6 = r6.a(r2, r0)     // Catch: R3.C0461a -> L5b
            if (r6 != r1) goto L58
            goto L68
        L58:
            r0 = r7
            r7 = r8
            goto L64
        L5b:
            r6 = move-exception
            r0 = r7
            r7 = r8
            r8 = r6
            r6 = r2
        L60:
            java.lang.Object r1 = r8.f6953n
            if (r1 != r6) goto L7d
        L64:
            java.lang.Object r1 = r7.f1301n
            if (r1 == r3) goto L69
        L68:
            return r1
        L69:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Expected at least one element matching the predicate "
            r7.<init>(r8)
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L7d:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Q3.AbstractC0448i.h(Q3.e, B3.e, s3.d):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r7v2, types: [C3.w, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object i(Q3.InterfaceC0444e r6, s3.InterfaceC1488d r7) {
        /*
            boolean r0 = r7 instanceof Q3.r
            if (r0 == 0) goto L13
            r0 = r7
            Q3.r r0 = (Q3.r) r0
            int r1 = r0.f6869q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6869q = r1
            goto L18
        L13:
            Q3.r r0 = new Q3.r
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f6868p
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f6869q
            Q1.n r3 = R3.AbstractC0463c.f6959b
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 != r4) goto L2f
            E.b r6 = r0.f6867o
            C3.w r0 = r0.f6866n
            e3.d.a0(r7)     // Catch: R3.C0461a -> L2d
            goto L5e
        L2d:
            r7 = move-exception
            goto L5a
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            e3.d.a0(r7)
            C3.w r7 = new C3.w
            r7.<init>()
            r7.f1301n = r3
            E.b r2 = new E.b
            r5 = 1
            r2.<init>(r5, r7)
            r0.f6866n = r7     // Catch: R3.C0461a -> L56
            r0.f6867o = r2     // Catch: R3.C0461a -> L56
            r0.f6869q = r4     // Catch: R3.C0461a -> L56
            java.lang.Object r6 = r6.a(r2, r0)     // Catch: R3.C0461a -> L56
            if (r6 != r1) goto L54
            goto L62
        L54:
            r0 = r7
            goto L5e
        L56:
            r6 = move-exception
            r0 = r7
            r7 = r6
            r6 = r2
        L5a:
            java.lang.Object r1 = r7.f6953n
            if (r1 != r6) goto L6b
        L5e:
            java.lang.Object r1 = r0.f1301n
            if (r1 == r3) goto L63
        L62:
            return r1
        L63:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException
            java.lang.String r7 = "Expected at least one element"
            r6.<init>(r7)
            throw r6
        L6b:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: Q3.AbstractC0448i.i(Q3.e, s3.d):java.lang.Object");
    }

    public static final InterfaceC0444e j(C c5, InterfaceC1493i interfaceC1493i, int i5, P3.a aVar) {
        return ((i5 == 0 || i5 == -3) && aVar == P3.a.f6448n) ? c5 : new R3.i(c5, interfaceC1493i, i5, aVar);
    }

    public static final B k(C0446g c0446g, S3.c cVar, P p4, Float f5) {
        P3.k.f6498h.getClass();
        P3.j jVar = P3.j.f6496a;
        P3.a aVar = P3.a.f6448n;
        E.v vVar = new E.v(c0446g, 21, C1494j.f14697n);
        T b5 = b(f5);
        EnumC0418x enumC0418x = p4.equals(I.f6784a) ? EnumC0418x.f6106n : EnumC0418x.f6109q;
        C0460v c0460v = new C0460v(p4, (InterfaceC0444e) vVar.f1834o, b5, f5, null);
        InterfaceC1493i t4 = AbstractC0419y.t(cVar, (InterfaceC1493i) vVar.f1835p);
        AbstractC0396a g0Var = enumC0418x == EnumC0418x.f6107o ? new g0(t4, c0460v) : new AbstractC0396a(t4, true);
        g0Var.k0(enumC0418x, g0Var, c0460v);
        return new B(b5);
    }
}
