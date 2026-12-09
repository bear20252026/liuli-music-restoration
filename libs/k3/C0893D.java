package k3;

import B2.C0049m;
import N.C0372q;
import android.os.Bundle;
import e1.AbstractC0672c;
import e4.AbstractC0691c;
import m3.AbstractC1111q;
import o.C1197k;
import p3.AbstractC1291E;
import v.AbstractC1557c;

/* renamed from: k3.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0893D implements B3.g {

    /* renamed from: o, reason: collision with root package name */
    public static final C0893D f10705o = new C0893D(0);

    /* renamed from: p, reason: collision with root package name */
    public static final C0893D f10706p = new C0893D(1);

    /* renamed from: q, reason: collision with root package name */
    public static final C0893D f10707q = new C0893D(2);

    /* renamed from: r, reason: collision with root package name */
    public static final C0893D f10708r = new C0893D(3);

    /* renamed from: s, reason: collision with root package name */
    public static final C0893D f10709s = new C0893D(4);

    /* renamed from: t, reason: collision with root package name */
    public static final C0893D f10710t = new C0893D(5);

    /* renamed from: u, reason: collision with root package name */
    public static final C0893D f10711u = new C0893D(6);

    /* renamed from: v, reason: collision with root package name */
    public static final C0893D f10712v = new C0893D(7);

    /* renamed from: w, reason: collision with root package name */
    public static final C0893D f10713w = new C0893D(8);

    /* renamed from: x, reason: collision with root package name */
    public static final C0893D f10714x = new C0893D(9);

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f10715n;

    public /* synthetic */ C0893D(int i5) {
        this.f10715n = i5;
    }

    @Override // B3.g
    public final Object i(Object obj, Object obj2, Object obj3, Object obj4) {
        String str;
        String str2;
        String string;
        String str3;
        String str4;
        switch (this.f10715n) {
            case 0:
                ((Number) obj4).intValue();
                C3.l.f((C1197k) obj, "$this$composable");
                C3.l.f((C0049m) obj2, "it");
                e3.g.e(0, (C0372q) obj3);
                return o3.z.f13166a;
            case 1:
                ((Number) obj4).intValue();
                C3.l.f((C1197k) obj, "$this$composable");
                C3.l.f((C0049m) obj2, "it");
                e3.f.b(0, (C0372q) obj3);
                return o3.z.f13166a;
            case 2:
                ((Number) obj4).intValue();
                C3.l.f((C1197k) obj, "$this$composable");
                C3.l.f((C0049m) obj2, "it");
                e3.d.g(0, (C0372q) obj3);
                return o3.z.f13166a;
            case 3:
                ((Number) obj4).intValue();
                C3.l.f((C1197k) obj, "$this$composable");
                C3.l.f((C0049m) obj2, "it");
                AbstractC0672c.f(0, (C0372q) obj3);
                return o3.z.f13166a;
            case 4:
                C0049m c0049m = (C0049m) obj2;
                C0372q c0372q = (C0372q) obj3;
                ((Number) obj4).intValue();
                C3.l.f((C1197k) obj, "$this$composable");
                C3.l.f(c0049m, "e");
                Bundle g5 = c0049m.g();
                if (g5 == null || (str = g5.getString("q")) == null) {
                    str = "";
                }
                AbstractC1291E.e(str, c0372q, 0);
                return o3.z.f13166a;
            case AbstractC1557c.f15657f /* 5 */:
                C0049m c0049m2 = (C0049m) obj2;
                C0372q c0372q2 = (C0372q) obj3;
                ((Number) obj4).intValue();
                C3.l.f((C1197k) obj, "$this$composable");
                C3.l.f(c0049m2, "e");
                Bundle g6 = c0049m2.g();
                String str5 = "";
                if (g6 == null || (str2 = g6.getString("kind")) == null) {
                    str2 = "";
                }
                Bundle g7 = c0049m2.g();
                if (g7 != null && (string = g7.getString("id")) != null) {
                    str5 = string;
                }
                e4.l.h(str2, str5, c0372q2, 0);
                return o3.z.f13166a;
            case AbstractC1557c.f15655d /* 6 */:
                C0049m c0049m3 = (C0049m) obj2;
                C0372q c0372q3 = (C0372q) obj3;
                ((Number) obj4).intValue();
                C3.l.f((C1197k) obj, "$this$composable");
                C3.l.f(c0049m3, "e");
                Bundle g8 = c0049m3.g();
                if (g8 == null || (str3 = g8.getString("cat")) == null) {
                    str3 = "华语";
                }
                e3.d.f(str3, c0372q3, 0);
                return o3.z.f13166a;
            case 7:
                C0049m c0049m4 = (C0049m) obj2;
                C0372q c0372q4 = (C0372q) obj3;
                ((Number) obj4).intValue();
                C3.l.f((C1197k) obj, "$this$composable");
                C3.l.f(c0049m4, "e");
                Bundle g9 = c0049m4.g();
                if (g9 == null || (str4 = g9.getString("link")) == null) {
                    str4 = "";
                }
                AbstractC0691c.f(str4, c0372q4, 0);
                return o3.z.f13166a;
            case 8:
                ((Number) obj4).intValue();
                C3.l.f((C1197k) obj, "$this$composable");
                C3.l.f((C0049m) obj2, "it");
                e3.d.w(0, (C0372q) obj3);
                return o3.z.f13166a;
            default:
                ((Number) obj4).intValue();
                C3.l.f((C1197k) obj, "$this$composable");
                C3.l.f((C0049m) obj2, "it");
                AbstractC1111q.a(0, (C0372q) obj3);
                return o3.z.f13166a;
        }
    }
}
