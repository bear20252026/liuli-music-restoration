package C;

import N.C0364m;
import N.C0372q;

/* renamed from: C.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0068d extends C3.m implements B3.f {

    /* renamed from: p, reason: collision with root package name */
    public static final C0068d f851p = new C0068d(3, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final C0068d f852q = new C0068d(3, 1);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f853o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0068d(int i5, int i6) {
        super(i5);
        this.f853o = i6;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        switch (this.f853o) {
            case 0:
                Z.o oVar = (Z.o) obj;
                C0372q c0372q = (C0372q) obj2;
                ((Number) obj3).intValue();
                c0372q.X(-2126899193);
                long j5 = ((G.X) c0372q.l(G.Y.f2591a)).f2589a;
                Z.l lVar = Z.l.f7932b;
                boolean f5 = c0372q.f(j5);
                Object N4 = c0372q.N();
                if (f5 || N4 == C0364m.f5651a) {
                    N4 = new C0066c(j5, 0);
                    c0372q.h0(N4);
                }
                Z.o i5 = oVar.i(androidx.compose.ui.draw.a.b(lVar, (B3.c) N4));
                c0372q.q(false);
                return i5;
            default:
                B3.e eVar = (B3.e) obj;
                C0372q c0372q2 = (C0372q) obj2;
                int intValue = ((Number) obj3).intValue();
                if ((intValue & 6) == 0) {
                    intValue |= c0372q2.i(eVar) ? 4 : 2;
                }
                if ((intValue & 19) == 18 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    eVar.invoke(c0372q2, Integer.valueOf(intValue & 14));
                }
                return o3.z.f13166a;
        }
    }
}
