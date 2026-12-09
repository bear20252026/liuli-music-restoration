package C2;

import B2.C0049m;
import N3.InterfaceC0417w;
import p.C1245d0;
import p.v0;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class A extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f1151n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f1152o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1245d0 f1153p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C0049m f1154q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ v0 f1155r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(C1245d0 c1245d0, C0049m c0049m, v0 v0Var, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f1153p = c1245d0;
        this.f1154q = c0049m;
        this.f1155r = v0Var;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        A a5 = new A(this.f1153p, this.f1154q, this.f1155r, interfaceC1488d);
        a5.f1152o = obj;
        return a5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((A) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
    
        if (r15 == r0) goto L17;
     */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r14.f1151n
            o3.z r2 = o3.z.f13166a
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1c
            if (r1 == r4) goto L17
            if (r1 != r3) goto Lf
            goto L17
        Lf:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L17:
            e3.d.a0(r15)
            goto L8a
        L1c:
            e3.d.a0(r15)
            java.lang.Object r15 = r14.f1152o
            N3.w r15 = (N3.InterfaceC0417w) r15
            p.d0 r1 = r14.f1153p
            N.i0 r5 = r1.f13356c
            java.lang.Object r5 = r5.getValue()
            B2.m r6 = r14.f1154q
            boolean r5 = C3.l.a(r5, r6)
            if (r5 != 0) goto L51
            r14.f1151n = r4
            p.v0 r9 = r1.f13358e
            if (r9 != 0) goto L3b
        L39:
            r15 = r2
            goto L4e
        L3b:
            p.V r15 = new p.V
            B2.m r6 = r14.f1154q
            r7 = 0
            r10 = 0
            r5 = r15
            r8 = r1
            r5.<init>(r6, r7, r8, r9, r10)
            p.P r1 = r1.f13364k
            java.lang.Object r15 = p.P.a(r1, r15, r14)
            if (r15 != r0) goto L39
        L4e:
            if (r15 != r0) goto L8a
            return r0
        L51:
            p.v0 r4 = r14.f1155r
            N.F r4 = r4.f13543m
            java.lang.Object r4 = r4.getValue()
            java.lang.Number r4 = (java.lang.Number) r4
            long r4 = r4.longValue()
            r7 = 1000000(0xf4240, float:1.401298E-39)
            long r7 = (long) r7
            long r4 = r4 / r7
            N.e0 r7 = r1.f13361h
            float r8 = r7.j()
            float r7 = r7.j()
            float r4 = (float) r4
            float r7 = r7 * r4
            int r4 = (int) r7
            r5 = 6
            r7 = 0
            r9 = 0
            p.A0 r10 = p.AbstractC1244d.r(r4, r9, r7, r5)
            C2.z r11 = new C2.z
            r4 = 0
            r11.<init>(r15, r1, r6, r4)
            r14.f1151n = r3
            r9 = 0
            r13 = 4
            r12 = r14
            java.lang.Object r15 = p.AbstractC1244d.e(r8, r9, r10, r11, r12, r13)
            if (r15 != r0) goto L8a
            return r0
        L8a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: C2.A.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
