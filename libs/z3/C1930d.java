package z3;

import C3.l;
import java.io.File;

/* renamed from: z3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1930d extends AbstractC1927a {

    /* renamed from: b, reason: collision with root package name */
    public boolean f18338b;

    /* renamed from: c, reason: collision with root package name */
    public File[] f18339c;

    /* renamed from: d, reason: collision with root package name */
    public int f18340d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f18341e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1930d(e eVar, File file) {
        super(file);
        l.f(file, "rootDir");
        this.f18341e = eVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
    
        if (r0.length == 0) goto L22;
     */
    @Override // z3.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.File a() {
        /*
            r5 = this;
            boolean r0 = r5.f18338b
            java.io.File r1 = r5.f18344a
            z3.e r2 = r5.f18341e
            if (r0 != 0) goto L11
            J3.j r0 = r2.f18343q
            r0.getClass()
            r0 = 1
            r5.f18338b = r0
            return r1
        L11:
            java.io.File[] r0 = r5.f18339c
            r3 = 0
            if (r0 == 0) goto L25
            int r4 = r5.f18340d
            C3.l.c(r0)
            int r0 = r0.length
            if (r4 >= r0) goto L1f
            goto L25
        L1f:
            J3.j r0 = r2.f18343q
            r0.getClass()
            return r3
        L25:
            java.io.File[] r0 = r5.f18339c
            if (r0 != 0) goto L46
            java.io.File[] r0 = r1.listFiles()
            r5.f18339c = r0
            if (r0 != 0) goto L36
            J3.j r0 = r2.f18343q
            r0.getClass()
        L36:
            java.io.File[] r0 = r5.f18339c
            if (r0 == 0) goto L40
            C3.l.c(r0)
            int r0 = r0.length
            if (r0 != 0) goto L46
        L40:
            J3.j r0 = r2.f18343q
            r0.getClass()
            return r3
        L46:
            java.io.File[] r0 = r5.f18339c
            C3.l.c(r0)
            int r1 = r5.f18340d
            int r2 = r1 + 1
            r5.f18340d = r2
            r0 = r0[r1]
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: z3.C1930d.a():java.io.File");
    }
}
