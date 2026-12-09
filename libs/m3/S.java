package m3;

import i3.ServiceLocator;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class S implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12143n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ List f12144o;

    public /* synthetic */ S(int i5, List list) {
        this.f12143n = i5;
        this.f12144o = list;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f12143n) {
            case 0:
                ServiceLocator.h().j(0, this.f12144o);
                return o3.z.f13166a;
            default:
                ServiceLocator.h().j(0, this.f12144o);
                return o3.z.f13166a;
        }
    }
}
