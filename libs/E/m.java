package E;

import N3.InterfaceC0417w;
import N3.Y;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class m extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f1821n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Y f1822o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ o f1823p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Y y2, o oVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f1822o = y2;
        this.f1823p = oVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new m(this.f1822o, this.f1823p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        ((m) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
        return t3.a.f14864n;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0049 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0057 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0055 -> B:8:0x003a). Please report as a decompilation issue!!! */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r9.f1821n
            r2 = 0
            r3 = 500(0x1f4, double:2.47E-321)
            r5 = 3
            r6 = 2
            r7 = 1
            E.o r8 = r9.f1823p
            if (r1 == 0) goto L2a
            if (r1 == r7) goto L26
            if (r1 == r6) goto L22
            if (r1 != r5) goto L1a
            e3.d.a0(r10)     // Catch: java.lang.Throwable -> L18
            goto L3a
        L18:
            r10 = move-exception
            goto L58
        L1a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L22:
            e3.d.a0(r10)     // Catch: java.lang.Throwable -> L18
            goto L4a
        L26:
            e3.d.a0(r10)
            goto L3a
        L2a:
            e3.d.a0(r10)
            N3.Y r10 = r9.f1822o
            if (r10 == 0) goto L3a
            r9.f1821n = r7
            java.lang.Object r10 = N3.AbstractC0419y.e(r10, r9)
            if (r10 != r0) goto L3a
            return r0
        L3a:
            N.e0 r10 = r8.f1827b     // Catch: java.lang.Throwable -> L18
            r1 = 1065353216(0x3f800000, float:1.0)
            r10.k(r1)     // Catch: java.lang.Throwable -> L18
            r9.f1821n = r6     // Catch: java.lang.Throwable -> L18
            java.lang.Object r10 = N3.AbstractC0419y.g(r3, r9)     // Catch: java.lang.Throwable -> L18
            if (r10 != r0) goto L4a
            return r0
        L4a:
            N.e0 r10 = r8.f1827b     // Catch: java.lang.Throwable -> L18
            r10.k(r2)     // Catch: java.lang.Throwable -> L18
            r9.f1821n = r5     // Catch: java.lang.Throwable -> L18
            java.lang.Object r10 = N3.AbstractC0419y.g(r3, r9)     // Catch: java.lang.Throwable -> L18
            if (r10 != r0) goto L3a
            return r0
        L58:
            N.e0 r0 = r8.f1827b
            r0.k(r2)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: E.m.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
