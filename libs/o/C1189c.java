package o;

import g0.C0743u;
import h0.C0761d;
import p.AbstractC1244d;
import p.C1264o;
import p.C1266q;
import v.AbstractC1557c;

/* renamed from: o.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1189c extends C3.m implements B3.c {

    /* renamed from: p, reason: collision with root package name */
    public static final C1189c f12889p = new C1189c(1, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final C1189c f12890q = new C1189c(1, 1);

    /* renamed from: r, reason: collision with root package name */
    public static final C1189c f12891r = new C1189c(1, 2);

    /* renamed from: s, reason: collision with root package name */
    public static final C1189c f12892s = new C1189c(1, 3);

    /* renamed from: t, reason: collision with root package name */
    public static final C1189c f12893t = new C1189c(1, 4);

    /* renamed from: u, reason: collision with root package name */
    public static final C1189c f12894u = new C1189c(1, 5);

    /* renamed from: v, reason: collision with root package name */
    public static final C1189c f12895v = new C1189c(1, 6);

    /* renamed from: w, reason: collision with root package name */
    public static final C1189c f12896w = new C1189c(1, 7);

    /* renamed from: x, reason: collision with root package name */
    public static final C1189c f12897x = new C1189c(1, 8);

    /* renamed from: y, reason: collision with root package name */
    public static final C1189c f12898y = new C1189c(1, 9);

    /* renamed from: z, reason: collision with root package name */
    public static final C1189c f12899z = new C1189c(1, 10);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f12900o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1189c(int i5, int i6) {
        super(i5);
        this.f12900o = i6;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f12900o) {
            case 0:
                return obj;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 2:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return bool2;
            case 3:
                long b5 = C0743u.b(((C0743u) obj).f9689a, C0761d.f9819t);
                return new C1266q(C0743u.e(b5), C0743u.i(b5), C0743u.h(b5), C0743u.f(b5));
            case 4:
                return obj;
            case AbstractC1557c.f15657f /* 5 */:
                long j5 = ((g0.X) obj).f9653a;
                return new C1264o(g0.X.b(j5), g0.X.c(j5));
            case AbstractC1557c.f15655d /* 6 */:
                C1264o c1264o = (C1264o) obj;
                return new g0.X(g0.L.i(c1264o.f13459a, c1264o.f13460b));
            case 7:
                return AbstractC1244d.q(0.0f, 0.0f, null, 7);
            case 8:
                ((Number) obj).intValue();
                return 0;
            case AbstractC1557c.f15654c /* 9 */:
                ((Number) obj).intValue();
                return 0;
            default:
                return AbstractC1166E.f12817c;
        }
    }
}
