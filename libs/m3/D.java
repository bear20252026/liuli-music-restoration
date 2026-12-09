package m3;

import N.C0372q;
import e4.AbstractC0691c;
import g0.C0743u;
import o.C1197k;

/* loaded from: classes.dex */
public final class D implements B3.g {

    /* renamed from: n, reason: collision with root package name */
    public static final D f11931n = new Object();

    @Override // B3.g
    public final Object i(Object obj, Object obj2, Object obj3, Object obj4) {
        o3.p pVar = (o3.p) obj2;
        C0372q c0372q = (C0372q) obj3;
        ((Number) obj4).intValue();
        C3.l.f((C1197k) obj, "$this$AnimatedContent");
        C3.l.f(pVar, "$destruct$");
        boolean booleanValue = ((Boolean) pVar.f13154n).booleanValue();
        String str = (String) pVar.f13155o;
        if (((Boolean) pVar.f13156p).booleanValue()) {
            c0372q.X(-330145888);
            AbstractC0691c.k("正在解析链接并拉取全部歌曲，大歌单可能要十几秒…", null, c0372q, 6, 2);
            c0372q.q(false);
        } else if (str != null) {
            c0372q.X(-330143612);
            AbstractC0691c.k("解析失败：".concat(str), new C0743u(g0.L.d(4294933114L)), c0372q, 48, 0);
            c0372q.q(false);
        } else if (booleanValue) {
            c0372q.X(-330139579);
            c0372q.q(false);
        } else {
            c0372q.X(-330141259);
            AbstractC0691c.j(0, c0372q);
            c0372q.q(false);
        }
        return o3.z.f13166a;
    }
}
