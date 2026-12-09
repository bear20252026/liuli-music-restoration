/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "已切换「" "软件图标：「" "」（桌面稍后刷新）"
 * 【原始类名】com.liuli.music.data.f
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

import android.content.ClipData
import android.content.ClipboardManager
import android.content.ContentResolver
import android.content.Context
import android.net.Uri
import androidx.compose.runtime.MutableState
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.Intrinsics
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

/**
 * 合成 UI 动作分派器（原 `f implements B3/a`，即 Function0）。
 *
 * 按构造参数 `n` 在 14 个分支间分派设置页/首页/歌单/播放页的点击动作，
 * 入参 `o`/`p`/`q` 为各分支所需的上下文对象（w0 提示/导航宿主、回调、模型、State 等）：
 *
 * - 0：`DownloadRepo.openOutput$lambda$20`（ContentResolver 打开下载输出 Uri）；
 * - 1：切换主题预设 UiPreset（`SettingsRepo.update(N2.b(12, uiPreset))`）+ 提示 + 回调；
 * - 2：切换桌面图标包 AppIconPack（`SettingsRepo.update(l3.N(pack, 0))` + `LauncherIcon.apply`）；
 * - 3：删除已下载歌曲并提示；
 * - 4：从歌单移除歌曲（`ServiceLocator.f().removeFromPlaylist`）；
 * - 5：切换播放/收藏状态（`ServiceLocator.h().o(...)`）；
 * - 6：首页 Banner 点击：targetType=1 走 P 动作、1000 跳歌单、其余弹标题；
 * - 7：首页区块逐步刷新（`U(homeRepo)` 协程动作）；
 * - 8：导入歌单（建歌单 + 提示 + 跳转）；
 * - 9：正在播放页收藏/关闭切换；
 * - 10：复制封面原图链接到剪贴板；
 * - 11：删除歌单；
 * - 12：`C1107o1` 动作（协程启动）；
 * - default：`ClearCoverCacheAction`（清理封面缓存）。
 *
 * 原为编译器合成的 lambda 类（一个大 `when` 动作表）；惯用等价写法为按 `n` 分发的
 * 顶层 `when` 函数。混淆库类型（`N3/AbstractC0419y` 协程启动 launch、`N.InterfaceC0341a0` Compose MutableState、
 * `E3.a`、`N2.b`/`l3.N` 合成更新 lambda、`k3.w0` 提示导航宿主）按原 FQN 保留。
 * `B1.s` 已就地改写为 Kotlin 字符串模板；`B1.s` ≡ StringBuilder append 拼接（依据 `_smali/B1/s.smali` L97-L113 / L133-L149），非 Closeable。
 */
