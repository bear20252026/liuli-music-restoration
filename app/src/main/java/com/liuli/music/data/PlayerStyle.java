/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "黑胶唱片" "唱针 + 旋转黑胶唱片" "封面卡片"
 * 【原始类名】com.liuli.music.data.PlayerStyle
 */
package com.liuli.music.data;

import a4.S;
import p3.AbstractC1291E;
import v3.InterfaceC1591a;

@W3.e
/* loaded from: classes.dex */
public final class PlayerStyle extends Enum<PlayerStyle> {
    private static final /* synthetic */ InterfaceC1591a $ENTRIES;
    private static final /* synthetic */ PlayerStyle[] $VALUES;
    private static final o3.g $cachedSerializer$delegate;
    public static final Companion Companion;
    private final String desc;
    private final String label;
    public static final PlayerStyle VINYL = new PlayerStyle("VINYL", 0, "黑胶唱片", "唱针 + 旋转黑胶唱片");
    public static final PlayerStyle CARD = new PlayerStyle("CARD", 1, "封面卡片", "大封面卡片，暂停时轻微收缩");
    public static final PlayerStyle PULSE = new PlayerStyle("PULSE", 2, "律动光环", "圆形旋转封面 + 呼吸扩散光环");
    public static final PlayerStyle CASSETTE = new PlayerStyle("CASSETTE", 3, "复古磁带", "半透卡带外壳 + 双卷轴同步旋转");
    public static final PlayerStyle CD_CASE = new PlayerStyle("CD_CASE", 4, "透明 CD 盒", "亚克力唱片盒 + 半露光盘流光旋转");
    public static final PlayerStyle WAVEFORM = new PlayerStyle("WAVEFORM", 5, "律动频谱", "柔和封面卡 + 实时跳跃均衡音浪");
    public static final PlayerStyle POSTER = new PlayerStyle("POSTER", 6, "极简画报", "画廊留白相框 + 唱片信息铭牌");
    public static final PlayerStyle LYRIC = new PlayerStyle("LYRIC", 7, "沉浸歌词", "满屏滚动歌词，封面作柔和背景");

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ W3.a get$cachedSerializer() {
            return (W3.a) PlayerStyle.$cachedSerializer$delegate.getValue();
        }

        public final W3.a serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(C3.g gVar) {
            this();
        }
    }

    private static final /* synthetic */ PlayerStyle[] $values() {
        return new PlayerStyle[]{VINYL, CARD, PULSE, CASSETTE, CD_CASE, WAVEFORM, POSTER, LYRIC};
    }

    static {
        PlayerStyle[] $values = $values();
        $VALUES = $values;
        $ENTRIES = e3.f.s($values);
        Companion = new Companion(null);
        $cachedSerializer$delegate = AbstractC1291E.t(o3.h.f13142n, new c(9));
    }

    private PlayerStyle(String str, int i5, String str2, String str3) {
        super(str, i5);
        this.label = str2;
        this.desc = str3;
    }

    public static final /* synthetic */ W3.a _init_$_anonymous_() {
        return S.d("com.liuli.music.data.PlayerStyle", values());
    }

    public static InterfaceC1591a getEntries() {
        return $ENTRIES;
    }

    public static PlayerStyle valueOf(String str) {
        return (PlayerStyle) Enum.valueOf(PlayerStyle.class, str);
    }

    public static PlayerStyle[] values() {
        return (PlayerStyle[]) $VALUES.clone();
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getLabel() {
        return this.label;
    }
}
