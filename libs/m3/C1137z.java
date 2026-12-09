package m3;

import N.C0372q;
import java.util.WeakHashMap;
import v.AbstractC1557c;
import v.C1556b;
import w.C1597d;

/* renamed from: m3.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1137z implements B3.f {

    /* renamed from: o, reason: collision with root package name */
    public static final C1137z f12632o = new C1137z(0);

    /* renamed from: p, reason: collision with root package name */
    public static final C1137z f12633p = new C1137z(1);

    /* renamed from: q, reason: collision with root package name */
    public static final C1137z f12634q = new C1137z(2);

    /* renamed from: r, reason: collision with root package name */
    public static final C1137z f12635r = new C1137z(3);

    /* renamed from: s, reason: collision with root package name */
    public static final C1137z f12636s = new C1137z(4);

    /* renamed from: t, reason: collision with root package name */
    public static final C1137z f12637t = new C1137z(5);

    /* renamed from: u, reason: collision with root package name */
    public static final C1137z f12638u = new C1137z(6);

    /* renamed from: v, reason: collision with root package name */
    public static final C1137z f12639v = new C1137z(7);

    /* renamed from: w, reason: collision with root package name */
    public static final C1137z f12640w = new C1137z(8);

    /* renamed from: x, reason: collision with root package name */
    public static final C1137z f12641x = new C1137z(9);

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12642n;

    public /* synthetic */ C1137z(int i5) {
        this.f12642n = i5;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        o3.z zVar = o3.z.f13166a;
        switch (this.f12642n) {
            case 0:
                C0372q c0372q = (C0372q) obj2;
                int intValue = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue & 17) == 16 && c0372q.D()) {
                    c0372q.S();
                } else {
                    e3.d.v("风格推荐", null, null, false, null, c0372q, 6, 30);
                }
                return zVar;
            case 1:
                C0372q c0372q2 = (C0372q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    e3.d.h("暂时没有下载任务", null, c0372q2, 6);
                }
                return zVar;
            case 2:
                C0372q c0372q3 = (C0372q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c0372q3.D()) {
                    c0372q3.S();
                } else {
                    e3.g.k(0, c0372q3);
                }
                return zVar;
            case 3:
                C0372q c0372q4 = (C0372q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue4 & 17) == 16 && c0372q4.D()) {
                    c0372q4.S();
                } else {
                    e3.d.h("排行榜稍后加载", null, c0372q4, 6);
                }
                return zVar;
            case 4:
                C0372q c0372q5 = (C0372q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue5 & 17) == 16 && c0372q5.D()) {
                    c0372q5.S();
                } else {
                    e3.f.h(2, c0372q5, 6);
                }
                return zVar;
            case AbstractC1557c.f15657f /* 5 */:
                C0372q c0372q6 = (C0372q) obj2;
                int intValue6 = ((Number) obj3).intValue();
                C3.l.f((v.r) obj, "$this$GlassBox");
                if ((intValue6 & 17) == 16 && c0372q6.D()) {
                    c0372q6.S();
                } else {
                    Z.o d5 = androidx.compose.foundation.layout.d.d(Z.l.f7932b, 1.0f);
                    WeakHashMap weakHashMap = v.Y.f15622v;
                    AbstractC1557c.b(c0372q6, androidx.compose.foundation.layout.d.f(v.a0.a(d5, C1556b.e(c0372q6).f15628f), 52));
                }
                return zVar;
            case AbstractC1557c.f15655d /* 6 */:
                C0372q c0372q7 = (C0372q) obj2;
                int intValue7 = ((Number) obj3).intValue();
                C3.l.f((v.S) obj, "$this$TextButton");
                if ((intValue7 & 17) == 16 && c0372q7.D()) {
                    c0372q7.S();
                } else {
                    K.O1.b("删除", null, g0.L.d(4294929259L), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q7, 390, 0, 131066);
                }
                return zVar;
            case 7:
                C0372q c0372q8 = (C0372q) obj2;
                int intValue8 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue8 & 17) == 16 && c0372q8.D()) {
                    c0372q8.S();
                } else {
                    e3.f.h(8, c0372q8, 6);
                }
                return zVar;
            case 8:
                C0372q c0372q9 = (C0372q) obj2;
                int intValue9 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue9 & 17) == 16 && c0372q9.D()) {
                    c0372q9.S();
                } else {
                    e3.d.h("没有找到相关歌曲", null, c0372q9, 6);
                }
                return zVar;
            default:
                C0372q c0372q10 = (C0372q) obj2;
                int intValue10 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue10 & 17) == 16 && c0372q10.D()) {
                    c0372q10.S();
                } else {
                    e3.d.h("热搜加载中…", null, c0372q10, 6);
                }
                return zVar;
        }
    }
}
