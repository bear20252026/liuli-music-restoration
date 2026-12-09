package m3;

import N.InterfaceC0341a0;
import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class H1 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f12004n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f12005o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f12006p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ T1 f12007q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ e0.o f12008r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12009s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12010t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H1(String str, T1 t12, e0.o oVar, InterfaceC0341a0 interfaceC0341a0, InterfaceC0341a0 interfaceC0341a02, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f12006p = str;
        this.f12007q = t12;
        this.f12008r = oVar;
        this.f12009s = interfaceC0341a0;
        this.f12010t = interfaceC0341a02;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        H1 h12 = new H1(this.f12006p, this.f12007q, this.f12008r, (InterfaceC0341a0) this.f12009s, this.f12010t, interfaceC1488d);
        h12.f12005o = obj;
        return h12;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((H1) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0093  */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r5.f12004n
            r2 = 1
            if (r1 == 0) goto L1d
            if (r1 != r2) goto L15
            java.lang.Object r0 = r5.f12005o
            N.a0 r0 = (N.InterfaceC0341a0) r0
            e3.d.a0(r6)     // Catch: java.lang.Throwable -> L12
            goto L82
        L12:
            r6 = move-exception
            goto L89
        L15:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1d:
            e3.d.a0(r6)
            java.lang.Object r6 = r5.f12005o
            N3.w r6 = (N3.InterfaceC0417w) r6
            java.lang.String r6 = r5.f12006p
            boolean r1 = K3.o.u0(r6)
            r1 = r1 ^ r2
            m3.T1 r3 = r5.f12007q
            if (r1 == 0) goto L3d
            java.lang.String r1 = r3.f()
            boolean r1 = C3.l.a(r1, r6)
            if (r1 != 0) goto L3d
            r3.j(r6)
            goto L51
        L3d:
            java.lang.String r6 = r3.f()
            int r6 = r6.length()
            if (r6 != 0) goto L51
            e0.o r6 = r5.f12008r
            r6.b()     // Catch: java.lang.Throwable -> L4d
            goto L51
        L4d:
            r6 = move-exception
            e3.d.J(r6)
        L51:
            N.U0 r6 = r5.f12009s
            java.lang.Object r6 = r6.getValue()
            java.util.List r6 = (java.util.List) r6
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L99
            N.a0 r6 = r5.f12010t
            java.lang.Object r1 = r6.getValue()
            java.util.List r1 = (java.util.List) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L99
            com.liuli.music.data.source.SourceManager r1 = i3.ServiceLocator.j()     // Catch: java.lang.Throwable -> L85
            com.liuli.music.data.source.NeteaseSource r1 = r1.getNetease()     // Catch: java.lang.Throwable -> L85
            r5.f12005o = r6     // Catch: java.lang.Throwable -> L85
            r5.f12004n = r2     // Catch: java.lang.Throwable -> L85
            java.lang.Object r1 = r1.hotSearch(r5)     // Catch: java.lang.Throwable -> L85
            if (r1 != r0) goto L80
            return r0
        L80:
            r0 = r6
            r6 = r1
        L82:
            java.util.List r6 = (java.util.List) r6     // Catch: java.lang.Throwable -> L12
            goto L8d
        L85:
            r0 = move-exception
            r4 = r0
            r0 = r6
            r6 = r4
        L89:
            o3.l r6 = e3.d.J(r6)
        L8d:
            p3.v r1 = p3.C1314v.f13647n
            boolean r2 = r6 instanceof o3.l
            if (r2 == 0) goto L94
            r6 = r1
        L94:
            java.util.List r6 = (java.util.List) r6
            r0.setValue(r6)
        L99:
            o3.z r6 = o3.z.f13166a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: m3.H1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
