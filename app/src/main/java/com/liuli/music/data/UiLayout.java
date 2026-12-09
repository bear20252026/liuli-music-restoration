/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】服务端下发的界面布局配置模型
 * 【原始类名】com.liuli.music.data.UiLayout
 */
package com.liuli.music.data;

import C3.l;
import a4.C0483c;
import a4.b0;
import f1.AbstractC0703a;
import java.util.List;
import p.AbstractC1254i;

@W3.e
/* loaded from: classes.dex */
public final class UiLayout {
    private final boolean aurora;
    private final float backdropDim;
    private final int bannerCornerDp;
    private final float bannerRatio;
    private final BaseStyle baseStyle;
    private final boolean bearTheme;
    private final int blurRadiusDp;
    private final float borderAlpha;
    private final int bottomBarCornerDp;
    private final int bottomBarHeightDp;
    private final boolean catTheme;
    private final int cornerDp;
    private final float glassStrength;
    private final int gridColumns;
    private final int headerFontSp;
    private final List<HomeBlock> homeBlocks;
    private final int homePaddingDp;
    private final IconPack iconPack;
    private final int lyricLineSpacingSp;
    private final int lyricPaddingHorizontalDp;
    private final int miniCornerDp;
    private final int miniCoverSizeDp;
    private final int miniHeightDp;
    private final boolean miniRoundCover;
    private final MiniStyle miniStyle;
    private final NavStyle navStyle;
    private final float playerBackdropDim;
    private final int playerControlSizeDp;
    private final int playerLyricFontSp;
    private final int playlistCardCornerDp;
    private final float playlistCardRatio;
    private final int quickEntryWidthDp;
    private final boolean ragdollTheme;
    private final int rankCoverSizeDp;
    private final int searchBarHeightDp;
    private final int sectionFontSp;
    private final int seekBarHeightDp;
    private final boolean showBearEmpty;
    private final boolean showBearHero;
    private final boolean showGreeting;
    private final boolean showMiniProgress;
    private final boolean showMiniQuality;
    private final boolean showMiniQueue;
    private final boolean showPlayerQuality;
    private final boolean showSearchBar;
    private final boolean showTabLabels;
    private final int smallTagRadiusDp;
    private final int songCoverRadiusDp;
    private final boolean tabIconBg;
    private final int tabWidthDp;
    private final boolean whaleTheme;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final W3.a[] $childSerializers = {null, null, null, null, null, null, BaseStyle.Companion.serializer(), null, null, null, NavStyle.Companion.serializer(), null, null, null, null, null, MiniStyle.Companion.serializer(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new C0483c(HomeBlock.Companion.serializer()), null, null, null, null, null, null, null, null, null, null, null, null, null, IconPack.Companion.serializer()};

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public final W3.a serializer() {
            return UiLayout$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C3.g gVar) {
            this();
        }
    }

    public UiLayout() {
        this(0, 0.0f, 0.0f, 0, 0.0f, false, (BaseStyle) null, 0, 0, 0, (NavStyle) null, 0, 0, false, false, 0, (MiniStyle) null, 0, 0, false, 0, false, false, false, 0, 0, false, false, 0, 0.0f, 0, 0, 0, 0.0f, 0, 0, (List) null, 0, 0, 0, 0, false, 0, 0.0f, false, false, false, false, false, false, (IconPack) null, -1, 524287, (C3.g) null);
    }

