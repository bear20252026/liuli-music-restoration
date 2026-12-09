package m3;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: m3.o1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1107o1 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f12492n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f12493o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f12494p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ D1 f12495q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1107o1(k3.w0 w0Var, D1 d12, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f12494p = w0Var;
        this.f12495q = d12;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1107o1 c1107o1 = new C1107o1(this.f12494p, this.f12495q, interfaceC1488d);
        c1107o1.f12493o = obj;
        return c1107o1;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1107o1) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r5.f12492n
            r2 = 0
            k3.w0 r3 = r5.f12494p
            r4 = 1
            if (r1 == 0) goto L1a
            if (r1 != r4) goto L12
            e3.d.a0(r6)     // Catch: java.lang.Throwable -> L10
            goto L33
        L10:
            r6 = move-exception
            goto L41
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1a:
            e3.d.a0(r6)
            java.lang.Object r6 = r5.f12493o
            N3.w r6 = (N3.InterfaceC0417w) r6
            java.lang.String r6 = "正在收藏整个歌单…"
            r3.e(r6)
            m3.D1 r6 = r5.f12495q
            if (r6 == 0) goto L3a
            r5.f12492n = r4     // Catch: java.lang.Throwable -> L10
            java.lang.Object r6 = r6.h(r5)     // Catch: java.lang.Throwable -> L10
            if (r6 != r0) goto L33
            return r0
        L33:
            java.lang.Number r6 = (java.lang.Number) r6     // Catch: java.lang.Throwable -> L10
            int r6 = r6.intValue()     // Catch: java.lang.Throwable -> L10
            goto L3b
        L3a:
            r6 = r2
        L3b:
            java.lang.Integer r0 = new java.lang.Integer     // Catch: java.lang.Throwable -> L10
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L10
            goto L45
        L41:
            o3.l r0 = e3.d.J(r6)
        L45:
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r2)
            boolean r1 = r0 instanceof o3.l
            if (r1 == 0) goto L4f
            r0 = r6
        L4f:
            java.lang.Number r0 = (java.lang.Number) r0
            int r6 = r0.intValue()
            if (r6 <= 0) goto L60
            java.lang.String r0 = "已收藏 "
            java.lang.String r1 = " 首到“我的收藏夹”"
            java.lang.String r6 = B1.s.g(r0, r6, r1)
            goto L62
        L60:
            java.lang.String r6 = "收藏失败"
        L62:
            r3.e(r6)
            o3.z r6 = o3.z.f13166a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: m3.C1107o1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
