package G;

import K.C0246h1;
import K.C0267o1;
import K.D1;
import N.C0364m;
import N.C0372q;

/* renamed from: G.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0180i extends C3.m implements B3.f {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f2626o = 0;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f2627p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f2628q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0180i(B3.a aVar, boolean z4) {
        super(3);
        this.f2628q = aVar;
        this.f2627p = z4;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        switch (this.f2626o) {
            case 0:
                Z.o oVar = (Z.o) obj;
                C0372q c0372q = (C0372q) obj2;
                ((Number) obj3).intValue();
                c0372q.X(-196777734);
                long j5 = ((X) c0372q.l(Y.f2591a)).f2589a;
                boolean f5 = c0372q.f(j5);
                B3.a aVar = (B3.a) this.f2628q;
                boolean g5 = f5 | c0372q.g(aVar);
                boolean z4 = this.f2627p;
                boolean h5 = g5 | c0372q.h(z4);
                Object N4 = c0372q.N();
                if (h5 || N4 == C0364m.f5651a) {
                    N4 = new C0179h(j5, aVar, z4);
                    c0372q.h0(N4);
                }
                Z.o b5 = androidx.compose.ui.draw.a.b(oVar, (B3.c) N4);
                c0372q.q(false);
                return b5;
            default:
                int intValue = ((Number) obj3).intValue();
                boolean z5 = this.f2627p;
                C0246h1 c0246h1 = (C0246h1) this.f2628q;
                C0267o1.f4082a.b((D1) obj, null, z5, c0246h1, null, null, 0.0f, 0.0f, (C0372q) obj2, (intValue & 14) | 100663296);
                return o3.z.f13166a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0180i(boolean z4, C0246h1 c0246h1) {
        super(3);
        this.f2627p = z4;
        this.f2628q = c0246h1;
    }
}
