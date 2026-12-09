/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.DownloadedSong
 */
package com.liuli.music.data;

import B1.s;
import C3.l;
import a4.S;
import a4.b0;
import a4.f0;
import f1.AbstractC0703a;

@W3.e
/* loaded from: classes.dex */
public final class DownloadedSong {
    private final String ext;
    private final String lyric;
    private final Quality quality;
    private final long size;
    private final Song song;
    private final long time;
    private final String tlyric;
    private final String uri;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final W3.a[] $childSerializers = {null, null, Quality.Companion.serializer(), null, null, null, null, null};

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public final W3.a serializer() {
            return DownloadedSong$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C3.g gVar) {
            this();
        }
    }

    public /* synthetic */ DownloadedSong(int i5, Song song, String str, Quality quality, String str2, long j5, long j6, String str3, String str4, b0 b0Var) {
        if (63 != (i5 & 63)) {
            S.g(i5, 63, DownloadedSong$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.song = song;
        this.uri = str;
        this.quality = quality;
        this.ext = str2;
        this.size = j5;
        this.time = j6;
        if ((i5 & 64) == 0) {
            this.lyric = null;
        } else {
            this.lyric = str3;
        }
        if ((i5 & 128) == 0) {
            this.tlyric = null;
        } else {
            this.tlyric = str4;
        }
    }

    public static final /* synthetic */ void write$Self$app_release(DownloadedSong downloadedSong, Z3.b bVar, Y3.g gVar) {
        W3.a[] aVarArr = $childSerializers;
        J2.a aVar = (J2.a) bVar;
        aVar.Y(gVar, 0, Song$$serializer.INSTANCE, downloadedSong.song);
        aVar.Z(gVar, 1, downloadedSong.uri);
        aVar.Y(gVar, 2, aVarArr[2], downloadedSong.quality);
        aVar.Z(gVar, 3, downloadedSong.ext);
        aVar.X(gVar, 4, downloadedSong.size);
        aVar.X(gVar, 5, downloadedSong.time);
        if (aVar.o(gVar) || downloadedSong.lyric != null) {
            f0 f0Var = f0.f8120a;
            aVar.f(gVar, 6, downloadedSong.lyric);
        }
        if (!aVar.o(gVar) && downloadedSong.tlyric == null) {
            return;
        }
        f0 f0Var2 = f0.f8120a;
        aVar.f(gVar, 7, downloadedSong.tlyric);
    }

    public final Song component1() {
        return this.song;
    }

    public final String component2() {
        return this.uri;
    }

    public final Quality component3() {
        return this.quality;
    }

    public final String component4() {
        return this.ext;
    }

    public final long component5() {
        return this.size;
    }

    public final long component6() {
        return this.time;
    }

    public final String component7() {
        return this.lyric;
    }

    public final String component8() {
        return this.tlyric;
    }

    public final DownloadedSong copy(Song song, String str, Quality quality, String str2, long j5, long j6, String str3, String str4) {
        l.f(song, "song");
        l.f(str, "uri");
        l.f(quality, "quality");
        l.f(str2, "ext");
        return new DownloadedSong(song, str, quality, str2, j5, j6, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DownloadedSong)) {
            return false;
        }
        DownloadedSong downloadedSong = (DownloadedSong) obj;
        return l.a(this.song, downloadedSong.song) && l.a(this.uri, downloadedSong.uri) && this.quality == downloadedSong.quality && l.a(this.ext, downloadedSong.ext) && this.size == downloadedSong.size && this.time == downloadedSong.time && l.a(this.lyric, downloadedSong.lyric) && l.a(this.tlyric, downloadedSong.tlyric);
    }

    public final String getExt() {
        return this.ext;
    }

    public final String getLyric() {
        return this.lyric;
    }

    public final Quality getQuality() {
        return this.quality;
    }

    public final long getSize() {
        return this.size;
    }

    public final Song getSong() {
        return this.song;
    }

    public final long getTime() {
        return this.time;
    }

    public final String getTlyric() {
        return this.tlyric;
    }

    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        int b5 = AbstractC0703a.b(AbstractC0703a.b(s.a((this.quality.hashCode() + s.a(this.song.hashCode() * 31, 31, this.uri)) * 31, 31, this.ext), 31, this.size), 31, this.time);
        String str = this.lyric;
        int hashCode = (b5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tlyric;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "DownloadedSong(song=" + this.song + ", uri=" + this.uri + ", quality=" + this.quality + ", ext=" + this.ext + ", size=" + this.size + ", time=" + this.time + ", lyric=" + this.lyric + ", tlyric=" + this.tlyric + ")";
    }

    public DownloadedSong(Song song, String str, Quality quality, String str2, long j5, long j6, String str3, String str4) {
        l.f(song, "song");
        l.f(str, "uri");
        l.f(quality, "quality");
        l.f(str2, "ext");
        this.song = song;
        this.uri = str;
        this.quality = quality;
        this.ext = str2;
        this.size = j5;
        this.time = j6;
        this.lyric = str3;
        this.tlyric = str4;
    }

    public /* synthetic */ DownloadedSong(Song song, String str, Quality quality, String str2, long j5, long j6, String str3, String str4, int i5, C3.g gVar) {
        this(song, str, quality, str2, j5, j6, (i5 & 64) != 0 ? null : str3, (i5 & 128) != 0 ? null : str4);
    }
}
