package k3;

import N.C0349e0;
import N.V0;
import i3.ServiceLocator;

/* renamed from: k3.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0931u implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f10936n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0349e0 f10937o;

    public /* synthetic */ C0931u(C0349e0 c0349e0, int i5) {
        this.f10936n = i5;
        this.f10937o = c0349e0;
    }

    @Override // B3.a
    public final Object a() {
        o3.z zVar = o3.z.f13166a;
        C0349e0 c0349e0 = this.f10937o;
        switch (this.f10936n) {
            case 0:
                V0 v0 = MainScreen.f10702a;
                if (c0349e0.j() < -120.0f) {
                    ServiceLocator.h().i();
                } else if (c0349e0.j() > 120.0f) {
                    ServiceLocator.h().l();
                }
                c0349e0.k(0.0f);
                return zVar;
            case 1:
                V0 v02 = MainScreen.f10702a;
                c0349e0.k(0.0f);
                return zVar;
            default:
                c0349e0.k(0.0f);
                return zVar;
        }
    }
}