    public static final /* synthetic */ void write$Self$app_release(UiLayout uiLayout, Z3.b bVar, Y3.g gVar) {
        W3.a[] aVarArr = $childSerializers;
        if (bVar.o(gVar) || uiLayout.cornerDp != 20) {
            ((J2.a) bVar).W(0, uiLayout.cornerDp, gVar);
        }
        if (bVar.o(gVar) || Float.compare(uiLayout.glassStrength, 1.0f) != 0) {
            ((J2.a) bVar).U(gVar, 1, uiLayout.glassStrength);
        }
        if (bVar.o(gVar) || Float.compare(uiLayout.borderAlpha, 1.0f) != 0) {
            ((J2.a) bVar).U(gVar, 2, uiLayout.borderAlpha);
        }
        if (bVar.o(gVar) || uiLayout.blurRadiusDp != 60) {
            ((J2.a) bVar).W(3, uiLayout.blurRadiusDp, gVar);
        }
        if (bVar.o(gVar) || Float.compare(uiLayout.backdropDim, 1.0f) != 0) {
            ((J2.a) bVar).U(gVar, 4, uiLayout.backdropDim);
        }
        if (bVar.o(gVar) || !uiLayout.aurora) {
            ((J2.a) bVar).S(gVar, 5, uiLayout.aurora);
        }
        if (bVar.o(gVar) || uiLayout.baseStyle != BaseStyle.DEFAULT) {
            ((J2.a) bVar).Y(gVar, 6, aVarArr[6], uiLayout.baseStyle);
        }
        if (bVar.o(gVar) || uiLayout.sectionFontSp != 18) {
            ((J2.a) bVar).W(7, uiLayout.sectionFontSp, gVar);
        }
        if (bVar.o(gVar) || uiLayout.smallTagRadiusDp != 4) {
            ((J2.a) bVar).W(8, uiLayout.smallTagRadiusDp, gVar);
        }
        if (bVar.o(gVar) || uiLayout.songCoverRadiusDp != 10) {
            ((J2.a) bVar).W(9, uiLayout.songCoverRadiusDp, gVar);
        }
        if (bVar.o(gVar) || uiLayout.navStyle != NavStyle.GLASS) {
            ((J2.a) bVar).Y(gVar, 10, aVarArr[10], uiLayout.navStyle);
        }
        if (bVar.o(gVar) || uiLayout.bottomBarHeightDp != 64) {
            ((J2.a) bVar).W(11, uiLayout.bottomBarHeightDp, gVar);
        }
        if (bVar.o(gVar) || uiLayout.bottomBarCornerDp != 22) {
            ((J2.a) bVar).W(12, uiLayout.bottomBarCornerDp, gVar);
        }
        if (bVar.o(gVar) || !uiLayout.showTabLabels) {
            ((J2.a) bVar).S(gVar, 13, uiLayout.showTabLabels);
        }
        if (bVar.o(gVar) || !uiLayout.tabIconBg) {
            ((J2.a) bVar).S(gVar, 14, uiLayout.tabIconBg);
        }
        if (bVar.o(gVar) || uiLayout.tabWidthDp != 80) {
            ((J2.a) bVar).W(15, uiLayout.tabWidthDp, gVar);
        }
        if (bVar.o(gVar) || uiLayout.miniStyle != MiniStyle.ROUND) {
            ((J2.a) bVar).Y(gVar, 16, aVarArr[16], uiLayout.miniStyle);
        }
        if (bVar.o(gVar) || uiLayout.miniHeightDp != 60) {
            ((J2.a) bVar).W(17, uiLayout.miniHeightDp, gVar);
        }
        if (bVar.o(gVar) || uiLayout.miniCornerDp != 30) {
            ((J2.a) bVar).W(18, uiLayout.miniCornerDp, gVar);
        }
        if (bVar.o(gVar) || !uiLayout.miniRoundCover) {
            ((J2.a) bVar).S(gVar, 19, uiLayout.miniRoundCover);
        }
        if (bVar.o(gVar) || uiLayout.miniCoverSizeDp != 44) {
            ((J2.a) bVar).W(20, uiLayout.miniCoverSizeDp, gVar);
        }
        if (bVar.o(gVar) || !uiLayout.showMiniQuality) {
            ((J2.a) bVar).S(gVar, 21, uiLayout.showMiniQuality);
        }
        if (bVar.o(gVar) || !uiLayout.showMiniProgress) {
            ((J2.a) bVar).S(gVar, 22, uiLayout.showMiniProgress);
        }
        if (bVar.o(gVar) || !uiLayout.showMiniQueue) {
            ((J2.a) bVar).S(gVar, 23, uiLayout.showMiniQueue);
        }
        if (bVar.o(gVar) || uiLayout.homePaddingDp != 16) {
            ((J2.a) bVar).W(24, uiLayout.homePaddingDp, gVar);
        }
        if (bVar.o(gVar) || uiLayout.headerFontSp != 22) {
            ((J2.a) bVar).W(25, uiLayout.headerFontSp, gVar);
        }
        if (bVar.o(gVar) || !uiLayout.showGreeting) {
            ((J2.a) bVar).S(gVar, 26, uiLayout.showGreeting);
        }
        if (bVar.o(gVar) || !uiLayout.showSearchBar) {
            ((J2.a) bVar).S(gVar, 27, uiLayout.showSearchBar);
        }
        if (bVar.o(gVar) || uiLayout.searchBarHeightDp != 44) {
            ((J2.a) bVar).W(28, uiLayout.searchBarHeightDp, gVar);
        }
        if (bVar.o(gVar) || Float.compare(uiLayout.bannerRatio, 2.57f) != 0) {
            ((J2.a) bVar).U(gVar, 29, uiLayout.bannerRatio);
        }
        if (bVar.o(gVar) || uiLayout.bannerCornerDp != 18) {
            ((J2.a) bVar).W(30, uiLayout.bannerCornerDp, gVar);
        }
        if (bVar.o(gVar) || uiLayout.quickEntryWidthDp != 66) {
            ((J2.a) bVar).W(31, uiLayout.quickEntryWidthDp, gVar);
        }
        if (bVar.o(gVar) || uiLayout.gridColumns != 3) {
            ((J2.a) bVar).W(32, uiLayout.gridColumns, gVar);
        }
        if (bVar.o(gVar) || Float.compare(uiLayout.playlistCardRatio, 1.0f) != 0) {
            ((J2.a) bVar).U(gVar, 33, uiLayout.playlistCardRatio);
        }
        if (bVar.o(gVar) || uiLayout.playlistCardCornerDp != 14) {
            ((J2.a) bVar).W(34, uiLayout.playlistCardCornerDp, gVar);
        }
        if (bVar.o(gVar) || uiLayout.rankCoverSizeDp != 64) {
            ((J2.a) bVar).W(35, uiLayout.rankCoverSizeDp, gVar);
        }
        if (bVar.o(gVar) || !l.a(uiLayout.homeBlocks, AppearanceKt.getDefaultHomeBlocks())) {
            ((J2.a) bVar).Y(gVar, 36, aVarArr[36], uiLayout.homeBlocks);
        }
        if (bVar.o(gVar) || uiLayout.playerControlSizeDp != 70) {
            ((J2.a) bVar).W(37, uiLayout.playerControlSizeDp, gVar);
        }
        if (bVar.o(gVar) || uiLayout.playerLyricFontSp != 17) {
            ((J2.a) bVar).W(38, uiLayout.playerLyricFontSp, gVar);
        }
        if (bVar.o(gVar) || uiLayout.lyricLineSpacingSp != 8) {
            ((J2.a) bVar).W(39, uiLayout.lyricLineSpacingSp, gVar);
        }
        if (bVar.o(gVar) || uiLayout.lyricPaddingHorizontalDp != 30) {
            ((J2.a) bVar).W(40, uiLayout.lyricPaddingHorizontalDp, gVar);
        }
        if (bVar.o(gVar) || !uiLayout.showPlayerQuality) {
            ((J2.a) bVar).S(gVar, 41, uiLayout.showPlayerQuality);
        }
        if (bVar.o(gVar) || uiLayout.seekBarHeightDp != 4) {
            ((J2.a) bVar).W(42, uiLayout.seekBarHeightDp, gVar);
        }
        if (bVar.o(gVar) || Float.compare(uiLayout.playerBackdropDim, 0.85f) != 0) {
            ((J2.a) bVar).U(gVar, 43, uiLayout.playerBackdropDim);
        }
        if (bVar.o(gVar) || uiLayout.bearTheme) {
            ((J2.a) bVar).S(gVar, 44, uiLayout.bearTheme);
        }
        if (bVar.o(gVar) || uiLayout.catTheme) {
            ((J2.a) bVar).S(gVar, 45, uiLayout.catTheme);
        }
        if (bVar.o(gVar) || uiLayout.whaleTheme) {
            ((J2.a) bVar).S(gVar, 46, uiLayout.whaleTheme);
        }
        if (bVar.o(gVar) || uiLayout.ragdollTheme) {
            ((J2.a) bVar).S(gVar, 47, uiLayout.ragdollTheme);
        }
        if (bVar.o(gVar) || !uiLayout.showBearHero) {
            ((J2.a) bVar).S(gVar, 48, uiLayout.showBearHero);
        }
        if (bVar.o(gVar) || !uiLayout.showBearEmpty) {
            ((J2.a) bVar).S(gVar, 49, uiLayout.showBearEmpty);
        }
        if (!bVar.o(gVar) && uiLayout.iconPack == IconPack.GLASS) {
            return;
        }
        ((J2.a) bVar).Y(gVar, 50, aVarArr[50], uiLayout.iconPack);
    }

