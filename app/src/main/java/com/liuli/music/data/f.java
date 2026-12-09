/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "已切换「" "软件图标：「" "」（桌面稍后刷新）"
 * 【原始类名】com.liuli.music.data.f
 */
package com.liuli.music.data;

import B1.s;
import K3.o;
import N.C0349e0;
import N.C0351f0;
import N.InterfaceC0341a0;
import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import e4.l;
import i3.ServiceLocator;
import k3.w0;
import l3.N;
import m3.NowPlayingScreen;
import m3.C1107o1;
import m3.D1;
import m3.P;
import m3.U;
import m3.ClearCoverCacheAction;
import o3.z;
import v.AbstractC1557c;

/* loaded from: classes.dex */
public final /* synthetic */ class f implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f9014n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f9015o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f9016p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f9017q;

    public /* synthetic */ f(Object obj, Object obj2, Object obj3, int i5) {
        this.f9014n = i5;
        this.f9015o = obj;
        this.f9016p = obj2;
        this.f9017q = obj3;
    }

    @Override // B3.a
    public final Object a() {
        z openOutput$lambda$20;
        switch (this.f9014n) {
            case 0:
                openOutput$lambda$20 = DownloadRepo.openOutput$lambda$20((DownloadRepo) this.f9015o, (ContentResolver) this.f9016p, (Uri) this.f9017q);
                return openOutput$lambda$20;
            case 1:
                SettingsRepo i5 = ServiceLocator.i();
                UiPreset uiPreset = (UiPreset) this.f9016p;
                i5.update(new N2.b(12, uiPreset));
                ((w0) this.f9015o).e(s.i("已切换「", uiPreset.getLabel(), "」"));
                ((B3.a) this.f9017q).a();
                return z.f13166a;
            case 2:
                SettingsRepo i6 = ServiceLocator.i();
                AppIconPack appIconPack = (AppIconPack) this.f9016p;
                i6.update(new N(appIconPack, 0));
                LauncherIcon.INSTANCE.apply((Context) this.f9015o, appIconPack);
                ((w0) this.f9017q).e(s.i("软件图标：「", appIconPack.getLabel(), "」（桌面稍后刷新）"));
                return z.f13166a;
            case 3:
                ServiceLocator.c().delete((DownloadedSong) this.f9015o);
                ((w0) this.f9016p).e("已删除本地文件");
                ((B3.a) this.f9017q).a();
                return z.f13166a;
            case 4:
                ServiceLocator.f().removeFromPlaylist((String) this.f9015o, l.G(((Song) this.f9016p).getKey()));
                ((B3.a) this.f9017q).a();
                return z.f13166a;
            case AbstractC1557c.f15657f /* 5 */:
                ServiceLocator.h().o(E3.a.g0(((C0349e0) this.f9016p).j()), ((Boolean) ((InterfaceC0341a0) this.f9017q).getValue()).booleanValue());
                ((B3.a) this.f9015o).a();
                return z.f13166a;
            case AbstractC1557c.f15655d /* 6 */:
                Banner banner = (Banner) this.f9015o;
                int targetType = banner.getTargetType();
                w0 w0Var = (w0) this.f9017q;
                if (targetType == 1) {
                    AbstractC0419y.s((InterfaceC0417w) this.f9016p, null, null, new P(w0Var, banner, null), 3);
                } else if (targetType != 1000) {
                    String title = banner.getTitle();
                    if (o.u0(title)) {
                        title = "活动内容";
                    }
                    w0Var.e(title);
                } else {
                    String targetId = banner.getTargetId();
                    C3.l.f(targetId, "id");
                    w0Var.c("playlist/netease/" + Uri.encode(targetId));
                }
                return z.f13166a;
            case 7:
                AbstractC0419y.s((InterfaceC0417w) this.f9015o, null, null, new U((HomeRepo) this.f9017q, null), 3);
                ((w0) this.f9016p).e("正在按区块慢慢刷新…");
                return z.f13166a;
            case 8:
                LibraryRepo f5 = ServiceLocator.f();
                String str = (String) ((InterfaceC0341a0) this.f9017q).getValue();
                boolean u02 = o.u0(str);
                ImportedPlaylist importedPlaylist = (ImportedPlaylist) this.f9015o;
                if (u02) {
                    str = importedPlaylist.getName();
                }
                String createPlaylist = f5.createPlaylist(str, "", importedPlaylist.getSongs(), importedPlaylist.getCoverUrl(), importedPlaylist.getSource().getLabel());
                String g5 = s.g("已导入 ", importedPlaylist.getSongs().size(), " 首");
                w0 w0Var2 = (w0) this.f9016p;
                w0Var2.e(g5);
                w0Var2.f10948a.m();
                C3.l.f(createPlaylist, "id");
                w0Var2.c("playlist/user/" + Uri.encode(createPlaylist));
                return z.f13166a;
            case AbstractC1557c.f15654c /* 9 */:
                InterfaceC0341a0 interfaceC0341a0 = (InterfaceC0341a0) this.f9016p;
                if (((Boolean) interfaceC0341a0.getValue()).booleanValue()) {
                    interfaceC0341a0.setValue(Boolean.FALSE);
                } else {
                    InterfaceC0341a0 interfaceC0341a02 = (InterfaceC0341a0) this.f9017q;
                    if (NowPlayingScreen.k(interfaceC0341a02)) {
                        interfaceC0341a02.setValue(Boolean.FALSE);
                    } else {
                        ((B3.a) this.f9015o).a();
                    }
                }
                return z.f13166a;
            case AbstractC1557c.f15656e /* 10 */:
                Object systemService = ((Context) this.f9015o).getSystemService("clipboard");
                C3.l.d(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("cover_url", (String) this.f9016p));
                ((w0) this.f9017q).e("已复制封面原图链接");
                return z.f13166a;
            case 11:
                ((InterfaceC0341a0) this.f9017q).setValue(Boolean.FALSE);
                ServiceLocator.f().deletePlaylist((String) this.f9015o);
                ((w0) this.f9016p).f10948a.m();
                return z.f13166a;
            case 12:
                AbstractC0419y.s((InterfaceC0417w) this.f9015o, null, null, new C1107o1((w0) this.f9016p, (D1) this.f9017q, null), 3);
                return z.f13166a;
            default:
                AbstractC0419y.s((InterfaceC0417w) this.f9015o, null, null, new ClearCoverCacheAction((w0) this.f9016p, (C0351f0) this.f9017q, null), 3);
                return z.f13166a;
        }
    }
}
