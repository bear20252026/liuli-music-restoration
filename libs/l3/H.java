package l3;

import N.InterfaceC0341a0;
import e1.AbstractC0672c;
import java.util.List;
import m3.NowPlayingScreen;
import v.AbstractC1557c;

/* loaded from: classes.dex */
public final /* synthetic */ class H implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11118n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f11119o;

    public /* synthetic */ H(int i5, InterfaceC0341a0 interfaceC0341a0) {
        this.f11118n = i5;
        this.f11119o = interfaceC0341a0;
    }

    @Override // B3.a
    public final Object a() {
        o3.z zVar = o3.z.f13166a;
        InterfaceC0341a0 interfaceC0341a0 = this.f11119o;
        switch (this.f11118n) {
            case 0:
                interfaceC0341a0.setValue(C3.l.a((String) interfaceC0341a0.getValue(), "enhance") ? null : "enhance");
                return zVar;
            case 1:
                interfaceC0341a0.setValue(C3.l.a((String) interfaceC0341a0.getValue(), "style") ? null : "style");
                return zVar;
            case 2:
                interfaceC0341a0.setValue(Boolean.TRUE);
                return zVar;
            case 3:
                interfaceC0341a0.setValue(Boolean.valueOf(!((Boolean) interfaceC0341a0.getValue()).booleanValue()));
                return zVar;
            case 4:
                interfaceC0341a0.setValue(Boolean.valueOf(!NowPlayingScreen.k(interfaceC0341a0)));
                return zVar;
            case AbstractC1557c.f15657f /* 5 */:
                interfaceC0341a0.setValue(Boolean.TRUE);
                return zVar;
            case AbstractC1557c.f15655d /* 6 */:
                interfaceC0341a0.setValue(Boolean.FALSE);
                return zVar;
            case 7:
                List list = NowPlayingScreen.f12327a;
                interfaceC0341a0.setValue(Boolean.FALSE);
                return zVar;
            case 8:
                List list2 = NowPlayingScreen.f12327a;
                interfaceC0341a0.setValue(Boolean.FALSE);
                return zVar;
            case AbstractC1557c.f15654c /* 9 */:
                interfaceC0341a0.setValue(Boolean.valueOf(!NowPlayingScreen.l(interfaceC0341a0)));
                return zVar;
            case AbstractC1557c.f15656e /* 10 */:
                List list3 = NowPlayingScreen.f12327a;
                interfaceC0341a0.setValue(null);
                return zVar;
            case 11:
                interfaceC0341a0.setValue(Boolean.FALSE);
                return zVar;
            case 12:
                interfaceC0341a0.setValue(Boolean.FALSE);
                return zVar;
            case 13:
                interfaceC0341a0.setValue(Boolean.FALSE);
                return zVar;
            case 14:
                interfaceC0341a0.setValue(Boolean.TRUE);
                return zVar;
            case 15:
                interfaceC0341a0.setValue(Boolean.TRUE);
                return zVar;
            case 16:
                interfaceC0341a0.setValue(Boolean.FALSE);
                return zVar;
            case 17:
                AbstractC0672c.g(interfaceC0341a0, false);
                return zVar;
            case 18:
                interfaceC0341a0.setValue(Boolean.FALSE);
                return zVar;
            case 19:
                interfaceC0341a0.setValue(Boolean.TRUE);
                return zVar;
            case 20:
                AbstractC0672c.g(interfaceC0341a0, true);
                return zVar;
            case 21:
                AbstractC0672c.g(interfaceC0341a0, true);
                return zVar;
            case 22:
                AbstractC0672c.g(interfaceC0341a0, false);
                return zVar;
            case 23:
                interfaceC0341a0.setValue(Boolean.valueOf(!((Boolean) interfaceC0341a0.getValue()).booleanValue()));
                return zVar;
            default:
                interfaceC0341a0.setValue(Boolean.valueOf(!((Boolean) interfaceC0341a0.getValue()).booleanValue()));
                return zVar;
        }
    }
}