    public final int component1() {
        return this.cornerDp;
    }

    public final int component10() {
        return this.songCoverRadiusDp;
    }

    public final NavStyle component11() {
        return this.navStyle;
    }

    public final int component12() {
        return this.bottomBarHeightDp;
    }

    public final int component13() {
        return this.bottomBarCornerDp;
    }

    public final boolean component14() {
        return this.showTabLabels;
    }

    public final boolean component15() {
        return this.tabIconBg;
    }

    public final int component16() {
        return this.tabWidthDp;
    }

    public final MiniStyle component17() {
        return this.miniStyle;
    }

    public final int component18() {
        return this.miniHeightDp;
    }

    public final int component19() {
        return this.miniCornerDp;
    }

    public final float component2() {
        return this.glassStrength;
    }

    public final boolean component20() {
        return this.miniRoundCover;
    }

    public final int component21() {
        return this.miniCoverSizeDp;
    }

    public final boolean component22() {
        return this.showMiniQuality;
    }

    public final boolean component23() {
        return this.showMiniProgress;
    }

    public final boolean component24() {
        return this.showMiniQueue;
    }

    public final int component25() {
        return this.homePaddingDp;
    }

    public final int component26() {
        return this.headerFontSp;
    }

    public final boolean component27() {
        return this.showGreeting;
    }

    public final boolean component28() {
        return this.showSearchBar;
    }

    public final int component29() {
        return this.searchBarHeightDp;
    }

    public final float component3() {
        return this.borderAlpha;
    }

    public final float component30() {
        return this.bannerRatio;
    }

    public final int component31() {
        return this.bannerCornerDp;
    }

    public final int component32() {
        return this.quickEntryWidthDp;
    }

    public final int component33() {
        return this.gridColumns;
    }

    public final float component34() {
        return this.playlistCardRatio;
    }

    public final int component35() {
        return this.playlistCardCornerDp;
    }

    public final int component36() {
        return this.rankCoverSizeDp;
    }

    public final List<HomeBlock> component37() {
        return this.homeBlocks;
    }

    public final int component38() {
        return this.playerControlSizeDp;
    }

    public final int component39() {
        return this.playerLyricFontSp;
    }

    public final int component4() {
        return this.blurRadiusDp;
    }

    public final int component40() {
        return this.lyricLineSpacingSp;
    }

    public final int component41() {
        return this.lyricPaddingHorizontalDp;
    }

    public final boolean component42() {
        return this.showPlayerQuality;
    }

    public final int component43() {
        return this.seekBarHeightDp;
    }

    public final float component44() {
        return this.playerBackdropDim;
    }

    public final boolean component45() {
        return this.bearTheme;
    }

    public final boolean component46() {
        return this.catTheme;
    }

    public final boolean component47() {
        return this.whaleTheme;
    }

    public final boolean component48() {
        return this.ragdollTheme;
    }

    public final boolean component49() {
        return this.showBearHero;
    }

    public final float component5() {
        return this.backdropDim;
    }

    public final boolean component50() {
        return this.showBearEmpty;
    }

    public final IconPack component51() {
        return this.iconPack;
    }

    public final boolean component6() {
        return this.aurora;
    }

    public final BaseStyle component7() {
        return this.baseStyle;
    }

    public final int component8() {
        return this.sectionFontSp;
    }

    public final int component9() {
        return this.smallTagRadiusDp;
    }

