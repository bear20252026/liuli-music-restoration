package C2;

import B2.C0049m;
import N3.InterfaceC0417w;
import p.C1245d0;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class y extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f1262n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f1263o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1245d0 f1264p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C0049m f1265q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(float f5, C1245d0 c1245d0, C0049m c0049m, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f1263o = f5;
        this.f1264p = c1245d0;
        this.f1265q = c0049m;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new y(this.f1263o, this.f1264p, this.f1265q, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((y) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
    
        if (r9 == r0) goto L27;
     */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r8.f1262n
            o3.z r2 = o3.z.f13166a
            p.d0 r3 = r8.f1264p
            r4 = 0
            float r5 = r8.f1263o
            r6 = 2
            r7 = 1
            if (r1 == 0) goto L23
            if (r1 == r7) goto L1f
            if (r1 != r6) goto L17
            e3.d.a0(r9)
            goto L71
        L17:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1f:
            e3.d.a0(r9)
            goto L39
        L23:
            e3.d.a0(r9)
            int r9 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r9 <= 0) goto L39
            r8.f1262n = r7
            N.i0 r9 = r3.f13355b
            java.lang.Object r9 = r9.getValue()
            java.lang.Object r9 = r3.i1(r5, r9, r8)
            if (r9 != r0) goto L39
            return r0
        L39:
            int r9 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r9 != 0) goto L71
            r8.f1262n = r6
            p.v0 r9 = r3.f13358e
            if (r9 != 0) goto L45
        L43:
            r9 = r2
            goto L6e
        L45:
            N.i0 r1 = r3.f13356c
            java.lang.Object r1 = r1.getValue()
            B2.m r4 = r8.f1265q
            boolean r1 = C3.l.a(r1, r4)
            if (r1 == 0) goto L60
            N.i0 r1 = r3.f13355b
            java.lang.Object r1 = r1.getValue()
            boolean r1 = C3.l.a(r1, r4)
            if (r1 == 0) goto L60
            goto L43
        L60:
            p.a0 r1 = new p.a0
            r5 = 0
            r1.<init>(r3, r4, r9, r5)
            p.P r9 = r3.f13364k
            java.lang.Object r9 = p.P.a(r9, r1, r8)
            if (r9 != r0) goto L43
        L6e:
            if (r9 != r0) goto L71
            return r0
        L71:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: C2.y.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
