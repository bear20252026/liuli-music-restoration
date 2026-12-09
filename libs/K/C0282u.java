package K;

import v.AbstractC1557c;

/* renamed from: K.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0282u extends C3.m implements B3.c {

    /* renamed from: p, reason: collision with root package name */
    public static final C0282u f4182p = new C0282u(1, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final C0282u f4183q = new C0282u(1, 1);

    /* renamed from: r, reason: collision with root package name */
    public static final C0282u f4184r = new C0282u(1, 2);

    /* renamed from: s, reason: collision with root package name */
    public static final C0282u f4185s = new C0282u(1, 3);

    /* renamed from: t, reason: collision with root package name */
    public static final C0282u f4186t = new C0282u(1, 4);

    /* renamed from: u, reason: collision with root package name */
    public static final C0282u f4187u = new C0282u(1, 5);

    /* renamed from: v, reason: collision with root package name */
    public static final C0282u f4188v = new C0282u(1, 6);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f4189o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0282u(int i5, int i6) {
        super(i5);
        this.f4189o = i6;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        o3.z zVar = o3.z.f13166a;
        switch (this.f4189o) {
            case 0:
                F0.s.f((F0.i) obj, 0);
                return zVar;
            case 1:
                F0.s.g((F0.i) obj);
                return zVar;
            case 2:
                return Boolean.TRUE;
            case 3:
                I3.d[] dVarArr = F0.s.f2218a;
                ((F0.i) obj).e(F0.p.f2206r, zVar);
                return zVar;
            case 4:
                return zVar;
            case AbstractC1557c.f15657f /* 5 */:
                return zVar;
            default:
                I3.d[] dVarArr2 = F0.s.f2218a;
                F0.t tVar = F0.p.f2200l;
                I3.d dVar = F0.s.f2218a[5];
                tVar.a((F0.i) obj, Boolean.TRUE);
                return zVar;
        }
    }
}
