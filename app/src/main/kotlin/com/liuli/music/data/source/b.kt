/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "已创建并收藏" "琉璃听众"
 * 【原始类名】com.liuli.music.data.source.b
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data.source

import N.InterfaceC0341a0
import N.U0
import com.liuli.music.data.AppSettings
import com.liuli.music.data.Song
import com.liuli.music.data.UiLayout
import i3.ServiceLocator
import k3.w0
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlinx.serialization.json.JsonObject
import n3.C1158c
import n3.C1159d
import w.C1602i

/**
 * 原为合成 lambda 类（jadx 单字母类名 `b`，保留不重命名）。
 *
 * 实际职责：跨多个 Compose 屏幕的合成 lambda 聚合分发器，实现混淆函数接口 [B3.c]。
 * 构造参数顺序与原字节码一致：`b(obj, obj2, obj3, obj4, i5)`，字段
 * `o=obj / p=obj2 / q=obj3 / r=obj4 / n=i5`，按 `n` 分支：
 *
 * - `0`：汽水音乐分享页解析回调（[QishuiSource.parseSharePage$lambda$1]）；
 * - `1`：歌单详情页「收藏到新建歌单」——[LibraryRepo.createPlaylist] + Snackbar「已创建并收藏」+ 关闭回调；
 * - `2`：主题选择屏（ThemePickerScreen）LazyColumn 渲染；
 * - `3`：[UiLayout] 横向 LazyRow 渲染；
 * - `4`：个人资料编辑后 [AppSettings.copy]（昵称空则回退「琉璃听众」）；
 * - default：歌单详情屏搜索历史 / 热门搜索 LazyColumn 渲染。
 *
 * 其中分支 2/3/default 大量使用 `w.C1602i`、`V.a`、`m3.*`、`l3.*`、`G.J`、`C2.D`、`P0.c`、
 * `n3.*` 等被 R8 混淆的 Compose / 列表渲染类型，无法惯用化为 Kotlin Compose 写法，
 * 这里按反编译调用原样保留 FQN 占位。各分支 smali 依据见文件末尾「还原备注」与分支内注释。
 */
class b(
    private val o: Any?,
    private val p: Any?,
    private val q: Any?,
    private val r: Any?,
    private val n: Int,
) : Function1<Any?, Any?> {

    override fun invoke(obj: Any?): Any? {
        return when (n) {
            0 -> {
                // 汽水音乐分享页 JSON 遍历访问器：原 QishuiSource.a 合成桥 → QishuiSource.parseSharePage$lambda$1。
                // 依据：_smali/com/liuli/music/data/source/b.smali:L597-L622（:pswitch_227，
                // invoke-static {v3,v4,v5,v1,v2}, QishuiSource;->a(QishuiSource,LinkedHashMap,LC3/w;,LC3/w;,b4.x):o3.z）；
                // 方法体 _smali/com/liuli/music/data/source/QishuiSource.smali:L299-L378、合成桥 L38-L46；
                // Java 源 app/src/main/java/com/liuli/music/data/source/QishuiSource.java:L104-L118。
                // 两个单字段持有器已由原混淆单字段持有器替换为 Ref<String?>（见 data/source/Ref.kt）。
                // 与 QishuiSource.parseSharePage 共用同一成员函数，本分支不复制内联逻辑。
                (o as QishuiSource).`parseSharePage$lambda$1`(
                    p as LinkedHashMap<String, Song>,
                    q as Ref<String?>,
                    r as Ref<String?>,
                    obj as JsonObject,
                )
            }

            1 -> {
                // 原：LibraryRepo.createPlaylist$default(ServiceLocator.f(), name, null, songs, null, null, 26, null)
                val songs = o as List<Song>
                // InterfaceC0341a0 桩仅声明 setValue（真实 extends N.U0，getValue 被桩生成器剥除）；
                // N.U0 桩声明 getValue()，故按真实继承关系 cast 到 U0 取值（非 as Any 消错）。
                val name = (r as U0).getValue() as String
                ServiceLocator.f().createPlaylist(name = name, songs = songs)
                (p as w0).e("已创建并收藏")
                (q as Function0<Any?>).invoke()
                Unit
            }

            2 -> {
                val c = obj as C1602i
                C1602i.T(
                    c, "local",
                    V.a(
                        2133653302,
                        m3.ThemePickerScreen(
                            o as w0,
                            p as C1159d,
                            (q as U0) as InterfaceC0341a0,
                        ),
                        true,
                    ),
                    2,
                )
                val u0 = r as U0
                if ((u0.getValue() as List<*>).isEmpty()) {
                    C1602i.T(c, "empty", m3.B.f11908a, 2)
                }
                val list = u0.getValue() as List<*>
                // 真实创建路径（_smali/com/liuli/music/data/source/b.smali :pswitch_170 L492-L494）：
                //   new-instance v3, LK3/i;
                //   invoke-direct {v3, v2}, LK3/i;-><init>(Ljava/util/List;)V
                // jadx 曾把该实例误标为 m3.I(list)；但 m3.I 是仅含 a/b/c 三个静态 V.a 字段的抽象持有类
                // （libs/m3/I.java；_smali/m3/I.smali 仅有 <clinit>，无实例构造器），不存在 I(List)。
                // K3.i（libs/K3/i.java；_smali/K3/i.smali）为 public final class i extends p3.AbstractC1297e
                // 并实现 java.util.List；其 (List) 构造置 n=1，a() 在该分支返回 delegate.size()
                // （K3/i.smali L502 invoke-virtual Lp3/a;->a()I；libs/K3/i.java `public final int a()`）。
                val iVar = K3.i(list)
                c.U(
                    iVar.a(),
                    l3.d0(m3.C1093k(13), iVar, 3),
                    G.J(10, iVar),
                    V.a(-632812321, P0.c(1, iVar), true),
                )
                Unit
            }

            3 -> {
                val c = obj as C1602i
                val list = o as List<*>
                c.U(
                    list.size,
                    null,
                    G.J(16, list),
                    V.a(
                        -632812321,
                        m3.C1102n(
                            list,
                            p as UiLayout,
                            q as C1158c,
                            r as C1159d,
                            2,
                        ),
                        true,
                    ),
                )
                Unit
            }

            4 -> {
                val settings = obj as AppSettings
                var nickname = (o as U0).getValue() as String
                if (nickname.isBlank()) {
                    nickname = "琉璃听众"
                }
                val signature = (p as U0).getValue() as String
                val avatarPath = (r as U0).getValue() as String?
                val bannerIndex = ((q as U0).getValue() as Number).toInt()
                // 原 copy$default 掩码经 smali + AppSettings.java 核实：i13=-1（低 32 位全置位=保留现值）、
                // i14=0x3c3（仅 nickname/signature/avatarPath/bannerIndex 对应 bit2/3/4/5 清零=显式覆盖，
                // 其余 bit 置位=保留），故 Kotlin data class copy 仅传这 4 个命名参数即等价。
                // 依据：b.smali:L345（copy$default 调用，v45=-1/v46=0x3c3）；AppSettings.java:L106。
                settings.copy(
                    nickname = nickname,
                    signature = signature,
                    avatarPath = avatarPath,
                    bannerIndex = bannerIndex,
                )
            }

            else -> {
                val c = obj as C1602i
                val history = o as List<*>
                val hasHistory = history.isNotEmpty()
                val hotState = q as C1159d
                val click = r as Function1<Any?, Any?>
                if (hasHistory) {
                    C1602i.T(
                        c, "histTitle",
                        V.a(-638259210, m3.C1084h(hotState, 13), true), 2,
                    )
                    C1602i.T(
                        c, "hist",
                        V.a(-1915191507, k3.PlaylistDetailScreen(history, 13, click), true), 2,
                    )
                }
                C1602i.T(
                    c, "hotTitle",
                    V.a(1578639579, m3.C1084h(hotState, 14), true), 2,
                )
                val hotList = p as List<*>
                if (hotList.isEmpty()) {
                    C1602i.T(c, "hotEmpty", m3.I.f12013c, 2)
                }
                val top20 = hotList.take(20)
                c.U(
                    top20.size,
                    // R4：LyricLineRenderer 实际包名为 N3（大写，见 app/src/main/java/N3/LyricLineRenderer.java）。
                    l3.o0(N3.LyricLineRenderer(13), top20, 4),
                    G.J(21, top20),
                    V.a(-1091073711, C2.D(top20, click, hotState, 2), true),
                )
                Unit
            }
        }
    }
}

