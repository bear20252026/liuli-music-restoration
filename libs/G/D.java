package G;

import f0.C0699c;
import p.C1264o;

/* loaded from: classes.dex */
public final class D extends C3.m implements B3.c {

    /* renamed from: p, reason: collision with root package name */
    public static final D f2515p = new D(1, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final D f2516q = new D(1, 1);

    /* renamed from: r, reason: collision with root package name */
    public static final D f2517r = new D(1, 2);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f2518o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D(int i5, int i6) {
        super(i5);
        this.f2518o = i6;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f2518o) {
            case 0:
                long j5 = ((C0699c) obj).f9515a;
                return e3.d.P(j5) ? new C1264o(C0699c.d(j5), C0699c.e(j5)) : G.f2526a;
            case 1:
                C1264o c1264o = (C1264o) obj;
                return new C0699c(e3.d.r(c1264o.f13459a, c1264o.f13460b));
            default:
                return o3.z.f13166a;
        }
    }
}
