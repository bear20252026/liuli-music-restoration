package p;

import N.C0346d;
import N.C0357i0;
import s3.InterfaceC1488d;

/* renamed from: p.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1242c {

    /* renamed from: a, reason: collision with root package name */
    public final B0 f13329a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f13330b;

    /* renamed from: c, reason: collision with root package name */
    public final C1262m f13331c;

    /* renamed from: d, reason: collision with root package name */
    public final C0357i0 f13332d;

    /* renamed from: e, reason: collision with root package name */
    public final C0357i0 f13333e;

    /* renamed from: f, reason: collision with root package name */
    public final P f13334f;

    /* renamed from: g, reason: collision with root package name */
    public final C1251g0 f13335g;

    /* renamed from: h, reason: collision with root package name */
    public final r f13336h;

    /* renamed from: i, reason: collision with root package name */
    public final r f13337i;

    /* renamed from: j, reason: collision with root package name */
    public final r f13338j;

    /* renamed from: k, reason: collision with root package name */
    public final r f13339k;

    public C1242c(Object obj, B0 b02, Object obj2) {
        r rVar;
        r rVar2;
        this.f13329a = b02;
        this.f13330b = obj2;
        C1262m c1262m = new C1262m(b02, obj, null, 60);
        this.f13331c = c1262m;
        Boolean bool = Boolean.FALSE;
        N.V v4 = N.V.f5595s;
        this.f13332d = C0346d.Q(bool, v4);
        this.f13333e = C0346d.Q(obj, v4);
        this.f13334f = new P();
        this.f13335g = new C1251g0(obj2);
        r rVar3 = c1262m.f13429p;
        boolean z4 = rVar3 instanceof C1263n;
        if (z4) {
            rVar = AbstractC1244d.f13349e;
        } else if (rVar3 instanceof C1264o) {
            rVar = AbstractC1244d.f13350f;
        } else {
            rVar = rVar3 instanceof C1265p ? AbstractC1244d.f13351g : AbstractC1244d.f13352h;
        }
        this.f13336h = rVar;
        if (z4) {
            rVar2 = AbstractC1244d.f13345a;
        } else if (rVar3 instanceof C1264o) {
            rVar2 = AbstractC1244d.f13346b;
        } else {
            rVar2 = rVar3 instanceof C1265p ? AbstractC1244d.f13347c : AbstractC1244d.f13348d;
        }
        this.f13337i = rVar2;
        this.f13338j = rVar;
        this.f13339k = rVar2;
    }

    public static final Object a(C1242c c1242c, Object obj) {
        r rVar = c1242c.f13336h;
        r rVar2 = c1242c.f13338j;
        boolean a5 = C3.l.a(rVar2, rVar);
        r rVar3 = c1242c.f13339k;
        if (a5 && C3.l.a(rVar3, c1242c.f13337i)) {
            return obj;
        }
        B0 b02 = c1242c.f13329a;
        r rVar4 = (r) b02.f13180a.invoke(obj);
        int b5 = rVar4.b();
        boolean z4 = false;
        for (int i5 = 0; i5 < b5; i5++) {
            if (rVar4.a(i5) < rVar2.a(i5) || rVar4.a(i5) > rVar3.a(i5)) {
                rVar4.e(m4.d.p(rVar4.a(i5), rVar2.a(i5), rVar3.a(i5)), i5);
                z4 = true;
            }
        }
        return z4 ? b02.f13181b.invoke(rVar4) : obj;
    }

    public static final void b(C1242c c1242c) {
        C1262m c1262m = c1242c.f13331c;
        c1262m.f13429p.d();
        c1262m.f13430q = Long.MIN_VALUE;
        c1242c.f13332d.setValue(Boolean.FALSE);
    }

    public static Object c(C1242c c1242c, Object obj, InterfaceC1260l interfaceC1260l, B3.c cVar, InterfaceC1488d interfaceC1488d, int i5) {
        if ((i5 & 2) != 0) {
            interfaceC1260l = c1242c.f13335g;
        }
        InterfaceC1260l interfaceC1260l2 = interfaceC1260l;
        Object invoke = c1242c.f13329a.f13181b.invoke(c1242c.f13331c.f13429p);
        if ((i5 & 8) != 0) {
            cVar = null;
        }
        Object d5 = c1242c.d();
        B0 b02 = c1242c.f13329a;
        return P.a(c1242c.f13334f, new C1238a(c1242c, invoke, new o0(interfaceC1260l2, b02, d5, obj, (r) b02.f13180a.invoke(invoke)), c1242c.f13331c.f13430q, cVar, null), interfaceC1488d);
    }

    public final Object d() {
        return this.f13331c.f13428o.getValue();
    }

    public final Object e(Object obj, InterfaceC1488d interfaceC1488d) {
        Object a5 = P.a(this.f13334f, new C1240b(this, obj, null), interfaceC1488d);
        return a5 == t3.a.f14864n ? a5 : o3.z.f13166a;
    }

    public /* synthetic */ C1242c(Object obj, B0 b02, Object obj2, int i5) {
        this(obj, b02, (i5 & 4) != 0 ? null : obj2);
    }
}
