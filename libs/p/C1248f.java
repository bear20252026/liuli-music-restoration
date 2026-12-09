package p;

import N.InterfaceC0341a0;
import N.U0;
import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: p.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1248f extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public P3.c f13377n;

    /* renamed from: o, reason: collision with root package name */
    public int f13378o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f13379p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ P3.k f13380q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C1242c f13381r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ U0 f13382s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ U0 f13383t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1248f(P3.k kVar, C1242c c1242c, InterfaceC0341a0 interfaceC0341a0, InterfaceC0341a0 interfaceC0341a02, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f13380q = kVar;
        this.f13381r = c1242c;
        this.f13382s = interfaceC0341a0;
        this.f13383t = interfaceC0341a02;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1248f c1248f = new C1248f(this.f13380q, this.f13381r, (InterfaceC0341a0) this.f13382s, (InterfaceC0341a0) this.f13383t, interfaceC1488d);
        c1248f.f13379p = obj;
        return c1248f;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1248f) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0033 -> B:5:0x0036). Please report as a decompilation issue!!! */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r14.f13378o
            P3.k r2 = r14.f13380q
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 != r3) goto L15
            P3.c r1 = r14.f13377n
            java.lang.Object r4 = r14.f13379p
            N3.w r4 = (N3.InterfaceC0417w) r4
            e3.d.a0(r15)
            goto L36
        L15:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L1d:
            e3.d.a0(r15)
            java.lang.Object r15 = r14.f13379p
            N3.w r15 = (N3.InterfaceC0417w) r15
            P3.c r1 = r2.iterator()
            r4 = r15
        L29:
            r14.f13379p = r4
            r14.f13377n = r1
            r14.f13378o = r3
            java.lang.Object r15 = r1.b(r14)
            if (r15 != r0) goto L36
            return r0
        L36:
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r15 = r15.booleanValue()
            if (r15 == 0) goto L6a
            java.lang.Object r15 = r1.c()
            java.lang.Object r5 = r2.n()
            boolean r6 = r5 instanceof P3.m
            r7 = 0
            if (r6 != 0) goto L4c
            goto L4d
        L4c:
            r5 = r7
        L4d:
            if (r5 != 0) goto L51
            r9 = r15
            goto L52
        L51:
            r9 = r5
        L52:
            p.e r15 = new p.e
            N.U0 r5 = r14.f13382s
            r11 = r5
            N.a0 r11 = (N.InterfaceC0341a0) r11
            N.U0 r5 = r14.f13383t
            r12 = r5
            N.a0 r12 = (N.InterfaceC0341a0) r12
            p.c r10 = r14.f13381r
            r13 = 0
            r8 = r15
            r8.<init>(r9, r10, r11, r12, r13)
            r5 = 3
            N3.AbstractC0419y.s(r4, r7, r7, r15, r5)
            goto L29
        L6a:
            o3.z r15 = o3.z.f13166a
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: p.C1248f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