/*
 * 还原备注（v5/B3，依据 _smali/com/liuli/music/data/source/b.smali 与 Java 源）：
 * 1. 分支 2/3/default 的 Compose 列表渲染调用（w.i.T/U、V.a、m3.g/h/k/n/I/B、l3.d0/o0、G.J、C2.D、P0.c、
 *    n3 渲染器、k3.PlaylistDetailScreen）均为 R8 混淆类型，本轮按 jadx 调用原样保留 Kotlin FQN 占位，
 *    构造器参数顺序已按 b.smali 核对（如 m3.g(w0,n3.d,N/a0) L443、m3.n(List,UiLayout,n3.c,n3.d,int) L400、
 *    l3.d0(B3.c,List,int) L510、l3.o0(B3.c,List,int) L169、C2.D(Object,Object,Object,int) L181）；
 *    惯用化为 Kotlin Compose 写法属下一批类型统一工作。
 * 2. 分支 4 copy 掩码已逐字段核实：b.smali:L345 copy$default 的 i13=v45=-1、i14=v46=0x3c3，
 *    AppSettings.java:L106 掩码语义为 bit=1 保留现值、bit=0 用传入值；i14 仅 bit2/3/4/5 清零，
 *    对应 nickname/signature/avatarPath/bannerIndex 显式更新，其余 38 字段保留，与 Kotlin copy 四参数等价。
 * 3. 分支 0 已对接 QishuiSource.parseSharePage$lambda$1（b.smali:L597-L622 调 QishuiSource.a 合成桥；
 *    QishuiSource.smali:L299-L378 为方法体、L38-L46 为 a 桥，QishuiSource.java:L104-L118）：
 *    该函数为 JsonKt.walkObjects 逐元素访问器——toSong 非空则 putIfAbsent(id,song)，否则在标题持有器
 *    为空且元素含 title/cover_url|url_cover 时回填标题与 coverOf 封面；QishuiSource.parseSharePage 与本分支
 *    共用同一成员函数，b.kt 内不再保留重复内联逻辑。
 * 4. 分支 1 UI 服务签名已核实：i3.d.f()=LibraryRepo（b.smali:L545，Kotlin 占位名 i3.ServiceLocator.f）、
 *    k3.w0.e(String)（L585）、B3.a.a()（L591）；createPlaylist$default 掩码 26=0x1A（L573-L577），
 *    显式传 name+songs，其余 String 参数走默认，与 Kotlin 命名参数调用等价。
 */
