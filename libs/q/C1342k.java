package q;

import s3.InterfaceC1488d;
import u3.AbstractC1547h;

/* renamed from: q.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1342k extends AbstractC1547h implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public int f13812o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f13813p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1344m f13814q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1342k(C1344m c1344m, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f13814q = c1344m;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1342k c1342k = new C1342k(this.f13814q, interfaceC1488d);
        c1342k.f13813p = obj;
        return c1342k;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1342k) create((s0.z) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x006f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0057 -> B:6:0x005a). Please report as a decompilation issue!!! */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r13.f13812o
            r2 = 2
            r3 = 1
            q.m r4 = r13.f13814q
            if (r1 == 0) goto L26
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            java.lang.Object r1 = r13.f13813p
            s0.z r1 = (s0.z) r1
            e3.d.a0(r14)
            goto L5a
        L16:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L1e:
            java.lang.Object r1 = r13.f13813p
            s0.z r1 = (s0.z) r1
            e3.d.a0(r14)
            goto L39
        L26:
            e3.d.a0(r14)
            java.lang.Object r14 = r13.f13813p
            r1 = r14
            s0.z r1 = (s0.z) r1
            r13.f13813p = r1
            r13.f13812o = r3
            java.lang.Object r14 = s.e1.c(r1, r13, r2)
            if (r14 != r0) goto L39
            return r0
        L39:
            s0.q r14 = (s0.q) r14
            long r5 = r14.f14638a
            s0.p r7 = new s0.p
            r7.<init>(r5)
            r4.f13830t = r7
            f0.c r5 = new f0.c
            long r6 = r14.f14640c
            r5.<init>(r6)
            r4.f13824n = r5
        L4d:
            r13.f13813p = r1
            r13.f13812o = r2
            s0.i r14 = s0.EnumC1474i.f14627o
            java.lang.Object r14 = r1.c(r14, r13)
            if (r14 != r0) goto L5a
            return r0
        L5a:
            s0.h r14 = (s0.C1473h) r14
            java.util.List r14 = r14.f14623a
            java.util.ArrayList r5 = new java.util.ArrayList
            int r6 = r14.size()
            r5.<init>(r6)
            int r6 = r14.size()
            r7 = 0
            r8 = r7
        L6d:
            if (r8 >= r6) goto L80
            java.lang.Object r9 = r14.get(r8)
            r10 = r9
            s0.q r10 = (s0.q) r10
            boolean r10 = r10.f14641d
            if (r10 == 0) goto L7d
            r5.add(r9)
        L7d:
            int r8 = r8 + 1
            goto L6d
        L80:
            int r14 = r5.size()
        L84:
            r6 = 0
            if (r7 >= r14) goto La0
            java.lang.Object r8 = r5.get(r7)
            r9 = r8
            s0.q r9 = (s0.q) r9
            long r9 = r9.f14638a
            s0.p r11 = r4.f13830t
            boolean r12 = r11 instanceof s0.C1481p
            if (r12 != 0) goto L97
            goto L9d
        L97:
            long r11 = r11.f14637a
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto La1
        L9d:
            int r7 = r7 + 1
            goto L84
        La0:
            r8 = r6
        La1:
            s0.q r8 = (s0.q) r8
            if (r8 != 0) goto Lac
            java.lang.Object r14 = p3.AbstractC1306n.n0(r5)
            r8 = r14
            s0.q r8 = (s0.q) r8
        Lac:
            if (r8 == 0) goto Lc0
            s0.p r14 = new s0.p
            long r9 = r8.f14638a
            r14.<init>(r9)
            r4.f13830t = r14
            f0.c r14 = new f0.c
            long r7 = r8.f14640c
            r14.<init>(r7)
            r4.f13824n = r14
        Lc0:
            boolean r14 = r5.isEmpty()
            r14 = r14 ^ r3
            if (r14 != 0) goto L4d
            r4.f13830t = r6
            o3.z r14 = o3.z.f13166a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: q.C1342k.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
