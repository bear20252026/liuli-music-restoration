package z0;

import N3.InterfaceC0417w;
import android.view.View;
import java.util.concurrent.atomic.AtomicReference;
import s3.InterfaceC1493i;

/* renamed from: z0.Q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1804Q implements InterfaceC0417w {

    /* renamed from: n, reason: collision with root package name */
    public final View f17422n;

    /* renamed from: o, reason: collision with root package name */
    public final N0.z f17423o;

    /* renamed from: p, reason: collision with root package name */
    public final InterfaceC0417w f17424p;

    /* renamed from: q, reason: collision with root package name */
    public final AtomicReference f17425q = new AtomicReference(null);

    public C1804Q(View view, N0.z zVar, InterfaceC0417w interfaceC0417w) {
        this.f17422n = view;
        this.f17423o = zVar;
        this.f17424p = interfaceC0417w;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(E.B r6, s3.InterfaceC1488d r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof z0.C1802O
            if (r0 == 0) goto L13
            r0 = r7
            z0.O r0 = (z0.C1802O) r0
            int r1 = r0.f17418p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f17418p = r1
            goto L18
        L13:
            z0.O r0 = new z0.O
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f17416n
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f17418p
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2b:
            e3.d.a0(r7)
            goto L4f
        L2f:
            e3.d.a0(r7)
            java.util.concurrent.atomic.AtomicReference r7 = r5.f17425q
            q.r r2 = new q.r
            r4 = 14
            r2.<init>(r6, r4, r5)
            z0.P r6 = new z0.P
            r4 = 0
            r6.<init>(r5, r4)
            r0.f17418p = r3
            Z.r r3 = new Z.r
            r3.<init>(r2, r7, r6, r4)
            java.lang.Object r6 = N3.AbstractC0419y.f(r3, r0)
            if (r6 != r1) goto L4f
            return
        L4f:
            D0.e r6 = new D0.e
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.C1804Q.a(E.B, s3.d):void");
    }

    @Override // N3.InterfaceC0417w
    public final InterfaceC1493i o() {
        return this.f17424p.o();
    }
}
