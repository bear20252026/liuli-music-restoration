package M1;

import c3.AbstractC0572A;
import c3.c0;
import c3.m0;
import x1.y;

/* loaded from: classes.dex */
public final class o extends n {

    /* renamed from: A, reason: collision with root package name */
    public final boolean f5379A;

    /* renamed from: B, reason: collision with root package name */
    public final boolean f5380B;

    /* renamed from: C, reason: collision with root package name */
    public final int f5381C;

    /* renamed from: D, reason: collision with root package name */
    public final boolean f5382D;

    /* renamed from: E, reason: collision with root package name */
    public final boolean f5383E;

    /* renamed from: F, reason: collision with root package name */
    public final int f5384F;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f5385r;

    /* renamed from: s, reason: collision with root package name */
    public final i f5386s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f5387t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f5388u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f5389v;

    /* renamed from: w, reason: collision with root package name */
    public final int f5390w;

    /* renamed from: x, reason: collision with root package name */
    public final int f5391x;

    /* renamed from: y, reason: collision with root package name */
    public final int f5392y;

    /* renamed from: z, reason: collision with root package name */
    public final int f5393z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public o(int r8, u1.h0 r9, int r10, M1.i r11, int r12, int r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: M1.o.<init>(int, u1.h0, int, M1.i, int, int, boolean):void");
    }

    public static int c(o oVar, o oVar2) {
        AbstractC0572A c5 = AbstractC0572A.f8790a.c(oVar.f5388u, oVar2.f5388u).a(oVar.f5393z, oVar2.f5393z).c(oVar.f5379A, oVar2.f5379A).c(oVar.f5389v, oVar2.f5389v).c(oVar.f5385r, oVar2.f5385r).c(oVar.f5387t, oVar2.f5387t);
        Integer valueOf = Integer.valueOf(oVar.f5392y);
        Integer valueOf2 = Integer.valueOf(oVar2.f5392y);
        c0.f8845n.getClass();
        AbstractC0572A b5 = c5.b(valueOf, valueOf2, m0.f8894n);
        boolean z4 = oVar2.f5382D;
        boolean z5 = oVar.f5382D;
        AbstractC0572A c6 = b5.c(z5, z4);
        boolean z6 = oVar2.f5383E;
        boolean z7 = oVar.f5383E;
        AbstractC0572A c7 = c6.c(z7, z6);
        if (z5 && z7) {
            c7 = c7.a(oVar.f5384F, oVar2.f5384F);
        }
        return c7.e();
    }

    @Override // M1.n
    public final int a() {
        return this.f5381C;
    }

    @Override // M1.n
    public final boolean b(n nVar) {
        o oVar = (o) nVar;
        if (this.f5380B || y.a(this.f5378q.f15478n, oVar.f5378q.f15478n)) {
            if (!this.f5386s.f5352l0) {
                if (this.f5382D != oVar.f5382D || this.f5383E != oVar.f5383E) {
                }
            }
            return true;
        }
        return false;
    }
}
