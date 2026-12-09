package B2;

import C.C0076h;
import C.C0081j0;
import N.C0357i0;
import N.InterfaceC0341a0;
import N.U0;
import N3.InterfaceC0417w;
import android.os.Bundle;
import p.AbstractC1244d;
import p.C1242c;
import p.C1258k;
import p.C1262m;
import p3.C1314v;
import s.C1439n;
import s.InterfaceC1426g0;
import x.C1687H;
import x.C1723x;
import x.InterfaceC1697S;

/* renamed from: B2.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0056u extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f638o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f639p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f640q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f641r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f642s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0056u(Object obj, Object obj2, Object obj3, Object obj4, int i5) {
        super(1);
        this.f638o = i5;
        this.f639p = obj;
        this.f640q = obj2;
        this.f641r = obj3;
        this.f642s = obj4;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [C3.w, java.lang.Object] */
    @Override // B3.c
    public final Object invoke(Object obj) {
        boolean z4;
        switch (this.f638o) {
            case 0:
                C0049m c0049m = (C0049m) obj;
                C3.l.f(c0049m, "it");
                ((C3.s) this.f639p).f1297n = true;
                ((M) this.f640q).a((F) this.f641r, (Bundle) this.f642s, c0049m, C1314v.f13647n);
                return o3.z.f13166a;
            case 1:
                C0081j0 c0081j0 = (C0081j0) this.f639p;
                if (c0081j0.b()) {
                    ?? obj2 = new Object();
                    C0076h c0076h = new C0076h(c0081j0.f918d, c0081j0.f934t, (C3.w) obj2);
                    N0.z zVar = (N0.z) this.f640q;
                    N0.t tVar = zVar.f5909a;
                    tVar.e((N0.y) this.f641r, (N0.m) this.f642s, c0076h, c0081j0.f935u);
                    N0.D d5 = new N0.D(zVar, tVar);
                    zVar.f5910b.set(d5);
                    obj2.f1301n = d5;
                    c0081j0.f919e = d5;
                }
                return new Object();
            case 2:
                C1258k c1258k = (C1258k) obj;
                C1242c c1242c = (C1242c) this.f640q;
                AbstractC1244d.s(c1258k, c1242c.f13331c);
                C0357i0 c0357i0 = c1258k.f13413e;
                Object a5 = C1242c.a(c1242c, c0357i0.getValue());
                boolean a6 = C3.l.a(a5, c0357i0.getValue());
                B3.c cVar = (B3.c) this.f642s;
                if (!a6) {
                    c1242c.f13331c.f13428o.setValue(a5);
                    ((C1262m) this.f641r).f13428o.setValue(a5);
                    if (cVar != null) {
                        cVar.invoke(c1242c);
                    }
                    c1258k.a();
                    ((C3.s) this.f639p).f1297n = true;
                } else if (cVar != null) {
                    cVar.invoke(c1242c);
                }
                return o3.z.f13166a;
            case 3:
                long longValue = ((Number) obj).longValue();
                U0 u02 = (U0) ((InterfaceC0341a0) this.f639p).getValue();
                long longValue2 = u02 != null ? ((Number) u02.getValue()).longValue() : longValue;
                p.J j5 = (p.J) this.f640q;
                long j6 = j5.f13238c;
                P.d dVar = j5.f13236a;
                InterfaceC0417w interfaceC0417w = (InterfaceC0417w) this.f642s;
                int i5 = 0;
                C3.t tVar2 = (C3.t) this.f641r;
                if (j6 == Long.MIN_VALUE || tVar2.f1298n != AbstractC1244d.n(interfaceC0417w.o())) {
                    j5.f13238c = longValue;
                    int i6 = dVar.f6367p;
                    if (i6 > 0) {
                        Object[] objArr = dVar.f6365n;
                        int i7 = 0;
                        do {
                            ((p.G) objArr[i7]).f13207t = true;
                            i7++;
                        } while (i7 < i6);
                    }
                    tVar2.f1298n = AbstractC1244d.n(interfaceC0417w.o());
                }
                float f5 = tVar2.f1298n;
                if (f5 == 0.0f) {
                    int i8 = dVar.f6367p;
                    if (i8 > 0) {
                        Object[] objArr2 = dVar.f6365n;
                        do {
                            p.G g5 = (p.G) objArr2[i5];
                            g5.f13204q.setValue(g5.f13205r.f13463c);
                            g5.f13207t = true;
                            i5++;
                        } while (i5 < i8);
                    }
                } else {
                    long j7 = ((float) (longValue2 - j5.f13238c)) / f5;
                    int i9 = dVar.f6367p;
                    if (i9 > 0) {
                        Object[] objArr3 = dVar.f6365n;
                        z4 = true;
                        int i10 = 0;
                        do {
                            p.G g6 = (p.G) objArr3[i10];
                            if (!g6.f13206s) {
                                g6.f13209v.f13237b.setValue(Boolean.FALSE);
                                if (g6.f13207t) {
                                    g6.f13207t = false;
                                    g6.f13208u = j7;
                                }
                                long j8 = j7 - g6.f13208u;
                                g6.f13204q.setValue(g6.f13205r.c(j8));
                                g6.f13206s = g6.f13205r.h(j8);
                            }
                            if (!g6.f13206s) {
                                z4 = false;
                            }
                            i10++;
                        } while (i10 < i9);
                    } else {
                        z4 = true;
                    }
                    j5.f13239d.setValue(Boolean.valueOf(!z4));
                }
                return o3.z.f13166a;
            case 4:
                C1258k c1258k2 = (C1258k) obj;
                float floatValue = ((Number) c1258k2.f13413e.getValue()).floatValue();
                C3.t tVar3 = (C3.t) this.f639p;
                float f6 = floatValue - tVar3.f1298n;
                float a7 = ((InterfaceC1426g0) this.f640q).a(f6);
                tVar3.f1298n = ((Number) c1258k2.f13413e.getValue()).floatValue();
                ((C3.t) this.f641r).f1298n = ((Number) c1258k2.f13409a.f13181b.invoke(c1258k2.f13414f)).floatValue();
                if (Math.abs(f6 - a7) > 0.5f) {
                    c1258k2.a();
                }
                ((C1439n) this.f642s).getClass();
                return o3.z.f13166a;
            default:
                C c5 = new C((C1723x) this.f640q, (w0.a0) this.f641r, (InterfaceC1697S) this.f642s, 23);
                C1687H c1687h = (C1687H) this.f639p;
                c1687h.f16540d = c5;
                return new C.r(8, c1687h);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0056u(C1242c c1242c, C1262m c1262m, B3.c cVar, C3.s sVar) {
        super(1);
        this.f638o = 2;
        this.f640q = c1242c;
        this.f641r = c1262m;
        this.f642s = cVar;
        this.f639p = sVar;
    }
}
