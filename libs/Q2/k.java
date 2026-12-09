package Q2;

import android.content.Context;
import java.util.List;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final V2.i f6750a;

    /* renamed from: b, reason: collision with root package name */
    public final List f6751b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6752c;

    /* renamed from: d, reason: collision with root package name */
    public final V2.i f6753d;

    /* renamed from: e, reason: collision with root package name */
    public final W2.g f6754e;

    /* renamed from: f, reason: collision with root package name */
    public final K2.c f6755f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f6756g;

    public k(V2.i iVar, List list, int i5, V2.i iVar2, W2.g gVar, K2.c cVar, boolean z4) {
        this.f6750a = iVar;
        this.f6751b = list;
        this.f6752c = i5;
        this.f6753d = iVar2;
        this.f6754e = gVar;
        this.f6755f = cVar;
        this.f6756g = z4;
    }

    public final void a(V2.i iVar, i iVar2) {
        Context context = iVar.f7441a;
        V2.i iVar3 = this.f6750a;
        if (context != iVar3.f7441a) {
            throw new IllegalStateException(("Interceptor '" + iVar2 + "' cannot modify the request's context.").toString());
        }
        if (iVar.f7442b == V2.k.f7467a) {
            throw new IllegalStateException(("Interceptor '" + iVar2 + "' cannot set the request's data to null.").toString());
        }
        if (iVar.f7443c != iVar3.f7443c) {
            throw new IllegalStateException(("Interceptor '" + iVar2 + "' cannot modify the request's target.").toString());
        }
        if (iVar.f7430A != iVar3.f7430A) {
            throw new IllegalStateException(("Interceptor '" + iVar2 + "' cannot modify the request's lifecycle.").toString());
        }
        if (iVar.f7431B == iVar3.f7431B) {
            return;
        }
        throw new IllegalStateException(("Interceptor '" + iVar2 + "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.").toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(V2.i r14, s3.InterfaceC1488d r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof Q2.j
            if (r0 == 0) goto L13
            r0 = r15
            Q2.j r0 = (Q2.j) r0
            int r1 = r0.f6749r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6749r = r1
            goto L18
        L13:
            Q2.j r0 = new Q2.j
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.f6747p
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f6749r
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            Q2.i r14 = r0.f6746o
            Q2.k r0 = r0.f6745n
            e3.d.a0(r15)
            goto L71
        L2b:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L33:
            e3.d.a0(r15)
            java.util.List r15 = r13.f6751b
            int r2 = r13.f6752c
            if (r2 <= 0) goto L47
            int r4 = r2 + (-1)
            java.lang.Object r4 = r15.get(r4)
            Q2.i r4 = (Q2.i) r4
            r13.a(r14, r4)
        L47:
            java.lang.Object r15 = r15.get(r2)
            Q2.i r15 = (Q2.i) r15
            int r7 = r2 + 1
            Q2.k r2 = new Q2.k
            W2.g r9 = r13.f6754e
            K2.c r10 = r13.f6755f
            V2.i r5 = r13.f6750a
            java.util.List r6 = r13.f6751b
            boolean r11 = r13.f6756g
            r4 = r2
            r8 = r14
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            r0.f6745n = r13
            r0.f6746o = r15
            r0.f6749r = r3
            java.lang.Object r14 = r15.d(r2, r0)
            if (r14 != r1) goto L6d
            return r1
        L6d:
            r0 = r13
            r12 = r15
            r15 = r14
            r14 = r12
        L71:
            V2.j r15 = (V2.j) r15
            V2.i r1 = r15.b()
            r0.a(r1, r14)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: Q2.k.b(V2.i, s3.d):java.lang.Object");
    }
}
