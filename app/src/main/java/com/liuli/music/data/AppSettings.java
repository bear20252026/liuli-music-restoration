/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】全局设置模型（主题、音源开关、播放器样式等），持久化到 DataStore/SP
 * 【判断依据】界面文案 "琉璃听众" "把喜欢的歌，都藏进琉璃里。"
 * 【原始类名】com.liuli.music.data.AppSettings
 */
package com.liuli.music.data;

import B1.s;
import C3.l;
import a4.C0483c;
import a4.C0505z;
import a4.b0;
import a4.f0;
import com.liuli.music.data.Quality;
import f1.AbstractC0703a;
import java.util.ArrayList;
import java.util.List;
import p.AbstractC1254i;
import p3.C1314v;
import v3.InterfaceC1591a;

@W3.e
/* loaded from: classes.dex */
public final class AppSettings {
    private static final W3.a[] $childSerializers;
    private final int accentIndex;
    private final AppIconPack appIcon;
    private final boolean askQualityOnDownload;
    private final boolean autoNextOnError;
    private final String avatarPath;
    private final int bannerIndex;
    private final int cacheLimitMb;
    private final boolean desktopLyrics;
    private final int desktopLyricsColor;
    private final boolean desktopLyricsLocked;
    private final int desktopLyricsY;
    private final List<String> disabledSources;
    private final boolean downloadLyric;
    private final Quality downloadQuality;
    private final boolean eqEnabled;
    private final List<Float> eqGains;
    private final float eqPreamp;
    private final String eqPreset;
    private final boolean fadeInOut;
    private final boolean keepAliveEnabled;
    private final boolean lockScreenLyrics;
    private final int lockScreenStyle;
    private final boolean lowDataMode;
    private final int lyricFontSp;
    private final String nickname;
    private final boolean pauseOnUnplug;
    private final Quality playQuality;
    private final boolean playQualityCustomized;
    private final List<PlayerShortcut> playerShortcuts;
    private final PlayerStyle playerStyle;
    private final boolean rememberSpeed;
    private final RepeatMode repeatMode;
    private final List<String> searchHistory;
    private final String searchSource;
    private final boolean showTranslation;
    private final String signature;
    private final int skipIntroSec;
    private final float speed;
    private final ThemeMode themeMode;
    private final UiLayout ui;
    private final boolean uiCustomized;
    private final UiPreset uiPreset;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public final W3.a serializer() {
            return AppSettings$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C3.g gVar) {
            this();
        }
    }

    static {
        Quality.Companion companion = Quality.Companion;
        W3.a serializer = companion.serializer();
        W3.a serializer2 = RepeatMode.Companion.serializer();
        W3.a serializer3 = companion.serializer();
        W3.a serializer4 = PlayerStyle.Companion.serializer();
        W3.a serializer5 = ThemeMode.Companion.serializer();
        W3.a serializer6 = UiPreset.Companion.serializer();
        W3.a serializer7 = AppIconPack.Companion.serializer();
        C0483c c0483c = new C0483c(C0505z.f8183a);
        f0 f0Var = f0.f8120a;
        $childSerializers = new W3.a[]{serializer, null, null, null, null, null, null, null, null, null, serializer2, serializer3, null, null, null, null, null, null, null, null, null, null, serializer4, serializer5, null, serializer6, null, null, serializer7, null, null, c0483c, null, null, null, null, null, null, null, new C0483c(f0Var), new C0483c(f0Var), new C0483c(PlayerShortcut.Companion.serializer())};
    }

    public AppSettings() {
        this((Quality) null, false, false, false, false, 0, false, false, false, 0.0f, (RepeatMode) null, (Quality) null, false, false, false, 0, false, false, 0, 0, false, 0, (PlayerStyle) null, (ThemeMode) null, 0, (UiPreset) null, false, (UiLayout) null, (AppIconPack) null, false, (String) null, (List) null, 0.0f, 0, (String) null, (String) null, (String) null, 0, (String) null, (List) null, (List) null, (List) null, -1, 1023, (C3.g) null);
    }

    public static /* synthetic */ AppSettings copy$default(AppSettings appSettings, Quality quality, boolean z4, boolean z5, boolean z6, boolean z7, int i5, boolean z8, boolean z9, boolean z10, float f5, RepeatMode repeatMode, Quality quality2, boolean z11, boolean z12, boolean z13, int i6, boolean z14, boolean z15, int i7, int i8, boolean z16, int i9, PlayerStyle playerStyle, ThemeMode themeMode, int i10, UiPreset uiPreset, boolean z17, UiLayout uiLayout, AppIconPack appIconPack, boolean z18, String str, List list, float f6, int i11, String str2, String str3, String str4, int i12, String str5, List list2, List list3, List list4, int i13, int i14, Object obj) {
        return appSettings.copy((i13 & 1) != 0 ? appSettings.playQuality : quality, (i13 & 2) != 0 ? appSettings.playQualityCustomized : z4, (i13 & 4) != 0 ? appSettings.lowDataMode : z5, (i13 & 8) != 0 ? appSettings.fadeInOut : z6, (i13 & 16) != 0 ? appSettings.pauseOnUnplug : z7, (i13 & 32) != 0 ? appSettings.skipIntroSec : i5, (i13 & 64) != 0 ? appSettings.autoNextOnError : z8, (i13 & 128) != 0 ? appSettings.keepAliveEnabled : z9, (i13 & 256) != 0 ? appSettings.rememberSpeed : z10, (i13 & 512) != 0 ? appSettings.speed : f5, (i13 & 1024) != 0 ? appSettings.repeatMode : repeatMode, (i13 & 2048) != 0 ? appSettings.downloadQuality : quality2, (i13 & 4096) != 0 ? appSettings.askQualityOnDownload : z11, (i13 & 8192) != 0 ? appSettings.downloadLyric : z12, (i13 & 16384) != 0 ? appSettings.showTranslation : z13, (i13 & 32768) != 0 ? appSettings.lyricFontSp : i6, (i13 & 65536) != 0 ? appSettings.desktopLyrics : z14, (i13 & 131072) != 0 ? appSettings.desktopLyricsLocked : z15, (i13 & 262144) != 0 ? appSettings.desktopLyricsY : i7, (i13 & 524288) != 0 ? appSettings.desktopLyricsColor : i8, (i13 & 1048576) != 0 ? appSettings.lockScreenLyrics : z16, (i13 & 2097152) != 0 ? appSettings.lockScreenStyle : i9, (i13 & 4194304) != 0 ? appSettings.playerStyle : playerStyle, (i13 & 8388608) != 0 ? appSettings.themeMode : themeMode, (i13 & 16777216) != 0 ? appSettings.accentIndex : i10, (i13 & 33554432) != 0 ? appSettings.uiPreset : uiPreset, (i13 & 67108864) != 0 ? appSettings.uiCustomized : z17, (i13 & 134217728) != 0 ? appSettings.ui : uiLayout, (i13 & 268435456) != 0 ? appSettings.appIcon : appIconPack, (i13 & 536870912) != 0 ? appSettings.eqEnabled : z18, (i13 & 1073741824) != 0 ? appSettings.eqPreset : str, (i13 & Integer.MIN_VALUE) != 0 ? appSettings.eqGains : list, (i14 & 1) != 0 ? appSettings.eqPreamp : f6, (i14 & 2) != 0 ? appSettings.cacheLimitMb : i11, (i14 & 4) != 0 ? appSettings.nickname : str2, (i14 & 8) != 0 ? appSettings.signature : str3, (i14 & 16) != 0 ? appSettings.avatarPath : str4, (i14 & 32) != 0 ? appSettings.bannerIndex : i12, (i14 & 64) != 0 ? appSettings.searchSource : str5, (i14 & 128) != 0 ? appSettings.searchHistory : list2, (i14 & 256) != 0 ? appSettings.disabledSources : list3, (i14 & 512) != 0 ? appSettings.playerShortcuts : list4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:132:0x02da, code lost:
    
        if (C3.l.a(r2, r7) == false) goto L456;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final /* synthetic */ void write$Self$app_release(com.liuli.music.data.AppSettings r10, Z3.b r11, Y3.g r12) {
        /*
            Method dump skipped, instructions count: 1001
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.AppSettings.write$Self$app_release(com.liuli.music.data.AppSettings, Z3.b, Y3.g):void");
    }

    public final Quality component1() {
        return this.playQuality;
    }

    public final float component10() {
        return this.speed;
    }

    public final RepeatMode component11() {
        return this.repeatMode;
    }

    public final Quality component12() {
        return this.downloadQuality;
    }

    public final boolean component13() {
        return this.askQualityOnDownload;
    }

    public final boolean component14() {
        return this.downloadLyric;
    }

    public final boolean component15() {
        return this.showTranslation;
    }

    public final int component16() {
        return this.lyricFontSp;
    }

    public final boolean component17() {
        return this.desktopLyrics;
    }

    public final boolean component18() {
        return this.desktopLyricsLocked;
    }

    public final int component19() {
        return this.desktopLyricsY;
    }

    public final boolean component2() {
        return this.playQualityCustomized;
    }

    public final int component20() {
        return this.desktopLyricsColor;
    }

    public final boolean component21() {
        return this.lockScreenLyrics;
    }

    public final int component22() {
        return this.lockScreenStyle;
    }

    public final PlayerStyle component23() {
        return this.playerStyle;
    }

    public final ThemeMode component24() {
        return this.themeMode;
    }

    public final int component25() {
        return this.accentIndex;
    }

    public final UiPreset component26() {
        return this.uiPreset;
    }

    public final boolean component27() {
        return this.uiCustomized;
    }

    public final UiLayout component28() {
        return this.ui;
    }

    public final AppIconPack component29() {
        return this.appIcon;
    }

    public final boolean component3() {
        return this.lowDataMode;
    }

    public final boolean component30() {
        return this.eqEnabled;
    }

    public final String component31() {
        return this.eqPreset;
    }

    public final List<Float> component32() {
        return this.eqGains;
    }

    public final float component33() {
        return this.eqPreamp;
    }

    public final int component34() {
        return this.cacheLimitMb;
    }

    public final String component35() {
        return this.nickname;
    }

    public final String component36() {
        return this.signature;
    }

    public final String component37() {
        return this.avatarPath;
    }

    public final int component38() {
        return this.bannerIndex;
    }

    public final String component39() {
        return this.searchSource;
    }

    public final boolean component4() {
        return this.fadeInOut;
    }

    public final List<String> component40() {
        return this.searchHistory;
    }

    public final List<String> component41() {
        return this.disabledSources;
    }

    public final List<PlayerShortcut> component42() {
        return this.playerShortcuts;
    }

    public final boolean component5() {
        return this.pauseOnUnplug;
    }

    public final int component6() {
        return this.skipIntroSec;
    }

    public final boolean component7() {
        return this.autoNextOnError;
    }

    public final boolean component8() {
        return this.keepAliveEnabled;
    }

    public final boolean component9() {
        return this.rememberSpeed;
    }

    public final AppSettings copy(Quality quality, boolean z4, boolean z5, boolean z6, boolean z7, int i5, boolean z8, boolean z9, boolean z10, float f5, RepeatMode repeatMode, Quality quality2, boolean z11, boolean z12, boolean z13, int i6, boolean z14, boolean z15, int i7, int i8, boolean z16, int i9, PlayerStyle playerStyle, ThemeMode themeMode, int i10, UiPreset uiPreset, boolean z17, UiLayout uiLayout, AppIconPack appIconPack, boolean z18, String str, List<Float> list, float f6, int i11, String str2, String str3, String str4, int i12, String str5, List<String> list2, List<String> list3, List<? extends PlayerShortcut> list4) {
        l.f(quality, "playQuality");
        l.f(repeatMode, "repeatMode");
        l.f(quality2, "downloadQuality");
        l.f(playerStyle, "playerStyle");
        l.f(themeMode, "themeMode");
        l.f(uiPreset, "uiPreset");
        l.f(uiLayout, "ui");
        l.f(appIconPack, "appIcon");
        l.f(str, "eqPreset");
        l.f(list, "eqGains");
        l.f(str2, "nickname");
        l.f(str3, "signature");
        l.f(str5, "searchSource");
        l.f(list2, "searchHistory");
        l.f(list3, "disabledSources");
        l.f(list4, "playerShortcuts");
        return new AppSettings(quality, z4, z5, z6, z7, i5, z8, z9, z10, f5, repeatMode, quality2, z11, z12, z13, i6, z14, z15, i7, i8, z16, i9, playerStyle, themeMode, i10, uiPreset, z17, uiLayout, appIconPack, z18, str, list, f6, i11, str2, str3, str4, i12, str5, list2, list3, list4);
    }

    public final List<Source> enabledSearchSources() {
        InterfaceC1591a entries = Source.getEntries();
        ArrayList arrayList = new ArrayList();
        for (Object obj : entries) {
            Source source = (Source) obj;
            if (source.getSearchable() && isSourceEnabled(source)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            InterfaceC1591a entries2 = Source.getEntries();
            arrayList = new ArrayList();
            for (Object obj2 : entries2) {
                if (((Source) obj2).getSearchable()) {
                    arrayList.add(obj2);
                }
            }
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppSettings)) {
            return false;
        }
        AppSettings appSettings = (AppSettings) obj;
        return this.playQuality == appSettings.playQuality && this.playQualityCustomized == appSettings.playQualityCustomized && this.lowDataMode == appSettings.lowDataMode && this.fadeInOut == appSettings.fadeInOut && this.pauseOnUnplug == appSettings.pauseOnUnplug && this.skipIntroSec == appSettings.skipIntroSec && this.autoNextOnError == appSettings.autoNextOnError && this.keepAliveEnabled == appSettings.keepAliveEnabled && this.rememberSpeed == appSettings.rememberSpeed && Float.compare(this.speed, appSettings.speed) == 0 && this.repeatMode == appSettings.repeatMode && this.downloadQuality == appSettings.downloadQuality && this.askQualityOnDownload == appSettings.askQualityOnDownload && this.downloadLyric == appSettings.downloadLyric && this.showTranslation == appSettings.showTranslation && this.lyricFontSp == appSettings.lyricFontSp && this.desktopLyrics == appSettings.desktopLyrics && this.desktopLyricsLocked == appSettings.desktopLyricsLocked && this.desktopLyricsY == appSettings.desktopLyricsY && this.desktopLyricsColor == appSettings.desktopLyricsColor && this.lockScreenLyrics == appSettings.lockScreenLyrics && this.lockScreenStyle == appSettings.lockScreenStyle && this.playerStyle == appSettings.playerStyle && this.themeMode == appSettings.themeMode && this.accentIndex == appSettings.accentIndex && this.uiPreset == appSettings.uiPreset && this.uiCustomized == appSettings.uiCustomized && l.a(this.ui, appSettings.ui) && this.appIcon == appSettings.appIcon && this.eqEnabled == appSettings.eqEnabled && l.a(this.eqPreset, appSettings.eqPreset) && l.a(this.eqGains, appSettings.eqGains) && Float.compare(this.eqPreamp, appSettings.eqPreamp) == 0 && this.cacheLimitMb == appSettings.cacheLimitMb && l.a(this.nickname, appSettings.nickname) && l.a(this.signature, appSettings.signature) && l.a(this.avatarPath, appSettings.avatarPath) && this.bannerIndex == appSettings.bannerIndex && l.a(this.searchSource, appSettings.searchSource) && l.a(this.searchHistory, appSettings.searchHistory) && l.a(this.disabledSources, appSettings.disabledSources) && l.a(this.playerShortcuts, appSettings.playerShortcuts);
    }

    public final int getAccentIndex() {
        return this.accentIndex;
    }

    public final AppIconPack getAppIcon() {
        return this.appIcon;
    }

    public final boolean getAskQualityOnDownload() {
        return this.askQualityOnDownload;
    }

    public final boolean getAutoNextOnError() {
        return this.autoNextOnError;
    }

    public final String getAvatarPath() {
        return this.avatarPath;
    }

    public final int getBannerIndex() {
        return this.bannerIndex;
    }

    public final int getCacheLimitMb() {
        return this.cacheLimitMb;
    }

    public final boolean getDesktopLyrics() {
        return this.desktopLyrics;
    }

    public final int getDesktopLyricsColor() {
        return this.desktopLyricsColor;
    }

    public final boolean getDesktopLyricsLocked() {
        return this.desktopLyricsLocked;
    }

    public final int getDesktopLyricsY() {
        return this.desktopLyricsY;
    }

    public final List<String> getDisabledSources() {
        return this.disabledSources;
    }

    public final boolean getDownloadLyric() {
        return this.downloadLyric;
    }

    public final Quality getDownloadQuality() {
        return this.downloadQuality;
    }

    public final boolean getEqEnabled() {
        return this.eqEnabled;
    }

    public final List<Float> getEqGains() {
        return this.eqGains;
    }

    public final float getEqPreamp() {
        return this.eqPreamp;
    }

    public final String getEqPreset() {
        return this.eqPreset;
    }

    public final boolean getFadeInOut() {
        return this.fadeInOut;
    }

    public final boolean getKeepAliveEnabled() {
        return this.keepAliveEnabled;
    }

    public final boolean getLockScreenLyrics() {
        return this.lockScreenLyrics;
    }

    public final int getLockScreenStyle() {
        return this.lockScreenStyle;
    }

    public final boolean getLowDataMode() {
        return this.lowDataMode;
    }

    public final int getLyricFontSp() {
        return this.lyricFontSp;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final boolean getPauseOnUnplug() {
        return this.pauseOnUnplug;
    }

    public final Quality getPlayQuality() {
        return this.playQuality;
    }

    public final boolean getPlayQualityCustomized() {
        return this.playQualityCustomized;
    }

    public final List<PlayerShortcut> getPlayerShortcuts() {
        return this.playerShortcuts;
    }

    public final PlayerStyle getPlayerStyle() {
        return this.playerStyle;
    }

    public final boolean getRememberSpeed() {
        return this.rememberSpeed;
    }

    public final RepeatMode getRepeatMode() {
        return this.repeatMode;
    }

    public final List<String> getSearchHistory() {
        return this.searchHistory;
    }

    public final String getSearchSource() {
        return this.searchSource;
    }

    public final boolean getShowTranslation() {
        return this.showTranslation;
    }

    public final String getSignature() {
        return this.signature;
    }

    public final int getSkipIntroSec() {
        return this.skipIntroSec;
    }

    public final float getSpeed() {
        return this.speed;
    }

    public final ThemeMode getThemeMode() {
        return this.themeMode;
    }

    public final UiLayout getUi() {
        return this.ui;
    }

    public final boolean getUiCustomized() {
        return this.uiCustomized;
    }

    public final UiPreset getUiPreset() {
        return this.uiPreset;
    }

    public int hashCode() {
        int a5 = s.a(s.a(AbstractC1254i.a(this.cacheLimitMb, AbstractC0703a.a(this.eqPreamp, AbstractC0703a.c(s.a(AbstractC0703a.d((this.appIcon.hashCode() + ((this.ui.hashCode() + AbstractC0703a.d((this.uiPreset.hashCode() + AbstractC1254i.a(this.accentIndex, (this.themeMode.hashCode() + ((this.playerStyle.hashCode() + AbstractC1254i.a(this.lockScreenStyle, AbstractC0703a.d(AbstractC1254i.a(this.desktopLyricsColor, AbstractC1254i.a(this.desktopLyricsY, AbstractC0703a.d(AbstractC0703a.d(AbstractC1254i.a(this.lyricFontSp, AbstractC0703a.d(AbstractC0703a.d(AbstractC0703a.d((this.downloadQuality.hashCode() + ((this.repeatMode.hashCode() + AbstractC0703a.a(this.speed, AbstractC0703a.d(AbstractC0703a.d(AbstractC0703a.d(AbstractC1254i.a(this.skipIntroSec, AbstractC0703a.d(AbstractC0703a.d(AbstractC0703a.d(AbstractC0703a.d(this.playQuality.hashCode() * 31, 31, this.playQualityCustomized), 31, this.lowDataMode), 31, this.fadeInOut), 31, this.pauseOnUnplug), 31), 31, this.autoNextOnError), 31, this.keepAliveEnabled), 31, this.rememberSpeed), 31)) * 31)) * 31, 31, this.askQualityOnDownload), 31, this.downloadLyric), 31, this.showTranslation), 31), 31, this.desktopLyrics), 31, this.desktopLyricsLocked), 31), 31), 31, this.lockScreenLyrics), 31)) * 31)) * 31, 31)) * 31, 31, this.uiCustomized)) * 31)) * 31, 31, this.eqEnabled), 31, this.eqPreset), 31, this.eqGains), 31), 31), 31, this.nickname), 31, this.signature);
        String str = this.avatarPath;
        return this.playerShortcuts.hashCode() + AbstractC0703a.c(AbstractC0703a.c(s.a(AbstractC1254i.a(this.bannerIndex, (a5 + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.searchSource), 31, this.searchHistory), 31, this.disabledSources);
    }

    public final boolean isSourceEnabled(Source source) {
        l.f(source, "source");
        return !this.disabledSources.contains(source.name());
    }

    public String toString() {
        return "AppSettings(playQuality=" + this.playQuality + ", playQualityCustomized=" + this.playQualityCustomized + ", lowDataMode=" + this.lowDataMode + ", fadeInOut=" + this.fadeInOut + ", pauseOnUnplug=" + this.pauseOnUnplug + ", skipIntroSec=" + this.skipIntroSec + ", autoNextOnError=" + this.autoNextOnError + ", keepAliveEnabled=" + this.keepAliveEnabled + ", rememberSpeed=" + this.rememberSpeed + ", speed=" + this.speed + ", repeatMode=" + this.repeatMode + ", downloadQuality=" + this.downloadQuality + ", askQualityOnDownload=" + this.askQualityOnDownload + ", downloadLyric=" + this.downloadLyric + ", showTranslation=" + this.showTranslation + ", lyricFontSp=" + this.lyricFontSp + ", desktopLyrics=" + this.desktopLyrics + ", desktopLyricsLocked=" + this.desktopLyricsLocked + ", desktopLyricsY=" + this.desktopLyricsY + ", desktopLyricsColor=" + this.desktopLyricsColor + ", lockScreenLyrics=" + this.lockScreenLyrics + ", lockScreenStyle=" + this.lockScreenStyle + ", playerStyle=" + this.playerStyle + ", themeMode=" + this.themeMode + ", accentIndex=" + this.accentIndex + ", uiPreset=" + this.uiPreset + ", uiCustomized=" + this.uiCustomized + ", ui=" + this.ui + ", appIcon=" + this.appIcon + ", eqEnabled=" + this.eqEnabled + ", eqPreset=" + this.eqPreset + ", eqGains=" + this.eqGains + ", eqPreamp=" + this.eqPreamp + ", cacheLimitMb=" + this.cacheLimitMb + ", nickname=" + this.nickname + ", signature=" + this.signature + ", avatarPath=" + this.avatarPath + ", bannerIndex=" + this.bannerIndex + ", searchSource=" + this.searchSource + ", searchHistory=" + this.searchHistory + ", disabledSources=" + this.disabledSources + ", playerShortcuts=" + this.playerShortcuts + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List<java.lang.Float>] */
    /* JADX WARN: Type inference failed for: r1v38, types: [java.util.ArrayList] */
    public /* synthetic */ AppSettings(int i5, int i6, Quality quality, boolean z4, boolean z5, boolean z6, boolean z7, int i7, boolean z8, boolean z9, boolean z10, float f5, RepeatMode repeatMode, Quality quality2, boolean z11, boolean z12, boolean z13, int i8, boolean z14, boolean z15, int i9, int i10, boolean z16, int i11, PlayerStyle playerStyle, ThemeMode themeMode, int i12, UiPreset uiPreset, boolean z17, UiLayout uiLayout, AppIconPack appIconPack, boolean z18, String str, List list, float f6, int i13, String str2, String str3, String str4, int i14, String str5, List list2, List list3, List list4, b0 b0Var) {
        ?? r12;
        this.playQuality = (i5 & 1) == 0 ? Quality.HIRES : quality;
        if ((i5 & 2) == 0) {
            this.playQualityCustomized = false;
        } else {
            this.playQualityCustomized = z4;
        }
        if ((i5 & 4) == 0) {
            this.lowDataMode = false;
        } else {
            this.lowDataMode = z5;
        }
        if ((i5 & 8) == 0) {
            this.fadeInOut = true;
        } else {
            this.fadeInOut = z6;
        }
        if ((i5 & 16) == 0) {
            this.pauseOnUnplug = true;
        } else {
            this.pauseOnUnplug = z7;
        }
        if ((i5 & 32) == 0) {
            this.skipIntroSec = 0;
        } else {
            this.skipIntroSec = i7;
        }
        if ((i5 & 64) == 0) {
            this.autoNextOnError = true;
        } else {
            this.autoNextOnError = z8;
        }
        if ((i5 & 128) == 0) {
            this.keepAliveEnabled = true;
        } else {
            this.keepAliveEnabled = z9;
        }
        if ((i5 & 256) == 0) {
            this.rememberSpeed = false;
        } else {
            this.rememberSpeed = z10;
        }
        this.speed = (i5 & 512) == 0 ? 1.0f : f5;
        this.repeatMode = (i5 & 1024) == 0 ? RepeatMode.LIST : repeatMode;
        this.downloadQuality = (i5 & 2048) == 0 ? Quality.EXHIGH : quality2;
        if ((i5 & 4096) == 0) {
            this.askQualityOnDownload = true;
        } else {
            this.askQualityOnDownload = z11;
        }
        if ((i5 & 8192) == 0) {
            this.downloadLyric = true;
        } else {
            this.downloadLyric = z12;
        }
        if ((i5 & 16384) == 0) {
            this.showTranslation = true;
        } else {
            this.showTranslation = z13;
        }
        this.lyricFontSp = (32768 & i5) == 0 ? 17 : i8;
        if ((65536 & i5) == 0) {
            this.desktopLyrics = false;
        } else {
            this.desktopLyrics = z14;
        }
        if ((131072 & i5) == 0) {
            this.desktopLyricsLocked = false;
        } else {
            this.desktopLyricsLocked = z15;
        }
        this.desktopLyricsY = (262144 & i5) == 0 ? 300 : i9;
        if ((524288 & i5) == 0) {
            this.desktopLyricsColor = 0;
        } else {
            this.desktopLyricsColor = i10;
        }
        if ((1048576 & i5) == 0) {
            this.lockScreenLyrics = true;
        } else {
            this.lockScreenLyrics = z16;
        }
        this.lockScreenStyle = (2097152 & i5) == 0 ? -1 : i11;
        this.playerStyle = (4194304 & i5) == 0 ? PlayerStyle.CARD : playerStyle;
        this.themeMode = (8388608 & i5) == 0 ? ThemeMode.LIGHT : themeMode;
        this.accentIndex = (16777216 & i5) == 0 ? 3 : i12;
        this.uiPreset = (33554432 & i5) == 0 ? UiPreset.NEON : uiPreset;
        if ((67108864 & i5) == 0) {
            this.uiCustomized = false;
        } else {
            this.uiCustomized = z17;
        }
        this.ui = (134217728 & i5) == 0 ? UiPreset.NEON.getSpec() : uiLayout;
        this.appIcon = (268435456 & i5) == 0 ? AppIconPack.NEON : appIconPack;
        if ((536870912 & i5) == 0) {
            this.eqEnabled = false;
        } else {
            this.eqEnabled = z18;
        }
        this.eqPreset = (1073741824 & i5) == 0 ? "flat" : str;
        if ((i5 & Integer.MIN_VALUE) == 0) {
            r12 = new ArrayList(10);
            for (int i15 = 0; i15 < 10; i15++) {
                r12.add(Float.valueOf(0.0f));
            }
        } else {
            r12 = list;
        }
        this.eqGains = r12;
        if ((i6 & 1) == 0) {
            this.eqPreamp = 0.0f;
        } else {
            this.eqPreamp = f6;
        }
        this.cacheLimitMb = (i6 & 2) == 0 ? 1024 : i13;
        this.nickname = (i6 & 4) == 0 ? "琉璃听众" : str2;
        this.signature = (i6 & 8) == 0 ? "把喜欢的歌，都藏进琉璃里。" : str3;
        this.avatarPath = (i6 & 16) == 0 ? null : str4;
        this.bannerIndex = (i6 & 32) == 0 ? 4 : i14;
        this.searchSource = (i6 & 64) == 0 ? "ALL" : str5;
        int i16 = i6 & 128;
        C1314v c1314v = C1314v.f13647n;
        if (i16 == 0) {
            this.searchHistory = c1314v;
        } else {
            this.searchHistory = list2;
        }
        if ((i6 & 256) == 0) {
            this.disabledSources = c1314v;
        } else {
            this.disabledSources = list3;
        }
        this.playerShortcuts = (i6 & 512) == 0 ? SettingsRepoKt.getDefaultPlayerShortcuts() : list4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AppSettings(Quality quality, boolean z4, boolean z5, boolean z6, boolean z7, int i5, boolean z8, boolean z9, boolean z10, float f5, RepeatMode repeatMode, Quality quality2, boolean z11, boolean z12, boolean z13, int i6, boolean z14, boolean z15, int i7, int i8, boolean z16, int i9, PlayerStyle playerStyle, ThemeMode themeMode, int i10, UiPreset uiPreset, boolean z17, UiLayout uiLayout, AppIconPack appIconPack, boolean z18, String str, List<Float> list, float f6, int i11, String str2, String str3, String str4, int i12, String str5, List<String> list2, List<String> list3, List<? extends PlayerShortcut> list4) {
        l.f(quality, "playQuality");
        l.f(repeatMode, "repeatMode");
        l.f(quality2, "downloadQuality");
        l.f(playerStyle, "playerStyle");
        l.f(themeMode, "themeMode");
        l.f(uiPreset, "uiPreset");
        l.f(uiLayout, "ui");
        l.f(appIconPack, "appIcon");
        l.f(str, "eqPreset");
        l.f(list, "eqGains");
        l.f(str2, "nickname");
        l.f(str3, "signature");
        l.f(str5, "searchSource");
        l.f(list2, "searchHistory");
        l.f(list3, "disabledSources");
        l.f(list4, "playerShortcuts");
        this.playQuality = quality;
        this.playQualityCustomized = z4;
        this.lowDataMode = z5;
        this.fadeInOut = z6;
        this.pauseOnUnplug = z7;
        this.skipIntroSec = i5;
        this.autoNextOnError = z8;
        this.keepAliveEnabled = z9;
        this.rememberSpeed = z10;
        this.speed = f5;
        this.repeatMode = repeatMode;
        this.downloadQuality = quality2;
        this.askQualityOnDownload = z11;
        this.downloadLyric = z12;
        this.showTranslation = z13;
        this.lyricFontSp = i6;
        this.desktopLyrics = z14;
        this.desktopLyricsLocked = z15;
        this.desktopLyricsY = i7;
        this.desktopLyricsColor = i8;
        this.lockScreenLyrics = z16;
        this.lockScreenStyle = i9;
        this.playerStyle = playerStyle;
        this.themeMode = themeMode;
        this.accentIndex = i10;
        this.uiPreset = uiPreset;
        this.uiCustomized = z17;
        this.ui = uiLayout;
        this.appIcon = appIconPack;
        this.eqEnabled = z18;
        this.eqPreset = str;
        this.eqGains = list;
        this.eqPreamp = f6;
        this.cacheLimitMb = i11;
        this.nickname = str2;
        this.signature = str3;
        this.avatarPath = str4;
        this.bannerIndex = i12;
        this.searchSource = str5;
        this.searchHistory = list2;
        this.disabledSources = list3;
        this.playerShortcuts = list4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ AppSettings(com.liuli.music.data.Quality r42, boolean r43, boolean r44, boolean r45, boolean r46, int r47, boolean r48, boolean r49, boolean r50, float r51, com.liuli.music.data.RepeatMode r52, com.liuli.music.data.Quality r53, boolean r54, boolean r55, boolean r56, int r57, boolean r58, boolean r59, int r60, int r61, boolean r62, int r63, com.liuli.music.data.PlayerStyle r64, com.liuli.music.data.ThemeMode r65, int r66, com.liuli.music.data.UiPreset r67, boolean r68, com.liuli.music.data.UiLayout r69, com.liuli.music.data.AppIconPack r70, boolean r71, java.lang.String r72, java.util.List r73, float r74, int r75, java.lang.String r76, java.lang.String r77, java.lang.String r78, int r79, java.lang.String r80, java.util.List r81, java.util.List r82, java.util.List r83, int r84, int r85, C3.g r86) {
        /*
            Method dump skipped, instructions count: 535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.AppSettings.<init>(com.liuli.music.data.Quality, boolean, boolean, boolean, boolean, int, boolean, boolean, boolean, float, com.liuli.music.data.RepeatMode, com.liuli.music.data.Quality, boolean, boolean, boolean, int, boolean, boolean, int, int, boolean, int, com.liuli.music.data.PlayerStyle, com.liuli.music.data.ThemeMode, int, com.liuli.music.data.UiPreset, boolean, com.liuli.music.data.UiLayout, com.liuli.music.data.AppIconPack, boolean, java.lang.String, java.util.List, float, int, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.util.List, java.util.List, java.util.List, int, int, C3.g):void");
    }
}
