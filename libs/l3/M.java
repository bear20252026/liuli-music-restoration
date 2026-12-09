package l3;

import i3.ServiceLocator;

/* loaded from: classes.dex */
public final /* synthetic */ class M implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11131n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f11132o;

    public /* synthetic */ M(int i5, int i6) {
        this.f11131n = i6;
        this.f11132o = i5;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f11131n) {
            case 0:
                ServiceLocator.i().update(new Y(this.f11132o, 0));
                return o3.z.f13166a;
            default:
                ServiceLocator.i().update(new Y(this.f11132o, 6));
                return o3.z.f13166a;
        }
    }
}
