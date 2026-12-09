package z;

import N3.InterfaceC0417w;
import o3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;
import w0.InterfaceC1650t;
import y0.Y;

/* renamed from: z.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1783f extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f17279n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1786i f17280o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1650t f17281p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.a f17282q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1783f(C1786i c1786i, Y y2, B3.a aVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f17280o = c1786i;
        this.f17281p = y2;
        this.f17282q = aVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C1783f(this.f17280o, (Y) this.f17281p, this.f17282q, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1783f) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(z.f13166a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x00d0, code lost:
    
        if (r13 == t3.a.f14864n) goto L40;
     */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r12.f17279n
            o3.z r2 = o3.z.f13166a
            r3 = 1
            if (r1 == 0) goto L18
            if (r1 != r3) goto L10
            e3.d.a0(r13)
            goto Ld7
        L10:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L18:
            e3.d.a0(r13)
            z.i r13 = r12.f17280o
            s.l r1 = r13.f17292A
            z.e r4 = new z.e
            B3.a r5 = r12.f17282q
            w0.t r6 = r12.f17281p
            y0.Y r6 = (y0.Y) r6
            r4.<init>(r13, r6, r5)
            r12.f17279n = r3
            r1.getClass()
            java.lang.Object r13 = r4.a()
            f0.d r13 = (f0.C0700d) r13
            if (r13 == 0) goto Ld3
            long r5 = r1.I
            boolean r13 = r1.R0(r13, r5)
            if (r13 != 0) goto Ld3
            N3.h r13 = new N3.h
            s3.d r5 = e4.l.F(r12)
            r13.<init>(r3, r5)
            r13.t()
            s.i r5 = new s.i
            r5.<init>(r4, r13)
            s.b r6 = r1.f14490E
            r6.getClass()
            java.lang.Object r4 = r4.a()
            f0.d r4 = (f0.C0700d) r4
            if (r4 != 0) goto L61
            r13.resumeWith(r2)
            goto Lca
        L61:
            q.r r7 = new q.r
            r8 = 4
            r7.<init>(r6, r8, r5)
            r13.w(r7)
            H3.d r7 = new H3.d
            P.d r6 = r6.f14401a
            int r8 = r6.f6367p
            int r8 = r8 - r3
            r9 = 0
            r7.<init>(r9, r8, r3)
            int r7 = r7.f3025o
            if (r7 < 0) goto Lc0
        L79:
            java.lang.Object[] r8 = r6.f6365n
            r8 = r8[r7]
            s.i r8 = (s.C1429i) r8
            B3.a r8 = r8.f14473a
            java.lang.Object r8 = r8.a()
            f0.d r8 = (f0.C0700d) r8
            if (r8 != 0) goto L8a
            goto Lbb
        L8a:
            f0.d r10 = r4.e(r8)
            boolean r11 = r10.equals(r4)
            if (r11 == 0) goto L99
            int r7 = r7 + r3
            r6.a(r7, r5)
            goto Lc3
        L99:
            boolean r8 = r10.equals(r8)
            if (r8 != 0) goto Lbb
            java.util.concurrent.CancellationException r8 = new java.util.concurrent.CancellationException
            java.lang.String r10 = "bringIntoView call interrupted by a newer, non-overlapping call"
            r8.<init>(r10)
            int r10 = r6.f6367p
            int r10 = r10 - r3
            if (r10 > r7) goto Lbb
        Lab:
            java.lang.Object[] r11 = r6.f6365n
            r11 = r11[r7]
            s.i r11 = (s.C1429i) r11
            N3.f r11 = r11.f14474b
            r11.m(r8)
            if (r10 == r7) goto Lbb
            int r10 = r10 + 1
            goto Lab
        Lbb:
            if (r7 == 0) goto Lc0
            int r7 = r7 + (-1)
            goto L79
        Lc0:
            r6.a(r9, r5)
        Lc3:
            boolean r3 = r1.f14493J
            if (r3 != 0) goto Lca
            r1.S0()
        Lca:
            java.lang.Object r13 = r13.s()
            t3.a r1 = t3.a.f14864n
            if (r13 != r1) goto Ld3
            goto Ld4
        Ld3:
            r13 = r2
        Ld4:
            if (r13 != r0) goto Ld7
            return r0
        Ld7:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: z.C1783f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
