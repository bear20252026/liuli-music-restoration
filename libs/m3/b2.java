package m3;

import N.C0364m;
import N.C0372q;

/* loaded from: classes.dex */
public final class b2 implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12291n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f12292o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f12293p;

    public b2(int i5, int i6, k3.w0 w0Var) {
        this.f12291n = i5;
        this.f12292o = i6;
        this.f12293p = w0Var;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        String str;
        C0372q c0372q = (C0372q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            int i5 = this.f12291n;
            if (i5 > 0) {
                str = "已登录 " + this.f12292o + " 个平台 · " + i5 + " 个 Cookie 账号";
            } else {
                str = "未登录 · 粘贴 Cookie 听 VIP";
            }
            c0372q.X(-1641365851);
            k3.w0 w0Var = this.f12293p;
            boolean i6 = c0372q.i(w0Var);
            Object N4 = c0372q.N();
            if (i6 || N4 == C0364m.f5651a) {
                N4 = new C1100m0(20, w0Var);
                c0372q.h0(N4);
            }
            c0372q.q(false);
            e3.d.p("平台账号", str, (B3.a) N4, c0372q, 6);
            e3.d.n("每个平台可保存多个 Cookie 账号，点平台展开账号池；一键测试可用性，切换当前生效账号。Cookie 只存在本机。", c0372q, 6);
        }
        return o3.z.f13166a;
    }
}
