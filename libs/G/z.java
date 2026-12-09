package G;

import s3.InterfaceC1488d;
import u3.AbstractC1547h;

/* loaded from: classes.dex */
public final class z extends AbstractC1547h implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public int f2684o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f2685p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.c f2686q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(B3.c cVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f2686q = cVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        z zVar = new z(this.f2686q, interfaceC1488d);
        zVar.f2685p = obj;
        return zVar;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        ((z) create((s0.z) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
        return t3.a.f14864n;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:7:0x002b -> B:5:0x002e). Please report as a decompilation issue!!! */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r4.f2684o
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r4.f2685p
            s0.z r1 = (s0.z) r1
            e3.d.a0(r5)
            goto L2e
        L11:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L19:
            e3.d.a0(r5)
            java.lang.Object r5 = r4.f2685p
            s0.z r5 = (s0.z) r5
            r1 = r5
        L21:
            s0.i r5 = s0.EnumC1474i.f14626n
            r4.f2685p = r1
            r4.f2684o = r2
            java.lang.Object r5 = r1.c(r5, r4)
            if (r5 != r0) goto L2e
            return r0
        L2e:
            s0.h r5 = (s0.C1473h) r5
            boolean r5 = m4.l.E(r5)
            r5 = r5 ^ r2
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            B3.c r3 = r4.f2686q
            r3.invoke(r5)
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: G.z.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
