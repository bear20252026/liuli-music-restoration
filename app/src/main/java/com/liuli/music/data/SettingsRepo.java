/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.SettingsRepo
 */
package com.liuli.music.data;

import C3.l;
import K3.o;
import L2.D;
import Q3.AbstractC0448i;
import Q3.B;
import Q3.Q;
import Q3.T;
import Q3.z;
import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.List;
import o3.m;
import p3.AbstractC1306n;

/* loaded from: classes.dex */
public final class SettingsRepo {
    public static final int $stable = 8;
    private final z _state;
    private final SharedPreferences prefs;
    private final Q state;

    public SettingsRepo(Context context) {
        l.f(context, "context");
        this.prefs = context.getSharedPreferences("settings", 0);
        T b5 = AbstractC0448i.b(load());
        this._state = b5;
        this.state = new B(b5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppSettings addSearchHistory$lambda$3(String str, AppSettings appSettings) {
        AppSettings copy;
        l.f(appSettings, "s");
        List G4 = e4.l.G(str);
        List<String> searchHistory = appSettings.getSearchHistory();
        ArrayList arrayList = new ArrayList();
        for (Object obj : searchHistory) {
            if (!l.a((String) obj, str)) {
                arrayList.add(obj);
            }
        }
        copy = appSettings.copy((r60 & 1) != 0 ? appSettings.playQuality : null, (r60 & 2) != 0 ? appSettings.playQualityCustomized : false, (r60 & 4) != 0 ? appSettings.lowDataMode : false, (r60 & 8) != 0 ? appSettings.fadeInOut : false, (r60 & 16) != 0 ? appSettings.pauseOnUnplug : false, (r60 & 32) != 0 ? appSettings.skipIntroSec : 0, (r60 & 64) != 0 ? appSettings.autoNextOnError : false, (r60 & 128) != 0 ? appSettings.keepAliveEnabled : false, (r60 & 256) != 0 ? appSettings.rememberSpeed : false, (r60 & 512) != 0 ? appSettings.speed : 0.0f, (r60 & 1024) != 0 ? appSettings.repeatMode : null, (r60 & 2048) != 0 ? appSettings.downloadQuality : null, (r60 & 4096) != 0 ? appSettings.askQualityOnDownload : false, (r60 & 8192) != 0 ? appSettings.downloadLyric : false, (r60 & 16384) != 0 ? appSettings.showTranslation : false, (r60 & 32768) != 0 ? appSettings.lyricFontSp : 0, (r60 & 65536) != 0 ? appSettings.desktopLyrics : false, (r60 & 131072) != 0 ? appSettings.desktopLyricsLocked : false, (r60 & 262144) != 0 ? appSettings.desktopLyricsY : 0, (r60 & 524288) != 0 ? appSettings.desktopLyricsColor : 0, (r60 & 1048576) != 0 ? appSettings.lockScreenLyrics : false, (r60 & 2097152) != 0 ? appSettings.lockScreenStyle : 0, (r60 & 4194304) != 0 ? appSettings.playerStyle : null, (r60 & 8388608) != 0 ? appSettings.themeMode : null, (r60 & 16777216) != 0 ? appSettings.accentIndex : 0, (r60 & 33554432) != 0 ? appSettings.uiPreset : null, (r60 & 67108864) != 0 ? appSettings.uiCustomized : false, (r60 & 134217728) != 0 ? appSettings.ui : null, (r60 & 268435456) != 0 ? appSettings.appIcon : null, (r60 & 536870912) != 0 ? appSettings.eqEnabled : false, (r60 & 1073741824) != 0 ? appSettings.eqPreset : null, (r60 & Integer.MIN_VALUE) != 0 ? appSettings.eqGains : null, (r61 & 1) != 0 ? appSettings.eqPreamp : 0.0f, (r61 & 2) != 0 ? appSettings.cacheLimitMb : 0, (r61 & 4) != 0 ? appSettings.nickname : null, (r61 & 8) != 0 ? appSettings.signature : null, (r61 & 16) != 0 ? appSettings.avatarPath : null, (r61 & 32) != 0 ? appSettings.bannerIndex : 0, (r61 & 64) != 0 ? appSettings.searchSource : null, (r61 & 128) != 0 ? appSettings.searchHistory : AbstractC1306n.B0(AbstractC1306n.x0(G4, arrayList), 15), (r61 & 256) != 0 ? appSettings.disabledSources : null, (r61 & 512) != 0 ? appSettings.playerShortcuts : null);
        return copy;
    }

    private final AppSettings load() {
        Object J4;
        AppSettings copy;
        String string = this.prefs.getString("json", null);
        if (string == null) {
            return new AppSettings((Quality) null, false, false, false, false, 0, false, false, false, 0.0f, (RepeatMode) null, (Quality) null, false, false, false, 0, false, false, 0, 0, false, 0, (PlayerStyle) null, (ThemeMode) null, 0, (UiPreset) null, false, (UiLayout) null, (AppIconPack) null, false, (String) null, (List) null, 0.0f, 0, (String) null, (String) null, (String) null, 0, (String) null, (List) null, (List) null, (List) null, -1, 1023, (C3.g) null);
        }
        try {
            J4 = (AppSettings) JsonKt.getAppJson().a(string, AppSettings.Companion.serializer());
        } catch (Throwable th) {
            J4 = e3.d.J(th);
        }
        if (m.a(J4) == null) {
            AppSettings appSettings = (AppSettings) J4;
            if (!appSettings.getPlayQualityCustomized()) {
                Quality playQuality = appSettings.getPlayQuality();
                Quality quality = Quality.HIRES;
                if (playQuality != quality) {
                    appSettings = appSettings.copy((r60 & 1) != 0 ? appSettings.playQuality : quality, (r60 & 2) != 0 ? appSettings.playQualityCustomized : false, (r60 & 4) != 0 ? appSettings.lowDataMode : false, (r60 & 8) != 0 ? appSettings.fadeInOut : false, (r60 & 16) != 0 ? appSettings.pauseOnUnplug : false, (r60 & 32) != 0 ? appSettings.skipIntroSec : 0, (r60 & 64) != 0 ? appSettings.autoNextOnError : false, (r60 & 128) != 0 ? appSettings.keepAliveEnabled : false, (r60 & 256) != 0 ? appSettings.rememberSpeed : false, (r60 & 512) != 0 ? appSettings.speed : 0.0f, (r60 & 1024) != 0 ? appSettings.repeatMode : null, (r60 & 2048) != 0 ? appSettings.downloadQuality : null, (r60 & 4096) != 0 ? appSettings.askQualityOnDownload : false, (r60 & 8192) != 0 ? appSettings.downloadLyric : false, (r60 & 16384) != 0 ? appSettings.showTranslation : false, (r60 & 32768) != 0 ? appSettings.lyricFontSp : 0, (r60 & 65536) != 0 ? appSettings.desktopLyrics : false, (r60 & 131072) != 0 ? appSettings.desktopLyricsLocked : false, (r60 & 262144) != 0 ? appSettings.desktopLyricsY : 0, (r60 & 524288) != 0 ? appSettings.desktopLyricsColor : 0, (r60 & 1048576) != 0 ? appSettings.lockScreenLyrics : false, (r60 & 2097152) != 0 ? appSettings.lockScreenStyle : 0, (r60 & 4194304) != 0 ? appSettings.playerStyle : null, (r60 & 8388608) != 0 ? appSettings.themeMode : null, (r60 & 16777216) != 0 ? appSettings.accentIndex : 0, (r60 & 33554432) != 0 ? appSettings.uiPreset : null, (r60 & 67108864) != 0 ? appSettings.uiCustomized : false, (r60 & 134217728) != 0 ? appSettings.ui : null, (r60 & 268435456) != 0 ? appSettings.appIcon : null, (r60 & 536870912) != 0 ? appSettings.eqEnabled : false, (r60 & 1073741824) != 0 ? appSettings.eqPreset : null, (r60 & Integer.MIN_VALUE) != 0 ? appSettings.eqGains : null, (r61 & 1) != 0 ? appSettings.eqPreamp : 0.0f, (r61 & 2) != 0 ? appSettings.cacheLimitMb : 0, (r61 & 4) != 0 ? appSettings.nickname : null, (r61 & 8) != 0 ? appSettings.signature : null, (r61 & 16) != 0 ? appSettings.avatarPath : null, (r61 & 32) != 0 ? appSettings.bannerIndex : 0, (r61 & 64) != 0 ? appSettings.searchSource : null, (r61 & 128) != 0 ? appSettings.searchHistory : null, (r61 & 256) != 0 ? appSettings.disabledSources : null, (r61 & 512) != 0 ? appSettings.playerShortcuts : null);
                }
            }
            AppSettings appSettings2 = appSettings;
            if (o.l0(string, "uiPreset")) {
                return appSettings2;
            }
            copy = appSettings2.copy((r60 & 1) != 0 ? appSettings2.playQuality : null, (r60 & 2) != 0 ? appSettings2.playQualityCustomized : false, (r60 & 4) != 0 ? appSettings2.lowDataMode : false, (r60 & 8) != 0 ? appSettings2.fadeInOut : false, (r60 & 16) != 0 ? appSettings2.pauseOnUnplug : false, (r60 & 32) != 0 ? appSettings2.skipIntroSec : 0, (r60 & 64) != 0 ? appSettings2.autoNextOnError : false, (r60 & 128) != 0 ? appSettings2.keepAliveEnabled : false, (r60 & 256) != 0 ? appSettings2.rememberSpeed : false, (r60 & 512) != 0 ? appSettings2.speed : 0.0f, (r60 & 1024) != 0 ? appSettings2.repeatMode : null, (r60 & 2048) != 0 ? appSettings2.downloadQuality : null, (r60 & 4096) != 0 ? appSettings2.askQualityOnDownload : false, (r60 & 8192) != 0 ? appSettings2.downloadLyric : false, (r60 & 16384) != 0 ? appSettings2.showTranslation : false, (r60 & 32768) != 0 ? appSettings2.lyricFontSp : 0, (r60 & 65536) != 0 ? appSettings2.desktopLyrics : false, (r60 & 131072) != 0 ? appSettings2.desktopLyricsLocked : false, (r60 & 262144) != 0 ? appSettings2.desktopLyricsY : 0, (r60 & 524288) != 0 ? appSettings2.desktopLyricsColor : 0, (r60 & 1048576) != 0 ? appSettings2.lockScreenLyrics : false, (r60 & 2097152) != 0 ? appSettings2.lockScreenStyle : 0, (r60 & 4194304) != 0 ? appSettings2.playerStyle : null, (r60 & 8388608) != 0 ? appSettings2.themeMode : null, (r60 & 16777216) != 0 ? appSettings2.accentIndex : 0, (r60 & 33554432) != 0 ? appSettings2.uiPreset : null, (r60 & 67108864) != 0 ? appSettings2.uiCustomized : true, (r60 & 134217728) != 0 ? appSettings2.ui : null, (r60 & 268435456) != 0 ? appSettings2.appIcon : null, (r60 & 536870912) != 0 ? appSettings2.eqEnabled : false, (r60 & 1073741824) != 0 ? appSettings2.eqPreset : null, (r60 & Integer.MIN_VALUE) != 0 ? appSettings2.eqGains : null, (r61 & 1) != 0 ? appSettings2.eqPreamp : 0.0f, (r61 & 2) != 0 ? appSettings2.cacheLimitMb : 0, (r61 & 4) != 0 ? appSettings2.nickname : null, (r61 & 8) != 0 ? appSettings2.signature : null, (r61 & 16) != 0 ? appSettings2.avatarPath : null, (r61 & 32) != 0 ? appSettings2.bannerIndex : 0, (r61 & 64) != 0 ? appSettings2.searchSource : null, (r61 & 128) != 0 ? appSettings2.searchHistory : null, (r61 & 256) != 0 ? appSettings2.disabledSources : null, (r61 & 512) != 0 ? appSettings2.playerShortcuts : null);
            return copy;
        }
        return new AppSettings((Quality) null, false, false, false, false, 0, false, false, false, 0.0f, (RepeatMode) null, (Quality) null, false, false, false, 0, false, false, 0, 0, false, 0, (PlayerStyle) null, (ThemeMode) null, 0, (UiPreset) null, false, (UiLayout) null, (AppIconPack) null, false, (String) null, (List) null, 0.0f, 0, (String) null, (String) null, (String) null, 0, (String) null, (List) null, (List) null, (List) null, -1, 1023, (C3.g) null);
    }

    public final void addSearchHistory(String str) {
        l.f(str, "keyword");
        update(new D(str, 4));
    }

    public final Q getState() {
        return this.state;
    }

    public final AppSettings getValue() {
        return (AppSettings) ((T) this._state).getValue();
    }

    public final void update(B3.c cVar) {
        T t4;
        Object value;
        l.f(cVar, "block");
        z zVar = this._state;
        do {
            t4 = (T) zVar;
            value = t4.getValue();
        } while (!t4.k(value, cVar.invoke(value)));
        this.prefs.edit().putString("json", JsonKt.getAppJson().b(AppSettings.Companion.serializer(), ((T) this._state).getValue())).apply();
    }
}
