/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "暖咖小猫" "晴空晨曦" "海蓝鲸语"
 * 【原始类名】l3.u0
 */
package l3;

import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import N.U0;
import a4.C0499t;
import a4.ShareCardBuilder;
import com.liuli.music.data.AppSettings;
import com.liuli.music.data.IconPack;
import p3.AbstractC1307o;

/* loaded from: classes.dex */
public final class u0 implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11354n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f11355o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ U0 f11356p;

    public /* synthetic */ u0(k3.w0 w0Var, InterfaceC0341a0 interfaceC0341a0, int i5) {
        this.f11354n = i5;
        this.f11355o = w0Var;
        this.f11356p = interfaceC0341a0;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f11354n) {
            case 0:
                C0372q c0372q = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
                    c0372q.S();
                } else {
                    for (IconPack iconPack : IconPack.getEntries()) {
                        String label = iconPack.getLabel();
                        boolean z4 = ((AppSettings) this.f11356p.getValue()).getUi().getIconPack() == iconPack;
                        c0372q.X(-827399640);
                        boolean g5 = c0372q.g(iconPack);
                        Object obj3 = this.f11355o;
                        boolean i5 = g5 | c0372q.i(obj3);
                        Object N4 = c0372q.N();
                        if (i5 || N4 == C0364m.f5651a) {
                            N4 = new ShareCardBuilder(obj3, 9, iconPack);
                            c0372q.h0(N4);
                        }
                        c0372q.q(false);
                        w0.f(label, z4, null, (B3.a) N4, c0372q, 0);
                    }
                }
                return o3.z.f13166a;
            default:
                C0372q c0372q2 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    int i6 = 0;
                    for (Object obj4 : AbstractC1307o.W("暖咖小猫", "晴空晨曦", "海蓝鲸语", "奶油小熊", "灰白涂鸦猫")) {
                        int i7 = i6 + 1;
                        if (i6 < 0) {
                            AbstractC1307o.b0();
                            throw null;
                        }
                        String str = (String) obj4;
                        boolean z5 = ((AppSettings) this.f11356p.getValue()).getBannerIndex() == i6;
                        c0372q2.X(-827382832);
                        boolean e5 = c0372q2.e(i6);
                        k3.w0 w0Var = this.f11355o;
                        boolean i8 = e5 | c0372q2.i(w0Var) | c0372q2.g(str);
                        Object N5 = c0372q2.N();
                        if (i8 || N5 == C0364m.f5651a) {
                            N5 = new C0499t(w0Var, str, i6);
                            c0372q2.h0(N5);
                        }
                        c0372q2.q(false);
                        w0.f(str, z5, null, (B3.a) N5, c0372q2, 0);
                        i6 = i7;
                    }
                }
                return o3.z.f13166a;
        }
    }
}
