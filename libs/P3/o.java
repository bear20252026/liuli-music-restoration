package P3;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes.dex */
public final class o extends S3.r {

    /* renamed from: e, reason: collision with root package name */
    public final g f6502e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f6503f;

    public o(long j5, o oVar, g gVar, int i5) {
        super(j5, oVar, i5);
        this.f6502e = gVar;
        this.f6503f = new AtomicReferenceArray(i.f6478b * 2);
    }

    @Override // S3.r
    public final int f() {
        return i.f6478b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x005b, code lost:
    
        m(r7, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x005e, code lost:
    
        if (r1 == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0060, code lost:
    
        C3.l.c(r4);
        r7 = r4.f6475o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0065, code lost:
    
        if (r7 == null) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0067, code lost:
    
        S3.a.a(r7, r0, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x006a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:?, code lost:
    
        return;
     */
    @Override // S3.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(int r7, s3.InterfaceC1493i r8) {
        /*
            r6 = this;
            int r0 = P3.i.f6478b
            if (r7 < r0) goto L6
            r1 = 1
            goto L7
        L6:
            r1 = 0
        L7:
            if (r1 == 0) goto La
            int r7 = r7 - r0
        La:
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r6.f6503f
            int r2 = r7 * 2
            java.lang.Object r0 = r0.get(r2)
        L12:
            java.lang.Object r2 = r6.k(r7)
            boolean r3 = r2 instanceof N3.x0
            P3.g r4 = r6.f6502e
            r5 = 0
            if (r3 != 0) goto L6b
            boolean r3 = r2 instanceof P3.x
            if (r3 == 0) goto L22
            goto L6b
        L22:
            Q1.n r3 = P3.i.f6486j
            if (r2 == r3) goto L5b
            Q1.n r3 = P3.i.f6487k
            if (r2 != r3) goto L2b
            goto L5b
        L2b:
            Q1.n r3 = P3.i.f6483g
            if (r2 == r3) goto L12
            Q1.n r3 = P3.i.f6482f
            if (r2 != r3) goto L34
            goto L12
        L34:
            Q1.n r7 = P3.i.f6485i
            if (r2 == r7) goto L5a
            Q1.n r7 = P3.i.f6480d
            if (r2 != r7) goto L3d
            goto L5a
        L3d:
            Q1.n r7 = P3.i.f6488l
            if (r2 != r7) goto L42
            return
        L42:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "unexpected state: "
            r8.<init>(r0)
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L5a:
            return
        L5b:
            r6.m(r7, r5)
            if (r1 == 0) goto L6a
            C3.l.c(r4)
            B3.c r7 = r4.f6475o
            if (r7 == 0) goto L6a
            S3.a.a(r7, r0, r8)
        L6a:
            return
        L6b:
            if (r1 == 0) goto L70
            Q1.n r3 = P3.i.f6486j
            goto L72
        L70:
            Q1.n r3 = P3.i.f6487k
        L72:
            boolean r2 = r6.j(r2, r7, r3)
            if (r2 == 0) goto L12
            r6.m(r7, r5)
            r2 = r1 ^ 1
            r6.l(r7, r2)
            if (r1 == 0) goto L8c
            C3.l.c(r4)
            B3.c r7 = r4.f6475o
            if (r7 == 0) goto L8c
            S3.a.a(r7, r0, r8)
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: P3.o.g(int, s3.i):void");
    }

    public final boolean j(Object obj, int i5, Object obj2) {
        AtomicReferenceArray atomicReferenceArray = this.f6503f;
        int i6 = (i5 * 2) + 1;
        while (!atomicReferenceArray.compareAndSet(i6, obj, obj2)) {
            if (atomicReferenceArray.get(i6) != obj) {
                return false;
            }
        }
        return true;
    }

    public final Object k(int i5) {
        return this.f6503f.get((i5 * 2) + 1);
    }

    public final void l(int i5, boolean z4) {
        if (z4) {
            g gVar = this.f6502e;
            C3.l.c(gVar);
            gVar.L((this.f7176c * i.f6478b) + i5);
        }
        h();
    }

    public final void m(int i5, Object obj) {
        this.f6503f.set(i5 * 2, obj);
    }

    public final void n(int i5, Object obj) {
        this.f6503f.set((i5 * 2) + 1, obj);
    }
}
