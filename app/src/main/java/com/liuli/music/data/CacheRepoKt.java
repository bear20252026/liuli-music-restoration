/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.CacheRepoKt
 */
package com.liuli.music.data;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class CacheRepoKt {
    public static final String formatSize(long j5) {
        if (j5 >= 1073741824) {
            return String.format("%.2f GB", Arrays.copyOf(new Object[]{Float.valueOf(((((float) j5) / 1024.0f) / 1024.0f) / 1024.0f)}, 1));
        }
        if (j5 >= CacheRepo.MB) {
            return String.format("%.1f MB", Arrays.copyOf(new Object[]{Float.valueOf((((float) j5) / 1024.0f) / 1024.0f)}, 1));
        }
        if (j5 >= 1024) {
            return String.format("%.0f KB", Arrays.copyOf(new Object[]{Float.valueOf(((float) j5) / 1024.0f)}, 1));
        }
        return j5 + " B";
    }
}
