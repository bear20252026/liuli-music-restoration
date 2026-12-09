/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "古风雅韵" "一曲琵琶 半城烟雨" "古风"
 * 【原始类名】com.liuli.music.data.Catalog
 */
package com.liuli.music.data;

import C3.l;
import com.liuli.music.R;
import java.util.Iterator;
import java.util.List;
import p3.AbstractC1307o;

/* loaded from: classes.dex */
public final class Catalog {
    public static final Catalog INSTANCE = new Catalog();
    private static final List<StyleDef> styles = AbstractC1307o.W(new StyleDef("guofeng", "古风雅韵", "一曲琵琶 半城烟雨", "古风", R.drawable.style_guofeng), new StyleDef("healing", "治愈时光", "温柔的歌 抱抱你", "治愈", R.drawable.style_healing), new StyleDef("focus", "专注学习", "心无旁骛 沉浸心流", "学习", R.drawable.style_focus), new StyleDef("night", "深夜心事", "晚风很温柔 适合想你", "伤感", R.drawable.style_night), new StyleDef("sport", "燃脂运动", "BPM 拉满 跑起来", "运动", R.drawable.style_sport), new StyleDef("electronic", "电子律动", "合成器与霓虹", "电子", R.drawable.style_electronic), new StyleDef("folk", "民谣故事", "木吉他和远方", "民谣", R.drawable.style_folk), new StyleDef("jazz", "慵懒爵士", "午后咖啡与萨克斯", "爵士", R.drawable.style_jazz), new StyleDef("acg", "二次元", "番剧 OP / ED 精选", "ACG", R.drawable.style_acg), new StyleDef("rap", "说唱态度", "押韵与 Flow", "说唱", R.drawable.style_rap), new StyleDef("light", "轻音乐", "钢琴与雨声", "轻音乐", R.drawable.style_light), new StyleDef("rock", "摇滚现场", "失真吉他 燃起来", "摇滚", R.drawable.style_rock));
    private static final List<o3.j> categoryGroups = AbstractC1307o.W(new o3.j("语种", AbstractC1307o.W("华语", "欧美", "日语", "韩语", "粤语")), new o3.j("风格", AbstractC1307o.W("流行", "摇滚", "民谣", "电子", "说唱", "轻音乐", "爵士", "古典", "R&B/Soul", "古风", "后摇", "金属", "乡村", "舞曲")), new o3.j("场景", AbstractC1307o.W("清晨", "夜晚", "学习", "工作", "午休", "驾车", "运动", "旅行", "散步", "酒吧")), new o3.j("情感", AbstractC1307o.W("怀旧", "清新", "浪漫", "伤感", "治愈", "放松", "孤独", "感动", "兴奋", "快乐", "安静", "思念")), new o3.j("主题", AbstractC1307o.W("影视原声", "ACG", "游戏", "校园", "网络歌曲", "KTV", "经典", "翻唱", "吉他", "钢琴", "器乐", "00后", "90后", "80后")));
    private static final List<String> homeCats = AbstractC1307o.W("华语", "流行", "古风", "ACG", "民谣", "电子");
    private static final List<String> hotToplists = AbstractC1307o.W("3778678", "19723756", "3779629");
    private static final int[] fallbackCovers = {R.drawable.cover_gf_1, R.drawable.cover_gf_2, R.drawable.cover_gf_3, R.drawable.cover_gf_4, R.drawable.cover_gf_5};
    private static final int[] banners = VisualAssets.INSTANCE.getAllBanners();
    public static final int $stable = 8;

    private Catalog() {
    }

    public final int fallbackCover(String str) {
        int[] iArr = fallbackCovers;
        if (str == null) {
            str = "";
        }
        return iArr[Math.abs(str.hashCode() % iArr.length)];
    }

    public final int[] getBanners() {
        return banners;
    }

    public final List<o3.j> getCategoryGroups() {
        return categoryGroups;
    }

    public final List<String> getHomeCats() {
        return homeCats;
    }

    public final List<String> getHotToplists() {
        return hotToplists;
    }

    public final List<StyleDef> getStyles() {
        return styles;
    }

    public final StyleDef style(String str) {
        Object obj;
        l.f(str, "id");
        Iterator<T> it = styles.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (l.a(((StyleDef) obj).getId(), str)) {
                break;
            }
        }
        return (StyleDef) obj;
    }
}
