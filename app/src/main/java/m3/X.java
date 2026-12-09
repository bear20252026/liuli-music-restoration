/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.X
 */
package m3;

import N.C0364m;
import N.C0372q;
import com.liuli.music.data.StyleDef;
import com.liuli.music.data.UserPlaylist;
import e1.AvatarComponents;
import java.util.List;
import w.C1597d;

/* loaded from: classes.dex */
public final class X extends C3.m implements B3.g {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f12226o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ List f12227p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f12228q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X(int i5, List list, k3.w0 w0Var) {
        super(4);
        this.f12226o = i5;
        this.f12227p = list;
        this.f12228q = w0Var;
    }

    @Override // B3.g
    public final Object i(Object obj, Object obj2, Object obj3, Object obj4) {
        int i5;
        int i6;
        switch (this.f12226o) {
            case 0:
                Object obj5 = (C1597d) obj;
                int intValue = ((Number) obj2).intValue();
                C0372q c0372q = (C0372q) obj3;
                int intValue2 = ((Number) obj4).intValue();
                if ((intValue2 & 6) == 0) {
                    i5 = (c0372q.g(obj5) ? 4 : 2) | intValue2;
                } else {
                    i5 = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i5 |= c0372q.e(intValue) ? 32 : 16;
                }
                if ((i5 & 147) == 146 && c0372q.D()) {
                    c0372q.S();
                } else {
                    StyleDef styleDef = (StyleDef) this.f12227p.get(intValue);
                    c0372q.X(363594575);
                    c0372q.X(-1235196698);
                    Object obj6 = this.f12228q;
                    boolean i7 = c0372q.i(obj6) | c0372q.g(styleDef);
                    Object N4 = c0372q.N();
                    if (i7 || N4 == C0364m.f5651a) {
                        N4 = new l4.k(obj6, 3, styleDef);
                        c0372q.h0(N4);
                    }
                    c0372q.q(false);
                    e3.g.m(styleDef, false, (B3.a) N4, c0372q, 0, 2);
                    c0372q.q(false);
                }
                return o3.z.f13166a;
            default:
                C1597d c1597d = (C1597d) obj;
                int intValue3 = ((Number) obj2).intValue();
                C0372q c0372q2 = (C0372q) obj3;
                int intValue4 = ((Number) obj4).intValue();
                if ((intValue4 & 6) == 0) {
                    i6 = (c0372q2.g(c1597d) ? 4 : 2) | intValue4;
                } else {
                    i6 = intValue4;
                }
                if ((intValue4 & 48) == 0) {
                    i6 |= c0372q2.e(intValue3) ? 32 : 16;
                }
                if ((i6 & 147) == 146 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    UserPlaylist userPlaylist = (UserPlaylist) this.f12227p.get(intValue3);
                    c0372q2.X(-2046179449);
                    c0372q2.X(765278669);
                    k3.w0 w0Var = this.f12228q;
                    boolean i8 = c0372q2.i(w0Var) | c0372q2.i(userPlaylist);
                    Object N5 = c0372q2.N();
                    if (i8 || N5 == C0364m.f5651a) {
                        N5 = new l4.k(w0Var, 5, userPlaylist);
                        c0372q2.h0(N5);
                    }
                    c0372q2.q(false);
                    AvatarComponents.e(userPlaylist, (B3.a) N5, c0372q2, 0);
                    c0372q2.q(false);
                }
                return o3.z.f13166a;
        }
    }
}
