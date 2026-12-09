/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.C1104n1
 */
package m3;

import N.C0346d;
import com.liuli.music.data.BaseStyle;
import com.liuli.music.data.IconPack;
import com.liuli.music.data.MiniStyle;
import com.liuli.music.data.NavStyle;
import com.liuli.music.data.UiLayout;
import g0.C0743u;
import i3.ServiceLocator;
import java.util.List;
import n3.AppTheme;
import n3.C1156a;
import n3.C1158c;
import n3.C1159d;
import v.AbstractC1557c;

/* renamed from: m3.n1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1104n1 implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12482n;

    @Override // B3.a
    public final Object a() {
        switch (this.f12482n) {
            case 0:
                ServiceLocator.f().clearRecent();
                return o3.z.f13166a;
            case 1:
                ServiceLocator.i().update(new M0(8));
                return o3.z.f13166a;
            case 2:
                return C0346d.Q(Boolean.FALSE, N.V.f5595s);
            case 3:
                ServiceLocator.i().update(new M0(17));
                return o3.z.f13166a;
            case 4:
                return new C1158c(false, false, false, 360, 800);
            case AbstractC1557c.f15657f /* 5 */:
                List list = AppTheme.f12780a;
                return new C1159d(true, ((C1156a) list.get(0)).f12760b, ((C1156a) list.get(0)).f12761c, C0743u.f9683c, g0.L.d(3019898879L), g0.L.c(1728053247), g0.L.c(452984831), g0.L.c(872415231), g0.L.c(872415231), g0.L.d(4279111450L), g0.L.d(2566914048L));
            default:
                return new UiLayout(0, 0.0f, 0.0f, 0, 0.0f, false, (BaseStyle) null, 0, 0, 0, (NavStyle) null, 0, 0, false, false, 0, (MiniStyle) null, 0, 0, false, 0, false, false, false, 0, 0, false, false, 0, 0.0f, 0, 0, 0, 0.0f, 0, 0, (List) null, 0, 0, 0, 0, false, 0, 0.0f, false, false, false, false, false, false, (IconPack) null, -1, 524287, (C3.g) null);
        }
    }
}
