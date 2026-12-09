package m3;

import N.C0372q;
import N.InterfaceC0341a0;
import a.AbstractC0474a;
import g0.C0743u;
import n3.C1159d;
import p3.AbstractC1307o;
import v.AbstractC1569o;

/* loaded from: classes.dex */
public final class Z0 implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C1159d f12259n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f12260o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12261p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12262q;

    public Z0(C1159d c1159d, float f5, N.U0 u02, InterfaceC0341a0 interfaceC0341a0) {
        this.f12259n = c1159d;
        this.f12260o = f5;
        this.f12261p = u02;
        this.f12262q = interfaceC0341a0;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        androidx.compose.foundation.layout.c cVar = (androidx.compose.foundation.layout.c) obj;
        C0372q c0372q = (C0372q) obj2;
        int intValue = ((Number) obj3).intValue();
        C3.l.f(cVar, "$this$BoxWithConstraints");
        if ((intValue & 6) == 0) {
            intValue |= c0372q.g(cVar) ? 4 : 2;
        }
        if ((intValue & 19) == 18 && c0372q.D()) {
            c0372q.S();
        } else {
            float d5 = cVar.d();
            Z.l lVar = Z.l.f7932b;
            Z.o d6 = androidx.compose.foundation.layout.d.d(lVar, 1.0f);
            N.U0 u02 = this.f12261p;
            Z.o n5 = AbstractC0474a.n(androidx.compose.foundation.layout.d.f(d6, ((T0.e) u02.getValue()).f7195n), B.e.a());
            C1159d c1159d = this.f12259n;
            long j5 = c1159d.f12775h;
            d.F f5 = g0.L.f9599a;
            AbstractC1569o.a(androidx.compose.foundation.a.b(n5, j5, f5), c0372q, 0);
            float f6 = d5 * this.f12260o;
            AbstractC1569o.a(androidx.compose.foundation.a.a(AbstractC0474a.n(androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.n(lVar, f6), ((T0.e) u02.getValue()).f7195n), B.e.a()), d.F.y(AbstractC1307o.W(new C0743u(c1159d.f12770c), new C0743u(c1159d.f12769b))), null, 6), c0372q, 0);
            float f7 = ((Float) this.f12262q.getValue()) != null ? 16 : 11;
            B.d dVar = B.e.f338a;
            AbstractC1569o.a(androidx.compose.foundation.a.b(AbstractC0474a.n(android.support.v4.media.session.b.C(androidx.compose.foundation.layout.d.k(androidx.compose.foundation.layout.a.h(lVar, f6 - (f7 / 2), 0), f7), 4, dVar, 0L, 0L, 28), dVar), C0743u.f9683c, f5), c0372q, 0);
        }
        return o3.z.f13166a;
    }
}
