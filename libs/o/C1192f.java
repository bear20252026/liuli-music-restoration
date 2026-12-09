package o;

import C.C0093p0;
import C.Q0;
import N.C0357i0;
import N.C0364m;
import N.C0372q;
import p.v0;

/* renamed from: o.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1192f extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ v0 f12912o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f12913p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.c f12914q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C1201o f12915r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ X.s f12916s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ B3.g f12917t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1192f(v0 v0Var, Object obj, B3.c cVar, C1201o c1201o, X.s sVar, V.a aVar) {
        super(2);
        this.f12912o = v0Var;
        this.f12913p = obj;
        this.f12914q = cVar;
        this.f12915r = c1201o;
        this.f12916s = sVar;
        this.f12917t = aVar;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        C0372q c0372q = (C0372q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            Object N4 = c0372q.N();
            Object obj3 = C0364m.f5651a;
            B3.c cVar = this.f12914q;
            C1201o c1201o = this.f12915r;
            if (N4 == obj3) {
                N4 = (C1210x) cVar.invoke(c1201o);
                c0372q.h0(N4);
            }
            C1210x c1210x = (C1210x) N4;
            v0 v0Var = this.f12912o;
            Object c5 = v0Var.f().c();
            Object obj4 = this.f12913p;
            boolean h5 = c0372q.h(C3.l.a(c5, obj4));
            Object N5 = c0372q.N();
            if (h5 || N5 == obj3) {
                N5 = C3.l.a(v0Var.f().c(), obj4) ? C1172K.f12841b : ((C1210x) cVar.invoke(c1201o)).f12975b;
                c0372q.h0(N5);
            }
            C1172K c1172k = (C1172K) N5;
            Object N6 = c0372q.N();
            C0357i0 c0357i0 = v0Var.f13534d;
            if (N6 == obj3) {
                N6 = new C1198l(C3.l.a(obj4, c0357i0.getValue()));
                c0372q.h0(N6);
            }
            C1198l c1198l = (C1198l) N6;
            C1171J c1171j = c1210x.f12974a;
            Z.l lVar = Z.l.f7932b;
            boolean i5 = c0372q.i(c1210x);
            Object N7 = c0372q.N();
            if (i5 || N7 == obj3) {
                N7 = new Q0(3, c1210x);
                c0372q.h0(N7);
            }
            Z.o b5 = androidx.compose.ui.layout.a.b(lVar, (B3.f) N7);
            c1198l.f12934b.setValue(Boolean.valueOf(C3.l.a(obj4, c0357i0.getValue())));
            Z.o i6 = b5.i(c1198l);
            boolean i7 = c0372q.i(obj4);
            Object N8 = c0372q.N();
            if (i7 || N8 == obj3) {
                N8 = new C1191e(0, obj4);
                c0372q.h0(N8);
            }
            B3.c cVar2 = (B3.c) N8;
            boolean g5 = c0372q.g(c1172k);
            Object N9 = c0372q.N();
            if (g5 || N9 == obj3) {
                N9 = new C0093p0(8, c1172k);
                c0372q.h0(N9);
            }
            androidx.compose.animation.a.a(this.f12912o, cVar2, i6, c1171j, c1172k, (B3.e) N9, V.f.b(-616195562, new C.v0(this.f12916s, obj4, c1201o, (V.a) this.f12917t, 1), c0372q), c0372q, 12582912);
        }
        return o3.z.f13166a;
    }
}
