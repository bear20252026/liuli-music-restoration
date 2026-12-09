package s;

import s3.InterfaceC1488d;
import u3.AbstractC1547h;

/* renamed from: s.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1400E extends AbstractC1547h implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public C3.t f14239o;

    /* renamed from: p, reason: collision with root package name */
    public int f14240p;

    /* renamed from: q, reason: collision with root package name */
    public /* synthetic */ Object f14241q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ B3.c f14242r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ B3.e f14243s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ B3.a f14244t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ B3.a f14245u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1400E(B3.c cVar, B3.e eVar, B3.a aVar, B3.a aVar2, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14242r = cVar;
        this.f14243s = eVar;
        this.f14244t = aVar;
        this.f14245u = aVar2;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1400E c1400e = new C1400E(this.f14242r, this.f14243s, this.f14244t, this.f14245u, interfaceC1488d);
        c1400e.f14241q = obj;
        return c1400e;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1400E) create((s0.z) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00a0  */
    /* JADX WARN: Type inference failed for: r10v0, types: [C3.t, java.lang.Object] */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r12.f14240p
            r2 = 2
            r3 = 3
            r4 = 1
            if (r1 == 0) goto L2e
            if (r1 == r4) goto L26
            if (r1 == r2) goto L1c
            if (r1 != r3) goto L14
            e3.d.a0(r13)
            goto L98
        L14:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L1c:
            C3.t r1 = r12.f14239o
            java.lang.Object r2 = r12.f14241q
            s0.z r2 = (s0.z) r2
            e3.d.a0(r13)
            goto L66
        L26:
            java.lang.Object r1 = r12.f14241q
            s0.z r1 = (s0.z) r1
            e3.d.a0(r13)
            goto L43
        L2e:
            e3.d.a0(r13)
            java.lang.Object r13 = r12.f14241q
            s0.z r13 = (s0.z) r13
            r12.f14241q = r13
            r12.f14240p = r4
            java.lang.Object r1 = s.e1.c(r13, r12, r2)
            if (r1 != r0) goto L40
            return r0
        L40:
            r11 = r1
            r1 = r13
            r13 = r11
        L43:
            s0.q r13 = (s0.q) r13
            C3.t r10 = new C3.t
            r10.<init>()
            long r5 = r13.f14638a
            C.p0 r8 = new C.p0
            r4 = 9
            r8.<init>(r4, r10)
            r12.f14241q = r1
            r12.f14239o = r10
            r12.f14240p = r2
            int r7 = r13.f14646i
            r4 = r1
            r9 = r12
            java.lang.Object r13 = s.AbstractC1403H.b(r4, r5, r7, r8, r9)
            if (r13 != r0) goto L64
            return r0
        L64:
            r2 = r1
            r1 = r10
        L66:
            s0.q r13 = (s0.q) r13
            if (r13 == 0) goto Lab
            f0.c r4 = new f0.c
            long r5 = r13.f14640c
            r4.<init>(r5)
            B3.c r5 = r12.f14242r
            r5.invoke(r4)
            float r1 = r1.f1298n
            java.lang.Float r4 = new java.lang.Float
            r4.<init>(r1)
            B3.e r1 = r12.f14243s
            r1.invoke(r13, r4)
            s.D r4 = new s.D
            r5 = 0
            r4.<init>(r1, r5)
            r1 = 0
            r12.f14241q = r1
            r12.f14239o = r1
            r12.f14240p = r3
            long r5 = r13.f14638a
            java.lang.Object r13 = s.AbstractC1403H.f(r2, r5, r4, r12)
            if (r13 != r0) goto L98
            return r0
        L98:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto La6
            B3.a r13 = r12.f14244t
            r13.a()
            goto Lab
        La6:
            B3.a r13 = r12.f14245u
            r13.a()
        Lab:
            o3.z r13 = o3.z.f13166a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: s.C1400E.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
