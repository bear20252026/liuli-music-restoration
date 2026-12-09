/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】通用点击动作分派器：按 int id 分派搜索、跳转、开关、返回等动作
 * 【判断依据】实现 B3.a（Kotlin Function0），switch(this.f10878n) 分支为 search / settings / navigate / 状态取反
 * 【重命名】k3.C0918h → k3.UiActionDispatcher（语义推断，非原始命名）
 */
package k3;

import android.net.Uri;
import com.liuli.music.data.Catalog;
import v.AbstractC1557c;

/* renamed from: k3.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class UiActionDispatcher implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f10878n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ w0 f10879o;

    public /* synthetic */ UiActionDispatcher(int i5, w0 w0Var) {
        this.f10878n = i5;
        this.f10879o = w0Var;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f10878n) {
            case 0:
                this.f10879o.c("search?q=");
                return o3.z.f13166a;
            case 1:
                this.f10879o.c("settings");
                return o3.z.f13166a;
            case 2:
                this.f10879o.f10950c.setValue(Boolean.TRUE);
                return o3.z.f13166a;
            case 3:
                this.f10879o.f10950c.setValue(Boolean.FALSE);
                return o3.z.f13166a;
            case 4:
                m0 m0Var = m0.f10896a;
                w0 w0Var = this.f10879o;
                w0Var.getClass();
                w0Var.d(m0Var);
                return o3.z.f13166a;
            case AbstractC1557c.f15657f /* 5 */:
                this.f10879o.d(null);
                return o3.z.f13166a;
            case AbstractC1557c.f15655d /* 6 */:
                this.f10879o.f10948a.m();
                return o3.z.f13166a;
            case 7:
                this.f10879o.f10948a.m();
                return o3.z.f13166a;
            case 8:
                this.f10879o.c("search?q=");
                return o3.z.f13166a;
            case AbstractC1557c.f15654c /* 9 */:
                this.f10879o.f10948a.m();
                return o3.z.f13166a;
            case AbstractC1557c.f15656e /* 10 */:
                this.f10879o.c("playlist/downloads/" + Uri.encode("all"));
                return o3.z.f13166a;
            case 11:
                this.f10879o.c("playlist/recent/" + Uri.encode("all"));
                return o3.z.f13166a;
            case 12:
                this.f10879o.c("playlist/daily/" + Uri.encode("today"));
                return o3.z.f13166a;
            case 13:
                this.f10879o.c("category");
                return o3.z.f13166a;
            case 14:
                String str = Catalog.INSTANCE.getHotToplists().get(0);
                C3.l.f(str, "id");
                this.f10879o.c("playlist/netease/" + Uri.encode(str));
                return o3.z.f13166a;
            case 15:
                this.f10879o.c("import?link=" + Uri.encode(""));
                return o3.z.f13166a;
            case 16:
                this.f10879o.c("playlist/downloads/" + Uri.encode("all"));
                return o3.z.f13166a;
            case 17:
                this.f10879o.c("playlist/daily/" + Uri.encode("today"));
                return o3.z.f13166a;
            case 18:
                this.f10879o.c("search?q=");
                return o3.z.f13166a;
            case 19:
                this.f10879o.e("深海鲸语陪你一起听歌～");
                return o3.z.f13166a;
            case 20:
                this.f10879o.e("蓝眼小猫陪你悠闲听歌～");
                return o3.z.f13166a;
            case 21:
                this.f10879o.e("奶油小熊陪你听歌～");
                return o3.z.f13166a;
            case 22:
                this.f10879o.e("涂鸦小猫陪你偷偷听歌～");
                return o3.z.f13166a;
            case 23:
                this.f10879o.c("category");
                return o3.z.f13166a;
            case 24:
                this.f10879o.f10948a.m();
                return o3.z.f13166a;
            case 25:
                m0 m0Var2 = m0.f10896a;
                w0 w0Var2 = this.f10879o;
                w0Var2.getClass();
                w0Var2.d(m0Var2);
                return o3.z.f13166a;
            case 26:
                l0 l0Var = l0.f10893a;
                w0 w0Var3 = this.f10879o;
                w0Var3.getClass();
                w0Var3.d(l0Var);
                return o3.z.f13166a;
            case 27:
                k0 k0Var = k0.f10890a;
                w0 w0Var4 = this.f10879o;
                w0Var4.getClass();
                w0Var4.d(k0Var);
                return o3.z.f13166a;
            case 28:
                p0 p0Var = p0.f10914a;
                w0 w0Var5 = this.f10879o;
                w0Var5.getClass();
                w0Var5.d(p0Var);
                return o3.z.f13166a;
            default:
                s0 s0Var = s0.f10934a;
                w0 w0Var6 = this.f10879o;
                w0Var6.getClass();
                w0Var6.d(s0Var);
                return o3.z.f13166a;
        }
    }
}
