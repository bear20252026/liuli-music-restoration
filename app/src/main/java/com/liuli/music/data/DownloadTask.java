/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.DownloadTask
 */
package com.liuli.music.data;

import B1.s;
import C3.l;
import f1.AbstractC0703a;

/* loaded from: classes.dex */
public final class DownloadTask {
    public static final int $stable = 8;
    private final String error;
    private final String id;
    private final float progress;
    private final Quality quality;
    private final String result;
    private final Song song;
    private final DlState state;

    public DownloadTask(String str, Song song, Quality quality, DlState dlState, float f5, String str2, String str3) {
        l.f(str, "id");
        l.f(song, "song");
        l.f(quality, "quality");
        l.f(dlState, "state");
        this.id = str;
        this.song = song;
        this.quality = quality;
        this.state = dlState;
        this.progress = f5;
        this.error = str2;
        this.result = str3;
    }

    public static /* synthetic */ DownloadTask copy$default(DownloadTask downloadTask, String str, Song song, Quality quality, DlState dlState, float f5, String str2, String str3, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = downloadTask.id;
        }
        if ((i5 & 2) != 0) {
            song = downloadTask.song;
        }
        Song song2 = song;
        if ((i5 & 4) != 0) {
            quality = downloadTask.quality;
        }
        Quality quality2 = quality;
        if ((i5 & 8) != 0) {
            dlState = downloadTask.state;
        }
        DlState dlState2 = dlState;
        if ((i5 & 16) != 0) {
            f5 = downloadTask.progress;
        }
        float f6 = f5;
        if ((i5 & 32) != 0) {
            str2 = downloadTask.error;
        }
        String str4 = str2;
        if ((i5 & 64) != 0) {
            str3 = downloadTask.result;
        }
        return downloadTask.copy(str, song2, quality2, dlState2, f6, str4, str3);
    }

    public final String component1() {
        return this.id;
    }

    public final Song component2() {
        return this.song;
    }

    public final Quality component3() {
        return this.quality;
    }

    public final DlState component4() {
        return this.state;
    }

    public final float component5() {
        return this.progress;
    }

    public final String component6() {
        return this.error;
    }

    public final String component7() {
        return this.result;
    }

    public final DownloadTask copy(String str, Song song, Quality quality, DlState dlState, float f5, String str2, String str3) {
        l.f(str, "id");
        l.f(song, "song");
        l.f(quality, "quality");
        l.f(dlState, "state");
        return new DownloadTask(str, song, quality, dlState, f5, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DownloadTask)) {
            return false;
        }
        DownloadTask downloadTask = (DownloadTask) obj;
        return l.a(this.id, downloadTask.id) && l.a(this.song, downloadTask.song) && this.quality == downloadTask.quality && this.state == downloadTask.state && Float.compare(this.progress, downloadTask.progress) == 0 && l.a(this.error, downloadTask.error) && l.a(this.result, downloadTask.result);
    }

    public final String getError() {
        return this.error;
    }

    public final String getId() {
        return this.id;
    }

    public final float getProgress() {
        return this.progress;
    }

    public final Quality getQuality() {
        return this.quality;
    }

    public final String getResult() {
        return this.result;
    }

    public final Song getSong() {
        return this.song;
    }

    public final DlState getState() {
        return this.state;
    }

    public int hashCode() {
        int a5 = AbstractC0703a.a(this.progress, (this.state.hashCode() + ((this.quality.hashCode() + ((this.song.hashCode() + (this.id.hashCode() * 31)) * 31)) * 31)) * 31, 31);
        String str = this.error;
        int hashCode = (a5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.result;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.id;
        Song song = this.song;
        Quality quality = this.quality;
        DlState dlState = this.state;
        float f5 = this.progress;
        String str2 = this.error;
        String str3 = this.result;
        StringBuilder sb = new StringBuilder("DownloadTask(id=");
        sb.append(str);
        sb.append(", song=");
        sb.append(song);
        sb.append(", quality=");
        sb.append(quality);
        sb.append(", state=");
        sb.append(dlState);
        sb.append(", progress=");
        sb.append(f5);
        sb.append(", error=");
        sb.append(str2);
        sb.append(", result=");
        return s.l(sb, str3, ")");
    }

    public /* synthetic */ DownloadTask(String str, Song song, Quality quality, DlState dlState, float f5, String str2, String str3, int i5, C3.g gVar) {
        this(str, song, quality, (i5 & 8) != 0 ? DlState.QUEUED : dlState, (i5 & 16) != 0 ? 0.0f : f5, (i5 & 32) != 0 ? null : str2, (i5 & 64) != 0 ? null : str3);
    }
}
