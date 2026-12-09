package D2;

import B1.s;
import B2.S;
import B2.Z;
import C3.l;
import Y3.g;
import Y3.k;
import Z3.d;
import d.F;
import java.util.LinkedHashMap;
import java.util.Map;
import p3.AbstractC1288B;

/* loaded from: classes.dex */
public final class b extends J2.a {

    /* renamed from: j, reason: collision with root package name */
    public final W3.a f1764j;

    /* renamed from: k, reason: collision with root package name */
    public final Map f1765k;

    /* renamed from: l, reason: collision with root package name */
    public final F f1766l = d4.a.f9175a;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedHashMap f1767m = new LinkedHashMap();

    /* renamed from: n, reason: collision with root package name */
    public int f1768n = -1;

    public b(W3.a aVar, LinkedHashMap linkedHashMap) {
        this.f1764j = aVar;
        this.f1765k = linkedHashMap;
    }

    @Override // J2.a
    public final void T(g gVar, int i5) {
        l.f(gVar, "descriptor");
        this.f1768n = i5;
    }

    @Override // J2.a
    public final void a0(Object obj) {
        l.f(obj, "value");
        u0(obj);
    }

    @Override // Z3.d
    public final F b() {
        return this.f1766l;
    }

    @Override // Z3.d
    public final void d() {
        u0(null);
    }

    @Override // J2.a, Z3.d
    public final void e(W3.a aVar, Object obj) {
        l.f(aVar, "serializer");
        u0(obj);
    }

    @Override // J2.a, Z3.d
    public final d j(g gVar) {
        l.f(gVar, "descriptor");
        if (l.a(gVar.c(), k.f7898m) && gVar.g() && gVar.e() == 1) {
            this.f1768n = 0;
        }
        return this;
    }

    public final Map t0(Object obj) {
        l.f(obj, "value");
        super.e(this.f1764j, obj);
        return AbstractC1288B.L(this.f1767m);
    }

    public final void u0(Object obj) {
        String f5 = this.f1764j.getDescriptor().f(this.f1768n);
        Z z4 = (Z) this.f1765k.get(f5);
        if (z4 == null) {
            throw new IllegalStateException(s.i("Cannot find NavType for argument ", f5, ". Please provide NavType through typeMap.").toString());
        }
        this.f1767m.put(f5, z4 instanceof S ? ((S) z4).m(obj) : e4.l.G(z4.f(obj)));
    }
}
