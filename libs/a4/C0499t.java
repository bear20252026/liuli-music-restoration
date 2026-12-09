package a4;

import L2.C0337c;
import i3.ServiceLocator;
import k3.w0;

/* renamed from: a4.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0499t implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f8167n = 0;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f8168o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f8169p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f8170q;

    public /* synthetic */ C0499t(int i5, String str, C0500u c0500u) {
        this.f8169p = i5;
        this.f8168o = str;
        this.f8170q = c0500u;
    }

    @Override // B3.a
    public final Object a() {
        Y3.h h5;
        switch (this.f8167n) {
            case 0:
                int i5 = this.f8169p;
                Y3.g[] gVarArr = new Y3.g[i5];
                for (int i6 = 0; i6 < i5; i6++) {
                    h5 = m4.d.h(this.f8168o + '.' + ((C0500u) this.f8170q).f8094e[i6], Y3.k.f7901p, new Y3.g[0], new C0337c(4));
                    gVarArr[i6] = h5;
                }
                return gVarArr;
            default:
                ServiceLocator.i().update(new l3.Y(this.f8169p, 1));
                ((w0) this.f8170q).e(B1.s.l(new StringBuilder("全屏背景：「"), this.f8168o, "」"));
                return o3.z.f13166a;
        }
    }

    public /* synthetic */ C0499t(w0 w0Var, String str, int i5) {
        this.f8170q = w0Var;
        this.f8168o = str;
        this.f8169p = i5;
    }
}
