package m;

import s3.InterfaceC1488d;
import u3.AbstractC1547h;

/* loaded from: classes.dex */
public final class y extends AbstractC1547h implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public J3.i f11636o;

    /* renamed from: p, reason: collision with root package name */
    public C0987A f11637p;

    /* renamed from: q, reason: collision with root package name */
    public long[] f11638q;

    /* renamed from: r, reason: collision with root package name */
    public int f11639r;

    /* renamed from: s, reason: collision with root package name */
    public int f11640s;

    /* renamed from: t, reason: collision with root package name */
    public int f11641t;

    /* renamed from: u, reason: collision with root package name */
    public int f11642u;

    /* renamed from: v, reason: collision with root package name */
    public long f11643v;

    /* renamed from: w, reason: collision with root package name */
    public int f11644w;

    /* renamed from: x, reason: collision with root package name */
    public /* synthetic */ Object f11645x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ C0987A f11646y;

    /* renamed from: z, reason: collision with root package name */
    public final /* synthetic */ J3.i f11647z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(C0987A c0987a, J3.i iVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f11646y = c0987a;
        this.f11647z = iVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        y yVar = new y(this.f11646y, this.f11647z, interfaceC1488d);
        yVar.f11645x = obj;
        return yVar;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((y) create((J3.l) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0067  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0050 -> B:14:0x009e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0052 -> B:6:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x006e -> B:5:0x0093). Please report as a decompilation issue!!! */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            r21 = this;
            r0 = r21
            r1 = 1
            t3.a r2 = t3.a.f14864n
            int r3 = r0.f11644w
            r4 = 0
            r5 = 8
            if (r3 == 0) goto L2f
            if (r3 != r1) goto L27
            int r3 = r0.f11642u
            int r6 = r0.f11641t
            long r7 = r0.f11643v
            int r9 = r0.f11640s
            int r10 = r0.f11639r
            long[] r11 = r0.f11638q
            m.A r12 = r0.f11637p
            J3.i r13 = r0.f11636o
            java.lang.Object r14 = r0.f11645x
            J3.l r14 = (J3.l) r14
            e3.d.a0(r22)
            goto L93
        L27:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L2f:
            e3.d.a0(r22)
            java.lang.Object r3 = r0.f11645x
            J3.l r3 = (J3.l) r3
            m.A r6 = r0.f11646y
            long[] r7 = r6.f11532a
            int r8 = r7.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto La2
            J3.i r9 = r0.f11647z
            r10 = r4
        L42:
            r11 = r7[r10]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto L9e
            int r13 = r10 - r8
            int r13 = ~r13
            int r13 = r13 >>> 31
            int r13 = 8 - r13
            r14 = r3
            r3 = r4
            r19 = r11
            r12 = r6
            r11 = r7
            r6 = r13
            r13 = r9
            r9 = r10
            r10 = r8
            r7 = r19
        L65:
            if (r3 >= r6) goto L96
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r7
            r17 = 128(0x80, double:6.32E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L93
            int r4 = r9 << 3
            int r4 = r4 + r3
            r13.f3406p = r4
            java.lang.Object[] r5 = r12.f11533b
            r4 = r5[r4]
            r0.f11645x = r14
            r0.f11636o = r13
            r0.f11637p = r12
            r0.f11638q = r11
            r0.f11639r = r10
            r0.f11640s = r9
            r0.f11643v = r7
            r0.f11641t = r6
            r0.f11642u = r3
            r0.f11644w = r1
            r14.d(r4, r0)
            t3.a r1 = t3.a.f14864n
            return r2
        L93:
            long r7 = r7 >> r5
            int r3 = r3 + r1
            goto L65
        L96:
            if (r6 != r5) goto La2
            r8 = r10
            r7 = r11
            r6 = r12
            r3 = r14
            r10 = r9
            r9 = r13
        L9e:
            if (r10 == r8) goto La2
            int r10 = r10 + r1
            goto L42
        La2:
            o3.z r1 = o3.z.f13166a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: m.y.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
