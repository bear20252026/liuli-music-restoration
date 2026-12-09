package O1;

import A2.C0032v;
import G.C0185n;
import u1.r0;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final C0032v f6317a;

    /* renamed from: b, reason: collision with root package name */
    public final p f6318b;

    /* renamed from: c, reason: collision with root package name */
    public final o f6319c = new o();

    /* renamed from: d, reason: collision with root package name */
    public final J0.g f6320d = new J0.g(4, (byte) 0);

    /* renamed from: e, reason: collision with root package name */
    public final J0.g f6321e = new J0.g(4, (byte) 0);

    /* renamed from: f, reason: collision with root package name */
    public final C0185n f6322f;

    /* renamed from: g, reason: collision with root package name */
    public r0 f6323g;

    /* renamed from: h, reason: collision with root package name */
    public r0 f6324h;

    /* renamed from: i, reason: collision with root package name */
    public long f6325i;

    /* renamed from: j, reason: collision with root package name */
    public long f6326j;

    public u(C0032v c0032v, p pVar) {
        this.f6317a = c0032v;
        this.f6318b = pVar;
        C0185n c0185n = new C0185n(5, (byte) 0);
        int highestOneBit = Integer.bitCount(16) != 1 ? Integer.highestOneBit(15) << 1 : 16;
        c0185n.f2637b = 0;
        c0185n.f2638c = 0;
        c0185n.f2640e = new long[highestOneBit];
        c0185n.f2639d = highestOneBit - 1;
        this.f6322f = c0185n;
        this.f6324h = r0.f15493e;
        this.f6326j = -9223372036854775807L;
    }

    public final void a() {
        C0185n c0185n = this.f6322f;
        c0185n.f2637b = 0;
        c0185n.f2638c = 0;
        this.f6326j = -9223372036854775807L;
        J0.g gVar = this.f6321e;
        if (gVar.p() > 0) {
            x1.c.d(gVar.p() > 0);
            while (gVar.p() > 1) {
                gVar.k();
            }
            Object k5 = gVar.k();
            k5.getClass();
            gVar.a(0L, (Long) k5);
        }
        r0 r0Var = this.f6323g;
        J0.g gVar2 = this.f6320d;
        if (r0Var != null) {
            gVar2.c();
            return;
        }
        if (gVar2.p() > 0) {
            x1.c.d(gVar2.p() > 0);
            while (gVar2.p() > 1) {
                gVar2.k();
            }
            Object k6 = gVar2.k();
            k6.getClass();
            this.f6323g = (r0) k6;
        }
    }
}
