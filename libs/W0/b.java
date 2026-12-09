package W0;

import o3.z;

/* loaded from: classes.dex */
public final class b extends C3.m implements B3.c {

    /* renamed from: p, reason: collision with root package name */
    public static final b f7552p = new b(1, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final b f7553q = new b(1, 1);

    /* renamed from: r, reason: collision with root package name */
    public static final b f7554r = new b(1, 2);

    /* renamed from: s, reason: collision with root package name */
    public static final b f7555s = new b(1, 3);

    /* renamed from: t, reason: collision with root package name */
    public static final b f7556t = new b(1, 4);

    /* renamed from: u, reason: collision with root package name */
    public static final b f7557u = new b(1, 5);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f7558o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i5, int i6) {
        super(i5);
        this.f7558o = i6;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        z zVar = z.f13166a;
        switch (this.f7558o) {
            case 0:
                I3.d[] dVarArr = F0.s.f2218a;
                ((F0.i) obj).e(F0.p.f2206r, zVar);
                return zVar;
            case 1:
                ((Number) obj).longValue();
                return zVar;
            case 2:
                return zVar;
            case 3:
                I3.d[] dVarArr2 = F0.s.f2218a;
                ((F0.i) obj).e(F0.p.f2205q, zVar);
                return zVar;
            case 4:
                return zVar;
            default:
                u uVar = (u) obj;
                if (uVar.isAttachedToWindow()) {
                    uVar.n();
                }
                return zVar;
        }
    }
}
