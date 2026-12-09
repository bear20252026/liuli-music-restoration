/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】关于与重置：默认快捷栏、版本信息
 * 【判断依据】界面文案 "已恢复默认快捷栏" "已清空" "当前版本：v1.1.8（第 18 次更新）"
 * 【重命名】m3.C1100m0 → m3.AboutSettingsSection（语义推断，非原始命名）
 */
package m3;

import android.net.Uri;
import com.liuli.music.data.LibraryRepo;
import i3.ServiceLocator;
import v.AbstractC1557c;

/* renamed from: m3.m0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class AboutSettingsSection implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12461n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f12462o;

    public /* synthetic */ AboutSettingsSection(int i5, k3.w0 w0Var) {
        this.f12461n = i5;
        this.f12462o = w0Var;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f12461n) {
            case 0:
                k3.n0 n0Var = k3.n0.f10906a;
                k3.w0 w0Var = this.f12462o;
                w0Var.getClass();
                w0Var.d(n0Var);
                return o3.z.f13166a;
            case 1:
                k3.i0 i0Var = k3.i0.f10883a;
                k3.w0 w0Var2 = this.f12462o;
                w0Var2.getClass();
                w0Var2.d(i0Var);
                return o3.z.f13166a;
            case 2:
                k3.j0 j0Var = k3.j0.f10886a;
                k3.w0 w0Var3 = this.f12462o;
                w0Var3.getClass();
                w0Var3.d(j0Var);
                return o3.z.f13166a;
            case 3:
                k3.k0 k0Var = k3.k0.f10890a;
                k3.w0 w0Var4 = this.f12462o;
                w0Var4.getClass();
                w0Var4.d(k0Var);
                return o3.z.f13166a;
            case 4:
                ServiceLocator.i().update(new M0(2));
                this.f12462o.e("已恢复默认快捷栏");
                return o3.z.f13166a;
            case AbstractC1557c.f15657f /* 5 */:
                this.f12462o.f10948a.m();
                return o3.z.f13166a;
            case AbstractC1557c.f15655d /* 6 */:
                this.f12462o.c("settings");
                return o3.z.f13166a;
            case 7:
                this.f12462o.c("playlist/user/" + Uri.encode(LibraryRepo.LIKED_ID));
                return o3.z.f13166a;
            case 8:
                this.f12462o.c("playlist/recent/" + Uri.encode("all"));
                return o3.z.f13166a;
            case AbstractC1557c.f15654c /* 9 */:
                this.f12462o.c("playlist/downloads/" + Uri.encode("all"));
                return o3.z.f13166a;
            case AbstractC1557c.f15656e /* 10 */:
                this.f12462o.c("import?link=" + Uri.encode(""));
                return o3.z.f13166a;
            case 11:
                this.f12462o.c("downloads");
                return o3.z.f13166a;
            case 12:
                this.f12462o.f10948a.m();
                return o3.z.f13166a;
            case 13:
                this.f12462o.f10948a.m();
                return o3.z.f13166a;
            case 14:
                k3.q0 q0Var = k3.q0.f10926a;
                k3.w0 w0Var5 = this.f12462o;
                w0Var5.getClass();
                w0Var5.d(q0Var);
                return o3.z.f13166a;
            case 15:
                k3.r0 r0Var = k3.r0.f10931a;
                k3.w0 w0Var6 = this.f12462o;
                w0Var6.getClass();
                w0Var6.d(r0Var);
                return o3.z.f13166a;
            case 16:
                k3.k0 k0Var2 = k3.k0.f10890a;
                k3.w0 w0Var7 = this.f12462o;
                w0Var7.getClass();
                w0Var7.d(k0Var2);
                return o3.z.f13166a;
            case 17:
                this.f12462o.c("appearance");
                return o3.z.f13166a;
            case 18:
                k3.l0 l0Var = k3.l0.f10893a;
                k3.w0 w0Var8 = this.f12462o;
                w0Var8.getClass();
                w0Var8.d(l0Var);
                return o3.z.f13166a;
            case 19:
                k3.i0 i0Var2 = k3.i0.f10883a;
                k3.w0 w0Var9 = this.f12462o;
                w0Var9.getClass();
                w0Var9.d(i0Var2);
                return o3.z.f13166a;
            case 20:
                k3.f0 f0Var = k3.f0.f10874a;
                k3.w0 w0Var10 = this.f12462o;
                w0Var10.getClass();
                w0Var10.d(f0Var);
                return o3.z.f13166a;
            case 21:
                k3.j0 j0Var2 = k3.j0.f10886a;
                k3.w0 w0Var11 = this.f12462o;
                w0Var11.getClass();
                w0Var11.d(j0Var2);
                return o3.z.f13166a;
            case 22:
                k3.n0 n0Var2 = k3.n0.f10906a;
                k3.w0 w0Var12 = this.f12462o;
                w0Var12.getClass();
                w0Var12.d(n0Var2);
                return o3.z.f13166a;
            case 23:
                k3.p0 p0Var = k3.p0.f10914a;
                k3.w0 w0Var13 = this.f12462o;
                w0Var13.getClass();
                w0Var13.d(p0Var);
                return o3.z.f13166a;
            case 24:
                ServiceLocator.i().update(new M0(18));
                this.f12462o.e("已清空");
                return o3.z.f13166a;
            default:
                this.f12462o.e("当前版本：v1.1.8（第 18 次更新）");
                return o3.z.f13166a;
        }
    }
}
