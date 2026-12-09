package v;

import N.C0364m;
import N.C0372q;

/* renamed from: v.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1573t {

    /* renamed from: a, reason: collision with root package name */
    public static final C1575v f15709a = new C1575v(AbstractC1564j.f15676c, Z.b.f7920z);

    public static final C1575v a(InterfaceC1562h interfaceC1562h, Z.e eVar, C0372q c0372q, int i5) {
        if (C3.l.a(interfaceC1562h, AbstractC1564j.f15676c) && eVar.equals(Z.b.f7920z)) {
            c0372q.X(345962472);
            c0372q.q(false);
            return f15709a;
        }
        c0372q.X(346016319);
        boolean z4 = true;
        boolean z5 = (((i5 & 14) ^ 6) > 4 && c0372q.g(interfaceC1562h)) || (i5 & 6) == 4;
        if ((((i5 & 112) ^ 48) <= 32 || !c0372q.g(eVar)) && (i5 & 48) != 32) {
            z4 = false;
        }
        boolean z6 = z5 | z4;
        Object N4 = c0372q.N();
        if (z6 || N4 == C0364m.f5651a) {
            N4 = new C1575v(interfaceC1562h, eVar);
            c0372q.h0(N4);
        }
        C1575v c1575v = (C1575v) N4;
        c0372q.q(false);
        return c1575v;
    }
}
