package K;

import N.C0372q;
import java.util.WeakHashMap;
import v.AbstractC1557c;
import v.C1556b;
import w0.InterfaceC1615I;

/* loaded from: classes.dex */
public final class B extends C3.m implements B3.e {

    /* renamed from: p, reason: collision with root package name */
    public static final B f3449p = new B(2, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final B f3450q = new B(2, 1);

    /* renamed from: r, reason: collision with root package name */
    public static final B f3451r = new B(2, 2);

    /* renamed from: s, reason: collision with root package name */
    public static final B f3452s = new B(2, 3);

    /* renamed from: t, reason: collision with root package name */
    public static final B f3453t = new B(2, 4);

    /* renamed from: u, reason: collision with root package name */
    public static final B f3454u = new B(2, 5);

    /* renamed from: v, reason: collision with root package name */
    public static final B f3455v = new B(2, 6);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f3456o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ B(int i5, int i6) {
        super(i5);
        this.f3456o = i6;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f3456o) {
            case 0:
                C0372q c0372q = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
                    c0372q.S();
                }
                return o3.z.f13166a;
            case 1:
                C0372q c0372q2 = (C0372q) obj;
                ((Number) obj2).intValue();
                c0372q2.X(58488196);
                C0262n c0262n = C0262n.f4062a;
                WeakHashMap weakHashMap = v.Y.f15622v;
                v.H h5 = new v.H(C1556b.e(c0372q2).f15633k);
                c0372q2.q(false);
                return h5;
            case 2:
                return Integer.valueOf(((InterfaceC1615I) obj).c(((Number) obj2).intValue()));
            case 3:
                return Integer.valueOf(((InterfaceC1615I) obj).e0(((Number) obj2).intValue()));
            case 4:
                return Integer.valueOf(((InterfaceC1615I) obj).g0(((Number) obj2).intValue()));
            case AbstractC1557c.f15657f /* 5 */:
                return Integer.valueOf(((InterfaceC1615I) obj).a0(((Number) obj2).intValue()));
            default:
                return (EnumC0243g1) ((C0240f1) obj2).f3936c.f4831g.getValue();
        }
    }
}
