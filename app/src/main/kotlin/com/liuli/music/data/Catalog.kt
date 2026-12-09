/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "古风雅韵" "一曲琵琶 半城烟雨" "古风"
 * 【原始类名】com.liuli.music.data.Catalog
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

import com.liuli.music.R
import kotlin.math.abs
import kotlin.Pair

/**
 * 静态目录数据：风格电台、分类分组、首页分类、热门歌单 id、兜底封面等。
 *
 * 原类为 `public final class Catalog` + `public static final Catalog INSTANCE` + 私有构造，
 * 按规范还原为 Kotlin `object`；原 `private static final` 字段带 public getter 的还原为
 * 公开只读属性，无 getter 的 `fallbackCovers` 保持 private。
 * `p3/AbstractC1307o.W(...)`（varargs 列表构造）还原为 `listOf(...)`。
 */
object Catalog {

    /** 风格电台列表（id / 名称 / 标语 / 分类 / 封面资源） */
    val styles: List<StyleDef> = listOf(
        StyleDef("guofeng", "古风雅韵", "一曲琵琶 半城烟雨", "古风", R.drawable.style_guofeng),
        StyleDef("healing", "治愈时光", "温柔的歌 抱抱你", "治愈", R.drawable.style_healing),
        StyleDef("focus", "专注学习", "心无旁骛 沉浸心流", "学习", R.drawable.style_focus),
        StyleDef("night", "深夜心事", "晚风很温柔 适合想你", "伤感", R.drawable.style_night),
        StyleDef("sport", "燃脂运动", "BPM 拉满 跑起来", "运动", R.drawable.style_sport),
        StyleDef("electronic", "电子律动", "合成器与霓虹", "电子", R.drawable.style_electronic),
        StyleDef("folk", "民谣故事", "木吉他和远方", "民谣", R.drawable.style_folk),
        StyleDef("jazz", "慵懒爵士", "午后咖啡与萨克斯", "爵士", R.drawable.style_jazz),
        StyleDef("acg", "二次元", "番剧 OP / ED 精选", "ACG", R.drawable.style_acg),
        StyleDef("rap", "说唱态度", "押韵与 Flow", "说唱", R.drawable.style_rap),
        StyleDef("light", "轻音乐", "钢琴与雨声", "轻音乐", R.drawable.style_light),
        StyleDef("rock", "摇滚现场", "失真吉他 燃起来", "摇滚", R.drawable.style_rock),
    )

    /**
     * 分类分组：(分组名, 分类项列表)。
     * 依据：_smali/o3/j.smali:L2-L12；app/src/main/java/com/liuli/music/data/Catalog.java:L20。
     */
    val categoryGroups: List<Pair<String, List<String>>> = listOf(
        Pair("语种", listOf("华语", "欧美", "日语", "韩语", "粤语")),
        Pair("风格", listOf("流行", "摇滚", "民谣", "电子", "说唱", "轻音乐", "爵士", "古典", "R&B/Soul", "古风", "后摇", "金属", "乡村", "舞曲")),
        Pair("场景", listOf("清晨", "夜晚", "学习", "工作", "午休", "驾车", "运动", "旅行", "散步", "酒吧")),
        Pair("情感", listOf("怀旧", "清新", "浪漫", "伤感", "治愈", "放松", "孤独", "感动", "兴奋", "快乐", "安静", "思念")),
        Pair("主题", listOf("影视原声", "ACG", "游戏", "校园", "网络歌曲", "KTV", "经典", "翻唱", "吉他", "钢琴", "器乐", "00后", "90后", "80后")),
    )

    /** 首页快捷分类 */
    val homeCats: List<String> = listOf("华语", "流行", "古风", "ACG", "民谣", "电子")

    /** 热门歌单 id 列表 */
    val hotToplists: List<String> = listOf("3778678", "19723756", "3779629")

    /** 首页轮播横幅资源（取自 [VisualAssets]） */
    val banners: IntArray = VisualAssets.getAllBanners()

    private val fallbackCovers: IntArray = intArrayOf(
        R.drawable.cover_gf_1,
        R.drawable.cover_gf_2,
        R.drawable.cover_gf_3,
        R.drawable.cover_gf_4,
        R.drawable.cover_gf_5,
    )

    /** 按风格 id 取风格定义；未命中返回 null（原 `style(String)` 遍历未找到时 obj=null） */
    fun style(id: String): StyleDef? = styles.firstOrNull { it.id == id }

    /** 按字符串哈希在兜底封面数组中取一张；入参为 null 时按空串处理 */
    fun fallbackCover(str: String?): Int {
        val key = str ?: ""
        return fallbackCovers[abs(key.hashCode()) % fallbackCovers.size]
    }
}
