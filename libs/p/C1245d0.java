package p;

import B2.C0049m;
import N.C0346d;
import N.C0349e0;
import N.C0357i0;
import N3.InterfaceC0401f;
import p3.AbstractC1304l;
import s3.InterfaceC1488d;

/* renamed from: p.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1245d0 extends W1.d {

    /* renamed from: r, reason: collision with root package name */
    public static final C1263n f13353r = new C1263n(0.0f);

    /* renamed from: s, reason: collision with root package name */
    public static final C1263n f13354s = new C1263n(1.0f);

    /* renamed from: b, reason: collision with root package name */
    public final C0357i0 f13355b;

    /* renamed from: c, reason: collision with root package name */
    public final C0357i0 f13356c;

    /* renamed from: d, reason: collision with root package name */
    public Object f13357d;

    /* renamed from: e, reason: collision with root package name */
    public v0 f13358e;

    /* renamed from: f, reason: collision with root package name */
    public long f13359f;

    /* renamed from: g, reason: collision with root package name */
    public final A.b f13360g;

    /* renamed from: h, reason: collision with root package name */
    public final C0349e0 f13361h;

    /* renamed from: i, reason: collision with root package name */
    public InterfaceC0401f f13362i;

    /* renamed from: j, reason: collision with root package name */
    public final V3.c f13363j;

    /* renamed from: k, reason: collision with root package name */
    public final P f13364k;

    /* renamed from: l, reason: collision with root package name */
    public long f13365l;

    /* renamed from: m, reason: collision with root package name */
    public final m.v f13366m;

    /* renamed from: n, reason: collision with root package name */
    public S f13367n;

    /* renamed from: o, reason: collision with root package name */
    public final T f13368o;

    /* renamed from: p, reason: collision with root package name */
    public float f13369p;

    /* renamed from: q, reason: collision with root package name */
    public final T f13370q;

    public C1245d0(C0049m c0049m) {
        super(2);
        N.V v4 = N.V.f5595s;
        this.f13355b = C0346d.Q(c0049m, v4);
        this.f13356c = C0346d.Q(c0049m, v4);
        this.f13357d = c0049m;
        this.f13360g = new A.b(29, this);
        this.f13361h = C0346d.N(0.0f);
        this.f13363j = V3.d.a();
        this.f13364k = new P();
        this.f13365l = Long.MIN_VALUE;
        this.f13366m = new m.v();
        this.f13368o = new T(this, 1);
        this.f13370q = new T(this, 0);
    }

    public static final void b1(C1245d0 c1245d0) {
        v0 v0Var = c1245d0.f13358e;
        if (v0Var == null) {
            return;
        }
        S s5 = c1245d0.f13367n;
        if (s5 == null) {
            if (c1245d0.f13359f > 0) {
                C0349e0 c0349e0 = c1245d0.f13361h;
                if (c0349e0.j() != 1.0f && !C3.l.a(c1245d0.f13356c.getValue(), c1245d0.f13355b.getValue())) {
                    S s6 = new S();
                    s6.f13272d = c0349e0.j();
                    long j5 = c1245d0.f13359f;
                    s6.f13275g = j5;
                    s6.f13276h = E3.a.h0((1.0d - c0349e0.j()) * j5);
                    s6.f13273e.e(c0349e0.j(), 0);
                    s5 = s6;
                }
            }
            s5 = null;
        }
        if (s5 != null) {
            s5.f13275g = c1245d0.f13359f;
            c1245d0.f13366m.a(s5);
            v0Var.n(s5);
        }
        c1245d0.f13367n = null;
    }

    public static final void c1(C1245d0 c1245d0, S s5, long j5) {
        c1245d0.getClass();
        long j6 = s5.f13269a + j5;
        s5.f13269a = j6;
        long j7 = s5.f13276h;
        if (j6 >= j7) {
            s5.f13272d = 1.0f;
            return;
        }
        D0 d02 = s5.f13270b;
        if (d02 == null) {
            float a5 = s5.f13273e.a(0);
            float f5 = ((float) j6) / ((float) j7);
            B0 b02 = C0.f13182a;
            s5.f13272d = (1.0f * f5) + ((1 - f5) * a5);
            return;
        }
        C1263n c1263n = f13354s;
        C1263n c1263n2 = s5.f13274f;
        if (c1263n2 == null) {
            c1263n2 = f13353r;
        }
        s5.f13272d = m4.d.p(((C1263n) d02.g(j6, s5.f13273e, c1263n, c1263n2)).a(0), 0.0f, 1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d1(p.C1245d0 r10, s3.InterfaceC1488d r11) {
        /*
            r10.getClass()
            boolean r0 = r11 instanceof p.W
            if (r0 == 0) goto L16
            r0 = r11
            p.W r0 = (p.W) r0
            int r1 = r0.f13294q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f13294q = r1
            goto L1b
        L16:
            p.W r0 = new p.W
            r0.<init>(r10, r11)
        L1b:
            java.lang.Object r11 = r0.f13292o
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f13294q
            o3.z r3 = o3.z.f13166a
            r4 = 2
            r5 = 1
            r6 = -9223372036854775808
            if (r2 == 0) goto L3c
            if (r2 == r5) goto L36
            if (r2 != r4) goto L2e
            goto L36
        L2e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L36:
            p.d0 r10 = r0.f13291n
            e3.d.a0(r11)
            goto L79
        L3c:
            e3.d.a0(r11)
            m.v r11 = r10.f13366m
            int r11 = r11.f11623b
            if (r11 != 0) goto L4b
            p.S r11 = r10.f13367n
            if (r11 != 0) goto L4b
        L49:
            r1 = r3
            goto L92
        L4b:
            s3.i r11 = r0.getContext()
            float r11 = p.AbstractC1244d.n(r11)
            r2 = 0
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r11 != 0) goto L5e
            r10.h1()
            r10.f13365l = r6
            goto L49
        L5e:
            long r8 = r10.f13365l
            int r11 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r11 != 0) goto L79
            r0.f13291n = r10
            r0.f13294q = r5
            s3.i r11 = r0.getContext()
            N.W r11 = N.C0346d.J(r11)
            p.T r2 = r10.f13368o
            java.lang.Object r11 = r11.A(r2, r0)
            if (r11 != r1) goto L79
            goto L92
        L79:
            m.v r11 = r10.f13366m
            int r11 = r11.f11623b
            if (r11 == 0) goto L80
            goto L84
        L80:
            p.S r11 = r10.f13367n
            if (r11 == 0) goto L8f
        L84:
            r0.f13291n = r10
            r0.f13294q = r4
            java.lang.Object r11 = r10.g1(r0)
            if (r11 != r1) goto L79
            goto L92
        L8f:
            r10.f13365l = r6
            goto L49
        L92:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p.C1245d0.d1(p.d0, s3.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e1(p.C1245d0 r7, s3.InterfaceC1488d r8) {
        /*
            r7.getClass()
            boolean r0 = r8 instanceof p.C1241b0
            if (r0 == 0) goto L16
            r0 = r8
            p.b0 r0 = (p.C1241b0) r0
            int r1 = r0.f13328r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f13328r = r1
            goto L1b
        L16:
            p.b0 r0 = new p.b0
            r0.<init>(r7, r8)
        L1b:
            java.lang.Object r8 = r0.f13326p
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f13328r
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L44
            if (r2 == r5) goto L3a
            if (r2 != r4) goto L32
            java.lang.Object r7 = r0.f13325o
            p.d0 r0 = r0.f13324n
            e3.d.a0(r8)
            goto L80
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            java.lang.Object r7 = r0.f13325o
            p.d0 r2 = r0.f13324n
            e3.d.a0(r8)
            r8 = r7
            r7 = r2
            goto L5c
        L44:
            e3.d.a0(r8)
            N.i0 r8 = r7.f13355b
            java.lang.Object r8 = r8.getValue()
            r0.f13324n = r7
            r0.f13325o = r8
            r0.f13328r = r5
            V3.c r2 = r7.f13363j
            java.lang.Object r2 = r2.d(r3, r0)
            if (r2 != r1) goto L5c
            goto L88
        L5c:
            r0.f13324n = r7
            r0.f13325o = r8
            r0.f13328r = r4
            N3.h r2 = new N3.h
            s3.d r0 = e4.l.F(r0)
            r2.<init>(r5, r0)
            r2.t()
            r7.f13362i = r2
            V3.c r0 = r7.f13363j
            r0.f(r3)
            java.lang.Object r0 = r2.s()
            if (r0 != r1) goto L7c
            goto L88
        L7c:
            r6 = r0
            r0 = r7
            r7 = r8
            r8 = r6
        L80:
            boolean r7 = C3.l.a(r8, r7)
            if (r7 == 0) goto L89
            o3.z r1 = o3.z.f13166a
        L88:
            return r1
        L89:
            r7 = -9223372036854775808
            r0.f13365l = r7
            java.util.concurrent.CancellationException r7 = new java.util.concurrent.CancellationException
            java.lang.String r8 = "targetState while waiting for composition"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p.C1245d0.e1(p.d0, s3.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object f1(p.C1245d0 r7, s3.InterfaceC1488d r8) {
        /*
            r7.getClass()
            boolean r0 = r8 instanceof p.C1243c0
            if (r0 == 0) goto L16
            r0 = r8
            p.c0 r0 = (p.C1243c0) r0
            int r1 = r0.f13344r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f13344r = r1
            goto L1b
        L16:
            p.c0 r0 = new p.c0
            r0.<init>(r7, r8)
        L1b:
            java.lang.Object r8 = r0.f13342p
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f13344r
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L42
            if (r2 == r5) goto L3a
            if (r2 != r4) goto L32
            java.lang.Object r7 = r0.f13341o
            p.d0 r0 = r0.f13340n
            e3.d.a0(r8)
            goto L89
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            java.lang.Object r7 = r0.f13341o
            p.d0 r2 = r0.f13340n
            e3.d.a0(r8)
            goto L5c
        L42:
            e3.d.a0(r8)
            N.i0 r8 = r7.f13355b
            java.lang.Object r8 = r8.getValue()
            r0.f13340n = r7
            r0.f13341o = r8
            r0.f13344r = r5
            V3.c r2 = r7.f13363j
            java.lang.Object r2 = r2.d(r3, r0)
            if (r2 != r1) goto L5a
            goto L91
        L5a:
            r2 = r7
            r7 = r8
        L5c:
            java.lang.Object r8 = r2.f13357d
            boolean r8 = C3.l.a(r7, r8)
            V3.c r6 = r2.f13363j
            if (r8 == 0) goto L6a
            r6.f(r3)
            goto L8f
        L6a:
            r0.f13340n = r2
            r0.f13341o = r7
            r0.f13344r = r4
            N3.h r8 = new N3.h
            s3.d r0 = e4.l.F(r0)
            r8.<init>(r5, r0)
            r8.t()
            r2.f13362i = r8
            r6.f(r3)
            java.lang.Object r8 = r8.s()
            if (r8 != r1) goto L88
            goto L91
        L88:
            r0 = r2
        L89:
            boolean r1 = C3.l.a(r8, r7)
            if (r1 == 0) goto L92
        L8f:
            o3.z r1 = o3.z.f13166a
        L91:
            return r1
        L92:
            r1 = -9223372036854775808
            r0.f13365l = r1
            java.util.concurrent.CancellationException r0 = new java.util.concurrent.CancellationException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "snapTo() was canceled because state was changed to "
            r1.<init>(r2)
            r1.append(r8)
            java.lang.String r8 = " instead of "
            r1.append(r8)
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            r0.<init>(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p.C1245d0.f1(p.d0, s3.d):java.lang.Object");
    }

    @Override // W1.d
    public final Object S0() {
        return this.f13355b.getValue();
    }

    @Override // W1.d
    public final void Y0(Object obj) {
        this.f13356c.setValue(obj);
    }

    @Override // W1.d
    public final void Z0(v0 v0Var) {
        v0 v0Var2 = this.f13358e;
        if (v0Var2 == null || C3.l.a(v0Var, v0Var2)) {
            this.f13358e = v0Var;
            return;
        }
        throw new IllegalStateException("An instance of SeekableTransitionState has been used in different Transitions. Previous instance: " + this.f13358e + ", new instance: " + v0Var);
    }

    @Override // W1.d
    public final Object a() {
        return this.f13356c.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x008a A[Catch: all -> 0x0098, TryCatch #0 {all -> 0x0098, blocks: (B:4:0x0010, B:6:0x0018, B:9:0x007d, B:12:0x0087, B:14:0x008a, B:16:0x009a, B:18:0x008f, B:22:0x002b, B:25:0x0037, B:27:0x004c, B:29:0x0058, B:31:0x0062, B:33:0x006f, B:39:0x0077, B:42:0x009f), top: B:3:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0086  */
    @Override // W1.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a1() {
        /*
            r22 = this;
            r1 = r22
            r0 = 0
            r1.f13358e = r0
            o3.g r2 = p.z0.f13560a
            java.lang.Object r2 = r2.getValue()
            X.x r2 = (X.x) r2
            P.d r3 = r2.f7793f
            monitor-enter(r3)
            P.d r2 = r2.f7793f     // Catch: java.lang.Throwable -> L98
            int r4 = r2.f6367p     // Catch: java.lang.Throwable -> L98
            r6 = 0
            r7 = 0
        L16:
            if (r6 >= r4) goto L9f
            java.lang.Object[] r8 = r2.f6365n     // Catch: java.lang.Throwable -> L98
            r8 = r8[r6]     // Catch: java.lang.Throwable -> L98
            X.w r8 = (X.w) r8     // Catch: java.lang.Throwable -> L98
            m.x r9 = r8.f7781f     // Catch: java.lang.Throwable -> L98
            java.lang.Object r9 = r9.g(r1)     // Catch: java.lang.Throwable -> L98
            m.u r9 = (m.u) r9     // Catch: java.lang.Throwable -> L98
            if (r9 != 0) goto L2b
        L28:
            r16 = r6
            goto L7d
        L2b:
            java.lang.Object[] r10 = r9.f11617b     // Catch: java.lang.Throwable -> L98
            int[] r11 = r9.f11618c     // Catch: java.lang.Throwable -> L98
            long[] r9 = r9.f11616a     // Catch: java.lang.Throwable -> L98
            int r12 = r9.length     // Catch: java.lang.Throwable -> L98
            int r12 = r12 + (-2)
            if (r12 < 0) goto L28
            r13 = 0
        L37:
            r14 = r9[r13]     // Catch: java.lang.Throwable -> L98
            r16 = r6
            long r5 = ~r14     // Catch: java.lang.Throwable -> L98
            r17 = 7
            long r5 = r5 << r17
            long r5 = r5 & r14
            r17 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r5 = r5 & r17
            int r5 = (r5 > r17 ? 1 : (r5 == r17 ? 0 : -1))
            if (r5 == 0) goto L75
            int r5 = r13 - r12
            int r5 = ~r5     // Catch: java.lang.Throwable -> L98
            int r5 = r5 >>> 31
            r6 = 8
            int r5 = 8 - r5
            r0 = 0
        L56:
            if (r0 >= r5) goto L73
            r18 = 255(0xff, double:1.26E-321)
            long r18 = r14 & r18
            r20 = 128(0x80, double:6.32E-322)
            int r18 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
            if (r18 >= 0) goto L6f
            int r18 = r13 << 3
            int r18 = r18 + r0
            r6 = r10[r18]     // Catch: java.lang.Throwable -> L98
            r18 = r11[r18]     // Catch: java.lang.Throwable -> L98
            r8.d(r1, r6)     // Catch: java.lang.Throwable -> L98
            r6 = 8
        L6f:
            long r14 = r14 >> r6
            int r0 = r0 + 1
            goto L56
        L73:
            if (r5 != r6) goto L7d
        L75:
            if (r13 == r12) goto L7d
            int r13 = r13 + 1
            r6 = r16
            r0 = 0
            goto L37
        L7d:
            m.x r0 = r8.f7781f     // Catch: java.lang.Throwable -> L98
            int r0 = r0.f11634e     // Catch: java.lang.Throwable -> L98
            r5 = 1
            if (r0 == 0) goto L86
            r0 = r5
            goto L87
        L86:
            r0 = 0
        L87:
            r0 = r0 ^ r5
            if (r0 == 0) goto L8d
            int r7 = r7 + 1
            goto L9a
        L8d:
            if (r7 <= 0) goto L9a
            java.lang.Object[] r0 = r2.f6365n     // Catch: java.lang.Throwable -> L98
            int r6 = r16 - r7
            r5 = r0[r16]     // Catch: java.lang.Throwable -> L98
            r0[r6] = r5     // Catch: java.lang.Throwable -> L98
            goto L9a
        L98:
            r0 = move-exception
            goto Lab
        L9a:
            int r6 = r16 + 1
            r0 = 0
            goto L16
        L9f:
            java.lang.Object[] r0 = r2.f6365n     // Catch: java.lang.Throwable -> L98
            int r5 = r4 - r7
            r6 = 0
            p3.AbstractC1304l.O(r5, r4, r6, r0)     // Catch: java.lang.Throwable -> L98
            r2.f6367p = r5     // Catch: java.lang.Throwable -> L98
            monitor-exit(r3)
            return
        Lab:
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p.C1245d0.a1():void");
    }

    public final Object g1(InterfaceC1488d interfaceC1488d) {
        float n5 = AbstractC1244d.n(interfaceC1488d.getContext());
        o3.z zVar = o3.z.f13166a;
        if (n5 <= 0.0f) {
            h1();
            return zVar;
        }
        this.f13369p = n5;
        Object A4 = C0346d.J(interfaceC1488d.getContext()).A(this.f13370q, interfaceC1488d);
        return A4 == t3.a.f14864n ? A4 : zVar;
    }

    public final void h1() {
        v0 v0Var = this.f13358e;
        if (v0Var != null) {
            v0Var.c();
        }
        m.v vVar = this.f13366m;
        AbstractC1304l.O(0, vVar.f11623b, null, vVar.f11622a);
        vVar.f11623b = 0;
        if (this.f13367n != null) {
            this.f13367n = null;
            k1(1.0f);
            j1();
        }
    }

    public final Object i1(float f5, Object obj, InterfaceC1488d interfaceC1488d) {
        if (0.0f > f5 || f5 > 1.0f) {
            throw new IllegalArgumentException("Expecting fraction between 0 and 1. Got " + f5);
        }
        v0 v0Var = this.f13358e;
        o3.z zVar = o3.z.f13166a;
        if (v0Var == null) {
            return zVar;
        }
        Object a5 = P.a(this.f13364k, new Z(obj, this.f13355b.getValue(), this, v0Var, f5, null), interfaceC1488d);
        return a5 == t3.a.f14864n ? a5 : zVar;
    }

    public final void j1() {
        v0 v0Var = this.f13358e;
        if (v0Var == null) {
            return;
        }
        v0Var.m(E3.a.h0(this.f13361h.j() * ((Number) v0Var.f13543m.getValue()).longValue()));
    }

    public final void k1(float f5) {
        this.f13361h.k(f5);
    }
}
