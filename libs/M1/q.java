package M1;

import u1.h0;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final h0 f5402a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f5403b;

    public q(h0 h0Var, int[] iArr) {
        if (iArr.length == 0) {
            x1.c.o("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.f5402a = h0Var;
        this.f5403b = iArr;
    }
}
