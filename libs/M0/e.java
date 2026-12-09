package M0;

import A2.C0032v;
import B2.C0045i;
import B2.b0;
import E.v;
import N3.AbstractC0419y;
import N3.a0;
import e1.AbstractC0672c;
import s3.C1494j;

/* loaded from: classes.dex */
public final class e implements d {

    /* renamed from: a, reason: collision with root package name */
    public final C0045i f5248a;

    /* renamed from: b, reason: collision with root package name */
    public final p f5249b;

    /* renamed from: c, reason: collision with root package name */
    public final v f5250c;

    /* renamed from: d, reason: collision with root package name */
    public final h f5251d;

    /* renamed from: e, reason: collision with root package name */
    public final C0032v f5252e;

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, M0.h] */
    public e(C0045i c0045i, a aVar) {
        v vVar = f.f5253a;
        C0045i c0045i2 = f.f5254b;
        C1494j c1494j = C1494j.f14697n;
        ?? obj = new Object();
        O3.e eVar = P0.i.f6408a;
        g gVar = h.f5255a;
        gVar.getClass();
        AbstractC0419y.a(AbstractC0672c.x(gVar, eVar).g(c1494j).g(new a0(null)));
        C0032v c0032v = new C0032v(13);
        this.f5248a = c0045i;
        this.f5249b = aVar;
        this.f5250c = vVar;
        this.f5251d = obj;
        this.f5252e = c0032v;
        new b0(11, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007f A[Catch: Exception -> 0x0087, TRY_ENTER, TryCatch #2 {Exception -> 0x0087, blocks: (B:15:0x0028, B:18:0x003b, B:20:0x0045, B:21:0x0054, B:35:0x007f, B:36:0x0086, B:38:0x004a, B:40:0x004e, B:42:0x0039), top: B:14:0x0028 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final M0.s a(M0.r r8) {
        /*
            r7 = this;
            E.v r0 = r7.f5250c
            java.lang.Object r1 = r0.f1834o
            B2.i r1 = (B2.C0045i) r1
            monitor-enter(r1)
            java.lang.Object r2 = r0.f1835p     // Catch: java.lang.Throwable -> L24
            L0.b r2 = (L0.b) r2     // Catch: java.lang.Throwable -> L24
            java.lang.Object r2 = r2.a(r8)     // Catch: java.lang.Throwable -> L24
            M0.s r2 = (M0.s) r2     // Catch: java.lang.Throwable -> L24
            if (r2 == 0) goto L27
            boolean r3 = r2.f5281o     // Catch: java.lang.Throwable -> L24
            if (r3 == 0) goto L19
            monitor-exit(r1)
            goto L7c
        L19:
            java.lang.Object r2 = r0.f1835p     // Catch: java.lang.Throwable -> L24
            L0.b r2 = (L0.b) r2     // Catch: java.lang.Throwable -> L24
            java.lang.Object r2 = r2.c(r8)     // Catch: java.lang.Throwable -> L24
            M0.s r2 = (M0.s) r2     // Catch: java.lang.Throwable -> L24
            goto L27
        L24:
            r8 = move-exception
            goto L90
        L27:
            monitor-exit(r1)
            M0.h r1 = r7.f5251d     // Catch: java.lang.Exception -> L87
            r1.getClass()     // Catch: java.lang.Exception -> L87
            A2.v r1 = r7.f5252e     // Catch: java.lang.Exception -> L87
            r1.getClass()     // Catch: java.lang.Exception -> L87
            M0.q r2 = r8.f5275a     // Catch: java.lang.Exception -> L87
            r3 = 1
            if (r2 != 0) goto L39
            r4 = r3
            goto L3b
        L39:
            boolean r4 = r2 instanceof M0.b     // Catch: java.lang.Exception -> L87
        L3b:
            java.lang.Object r1 = r1.f311n     // Catch: java.lang.Exception -> L87
            B2.i r1 = (B2.C0045i) r1     // Catch: java.lang.Exception -> L87
            int r5 = r8.f5277c     // Catch: java.lang.Exception -> L87
            M0.k r6 = r8.f5276b     // Catch: java.lang.Exception -> L87
            if (r4 == 0) goto L4a
            android.graphics.Typeface r1 = r1.Q(r6, r5)     // Catch: java.lang.Exception -> L87
            goto L54
        L4a:
            boolean r4 = r2 instanceof M0.m     // Catch: java.lang.Exception -> L87
            if (r4 == 0) goto L5a
            M0.m r2 = (M0.m) r2     // Catch: java.lang.Exception -> L87
            android.graphics.Typeface r1 = r1.R(r2, r6, r5)     // Catch: java.lang.Exception -> L87
        L54:
            M0.s r2 = new M0.s     // Catch: java.lang.Exception -> L87
            r2.<init>(r1, r3)     // Catch: java.lang.Exception -> L87
            goto L5c
        L5a:
            r1 = 0
            r2 = r1
        L5c:
            if (r2 == 0) goto L7f
            java.lang.Object r1 = r0.f1834o
            B2.i r1 = (B2.C0045i) r1
            monitor-enter(r1)
            java.lang.Object r3 = r0.f1835p     // Catch: java.lang.Throwable -> L79
            L0.b r3 = (L0.b) r3     // Catch: java.lang.Throwable -> L79
            java.lang.Object r3 = r3.a(r8)     // Catch: java.lang.Throwable -> L79
            if (r3 != 0) goto L7b
            boolean r3 = r2.f5281o     // Catch: java.lang.Throwable -> L79
            if (r3 == 0) goto L7b
            java.lang.Object r0 = r0.f1835p     // Catch: java.lang.Throwable -> L79
            L0.b r0 = (L0.b) r0     // Catch: java.lang.Throwable -> L79
            r0.b(r8, r2)     // Catch: java.lang.Throwable -> L79
            goto L7b
        L79:
            r8 = move-exception
            goto L7d
        L7b:
            monitor-exit(r1)
        L7c:
            return r2
        L7d:
            monitor-exit(r1)
            throw r8
        L7f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> L87
            java.lang.String r0 = "Could not load font"
            r8.<init>(r0)     // Catch: java.lang.Exception -> L87
            throw r8     // Catch: java.lang.Exception -> L87
        L87:
            r8 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Could not load font"
            r0.<init>(r1, r8)
            throw r0
        L90:
            monitor-exit(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: M0.e.a(M0.r):M0.s");
    }

    public final s b(q qVar, k kVar, int i5, int i6) {
        p pVar = this.f5249b;
        pVar.getClass();
        k a5 = pVar.a(kVar);
        this.f5248a.getClass();
        return a(new r(qVar, a5, i5, i6, null));
    }
}
