/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.UiLayout$$serializer
 */
package com.liuli.music.data;

import C3.l;
import a4.A;
import a4.C0486f;
import a4.C0505z;
import a4.F;
import a4.S;
import a4.U;
import a4.b0;
import java.util.List;
import o3.InterfaceC1228c;
import v.AbstractC1557c;

@InterfaceC1228c
/* loaded from: classes.dex */
public /* synthetic */ class UiLayout$$serializer implements A {
    public static final int $stable;
    public static final UiLayout$$serializer INSTANCE;
    private static final Y3.g descriptor;

    static {
        UiLayout$$serializer uiLayout$$serializer = new UiLayout$$serializer();
        INSTANCE = uiLayout$$serializer;
        $stable = 8;
        U u4 = new U("com.liuli.music.data.UiLayout", uiLayout$$serializer, 51);
        u4.m("cornerDp", true);
        u4.m("glassStrength", true);
        u4.m("borderAlpha", true);
        u4.m("blurRadiusDp", true);
        u4.m("backdropDim", true);
        u4.m("aurora", true);
        u4.m("baseStyle", true);
        u4.m("sectionFontSp", true);
        u4.m("smallTagRadiusDp", true);
        u4.m("songCoverRadiusDp", true);
        u4.m("navStyle", true);
        u4.m("bottomBarHeightDp", true);
        u4.m("bottomBarCornerDp", true);
        u4.m("showTabLabels", true);
        u4.m("tabIconBg", true);
        u4.m("tabWidthDp", true);
        u4.m("miniStyle", true);
        u4.m("miniHeightDp", true);
        u4.m("miniCornerDp", true);
        u4.m("miniRoundCover", true);
        u4.m("miniCoverSizeDp", true);
        u4.m("showMiniQuality", true);
        u4.m("showMiniProgress", true);
        u4.m("showMiniQueue", true);
        u4.m("homePaddingDp", true);
        u4.m("headerFontSp", true);
        u4.m("showGreeting", true);
        u4.m("showSearchBar", true);
        u4.m("searchBarHeightDp", true);
        u4.m("bannerRatio", true);
        u4.m("bannerCornerDp", true);
        u4.m("quickEntryWidthDp", true);
        u4.m("gridColumns", true);
        u4.m("playlistCardRatio", true);
        u4.m("playlistCardCornerDp", true);
        u4.m("rankCoverSizeDp", true);
        u4.m("homeBlocks", true);
        u4.m("playerControlSizeDp", true);
        u4.m("playerLyricFontSp", true);
        u4.m("lyricLineSpacingSp", true);
        u4.m("lyricPaddingHorizontalDp", true);
        u4.m("showPlayerQuality", true);
        u4.m("seekBarHeightDp", true);
        u4.m("playerBackdropDim", true);
        u4.m("bearTheme", true);
        u4.m("catTheme", true);
        u4.m("whaleTheme", true);
        u4.m("ragdollTheme", true);
        u4.m("showBearHero", true);
        u4.m("showBearEmpty", true);
        u4.m("iconPack", true);
        descriptor = u4;
    }

    private UiLayout$$serializer() {
    }

    @Override // a4.A
    public final W3.a[] childSerializers() {
        W3.a[] aVarArr;
        aVarArr = UiLayout.$childSerializers;
        W3.a aVar = aVarArr[6];
        W3.a aVar2 = aVarArr[10];
        W3.a aVar3 = aVarArr[16];
        W3.a aVar4 = aVarArr[36];
        W3.a aVar5 = aVarArr[50];
        F f5 = F.f8066a;
        C0505z c0505z = C0505z.f8183a;
        C0486f c0486f = C0486f.f8118a;
        return new W3.a[]{f5, c0505z, c0505z, f5, c0505z, c0486f, aVar, f5, f5, f5, aVar2, f5, f5, c0486f, c0486f, f5, aVar3, f5, f5, c0486f, f5, c0486f, c0486f, c0486f, f5, f5, c0486f, c0486f, f5, c0505z, f5, f5, f5, c0505z, f5, f5, aVar4, f5, f5, f5, f5, c0486f, f5, c0505z, c0486f, c0486f, c0486f, c0486f, c0486f, c0486f, aVar5};
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0082. Please report as an issue. */
    @Override // W3.a
    public final UiLayout deserialize(Z3.c cVar) {
        W3.a[] aVarArr;
        float f5;
        int i5;
        l.f(cVar, "decoder");
        Y3.g gVar = descriptor;
        Z3.a c5 = cVar.c(gVar);
        aVarArr = UiLayout.$childSerializers;
        BaseStyle baseStyle = null;
        IconPack iconPack = null;
        List list = null;
        MiniStyle miniStyle = null;
        float f6 = 0.0f;
        float f7 = 0.0f;
        float f8 = 0.0f;
        float f9 = 0.0f;
        float f10 = 0.0f;
        float f11 = 0.0f;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        boolean z4 = false;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        boolean z5 = true;
        int i13 = 0;
        int i14 = 0;
        boolean z6 = false;
        boolean z7 = false;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        boolean z8 = false;
        int i18 = 0;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        int i19 = 0;
        int i20 = 0;
        boolean z12 = false;
        boolean z13 = false;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        int i29 = 0;
        int i30 = 0;
        boolean z14 = false;
        int i31 = 0;
        boolean z15 = false;
        boolean z16 = false;
        boolean z17 = false;
        boolean z18 = false;
        boolean z19 = false;
        boolean z20 = false;
        NavStyle navStyle = null;
        while (z5) {
            boolean z21 = z4;
            int t4 = c5.t(gVar);
            switch (t4) {
                case -1:
                    f5 = f8;
                    z5 = false;
                    z4 = z21;
                    f8 = f5;
                case 0:
                    f5 = f8;
                    i8 = c5.q(gVar, 0);
                    i6 |= 1;
                    z4 = z21;
                    f8 = f5;
                case 1:
                    f5 = f8;
                    f6 = c5.g(gVar, 1);
                    i6 |= 2;
                    z4 = z21;
                    f8 = f5;
                case 2:
                    f5 = f8;
                    f7 = c5.g(gVar, 2);
                    i6 |= 4;
                    z4 = z21;
                    f8 = f5;
                case 3:
                    f5 = f8;
                    i9 = c5.q(gVar, 3);
                    i6 |= 8;
                    z4 = z21;
                    f8 = f5;
                case 4:
                    i6 |= 16;
                    f5 = c5.g(gVar, 4);
                    z4 = z21;
                    f8 = f5;
                case AbstractC1557c.f15657f /* 5 */:
                    f5 = f8;
                    i6 |= 32;
                    z21 = c5.z(gVar, 5);
                    z4 = z21;
                    f8 = f5;
                case AbstractC1557c.f15655d /* 6 */:
                    f5 = f8;
                    baseStyle = (BaseStyle) c5.r(gVar, 6, aVarArr[6], baseStyle);
                    i6 |= 64;
                    z4 = z21;
                    f8 = f5;
                case 7:
                    f5 = f8;
                    i10 = c5.q(gVar, 7);
                    i6 |= 128;
                    z4 = z21;
                    f8 = f5;
                case 8:
                    f5 = f8;
                    i11 = c5.q(gVar, 8);
                    i6 |= 256;
                    z4 = z21;
                    f8 = f5;
                case AbstractC1557c.f15654c /* 9 */:
                    f5 = f8;
                    i12 = c5.q(gVar, 9);
                    i6 |= 512;
                    z4 = z21;
                    f8 = f5;
                case AbstractC1557c.f15656e /* 10 */:
                    f5 = f8;
                    navStyle = (NavStyle) c5.r(gVar, 10, aVarArr[10], navStyle);
                    i6 |= 1024;
                    z4 = z21;
                    f8 = f5;
                case 11:
                    f5 = f8;
                    i13 = c5.q(gVar, 11);
                    i6 |= 2048;
                    z4 = z21;
                    f8 = f5;
                case 12:
                    f5 = f8;
                    i14 = c5.q(gVar, 12);
                    i6 |= 4096;
                    z4 = z21;
                    f8 = f5;
                case 13:
                    f5 = f8;
                    z6 = c5.z(gVar, 13);
                    i6 |= 8192;
                    z4 = z21;
                    f8 = f5;
                case 14:
                    f5 = f8;
                    z7 = c5.z(gVar, 14);
                    i6 |= 16384;
                    z4 = z21;
                    f8 = f5;
                case 15:
                    f5 = f8;
                    i15 = c5.q(gVar, 15);
                    i6 |= 32768;
                    z4 = z21;
                    f8 = f5;
                case 16:
                    f5 = f8;
                    miniStyle = (MiniStyle) c5.r(gVar, 16, aVarArr[16], miniStyle);
                    i6 |= 65536;
                    z4 = z21;
                    f8 = f5;
                case 17:
                    f5 = f8;
                    i16 = c5.q(gVar, 17);
                    i6 |= 131072;
                    z4 = z21;
                    f8 = f5;
                case 18:
                    f5 = f8;
                    i17 = c5.q(gVar, 18);
                    i6 |= 262144;
                    z4 = z21;
                    f8 = f5;
                case 19:
                    f5 = f8;
                    z8 = c5.z(gVar, 19);
                    i5 = 524288;
                    i6 |= i5;
                    z4 = z21;
                    f8 = f5;
                case 20:
                    f5 = f8;
                    i18 = c5.q(gVar, 20);
                    i5 = 1048576;
                    i6 |= i5;
                    z4 = z21;
                    f8 = f5;
                case 21:
                    f5 = f8;
                    z9 = c5.z(gVar, 21);
                    i5 = 2097152;
                    i6 |= i5;
                    z4 = z21;
                    f8 = f5;
                case 22:
                    f5 = f8;
                    z10 = c5.z(gVar, 22);
                    i5 = 4194304;
                    i6 |= i5;
                    z4 = z21;
                    f8 = f5;
                case 23:
                    f5 = f8;
                    z11 = c5.z(gVar, 23);
                    i5 = 8388608;
                    i6 |= i5;
                    z4 = z21;
                    f8 = f5;
                case 24:
                    f5 = f8;
                    i19 = c5.q(gVar, 24);
                    i5 = 16777216;
                    i6 |= i5;
                    z4 = z21;
                    f8 = f5;
                case 25:
                    f5 = f8;
                    i20 = c5.q(gVar, 25);
                    i5 = 33554432;
                    i6 |= i5;
                    z4 = z21;
                    f8 = f5;
                case 26:
                    f5 = f8;
                    z12 = c5.z(gVar, 26);
                    i5 = 67108864;
                    i6 |= i5;
                    z4 = z21;
                    f8 = f5;
                case 27:
                    f5 = f8;
                    z13 = c5.z(gVar, 27);
                    i5 = 134217728;
                    i6 |= i5;
                    z4 = z21;
                    f8 = f5;
                case 28:
                    f5 = f8;
                    i21 = c5.q(gVar, 28);
                    i5 = 268435456;
                    i6 |= i5;
                    z4 = z21;
                    f8 = f5;
                case 29:
                    f5 = f8;
                    i6 |= 536870912;
                    f9 = c5.g(gVar, 29);
                    z4 = z21;
                    f8 = f5;
                case RecommendEngine.TARGET /* 30 */:
                    f5 = f8;
                    i22 = c5.q(gVar, 30);
                    i5 = 1073741824;
                    i6 |= i5;
                    z4 = z21;
                    f8 = f5;
                case 31:
                    f5 = f8;
                    i23 = c5.q(gVar, 31);
                    i5 = Integer.MIN_VALUE;
                    i6 |= i5;
                    z4 = z21;
                    f8 = f5;
                case 32:
                    f5 = f8;
                    i24 = c5.q(gVar, 32);
                    i7 |= 1;
                    z4 = z21;
                    f8 = f5;
                case 33:
                    f5 = f8;
                    i7 |= 2;
                    f10 = c5.g(gVar, 33);
                    z4 = z21;
                    f8 = f5;
                case 34:
                    f5 = f8;
                    i25 = c5.q(gVar, 34);
                    i7 |= 4;
                    z4 = z21;
                    f8 = f5;
                case 35:
                    f5 = f8;
                    i26 = c5.q(gVar, 35);
                    i7 |= 8;
                    z4 = z21;
                    f8 = f5;
                case 36:
                    f5 = f8;
                    list = (List) c5.r(gVar, 36, aVarArr[36], list);
                    i7 |= 16;
                    z4 = z21;
                    f8 = f5;
                case 37:
                    f5 = f8;
                    i27 = c5.q(gVar, 37);
                    i7 |= 32;
                    z4 = z21;
                    f8 = f5;
                case 38:
                    f5 = f8;
                    i28 = c5.q(gVar, 38);
                    i7 |= 64;
                    z4 = z21;
                    f8 = f5;
                case 39:
                    f5 = f8;
                    i29 = c5.q(gVar, 39);
                    i7 |= 128;
                    z4 = z21;
                    f8 = f5;
                case 40:
                    f5 = f8;
                    i30 = c5.q(gVar, 40);
                    i7 |= 256;
                    z4 = z21;
                    f8 = f5;
                case 41:
                    f5 = f8;
                    z14 = c5.z(gVar, 41);
                    i7 |= 512;
                    z4 = z21;
                    f8 = f5;
                case 42:
                    f5 = f8;
                    i31 = c5.q(gVar, 42);
                    i7 |= 1024;
                    z4 = z21;
                    f8 = f5;
                case 43:
                    f5 = f8;
                    i7 |= 2048;
                    f11 = c5.g(gVar, 43);
                    z4 = z21;
                    f8 = f5;
                case 44:
                    f5 = f8;
                    z15 = c5.z(gVar, 44);
                    i7 |= 4096;
                    z4 = z21;
                    f8 = f5;
                case 45:
                    f5 = f8;
                    z16 = c5.z(gVar, 45);
                    i7 |= 8192;
                    z4 = z21;
                    f8 = f5;
                case 46:
                    f5 = f8;
                    z17 = c5.z(gVar, 46);
                    i7 |= 16384;
                    z4 = z21;
                    f8 = f5;
                case 47:
                    f5 = f8;
                    z18 = c5.z(gVar, 47);
                    i7 |= 32768;
                    z4 = z21;
                    f8 = f5;
                case 48:
                    f5 = f8;
                    z19 = c5.z(gVar, 48);
                    i7 |= 65536;
                    z4 = z21;
                    f8 = f5;
                case 49:
                    f5 = f8;
                    z20 = c5.z(gVar, 49);
                    i7 |= 131072;
                    z4 = z21;
                    f8 = f5;
                case 50:
                    f5 = f8;
                    iconPack = (IconPack) c5.r(gVar, 50, aVarArr[50], iconPack);
                    i7 |= 262144;
                    z4 = z21;
                    f8 = f5;
                default:
                    throw new W3.g(t4);
            }
        }
        c5.a(gVar);
        return new UiLayout(i6, i7, i8, f6, f7, i9, f8, z4, baseStyle, i10, i11, i12, navStyle, i13, i14, z6, z7, i15, miniStyle, i16, i17, z8, i18, z9, z10, z11, i19, i20, z12, z13, i21, f9, i22, i23, i24, f10, i25, i26, list, i27, i28, i29, i30, z14, i31, f11, z15, z16, z17, z18, z19, z20, iconPack, (b0) null);
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return descriptor;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, UiLayout uiLayout) {
        l.f(dVar, "encoder");
        l.f(uiLayout, "value");
        Y3.g gVar = descriptor;
        Z3.b c5 = dVar.c(gVar);
        UiLayout.write$Self$app_release(uiLayout, c5, gVar);
        c5.a(gVar);
    }

    @Override // a4.A
    public W3.a[] typeParametersSerializers() {
        return S.f8087b;
    }
}
