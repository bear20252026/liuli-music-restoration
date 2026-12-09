package z0;

import N.C0388y0;
import N3.InterfaceC0417w;
import android.view.View;
import androidx.lifecycle.InterfaceC0524t;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class c1 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f17498n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f17499o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C3.w f17500p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C0388y0 f17501q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0524t f17502r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ d1 f17503s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ View f17504t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(C3.w wVar, C0388y0 c0388y0, InterfaceC0524t interfaceC0524t, d1 d1Var, View view, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f17500p = wVar;
        this.f17501q = c0388y0;
        this.f17502r = interfaceC0524t;
        this.f17503s = d1Var;
        this.f17504t = view;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        c1 c1Var = new c1(this.f17500p, this.f17501q, this.f17502r, this.f17503s, this.f17504t, interfaceC1488d);
        c1Var.f17499o = obj;
        return c1Var;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((c1) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00a1  */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r11.f17498n
            o3.z r2 = o3.z.f13166a
            r3 = 0
            z0.d1 r4 = r11.f17503s
            androidx.lifecycle.t r5 = r11.f17502r
            r6 = 1
            if (r1 == 0) goto L24
            if (r1 != r6) goto L1c
            java.lang.Object r0 = r11.f17499o
            N3.Y r0 = (N3.Y) r0
            e3.d.a0(r12)     // Catch: java.lang.Throwable -> L19
            goto L8c
        L19:
            r12 = move-exception
            goto L9f
        L1c:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L24:
            e3.d.a0(r12)
            java.lang.Object r12 = r11.f17499o
            N3.w r12 = (N3.InterfaceC0417w) r12
            C3.w r1 = r11.f17500p     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r1 = r1.f1301n     // Catch: java.lang.Throwable -> L5b
            z0.u0 r1 = (z0.C1847u0) r1     // Catch: java.lang.Throwable -> L5b
            if (r1 == 0) goto L5e
            android.view.View r7 = r11.f17504t     // Catch: java.lang.Throwable -> L5b
            android.content.Context r7 = r7.getContext()     // Catch: java.lang.Throwable -> L5b
            android.content.Context r7 = r7.getApplicationContext()     // Catch: java.lang.Throwable -> L5b
            Q3.Q r7 = z0.g1.a(r7)     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r8 = r7.getValue()     // Catch: java.lang.Throwable -> L5b
            java.lang.Number r8 = (java.lang.Number) r8     // Catch: java.lang.Throwable -> L5b
            float r8 = r8.floatValue()     // Catch: java.lang.Throwable -> L5b
            N.e0 r9 = r1.f17701n     // Catch: java.lang.Throwable -> L5b
            r9.k(r8)     // Catch: java.lang.Throwable -> L5b
            z0.b1 r8 = new z0.b1     // Catch: java.lang.Throwable -> L5b
            r8.<init>(r7, r1, r3)     // Catch: java.lang.Throwable -> L5b
            r1 = 3
            N3.m0 r12 = N3.AbstractC0419y.s(r12, r3, r3, r8, r1)     // Catch: java.lang.Throwable -> L5b
            goto L5f
        L5b:
            r12 = move-exception
            r0 = r3
            goto L9f
        L5e:
            r12 = r3
        L5f:
            N.y0 r1 = r11.f17501q     // Catch: java.lang.Throwable -> L9d
            r11.f17499o = r12     // Catch: java.lang.Throwable -> L9d
            r11.f17498n = r6     // Catch: java.lang.Throwable -> L9d
            r1.getClass()     // Catch: java.lang.Throwable -> L9d
            N.x0 r6 = new N.x0     // Catch: java.lang.Throwable -> L9d
            r6.<init>(r1, r3)     // Catch: java.lang.Throwable -> L9d
            s3.i r7 = r11.getContext()     // Catch: java.lang.Throwable -> L9d
            N.W r7 = N.C0346d.J(r7)     // Catch: java.lang.Throwable -> L9d
            N.v0 r8 = new N.v0     // Catch: java.lang.Throwable -> L9d
            r8.<init>(r1, r6, r7, r3)     // Catch: java.lang.Throwable -> L9d
            N.h r1 = r1.f5793a     // Catch: java.lang.Throwable -> L9d
            java.lang.Object r1 = N3.AbstractC0419y.B(r1, r8, r11)     // Catch: java.lang.Throwable -> L9d
            if (r1 != r0) goto L83
            goto L84
        L83:
            r1 = r2
        L84:
            if (r1 != r0) goto L87
            goto L88
        L87:
            r1 = r2
        L88:
            if (r1 != r0) goto L8b
            return r0
        L8b:
            r0 = r12
        L8c:
            if (r0 == 0) goto L91
            r0.c(r3)
        L91:
            androidx.lifecycle.J r12 = r5.f()
            r12.n(r4)
            return r2
        L99:
            r10 = r0
            r0 = r12
            r12 = r10
            goto L9f
        L9d:
            r0 = move-exception
            goto L99
        L9f:
            if (r0 == 0) goto La4
            r0.c(r3)
        La4:
            androidx.lifecycle.J r0 = r5.f()
            r0.n(r4)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.c1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
