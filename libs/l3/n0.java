package l3;

import i3.ServiceLocator;
import j3.C0850A;

/* loaded from: classes.dex */
public final class n0 implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11308n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f11309o;

    public /* synthetic */ n0(int i5, int i6) {
        this.f11308n = i6;
        this.f11309o = i5;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f11308n) {
            case 0:
                j3.x h5 = ServiceLocator.h();
                C0850A c0850a = h5.f10490b;
                c0850a.f10389f.U0(this.f11309o, 0L, false);
                D1.M m2 = c0850a.f10389f;
                if (m2.e() == 1) {
                    m2.b();
                }
                h5.h();
                return o3.z.f13166a;
            default:
                ServiceLocator.h().f10490b.f10389f.r0(this.f11309o);
                return o3.z.f13166a;
        }
    }
}
