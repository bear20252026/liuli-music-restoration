package m3;

import i3.ServiceLocator;
import java.util.List;

/* renamed from: m3.m1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1101m1 implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12463n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f12464o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ List f12465p;

    public /* synthetic */ C1101m1(int i5, List list, k3.w0 w0Var) {
        this.f12463n = i5;
        this.f12464o = w0Var;
        this.f12465p = list;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f12463n) {
            case 0:
                this.f12464o.b(this.f12465p);
                return o3.z.f13166a;
            default:
                ServiceLocator.i().update(new M0(13));
                this.f12464o.e(B1.s.g("已启用全部 ", this.f12465p.size(), " 个搜索源"));
                return o3.z.f13166a;
        }
    }
}
