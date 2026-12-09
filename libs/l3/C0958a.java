package l3;

import K.O1;
import N.C0372q;

/* renamed from: l3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0958a implements B3.f {

    /* renamed from: o, reason: collision with root package name */
    public static final C0958a f11187o = new C0958a(0);

    /* renamed from: p, reason: collision with root package name */
    public static final C0958a f11188p = new C0958a(1);

    /* renamed from: q, reason: collision with root package name */
    public static final C0958a f11189q = new C0958a(2);

    /* renamed from: r, reason: collision with root package name */
    public static final C0958a f11190r = new C0958a(3);

    /* renamed from: s, reason: collision with root package name */
    public static final C0958a f11191s = new C0958a(4);

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11192n;

    public /* synthetic */ C0958a(int i5) {
        this.f11192n = i5;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        switch (this.f11192n) {
            case 0:
                C0372q c0372q = (C0372q) obj2;
                int intValue = ((Number) obj3).intValue();
                C3.l.f((v.S) obj, "$this$TextButton");
                if ((intValue & 17) == 16 && c0372q.D()) {
                    c0372q.S();
                } else {
                    O1.b("设为当前", null, 0L, E3.a.V(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3078, 0, 131062);
                }
                return o3.z.f13166a;
            case 1:
                C0372q c0372q2 = (C0372q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                C3.l.f((v.S) obj, "$this$TextButton");
                if ((intValue2 & 17) == 16 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    O1.b("删除", null, g0.L.d(4294929259L), E3.a.V(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q2, 3462, 0, 131058);
                }
                return o3.z.f13166a;
            case 2:
                C0372q c0372q3 = (C0372q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                C3.l.f((v.S) obj, "$this$Button");
                if ((intValue3 & 17) == 16 && c0372q3.D()) {
                    c0372q3.S();
                } else {
                    O1.b("网页验证码登录", null, 0L, E3.a.V(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q3, 3078, 0, 131062);
                }
                return o3.z.f13166a;
            case 3:
                C0372q c0372q4 = (C0372q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                C3.l.f((v.S) obj, "$this$Button");
                if ((intValue4 & 17) == 16 && c0372q4.D()) {
                    c0372q4.S();
                } else {
                    O1.b("添加", null, 0L, E3.a.V(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q4, 3078, 0, 131062);
                }
                return o3.z.f13166a;
            default:
                C0372q c0372q5 = (C0372q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                C3.l.f((v.S) obj, "$this$TextButton");
                if ((intValue5 & 17) == 16 && c0372q5.D()) {
                    c0372q5.S();
                } else {
                    O1.b("测试并添加", null, 0L, E3.a.V(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q5, 3078, 0, 131062);
                }
                return o3.z.f13166a;
        }
    }
}
