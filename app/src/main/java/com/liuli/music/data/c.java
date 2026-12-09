/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.c
 */
package com.liuli.music.data;

import v.AbstractC1557c;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f9012n;

    public /* synthetic */ c(int i5) {
        this.f9012n = i5;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f9012n) {
            case 0:
                return AppIconPack.a();
            case 1:
                return BaseStyle.a();
            case 2:
                return DownloadRepo.a();
            case 3:
                return HomeBlock.a();
            case 4:
                return IconPack.a();
            case AbstractC1557c.f15657f /* 5 */:
                return MiniStyle.a();
            case AbstractC1557c.f15655d /* 6 */:
                return NavStyle.a();
            case 7:
                return OriginTag.a();
            case 8:
                return PlayerShortcut.a();
            case AbstractC1557c.f15654c /* 9 */:
                return PlayerStyle.a();
            case AbstractC1557c.f15656e /* 10 */:
                return Quality.a();
            case 11:
                return RepeatMode.a();
            case 12:
                return Source.a();
            case 13:
                return ThemeMode.a();
            default:
                return UiPreset.a();
        }
    }
}
