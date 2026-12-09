/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "可用" "网络原图不可用，已切内置高清封面"
 * 【原始类名】L2.C
 */
package L2;

import G.J;
import N.InterfaceC0341a0;
import N.U0;
import com.liuli.music.data.AccountRepo;
import com.liuli.music.data.UiLayout;
import com.liuli.music.data.source.CookieTestResult;
import d.F;
import e1.AvatarComponents;
import e4.PlaylistImportScreen;
import f0.C0702f;
import g0.C0743u;
import i0.InterfaceC0811d;
import i3.ServiceLocator;
import java.util.List;
import l0.AbstractC0944b;
import l3.d0;
import m3.NowPlayingScreen;
import m3.C1093k;
import m3.C1102n;
import n3.C1159d;
import p.G;
import p3.AbstractC1306n;
import p3.AbstractC1307o;
import w.C1602i;

/* loaded from: classes.dex */
public final /* synthetic */ class C implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f4895n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f4896o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f4897p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f4898q;

    public /* synthetic */ C(Object obj, Object obj2, Object obj3, int i5) {
        this.f4895n = i5;
        this.f4896o = obj;
        this.f4897p = obj2;
        this.f4898q = obj3;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        o3.z zVar = o3.z.f13166a;
        Object obj2 = this.f4898q;
        Object obj3 = this.f4897p;
        Object obj4 = this.f4896o;
        switch (this.f4895n) {
            case 0:
                i iVar = (i) obj;
                if (iVar instanceof g) {
                    B3.c cVar = (B3.c) obj4;
                    if (cVar != null) {
                        cVar.invoke(iVar);
                    }
                } else if (iVar instanceof h) {
                    B3.c cVar2 = (B3.c) obj3;
                    if (cVar2 != null) {
                        cVar2.invoke(iVar);
                    }
                } else if (iVar instanceof f) {
                    B3.c cVar3 = (B3.c) obj2;
                    if (cVar3 != null) {
                        cVar3.invoke(iVar);
                    }
                } else if (!(iVar instanceof C0339e)) {
                    throw new RuntimeException();
                }
                return zVar;
            case 1:
                i iVar2 = (i) obj;
                if (iVar2 instanceof g) {
                    AbstractC0944b abstractC0944b = (AbstractC0944b) obj4;
                    g gVar = (g) iVar2;
                    if (abstractC0944b == null) {
                        return gVar;
                    }
                    gVar.getClass();
                    return new g(abstractC0944b);
                }
                if (!(iVar2 instanceof f)) {
                    return iVar2;
                }
                f fVar = (f) iVar2;
                V2.e eVar = fVar.f4929b;
                if (eVar.f7388c instanceof V2.l) {
                    AbstractC0944b abstractC0944b2 = (AbstractC0944b) obj3;
                    return abstractC0944b2 != null ? new f(abstractC0944b2, eVar) : fVar;
                }
                AbstractC0944b abstractC0944b3 = (AbstractC0944b) obj2;
                return abstractC0944b3 != null ? new f(abstractC0944b3, eVar) : fVar;
            case 2:
                CookieTestResult cookieTestResult = (CookieTestResult) obj;
                C3.l.f(cookieTestResult, "r");
                String str = (String) obj4;
                if (!K3.o.u0(str)) {
                    String str2 = (String) obj3;
                    ServiceLocator.a().setStatus(str2, AccountRepo.add$default(ServiceLocator.a(), str2, str, null, 4, null).getId(), cookieTestResult.getOk() ? "可用" : cookieTestResult.getTitle());
                    ((X.v) obj2).put(str2, "");
                }
                return zVar;
            case 3:
                C1602i c1602i = (C1602i) obj;
                C3.l.f(c1602i, "$this$LazyRow");
                List list = (List) obj4;
                List B02 = AbstractC1306n.B0(list, 10);
                c1602i.U(B02.size(), new d0(new C1093k(16), B02, 4), new J(11, B02), new V.a(-632812321, new C1102n(B02, list, (UiLayout) obj3, (C1159d) obj2, 1), true));
                return zVar;
            case 4:
                C3.l.f((f) obj, "it");
                List list2 = NowPlayingScreen.f12327a;
                ((InterfaceC0341a0) obj4).setValue(Boolean.FALSE);
                ((InterfaceC0341a0) obj3).setValue(Boolean.TRUE);
                ((InterfaceC0341a0) obj2).setValue("网络原图不可用，已切内置高清封面");
                return zVar;
            default:
                InterfaceC0811d interfaceC0811d = (InterfaceC0811d) obj;
                C3.l.f(interfaceC0811d, "$this$Canvas");
                float d5 = C0702f.d(interfaceC0811d.d()) / 20;
                float p4 = m4.d.p(0.48f * d5, 4.0f, 10.0f);
                float b5 = C0702f.b(interfaceC0811d.d());
                C1159d c1159d = (C1159d) obj4;
                g0.D G4 = F.G(AbstractC1307o.W(new C0743u(c1159d.f12769b), new C0743u(c1159d.f12770c)), 0.0f, 0.0f, 14);
                int i5 = 0;
                for (int i6 = 20; i5 < i6; i6 = i6) {
                    float f5 = i5;
                    float f6 = 19 / 2.0f;
                    float f7 = (f5 - f6) / f6;
                    float p5 = m4.d.p(1.0f - ((f7 * f7) * 0.58f), 0.32f, 1.0f);
                    U0 u02 = (U0) obj3;
                    List list3 = NowPlayingScreen.f12327a;
                    o3.z zVar2 = zVar;
                    float floatValue = ((((Number) ((U0) obj2).getValue()).floatValue() * ((((((((float) Math.sin(((((Number) u02.getValue()).floatValue() * 3.0f) - (0.42f * f5)) + 1.1f)) * 0.5f) + 0.5f) * 0.45f) + (((((float) Math.sin((0.65f * f5) + (((Number) ((G) u02).f13204q.getValue()).floatValue() * 2.0f))) * 0.5f) + 0.5f) * 0.55f)) * 0.8f) + 0.2f) * p5 * 0.84f) + 0.14f) * b5;
                    float f8 = p4 / 2.0f;
                    InterfaceC0811d.E(interfaceC0811d, G4, e3.d.r(((d5 - p4) / 2.0f) + (f5 * d5), (b5 - floatValue) / 2.0f), PlaylistImportScreen.i(p4, floatValue), AvatarComponents.b(f8, f8), null, 240);
                    i5++;
                    p4 = p4;
                    zVar = zVar2;
                }
                return zVar;
        }
    }
}
