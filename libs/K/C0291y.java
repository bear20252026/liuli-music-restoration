package K;

import g0.C0743u;
import java.util.UUID;
import v.AbstractC1557c;

/* renamed from: K.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0291y extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f4282o;

    /* renamed from: p, reason: collision with root package name */
    public static final C0291y f4271p = new C0291y(0, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final C0291y f4272q = new C0291y(0, 1);

    /* renamed from: r, reason: collision with root package name */
    public static final C0291y f4273r = new C0291y(0, 2);

    /* renamed from: s, reason: collision with root package name */
    public static final C0291y f4274s = new C0291y(0, 3);

    /* renamed from: t, reason: collision with root package name */
    public static final C0291y f4275t = new C0291y(0, 4);

    /* renamed from: u, reason: collision with root package name */
    public static final C0291y f4276u = new C0291y(0, 5);

    /* renamed from: v, reason: collision with root package name */
    public static final C0291y f4277v = new C0291y(0, 6);

    /* renamed from: w, reason: collision with root package name */
    public static final C0291y f4278w = new C0291y(0, 7);

    /* renamed from: x, reason: collision with root package name */
    public static final C0291y f4279x = new C0291y(0, 8);

    /* renamed from: y, reason: collision with root package name */
    public static final C0291y f4280y = new C0291y(0, 9);

    /* renamed from: z, reason: collision with root package name */
    public static final C0291y f4281z = new C0291y(0, 10);

    /* renamed from: A, reason: collision with root package name */
    public static final C0291y f4269A = new C0291y(0, 11);

    /* renamed from: B, reason: collision with root package name */
    public static final C0291y f4270B = new C0291y(0, 12);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0291y(int i5, int i6) {
        super(i5);
        this.f4282o = i6;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f4282o) {
            case 0:
                return AbstractC0293z.d(0L, 0L, 0L, 0L, 0L, 0L, 0L, -1);
            case 1:
                return Boolean.TRUE;
            case 2:
                return new C0743u(C0743u.f9682b);
            case 3:
                return Boolean.TRUE;
            case 4:
                return new T0.e(48);
            case AbstractC1557c.f15657f /* 5 */:
                return Boolean.FALSE;
            case AbstractC1557c.f15655d /* 6 */:
                return UUID.randomUUID();
            case 7:
                return new W0();
            case 8:
                return Boolean.FALSE;
            case AbstractC1557c.f15654c /* 9 */:
                return new C0225a1();
            case AbstractC1557c.f15656e /* 10 */:
                return new T0.e(0);
            case 11:
                return M.p.f5246a;
            default:
                return new T1(null, null, null, null, null, 32767);
        }
    }
}