    public final UiLayout copy(int i5, float f5, float f6, int i6, float f7, boolean z4, BaseStyle baseStyle, int i7, int i8, int i9, NavStyle navStyle, int i10, int i11, boolean z5, boolean z6, int i12, MiniStyle miniStyle, int i13, int i14, boolean z7, int i15, boolean z8, boolean z9, boolean z10, int i16, int i17, boolean z11, boolean z12, int i18, float f8, int i19, int i20, int i21, float f9, int i22, int i23, List<? extends HomeBlock> list, int i24, int i25, int i26, int i27, boolean z13, int i28, float f10, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, IconPack iconPack) {
        l.f(baseStyle, "baseStyle");
        l.f(navStyle, "navStyle");
        l.f(miniStyle, "miniStyle");
        l.f(list, "homeBlocks");
        l.f(iconPack, "iconPack");
        return new UiLayout(i5, f5, f6, i6, f7, z4, baseStyle, i7, i8, i9, navStyle, i10, i11, z5, z6, i12, miniStyle, i13, i14, z7, i15, z8, z9, z10, i16, i17, z11, z12, i18, f8, i19, i20, i21, f9, i22, i23, list, i24, i25, i26, i27, z13, i28, f10, z14, z15, z16, z17, z18, z19, iconPack);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UiLayout)) {
            return false;
        }
        UiLayout uiLayout = (UiLayout) obj;
        return this.cornerDp == uiLayout.cornerDp && Float.compare(this.glassStrength, uiLayout.glassStrength) == 0 && Float.compare(this.borderAlpha, uiLayout.borderAlpha) == 0 && this.blurRadiusDp == uiLayout.blurRadiusDp && Float.compare(this.backdropDim, uiLayout.backdropDim) == 0 && this.aurora == uiLayout.aurora && this.baseStyle == uiLayout.baseStyle && this.sectionFontSp == uiLayout.sectionFontSp && this.smallTagRadiusDp == uiLayout.smallTagRadiusDp && this.songCoverRadiusDp == uiLayout.songCoverRadiusDp && this.navStyle == uiLayout.navStyle && this.bottomBarHeightDp == uiLayout.bottomBarHeightDp && this.bottomBarCornerDp == uiLayout.bottomBarCornerDp && this.showTabLabels == uiLayout.showTabLabels && this.tabIconBg == uiLayout.tabIconBg && this.tabWidthDp == uiLayout.tabWidthDp && this.miniStyle == uiLayout.miniStyle && this.miniHeightDp == uiLayout.miniHeightDp && this.miniCornerDp == uiLayout.miniCornerDp && this.miniRoundCover == uiLayout.miniRoundCover && this.miniCoverSizeDp == uiLayout.miniCoverSizeDp && this.showMiniQuality == uiLayout.showMiniQuality && this.showMiniProgress == uiLayout.showMiniProgress && this.showMiniQueue == uiLayout.showMiniQueue && this.homePaddingDp == uiLayout.homePaddingDp && this.headerFontSp == uiLayout.headerFontSp && this.showGreeting == uiLayout.showGreeting && this.showSearchBar == uiLayout.showSearchBar && this.searchBarHeightDp == uiLayout.searchBarHeightDp && Float.compare(this.bannerRatio, uiLayout.bannerRatio) == 0 && this.bannerCornerDp == uiLayout.bannerCornerDp && this.quickEntryWidthDp == uiLayout.quickEntryWidthDp && this.gridColumns == uiLayout.gridColumns && Float.compare(this.playlistCardRatio, uiLayout.playlistCardRatio) == 0 && this.playlistCardCornerDp == uiLayout.playlistCardCornerDp && this.rankCoverSizeDp == uiLayout.rankCoverSizeDp && l.a(this.homeBlocks, uiLayout.homeBlocks) && this.playerControlSizeDp == uiLayout.playerControlSizeDp && this.playerLyricFontSp == uiLayout.playerLyricFontSp && this.lyricLineSpacingSp == uiLayout.lyricLineSpacingSp && this.lyricPaddingHorizontalDp == uiLayout.lyricPaddingHorizontalDp && this.showPlayerQuality == uiLayout.showPlayerQuality && this.seekBarHeightDp == uiLayout.seekBarHeightDp && Float.compare(this.playerBackdropDim, uiLayout.playerBackdropDim) == 0 && this.bearTheme == uiLayout.bearTheme && this.catTheme == uiLayout.catTheme && this.whaleTheme == uiLayout.whaleTheme && this.ragdollTheme == uiLayout.ragdollTheme && this.showBearHero == uiLayout.showBearHero && this.showBearEmpty == uiLayout.showBearEmpty && this.iconPack == uiLayout.iconPack;
    }

    public final boolean getAurora() {
        return this.aurora;
    }

    public final float getBackdropDim() {
        return this.backdropDim;
    }

    public final int getBannerCornerDp() {
        return this.bannerCornerDp;
    }

    public final float getBannerRatio() {
        return this.bannerRatio;
    }

    public final BaseStyle getBaseStyle() {
        return this.baseStyle;
    }

    public final boolean getBearTheme() {
        return this.bearTheme;
    }

    public final int getBlurRadiusDp() {
        return this.blurRadiusDp;
    }

    public final float getBorderAlpha() {
        return this.borderAlpha;
    }

    public final int getBottomBarCornerDp() {
        return this.bottomBarCornerDp;
    }

    public final int getBottomBarHeightDp() {
        return this.bottomBarHeightDp;
    }

    public final boolean getCatTheme() {
        return this.catTheme;
    }

    public final int getCornerDp() {
        return this.cornerDp;
    }

    public final float getGlassStrength() {
        return this.glassStrength;
    }

    public final int getGridColumns() {
        return this.gridColumns;
    }

    public final int getHeaderFontSp() {
        return this.headerFontSp;
    }

    public final List<HomeBlock> getHomeBlocks() {
        return this.homeBlocks;
    }

    public final int getHomePaddingDp() {
        return this.homePaddingDp;
    }

    public final IconPack getIconPack() {
        return this.iconPack;
    }

    public final int getLyricLineSpacingSp() {
        return this.lyricLineSpacingSp;
    }

    public final int getLyricPaddingHorizontalDp() {
        return this.lyricPaddingHorizontalDp;
    }

    public final int getMiniCornerDp() {
        return this.miniCornerDp;
    }

    public final int getMiniCoverSizeDp() {
        return this.miniCoverSizeDp;
    }

    public final int getMiniHeightDp() {
        return this.miniHeightDp;
    }

    public final boolean getMiniRoundCover() {
        return this.miniRoundCover;
    }

    public final MiniStyle getMiniStyle() {
        return this.miniStyle;
    }

    public final NavStyle getNavStyle() {
        return this.navStyle;
    }

    public final float getPlayerBackdropDim() {
        return this.playerBackdropDim;
    }

    public final int getPlayerControlSizeDp() {
        return this.playerControlSizeDp;
    }

    public final int getPlayerLyricFontSp() {
        return this.playerLyricFontSp;
    }

    public final int getPlaylistCardCornerDp() {
        return this.playlistCardCornerDp;
    }

    public final float getPlaylistCardRatio() {
        return this.playlistCardRatio;
    }

    public final int getQuickEntryWidthDp() {
        return this.quickEntryWidthDp;
    }

    public final boolean getRagdollTheme() {
        return this.ragdollTheme;
    }

    public final int getRankCoverSizeDp() {
        return this.rankCoverSizeDp;
    }

    public final int getSearchBarHeightDp() {
        return this.searchBarHeightDp;
    }

    public final int getSectionFontSp() {
        return this.sectionFontSp;
    }

    public final int getSeekBarHeightDp() {
        return this.seekBarHeightDp;
    }

    public final boolean getShowBearEmpty() {
        return this.showBearEmpty;
    }

    public final boolean getShowBearHero() {
        return this.showBearHero;
    }

    public final boolean getShowGreeting() {
        return this.showGreeting;
    }

    public final boolean getShowMiniProgress() {
        return this.showMiniProgress;
    }

    public final boolean getShowMiniQuality() {
        return this.showMiniQuality;
    }

    public final boolean getShowMiniQueue() {
        return this.showMiniQueue;
    }

    public final boolean getShowPlayerQuality() {
        return this.showPlayerQuality;
    }

    public final boolean getShowSearchBar() {
        return this.showSearchBar;
    }

    public final boolean getShowTabLabels() {
        return this.showTabLabels;
    }

    public final int getSmallTagRadiusDp() {
        return this.smallTagRadiusDp;
    }

    public final int getSongCoverRadiusDp() {
        return this.songCoverRadiusDp;
    }

    public final boolean getTabIconBg() {
        return this.tabIconBg;
    }

    public final int getTabWidthDp() {
        return this.tabWidthDp;
    }

    public final boolean getWhaleTheme() {
        return this.whaleTheme;
    }

    public int hashCode() {
        return this.iconPack.hashCode() + AbstractC0703a.d(AbstractC0703a.d(AbstractC0703a.d(AbstractC0703a.d(AbstractC0703a.d(AbstractC0703a.d(AbstractC0703a.a(this.playerBackdropDim, AbstractC1254i.a(this.seekBarHeightDp, AbstractC0703a.d(AbstractC1254i.a(this.lyricPaddingHorizontalDp, AbstractC1254i.a(this.lyricLineSpacingSp, AbstractC1254i.a(this.playerLyricFontSp, AbstractC1254i.a(this.playerControlSizeDp, AbstractC0703a.c(AbstractC1254i.a(this.rankCoverSizeDp, AbstractC1254i.a(this.playlistCardCornerDp, AbstractC0703a.a(this.playlistCardRatio, AbstractC1254i.a(this.gridColumns, AbstractC1254i.a(this.quickEntryWidthDp, AbstractC1254i.a(this.bannerCornerDp, AbstractC0703a.a(this.bannerRatio, AbstractC1254i.a(this.searchBarHeightDp, AbstractC0703a.d(AbstractC0703a.d(AbstractC1254i.a(this.headerFontSp, AbstractC1254i.a(this.homePaddingDp, AbstractC0703a.d(AbstractC0703a.d(AbstractC0703a.d(AbstractC1254i.a(this.miniCoverSizeDp, AbstractC0703a.d(AbstractC1254i.a(this.miniCornerDp, AbstractC1254i.a(this.miniHeightDp, (this.miniStyle.hashCode() + AbstractC1254i.a(this.tabWidthDp, AbstractC0703a.d(AbstractC0703a.d(AbstractC1254i.a(this.bottomBarCornerDp, AbstractC1254i.a(this.bottomBarHeightDp, (this.navStyle.hashCode() + AbstractC1254i.a(this.songCoverRadiusDp, AbstractC1254i.a(this.smallTagRadiusDp, AbstractC1254i.a(this.sectionFontSp, (this.baseStyle.hashCode() + AbstractC0703a.d(AbstractC0703a.a(this.backdropDim, AbstractC1254i.a(this.blurRadiusDp, AbstractC0703a.a(this.borderAlpha, AbstractC0703a.a(this.glassStrength, Integer.hashCode(this.cornerDp) * 31, 31), 31), 31), 31), 31, this.aurora)) * 31, 31), 31), 31)) * 31, 31), 31), 31, this.showTabLabels), 31, this.tabIconBg), 31)) * 31, 31), 31), 31, this.miniRoundCover), 31), 31, this.showMiniQuality), 31, this.showMiniProgress), 31, this.showMiniQueue), 31), 31), 31, this.showGreeting), 31, this.showSearchBar), 31), 31), 31), 31), 31), 31), 31), 31), 31, this.homeBlocks), 31), 31), 31), 31), 31, this.showPlayerQuality), 31), 31), 31, this.bearTheme), 31, this.catTheme), 31, this.whaleTheme), 31, this.ragdollTheme), 31, this.showBearHero), 31, this.showBearEmpty);
    }

    public String toString() {
        return "UiLayout(cornerDp=" + this.cornerDp + ", glassStrength=" + this.glassStrength + ", borderAlpha=" + this.borderAlpha + ", blurRadiusDp=" + this.blurRadiusDp + ", backdropDim=" + this.backdropDim + ", aurora=" + this.aurora + ", baseStyle=" + this.baseStyle + ", sectionFontSp=" + this.sectionFontSp + ", smallTagRadiusDp=" + this.smallTagRadiusDp + ", songCoverRadiusDp=" + this.songCoverRadiusDp + ", navStyle=" + this.navStyle + ", bottomBarHeightDp=" + this.bottomBarHeightDp + ", bottomBarCornerDp=" + this.bottomBarCornerDp + ", showTabLabels=" + this.showTabLabels + ", tabIconBg=" + this.tabIconBg + ", tabWidthDp=" + this.tabWidthDp + ", miniStyle=" + this.miniStyle + ", miniHeightDp=" + this.miniHeightDp + ", miniCornerDp=" + this.miniCornerDp + ", miniRoundCover=" + this.miniRoundCover + ", miniCoverSizeDp=" + this.miniCoverSizeDp + ", showMiniQuality=" + this.showMiniQuality + ", showMiniProgress=" + this.showMiniProgress + ", showMiniQueue=" + this.showMiniQueue + ", homePaddingDp=" + this.homePaddingDp + ", headerFontSp=" + this.headerFontSp + ", showGreeting=" + this.showGreeting + ", showSearchBar=" + this.showSearchBar + ", searchBarHeightDp=" + this.searchBarHeightDp + ", bannerRatio=" + this.bannerRatio + ", bannerCornerDp=" + this.bannerCornerDp + ", quickEntryWidthDp=" + this.quickEntryWidthDp + ", gridColumns=" + this.gridColumns + ", playlistCardRatio=" + this.playlistCardRatio + ", playlistCardCornerDp=" + this.playlistCardCornerDp + ", rankCoverSizeDp=" + this.rankCoverSizeDp + ", homeBlocks=" + this.homeBlocks + ", playerControlSizeDp=" + this.playerControlSizeDp + ", playerLyricFontSp=" + this.playerLyricFontSp + ", lyricLineSpacingSp=" + this.lyricLineSpacingSp + ", lyricPaddingHorizontalDp=" + this.lyricPaddingHorizontalDp + ", showPlayerQuality=" + this.showPlayerQuality + ", seekBarHeightDp=" + this.seekBarHeightDp + ", playerBackdropDim=" + this.playerBackdropDim + ", bearTheme=" + this.bearTheme + ", catTheme=" + this.catTheme + ", whaleTheme=" + this.whaleTheme + ", ragdollTheme=" + this.ragdollTheme + ", showBearHero=" + this.showBearHero + ", showBearEmpty=" + this.showBearEmpty + ", iconPack=" + this.iconPack + ")";
    }

    public /* synthetic */ UiLayout(int i5, int i6, int i7, float f5, float f6, int i8, float f7, boolean z4, BaseStyle baseStyle, int i9, int i10, int i11, NavStyle navStyle, int i12, int i13, boolean z5, boolean z6, int i14, MiniStyle miniStyle, int i15, int i16, boolean z7, int i17, boolean z8, boolean z9, boolean z10, int i18, int i19, boolean z11, boolean z12, int i20, float f8, int i21, int i22, int i23, float f9, int i24, int i25, List list, int i26, int i27, int i28, int i29, boolean z13, int i30, float f10, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, IconPack iconPack, b0 b0Var) {
        this.cornerDp = (i5 & 1) == 0 ? 20 : i7;
        if ((i5 & 2) == 0) {
            this.glassStrength = 1.0f;
        } else {
            this.glassStrength = f5;
        }
        if ((i5 & 4) == 0) {
            this.borderAlpha = 1.0f;
        } else {
            this.borderAlpha = f6;
        }
        if ((i5 & 8) == 0) {
            this.blurRadiusDp = 60;
        } else {
            this.blurRadiusDp = i8;
        }
        if ((i5 & 16) == 0) {
            this.backdropDim = 1.0f;
        } else {
            this.backdropDim = f7;
        }
        if ((i5 & 32) == 0) {
            this.aurora = true;
        } else {
            this.aurora = z4;
        }
        this.baseStyle = (i5 & 64) == 0 ? BaseStyle.DEFAULT : baseStyle;
        if ((i5 & 128) == 0) {
            this.sectionFontSp = 18;
        } else {
            this.sectionFontSp = i9;
        }
        if ((i5 & 256) == 0) {
            this.smallTagRadiusDp = 4;
        } else {
            this.smallTagRadiusDp = i10;
        }
        this.songCoverRadiusDp = (i5 & 512) == 0 ? 10 : i11;
        this.navStyle = (i5 & 1024) == 0 ? NavStyle.GLASS : navStyle;
        if ((i5 & 2048) == 0) {
            this.bottomBarHeightDp = 64;
        } else {
            this.bottomBarHeightDp = i12;
        }
        if ((i5 & 4096) == 0) {
            this.bottomBarCornerDp = 22;
        } else {
            this.bottomBarCornerDp = i13;
        }
        if ((i5 & 8192) == 0) {
            this.showTabLabels = true;
        } else {
            this.showTabLabels = z5;
        }
        if ((i5 & 16384) == 0) {
            this.tabIconBg = true;
        } else {
            this.tabIconBg = z6;
        }
        this.tabWidthDp = (i5 & 32768) == 0 ? 80 : i14;
        this.miniStyle = (i5 & 65536) == 0 ? MiniStyle.ROUND : miniStyle;
        this.miniHeightDp = (131072 & i5) != 0 ? i15 : 60;
        this.miniCornerDp = (262144 & i5) == 0 ? 30 : i16;
        if ((524288 & i5) == 0) {
            this.miniRoundCover = true;
        } else {
            this.miniRoundCover = z7;
        }
        this.miniCoverSizeDp = (1048576 & i5) == 0 ? 44 : i17;
        if ((2097152 & i5) == 0) {
            this.showMiniQuality = true;
        } else {
            this.showMiniQuality = z8;
        }
        if ((4194304 & i5) == 0) {
            this.showMiniProgress = true;
        } else {
            this.showMiniProgress = z9;
        }
        if ((8388608 & i5) == 0) {
            this.showMiniQueue = true;
        } else {
            this.showMiniQueue = z10;
        }
        this.homePaddingDp = (16777216 & i5) == 0 ? 16 : i18;
        if ((33554432 & i5) == 0) {
            this.headerFontSp = 22;
        } else {
            this.headerFontSp = i19;
        }
        if ((67108864 & i5) == 0) {
            this.showGreeting = true;
        } else {
            this.showGreeting = z11;
        }
        if ((134217728 & i5) == 0) {
            this.showSearchBar = true;
        } else {
            this.showSearchBar = z12;
        }
        this.searchBarHeightDp = (268435456 & i5) == 0 ? 44 : i20;
        this.bannerRatio = (536870912 & i5) == 0 ? 2.57f : f8;
        if ((1073741824 & i5) == 0) {
            this.bannerCornerDp = 18;
        } else {
            this.bannerCornerDp = i21;
        }
        this.quickEntryWidthDp = (i5 & Integer.MIN_VALUE) == 0 ? 66 : i22;
        this.gridColumns = (i6 & 1) == 0 ? 3 : i23;
        if ((i6 & 2) == 0) {
            this.playlistCardRatio = 1.0f;
        } else {
            this.playlistCardRatio = f9;
        }
        this.playlistCardCornerDp = (i6 & 4) == 0 ? 14 : i24;
        if ((i6 & 8) == 0) {
            this.rankCoverSizeDp = 64;
        } else {
            this.rankCoverSizeDp = i25;
        }
        this.homeBlocks = (i6 & 16) == 0 ? AppearanceKt.getDefaultHomeBlocks() : list;
        this.playerControlSizeDp = (i6 & 32) == 0 ? 70 : i26;
        this.playerLyricFontSp = (i6 & 64) == 0 ? 17 : i27;
        this.lyricLineSpacingSp = (i6 & 128) == 0 ? 8 : i28;
        this.lyricPaddingHorizontalDp = (i6 & 256) == 0 ? 30 : i29;
        if ((i6 & 512) == 0) {
            this.showPlayerQuality = true;
        } else {
            this.showPlayerQuality = z13;
        }
        if ((i6 & 1024) == 0) {
            this.seekBarHeightDp = 4;
        } else {
            this.seekBarHeightDp = i30;
        }
        this.playerBackdropDim = (i6 & 2048) == 0 ? 0.85f : f10;
        if ((i6 & 4096) == 0) {
            this.bearTheme = false;
        } else {
            this.bearTheme = z14;
        }
        if ((i6 & 8192) == 0) {
            this.catTheme = false;
        } else {
            this.catTheme = z15;
        }
        if ((i6 & 16384) == 0) {
            this.whaleTheme = false;
        } else {
            this.whaleTheme = z16;
        }
        if ((i6 & 32768) == 0) {
            this.ragdollTheme = false;
        } else {
            this.ragdollTheme = z17;
        }
        if ((i6 & 65536) == 0) {
            this.showBearHero = true;
        } else {
            this.showBearHero = z18;
        }
        if ((131072 & i6) == 0) {
            this.showBearEmpty = true;
        } else {
            this.showBearEmpty = z19;
        }
        this.iconPack = (262144 & i6) == 0 ? IconPack.GLASS : iconPack;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UiLayout(int i5, float f5, float f6, int i6, float f7, boolean z4, BaseStyle baseStyle, int i7, int i8, int i9, NavStyle navStyle, int i10, int i11, boolean z5, boolean z6, int i12, MiniStyle miniStyle, int i13, int i14, boolean z7, int i15, boolean z8, boolean z9, boolean z10, int i16, int i17, boolean z11, boolean z12, int i18, float f8, int i19, int i20, int i21, float f9, int i22, int i23, List<? extends HomeBlock> list, int i24, int i25, int i26, int i27, boolean z13, int i28, float f10, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, IconPack iconPack) {
        l.f(baseStyle, "baseStyle");
        l.f(navStyle, "navStyle");
        l.f(miniStyle, "miniStyle");
        l.f(list, "homeBlocks");
        l.f(iconPack, "iconPack");
        this.cornerDp = i5;
        this.glassStrength = f5;
        this.borderAlpha = f6;
        this.blurRadiusDp = i6;
        this.backdropDim = f7;
        this.aurora = z4;
        this.baseStyle = baseStyle;
        this.sectionFontSp = i7;
        this.smallTagRadiusDp = i8;
        this.songCoverRadiusDp = i9;
        this.navStyle = navStyle;
        this.bottomBarHeightDp = i10;
        this.bottomBarCornerDp = i11;
        this.showTabLabels = z5;
        this.tabIconBg = z6;
        this.tabWidthDp = i12;
        this.miniStyle = miniStyle;
        this.miniHeightDp = i13;
        this.miniCornerDp = i14;
        this.miniRoundCover = z7;
        this.miniCoverSizeDp = i15;
        this.showMiniQuality = z8;
        this.showMiniProgress = z9;
        this.showMiniQueue = z10;
        this.homePaddingDp = i16;
        this.headerFontSp = i17;
        this.showGreeting = z11;
        this.showSearchBar = z12;
        this.searchBarHeightDp = i18;
        this.bannerRatio = f8;
        this.bannerCornerDp = i19;
        this.quickEntryWidthDp = i20;
        this.gridColumns = i21;
        this.playlistCardRatio = f9;
        this.playlistCardCornerDp = i22;
        this.rankCoverSizeDp = i23;
        this.homeBlocks = list;
        this.playerControlSizeDp = i24;
        this.playerLyricFontSp = i25;
        this.lyricLineSpacingSp = i26;
        this.lyricPaddingHorizontalDp = i27;
        this.showPlayerQuality = z13;
        this.seekBarHeightDp = i28;
        this.playerBackdropDim = f10;
        this.bearTheme = z14;
        this.catTheme = z15;
        this.whaleTheme = z16;
        this.ragdollTheme = z17;
        this.showBearHero = z18;
        this.showBearEmpty = z19;
        this.iconPack = iconPack;
    }

    public /* synthetic */ UiLayout(int i5, float f5, float f6, int i6, float f7, boolean z4, BaseStyle baseStyle, int i7, int i8, int i9, NavStyle navStyle, int i10, int i11, boolean z5, boolean z6, int i12, MiniStyle miniStyle, int i13, int i14, boolean z7, int i15, boolean z8, boolean z9, boolean z10, int i16, int i17, boolean z11, boolean z12, int i18, float f8, int i19, int i20, int i21, float f9, int i22, int i23, List list, int i24, int i25, int i26, int i27, boolean z13, int i28, float f10, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, IconPack iconPack, int i29, int i30, C3.g gVar) {
        this((i29 & 1) != 0 ? 20 : i5, (i29 & 2) != 0 ? 1.0f : f5, (i29 & 4) != 0 ? 1.0f : f6, (i29 & 8) != 0 ? 60 : i6, (i29 & 16) != 0 ? 1.0f : f7, (i29 & 32) != 0 ? true : z4, (i29 & 64) != 0 ? BaseStyle.DEFAULT : baseStyle, (i29 & 128) != 0 ? 18 : i7, (i29 & 256) != 0 ? 4 : i8, (i29 & 512) != 0 ? 10 : i9, (i29 & 1024) != 0 ? NavStyle.GLASS : navStyle, (i29 & 2048) != 0 ? 64 : i10, (i29 & 4096) != 0 ? 22 : i11, (i29 & 8192) != 0 ? true : z5, (i29 & 16384) != 0 ? true : z6, (i29 & 32768) != 0 ? 80 : i12, (i29 & 65536) != 0 ? MiniStyle.ROUND : miniStyle, (i29 & 131072) != 0 ? 60 : i13, (i29 & 262144) != 0 ? 30 : i14, (i29 & 524288) != 0 ? true : z7, (i29 & 1048576) != 0 ? 44 : i15, (i29 & 2097152) != 0 ? true : z8, (i29 & 4194304) != 0 ? true : z9, (i29 & 8388608) != 0 ? true : z10, (i29 & 16777216) != 0 ? 16 : i16, (i29 & 33554432) == 0 ? i17 : 22, (i29 & 67108864) != 0 ? true : z11, (i29 & 134217728) != 0 ? true : z12, (i29 & 268435456) != 0 ? 44 : i18, (i29 & 536870912) != 0 ? 2.57f : f8, (i29 & 1073741824) != 0 ? 18 : i19, (i29 & Integer.MIN_VALUE) != 0 ? 66 : i20, (i30 & 1) != 0 ? 3 : i21, (i30 & 2) != 0 ? 1.0f : f9, (i30 & 4) != 0 ? 14 : i22, (i30 & 8) == 0 ? i23 : 64, (i30 & 16) != 0 ? AppearanceKt.getDefaultHomeBlocks() : list, (i30 & 32) != 0 ? 70 : i24, (i30 & 64) != 0 ? 17 : i25, (i30 & 128) != 0 ? 8 : i26, (i30 & 256) != 0 ? 30 : i27, (i30 & 512) != 0 ? true : z13, (i30 & 1024) != 0 ? 4 : i28, (i30 & 2048) != 0 ? 0.85f : f10, (i30 & 4096) != 0 ? false : z14, (i30 & 8192) != 0 ? false : z15, (i30 & 16384) != 0 ? false : z16, (i30 & 32768) == 0 ? z17 : false, (i30 & 65536) != 0 ? true : z18, (i30 & 131072) != 0 ? true : z19, (i30 & 262144) != 0 ? IconPack.GLASS : iconPack);
    }
}