class f(
    private val o: Any?,
    private val p: Any?,
    private val q: Any?,
    private val n: Int,
) : Function0<Any?> {

    override fun invoke(): Any? = when (n) {
        0 -> {
            // 依据 f.smali :pswitch_258（L609-L622）：o→DownloadRepo、p→ContentResolver、q→Uri，
            // 调 DownloadRepo.b(...)（public static 合成桥，转 openOutput$lambda$20 执行
            // resolver.delete 失败静默，见 DownloadRepo.kt companion b）。
            DownloadRepo.b(
                o as DownloadRepo,
                p as ContentResolver,
                q as Uri,
            )
            Unit
        }

        1 -> {
            val settings = i3.ServiceLocator.i()
            val uiPreset = p as UiPreset
            // N2.b 为合成 lambda（implements B3.c，桩中擦除为 Function1<Object,Object>）；
            // 真实目标是 UiPreset.applyTo(AppSettings):AppSettings（_smali/N2/b.smali L820-L822），
            // 故按 SettingsRepo.update 形参显式写清 Function1<AppSettings,AppSettings>（原字节码泛型擦除）。
            settings.update(N2.b(12, uiPreset) as Function1<AppSettings, AppSettings>)
            (o as k3.w0).e("已切换「${uiPreset.label}」")
            (q as Function0<Any?>).invoke()
            Unit
        }

        2 -> {
            val settings = i3.ServiceLocator.i()
            val appIconPack = p as AppIconPack
            // l3.N 同为合成更新 lambda（B3.c，擦除 Function1<Object,Object>）；n=0 分支经
            // AppSettings.copy$default 写入 appIcon（_smali/l3/N.smali L139），目标类型
            // Function1<AppSettings,AppSettings>，显式 cast 还原泛型形态。
            settings.update(l3.N(appIconPack, 0) as Function1<AppSettings, AppSettings>)
            LauncherIcon.apply(o as Context, appIconPack)
            (q as k3.w0).e("软件图标：「${appIconPack.label}」（桌面稍后刷新）")
            Unit
        }

        3 -> {
            i3.ServiceLocator.c().delete(o as DownloadedSong)
            (p as k3.w0).e("已删除本地文件")
            (q as Function0<Any?>).invoke()
            Unit
        }

        4 -> {
            i3.ServiceLocator.f().removeFromPlaylist(
                o as String,
                // 依据：_smali/e4/l.smali:L240-L252（e4.l.G(obj)=Collections.singletonList(obj)）；
                // Kotlin listOf 单元素同样返回不可变单例 List，形参为 List<String>（LibraryRepo.kt:L236）。
                listOf((p as Song).key),
            )
            (q as Function0<Any?>).invoke()
            Unit
        }

        5 -> {
            i3.ServiceLocator.h().o(
                E3.a.g0((p as N.C0349e0).j()),
                (q as MutableState<*>).value as Boolean,
            )
            (o as Function0<Any?>).invoke()
            Unit
        }

        6 -> {
            val banner = o as Banner
            val targetType = banner.targetType
            val host = q as k3.w0
            if (targetType == 1) {
                (p as CoroutineScope).launch {
                    m3.P(host, banner, null)
                }
            } else if (targetType != 1000) {
                var title = banner.title
                if (title.isBlank()) {
                    title = "活动内容"
                }
                host.e(title)
            } else {
                val targetId = banner.targetId
                // 原 C3/l.f(targetId, "id") 为 Intrinsics 判空，Kotlin 非空类型已由编译器保证
                host.c("playlist/netease/" + Uri.encode(targetId))
            }
            Unit
        }

        7 -> {
            (o as CoroutineScope).launch {
                m3.U(q as HomeRepo, null)
            }
            (p as k3.w0).e("正在按区块慢慢刷新…")
            Unit
        }

        8 -> {
            val libraryRepo = i3.ServiceLocator.f()
            var playlistName = (q as MutableState<*>).value as String
            val imported = o as ImportedPlaylist
            if (playlistName.isBlank()) {
                playlistName = imported.name
            }
            val playlistId = libraryRepo.createPlaylist(
                playlistName,
                "",
                imported.songs,
                imported.coverUrl,
                imported.source.label,
            )
            val toast = "已导入 ${imported.songs.size} 首"
            val host = p as k3.w0
            host.e(toast)
            host.f10948a.m()
            // 原 C3/l.f(playlistId, "id") 为 Intrinsics 判空，已由非空类型保证
            host.c("playlist/user/" + Uri.encode(playlistId))
            Unit
        }

        9 -> {
            // 依据 f.smali :pswitch_81（L170-L215）：p、q 均 check-cast LN/a0;（= N.InterfaceC0341a0，
            // 混淆版 Compose MutableState，extends N.U0，setValue(Object)），并非真实 androidx MutableState。
            // p：getValue() 取 Boolean，为 true 时 setValue(FALSE)（L175-L189）；
            // q：传入 m3.d1.k(LN/a0;)Z（= m3.NowPlayingScreen.k，L198），返回 true 再 setValue(FALSE)（L204-L206）；
            // 否则回调 o（B3.a = Function0，L211-L215）。
            val state = p as N.InterfaceC0341a0
            if (state.getValue() as Boolean) {
                state.setValue(false)
            } else {
                val otherState = q as N.InterfaceC0341a0
                if (m3.NowPlayingScreen.k(otherState)) {
                    otherState.setValue(false)
                } else {
                    (o as Function0<Any?>).invoke()
                }
            }
            Unit
        }

        10 -> {
            val clipboard = (o as Context).getSystemService("clipboard")
            Intrinsics.checkNotNullExpressionValue(clipboard, "null cannot be cast to non-null type android.content.ClipboardManager")
            (clipboard as ClipboardManager).setPrimaryClip(
                ClipData.newPlainText("cover_url", p as String),
            )
            (q as k3.w0).e("已复制封面原图链接")
            Unit
        }

        11 -> {
            (q as MutableState<Boolean>).value = false
            i3.ServiceLocator.f().deletePlaylist(o as String)
            (p as k3.w0).f10948a.m()
            Unit
        }

        12 -> {
            (o as CoroutineScope).launch {
                m3.C1107o1(p as k3.w0, q as m3.D1, null)
            }
            Unit
        }

        else -> {
            (o as CoroutineScope).launch {
                m3.ClearCoverCacheAction(p as k3.w0, q as N.C0351f0, null)
            }
            Unit
        }
    }

    // 混淆成员语义已由 smali 对齐（库类型已替换为真实 Kotlin/三方类型，下列为 smali 证据）：
    // - N3/AbstractC0419y.s = 协程 launch$default：_smali/N3/y.smali:L65/L92/L347/L441 调用
    //   LN3/y;->s(LN3/w;Ls3/i;LN3/x;LB3/e;I)LN3/m0;，末参 3 为 $default 位掩码（bit0 默认上下文、
    //   bit1 默认启动模式），定义见 libs/N3/AbstractC0419y.java:L509-L524；
    // - N2.b(12, uiPreset) = SettingsRepo.update 的合成 lambda，n=12 分支调 UiPreset.applyTo(AppSettings)
    //   （_smali/N2/b.smali:L613 构造、L820-L822 applyTo）；
    // - l3.N(appIconPack, 0) = update 合成 lambda，n=0 分支经 AppSettings.copy$default 写入 appIcon
    //   （_smali/l3/N.smali:L566 构造、L139 copy$default）；
    // - k3.w0.f10948a 即 smali 字段 k3/w0.a:LB2/M;（导航宿主控制器，_smali/k3/w0.smali:L7/L19），
    //   .m() = B2/M.m()V（_smali/B2/M.smali:L2405-L2435，弹出/消费返回栈条目）；
    //   调用点 _smali/com/liuli/music/data/f.smali:L121-L123（case 8）、L300-L302（case 11）。
}
