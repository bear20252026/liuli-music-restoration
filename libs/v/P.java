package v;

import N.C0364m;
import N.C0372q;

/* loaded from: classes.dex */
public abstract class P {

    /* renamed from: a, reason: collision with root package name */
    public static final Q f15607a = new Q(AbstractC1564j.f15674a, Z.b.f7917w);

    public static final Q a(InterfaceC1560f interfaceC1560f, Z.f fVar, C0372q c0372q, int i5) {
        if (C3.l.a(interfaceC1560f, AbstractC1564j.f15674a) && C3.l.a(fVar, Z.b.f7917w)) {
            c0372q.X(-849081669);
            c0372q.q(false);
            return f15607a;
        }
        c0372q.X(-849030798);
        boolean z4 = true;
        boolean z5 = (((i5 & 14) ^ 6) > 4 && c0372q.g(interfaceC1560f)) || (i5 & 6) == 4;
        if ((((i5 & 112) ^ 48) <= 32 || !c0372q.g(fVar)) && (i5 & 48) != 32) {
            z4 = false;
        }
        boolean z6 = z5 | z4;
        Object N4 = c0372q.N();
        if (z6 || N4 == C0364m.f5651a) {
            N4 = new Q(interfaceC1560f, fVar);
            c0372q.h0(N4);
        }
        Q q5 = (Q) N4;
        c0372q.q(false);
        return q5;
    }
}
