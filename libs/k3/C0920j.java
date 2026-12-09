package k3;

import N.V0;
import w0.InterfaceC1650t;

/* renamed from: k3.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0920j extends C3.j implements B3.c {

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ int f10884v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Object f10885w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0920j(B2.M m2, int i5) {
        super(1, C3.k.class, "selectTab", "AppRoot$selectTab(Landroidx/navigation/NavHostController;Ljava/lang/String;)V", 0);
        this.f10884v = i5;
        switch (i5) {
            case 1:
                this.f10885w = m2;
                super(1, C3.k.class, "selectTab", "AppRoot$selectTab(Landroidx/navigation/NavHostController;Ljava/lang/String;)V", 0);
                return;
            default:
                this.f10885w = m2;
                return;
        }
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        int i5 = 10;
        o3.z zVar = o3.z.f13166a;
        Object obj2 = this.f10885w;
        switch (this.f10884v) {
            case 0:
                String str = (String) obj;
                C3.l.f(str, "p0");
                V0 v0 = MainScreen.f10702a;
                B2.M m2 = (B2.M) obj2;
                m2.l(str, new N2.b(i5, m2));
                return zVar;
            case 1:
                String str2 = (String) obj;
                C3.l.f(str2, "p0");
                V0 v02 = MainScreen.f10702a;
                B2.M m5 = (B2.M) obj2;
                m5.l(str2, new N2.b(i5, m5));
                return zVar;
            default:
                float[] fArr = ((g0.E) obj).f9590a;
                InterfaceC1650t interfaceC1650t = (InterfaceC1650t) ((E.x) obj2).f1842D.getValue();
                if (interfaceC1650t != null) {
                    if (!interfaceC1650t.J()) {
                        interfaceC1650t = null;
                    }
                    if (interfaceC1650t != null) {
                        interfaceC1650t.M(fArr);
                    }
                }
                return zVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0920j(E.x xVar) {
        super(1, C3.k.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
        this.f10884v = 2;
        this.f10885w = xVar;
    }
}
