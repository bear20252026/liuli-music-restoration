/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】删除收藏夹确认弹窗
 * 【判断依据】界面文案 "确定删除「" "」吗？里面的 " " 首歌会从这个收藏夹移除（已下载的文件不受影响）。"
 * 【重命名】m3.C1092j1 → m3.DeletePlaylistDialog（语义推断，非原始命名）
 */
package m3;

import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import com.liuli.music.data.UserPlaylist;

/* renamed from: m3.j1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class DeletePlaylistDialog implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12439n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f12440o;

    public /* synthetic */ DeletePlaylistDialog(int i5, Object obj) {
        this.f12439n = i5;
        this.f12440o = obj;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f12439n) {
            case 0:
                C0372q c0372q = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
                    c0372q.S();
                } else {
                    UserPlaylist userPlaylist = (UserPlaylist) this.f12440o;
                    K.O1.b("确定删除「" + userPlaylist.getName() + "」吗？里面的 " + userPlaylist.getSongs().size() + " 首歌会从这个收藏夹移除（已下载的文件不受影响）。", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 0, 0, 131070);
                }
                return o3.z.f13166a;
            case 1:
                C0372q c0372q2 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    InterfaceC0341a0 interfaceC0341a0 = (InterfaceC0341a0) this.f12440o;
                    String str = (String) interfaceC0341a0.getValue();
                    K.K1 z4 = l3.w0.z(c0372q2);
                    c0372q2.X(753928824);
                    Object N4 = c0372q2.N();
                    if (N4 == C0364m.f5651a) {
                        N4 = new l3.I(10, interfaceC0341a0);
                        c0372q2.h0(N4);
                    }
                    c0372q2.q(false);
                    K.I0.a(str, (B3.c) N4, null, false, false, null, null, H.f11998b, null, null, null, null, null, false, null, null, null, true, 0, 0, null, null, z4, c0372q2, 12582960, 12582912, 0, 4063100);
                }
                return o3.z.f13166a;
            default:
                C0372q c0372q3 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q3.D()) {
                    c0372q3.S();
                } else {
                    c0372q3.X(-1640975553);
                    k3.w0 w0Var = (k3.w0) this.f12440o;
                    boolean i5 = c0372q3.i(w0Var);
                    Object N5 = c0372q3.N();
                    if (i5 || N5 == C0364m.f5651a) {
                        N5 = new AboutSettingsSection(25, w0Var);
                        c0372q3.h0(N5);
                    }
                    c0372q3.q(false);
                    e3.d.p("版本", "v1.1.8 (Build 19)", (B3.a) N5, c0372q3, 6);
                    e3.d.n("最新更新（v1.1.8）：修复在搜索结果页/歌单页打开播放页或歌词后按系统返回会误退回应用主页的 Bug，现在返回可精准回到原搜索结果界面并保留关键词与位置，方便连续挑歌。", c0372q3, 6);
                    e3.d.n("琉璃音乐只是一个聚合播放器，本身不存储任何音乐。搜索、歌词、封面和播放地址均来自各平台对外公开的网页 / 客户端接口。在「账号与登录」里粘贴你自己的平台登录 Cookie 后，可用你本人的会员账号收听 VIP 歌曲。歌曲版权归原平台及权利人所有，请支持正版，下载内容仅供个人学习交流。", c0372q3, 6);
                }
                return o3.z.f13166a;
        }
    }
}
