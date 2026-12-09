/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】l3.I
 */
package l3;

import N.InterfaceC0341a0;
import com.liuli.music.data.Catalog;
import java.util.List;
import v.AbstractC1557c;
import w.C1602i;

/* loaded from: classes.dex */
public final /* synthetic */ class I implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11120n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f11121o;

    public /* synthetic */ I(int i5, InterfaceC0341a0 interfaceC0341a0) {
        this.f11120n = i5;
        this.f11121o = interfaceC0341a0;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f11120n) {
            case 0:
                String str = (String) obj;
                C3.l.f(str, "it");
                this.f11121o.setValue(K3.o.M0(30, str));
                return o3.z.f13166a;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                this.f11121o.setValue(bool);
                return o3.z.f13166a;
            case 2:
                C1602i c1602i = (C1602i) obj;
                C3.l.f(c1602i, "$this$LazyRow");
                List<String> homeCats = Catalog.INSTANCE.getHomeCats();
                c1602i.U(homeCats.size(), null, new G.J(13, homeCats), new V.a(-632812321, new s0(homeCats, this.f11121o, 1), true));
                return o3.z.f13166a;
            case 3:
                String str2 = (String) obj;
                C3.l.f(str2, "it");
                this.f11121o.setValue(str2);
                return o3.z.f13166a;
            case 4:
                String str3 = (String) obj;
                C3.l.f(str3, "it");
                this.f11121o.setValue(K3.o.M0(30, str3));
                return o3.z.f13166a;
            case AbstractC1557c.f15657f /* 5 */:
                Float f5 = (Float) obj;
                f5.floatValue();
                this.f11121o.setValue(f5);
                return o3.z.f13166a;
            case AbstractC1557c.f15655d /* 6 */:
                String str4 = (String) obj;
                C3.l.f(str4, "it");
                this.f11121o.setValue(K3.o.M0(30, str4));
                return o3.z.f13166a;
            case 7:
                String str5 = (String) obj;
                C3.l.f(str5, "it");
                this.f11121o.setValue(K3.o.M0(100, str5));
                return o3.z.f13166a;
            case 8:
                String str6 = (String) obj;
                C3.l.f(str6, "it");
                this.f11121o.setValue(K3.o.M0(16, str6));
                return o3.z.f13166a;
            case AbstractC1557c.f15654c /* 9 */:
                String str7 = (String) obj;
                C3.l.f(str7, "it");
                this.f11121o.setValue(K3.o.M0(40, str7));
                return o3.z.f13166a;
            case AbstractC1557c.f15656e /* 10 */:
                String str8 = (String) obj;
                C3.l.f(str8, "it");
                this.f11121o.setValue(K3.o.M0(30, str8));
                return o3.z.f13166a;
            default:
                g0.O o5 = (g0.O) obj;
                C3.l.f(o5, "$this$graphicsLayer");
                o5.h(((Boolean) this.f11121o.getValue()).booleanValue() ? 180.0f : 0.0f);
                return o3.z.f13166a;
        }
    }
}
