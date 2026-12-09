/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "喜欢" "下载" "本地下载"
 * 【原始类名】com.liuli.music.data.PlayerShortcut
 */
package com.liuli.music.data;

import a4.S;
import p3.AbstractC1291E;
import v3.InterfaceC1591a;

@W3.e
/* loaded from: classes.dex */
public final class PlayerShortcut extends Enum<PlayerShortcut> {
    private static final /* synthetic */ InterfaceC1591a $ENTRIES;
    private static final /* synthetic */ PlayerShortcut[] $VALUES;
    private static final o3.g $cachedSerializer$delegate;
    public static final Companion Companion;
    private final String fullLabel;
    private final String shortLabel;
    public static final PlayerShortcut LIKE = new PlayerShortcut("LIKE", 0, "喜欢", "喜欢");
    public static final PlayerShortcut DOWNLOAD = new PlayerShortcut("DOWNLOAD", 1, "下载", "本地下载");
    public static final PlayerShortcut COLLECT = new PlayerShortcut("COLLECT", 2, "收藏", "收藏到歌单");
    public static final PlayerShortcut LYRICS_TOGGLE = new PlayerShortcut("LYRICS_TOGGLE", 3, "歌词", "歌词/封面");
    public static final PlayerShortcut SPEED = new PlayerShortcut("SPEED", 4, "倍速", "倍速");
    public static final PlayerShortcut VOLUME = new PlayerShortcut("VOLUME", 5, "音量", "音量");
    public static final PlayerShortcut SLEEP = new PlayerShortcut("SLEEP", 6, "定时", "定时关闭");
    public static final PlayerShortcut EQUALIZER = new PlayerShortcut("EQUALIZER", 7, "均衡器", "均衡器");
    public static final PlayerShortcut DESKTOP_LYRICS = new PlayerShortcut("DESKTOP_LYRICS", 8, "桌面歌词", "桌面歌词");
    public static final PlayerShortcut LYRIC_LOCK = new PlayerShortcut("LYRIC_LOCK", 9, "歌词锁", "歌词锁定");
    public static final PlayerShortcut QUALITY = new PlayerShortcut("QUALITY", 10, "音质", "播放音质");
    public static final PlayerShortcut STYLE = new PlayerShortcut("STYLE", 11, "样式", "播放器样式");
    public static final PlayerShortcut COVER_HD = new PlayerShortcut("COVER_HD", 12, "封面原图", "封面原图");
    public static final PlayerShortcut SHARE = new PlayerShortcut("SHARE", 13, "分享", "分享");

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ W3.a get$cachedSerializer() {
            return (W3.a) PlayerShortcut.$cachedSerializer$delegate.getValue();
        }

        public final W3.a serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(C3.g gVar) {
            this();
        }
    }

    private static final /* synthetic */ PlayerShortcut[] $values() {
        return new PlayerShortcut[]{LIKE, DOWNLOAD, COLLECT, LYRICS_TOGGLE, SPEED, VOLUME, SLEEP, EQUALIZER, DESKTOP_LYRICS, LYRIC_LOCK, QUALITY, STYLE, COVER_HD, SHARE};
    }

    static {
        PlayerShortcut[] $values = $values();
        $VALUES = $values;
        $ENTRIES = e3.f.s($values);
        Companion = new Companion(null);
        $cachedSerializer$delegate = AbstractC1291E.t(o3.h.f13142n, new c(8));
    }

    private PlayerShortcut(String str, int i5, String str2, String str3) {
        super(str, i5);
        this.shortLabel = str2;
        this.fullLabel = str3;
    }

    public static final /* synthetic */ W3.a _init_$_anonymous_() {
        return S.d("com.liuli.music.data.PlayerShortcut", values());
    }

    public static InterfaceC1591a getEntries() {
        return $ENTRIES;
    }

    public static PlayerShortcut valueOf(String str) {
        return (PlayerShortcut) Enum.valueOf(PlayerShortcut.class, str);
    }

    public static PlayerShortcut[] values() {
        return (PlayerShortcut[]) $VALUES.clone();
    }

    public final String getFullLabel() {
        return this.fullLabel;
    }

    public final String getShortLabel() {
        return this.shortLabel;
    }
}
