package W0;

import N3.InterfaceC0417w;
import o3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class g extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f7571n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f7572o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ u f7573p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(u uVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f7573p = uVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        g gVar = new g(this.f7573p, interfaceC1488d);
        gVar.f7572o = obj;
        return gVar;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0063  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0046 -> B:5:0x0049). Please report as a decompilation issue!!! */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r8.f7571n
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r8.f7572o
            N3.w r1 = (N3.InterfaceC0417w) r1
            e3.d.a0(r9)
            goto L49
        L11:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L19:
            e3.d.a0(r9)
            java.lang.Object r9 = r8.f7572o
            N3.w r9 = (N3.InterfaceC0417w) r9
            r1 = r9
        L21:
            boolean r9 = N3.AbstractC0419y.p(r1)
            if (r9 == 0) goto L63
            W0.b r9 = W0.b.f7553q
            r8.f7572o = r1
            r8.f7571n = r2
            s3.i r3 = r8.getContext()
            z0.q0 r4 = z0.C1839q0.f17617n
            s3.g r3 = r3.i(r4)
            p.AbstractC1254i.b(r3)
            s3.i r3 = r8.getContext()
            N.W r3 = N.C0346d.J(r3)
            java.lang.Object r9 = r3.A(r9, r8)
            if (r9 != r0) goto L49
            return r0
        L49:
            W0.u r9 = r8.f7573p
            int[] r3 = r9.f7620N
            r4 = 0
            r5 = r3[r4]
            r6 = r3[r2]
            android.view.View r7 = r9.f7624y
            r7.getLocationOnScreen(r3)
            r4 = r3[r4]
            if (r5 != r4) goto L5f
            r3 = r3[r2]
            if (r6 == r3) goto L21
        L5f:
            r9.l()
            goto L21
        L63:
            o3.z r9 = o3.z.f13166a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: W0.g.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
