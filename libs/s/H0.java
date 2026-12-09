package s;

import s3.InterfaceC1488d;
import u3.AbstractC1547h;

/* loaded from: classes.dex */
public final class H0 extends AbstractC1547h implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public long f14277o;

    /* renamed from: p, reason: collision with root package name */
    public int f14278p;

    /* renamed from: q, reason: collision with root package name */
    public /* synthetic */ Object f14279q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ s0.q f14280r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H0(s0.q qVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14280r = qVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        H0 h02 = new H0(this.f14280r, interfaceC1488d);
        h02.f14279q = obj;
        return h02;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((H0) create((s0.z) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0048 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003f A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x003d -> B:5:0x0040). Please report as a decompilation issue!!! */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r7.f14278p
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            long r3 = r7.f14277o
            java.lang.Object r1 = r7.f14279q
            s0.z r1 = (s0.z) r1
            e3.d.a0(r8)
            goto L40
        L13:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1b:
            e3.d.a0(r8)
            java.lang.Object r8 = r7.f14279q
            s0.z r8 = (s0.z) r8
            s0.q r1 = r7.f14280r
            long r3 = r1.f14639b
            z0.O0 r1 = r8.g()
            r1.getClass()
            r5 = 40
            long r5 = r5 + r3
            r1 = r8
            r3 = r5
        L32:
            r7.f14279q = r1
            r7.f14277o = r3
            r7.f14278p = r2
            r8 = 3
            java.lang.Object r8 = s.e1.c(r1, r7, r8)
            if (r8 != r0) goto L40
            return r0
        L40:
            s0.q r8 = (s0.q) r8
            long r5 = r8.f14639b
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 < 0) goto L32
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: s.H0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
