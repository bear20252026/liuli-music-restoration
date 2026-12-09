/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.CacheSizes
 */
package com.liuli.music.data;

import f1.AbstractC0703a;

/* loaded from: classes.dex */
public final class CacheSizes {
    public static final int $stable = 0;
    private final long audio;
    private final long data;
    private final long image;

    public CacheSizes() {
        this(0L, 0L, 0L, 7, null);
    }

    public static /* synthetic */ CacheSizes copy$default(CacheSizes cacheSizes, long j5, long j6, long j7, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            j5 = cacheSizes.audio;
        }
        long j8 = j5;
        if ((i5 & 2) != 0) {
            j6 = cacheSizes.image;
        }
        long j9 = j6;
        if ((i5 & 4) != 0) {
            j7 = cacheSizes.data;
        }
        return cacheSizes.copy(j8, j9, j7);
    }

    public final long component1() {
        return this.audio;
    }

    public final long component2() {
        return this.image;
    }

    public final long component3() {
        return this.data;
    }

    public final CacheSizes copy(long j5, long j6, long j7) {
        return new CacheSizes(j5, j6, j7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CacheSizes)) {
            return false;
        }
        CacheSizes cacheSizes = (CacheSizes) obj;
        return this.audio == cacheSizes.audio && this.image == cacheSizes.image && this.data == cacheSizes.data;
    }

    public final long getAudio() {
        return this.audio;
    }

    public final long getData() {
        return this.data;
    }

    public final long getImage() {
        return this.image;
    }

    public final long getTotal() {
        return this.audio + this.image + this.data;
    }

    public int hashCode() {
        return Long.hashCode(this.data) + AbstractC0703a.b(Long.hashCode(this.audio) * 31, 31, this.image);
    }

    public String toString() {
        return "CacheSizes(audio=" + this.audio + ", image=" + this.image + ", data=" + this.data + ")";
    }

    public CacheSizes(long j5, long j6, long j7) {
        this.audio = j5;
        this.image = j6;
        this.data = j7;
    }

    public /* synthetic */ CacheSizes(long j5, long j6, long j7, int i5, C3.g gVar) {
        this((i5 & 1) != 0 ? 0L : j5, (i5 & 2) != 0 ? 0L : j6, (i5 & 4) != 0 ? 0L : j7);
    }
}
