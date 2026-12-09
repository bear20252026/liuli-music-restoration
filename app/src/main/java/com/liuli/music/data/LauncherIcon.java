/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.LauncherIcon
 */
package com.liuli.music.data;

import C3.l;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import f1.AbstractC0703a;
import java.util.List;
import p3.AbstractC1307o;

/* loaded from: classes.dex */
public final class LauncherIcon {
    private static final String PKG = "com.liuli.music";
    public static final LauncherIcon INSTANCE = new LauncherIcon();
    private static final List<String> ALIASES = AbstractC1307o.W("aliasGlass", "aliasCream", "aliasNeon", "aliasMono", "aliasBear");
    public static final int $stable = 8;

    /* loaded from: classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AppIconPack.values().length];
            try {
                iArr[AppIconPack.GLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AppIconPack.CREAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AppIconPack.NEON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AppIconPack.MONO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AppIconPack.BEAR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private LauncherIcon() {
    }

    private final String alias(AppIconPack appIconPack) {
        int i5 = WhenMappings.$EnumSwitchMapping$0[appIconPack.ordinal()];
        if (i5 == 1) {
            return "aliasGlass";
        }
        if (i5 == 2) {
            return "aliasCream";
        }
        if (i5 == 3) {
            return "aliasNeon";
        }
        if (i5 == 4) {
            return "aliasMono";
        }
        if (i5 == 5) {
            return "aliasBear";
        }
        throw new RuntimeException();
    }

    public final void apply(Context context, AppIconPack appIconPack) {
        l.f(context, "ctx");
        l.f(appIconPack, "pack");
        PackageManager packageManager = context.getPackageManager();
        String alias = alias(appIconPack);
        for (String str : ALIASES) {
            packageManager.setComponentEnabledSetting(new ComponentName(context, AbstractC0703a.h("com.liuli.music.", str)), l.a(str, alias) ? 1 : 2, 1);
        }
    }
}
