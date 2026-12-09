/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】首页排行榜入口卡片
 * 【判断依据】界面文案 "排行榜"
 * 【重命名】k3.C0923m → k3.RankingSection（语义推断，非原始命名）
 */
package k3;

import N.C0372q;
import N.InterfaceC0341a0;
import N.U0;
import N.V0;
import com.liuli.music.data.LoadStage;
import o.InterfaceC1207u;
import p3.AbstractC1291E;
import w.C1597d;

/* renamed from: k3.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RankingSection implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f10894n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ U0 f10895o;

    public /* synthetic */ RankingSection(int i5, InterfaceC0341a0 interfaceC0341a0) {
        this.f10894n = i5;
        this.f10895o = interfaceC0341a0;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        o3.z zVar = o3.z.f13166a;
        U0 u02 = this.f10895o;
        switch (this.f10894n) {
            case 0:
                ((Number) obj3).intValue();
                C3.l.f((InterfaceC1207u) obj, "$this$AnimatedVisibility");
                V0 v0 = MainScreen.f10702a;
                AbstractC1291E.a((LoadStage) u02.getValue(), null, (C0372q) obj2, 0);
                return zVar;
            case 1:
                C0372q c0372q = (C0372q) obj2;
                int intValue = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue & 17) == 16 && c0372q.D()) {
                    c0372q.S();
                } else {
                    e3.g.c(0, c0372q, C3.l.a((String) u02.getValue(), "banners"));
                }
                return zVar;
            default:
                C0372q c0372q2 = (C0372q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    e3.d.v("排行榜", null, null, C3.l.a((String) u02.getValue(), "toplists"), null, c0372q2, 6, 22);
                }
                return zVar;
        }
    }
}
