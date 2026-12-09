/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】歌曲模型（可序列化）：源、id、标题、歌手、封面、时长、extra
 * 【原始类名】com.liuli.music.data.Song
 */
package com.liuli.music.data;

import B1.s;
import C3.l;
import K3.o;
import a4.H;
import a4.S;
import a4.b0;
import a4.f0;
import f1.AbstractC0703a;
import java.util.Map;
import p3.AbstractC1306n;
import p3.C1315w;

@W3.e
/* loaded from: classes.dex */
public final class Song {
    private final String album;
    private final String artist;
    private final String coverUrl;
    private final long durationMs;
    private final Map<String, String> extra;
    private final String id;
    private final OriginTag origin;
    private final Source source;
    private final String title;
    private final boolean vip;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final W3.a[] $childSerializers = {Source.Companion.serializer(), null, null, null, null, null, null, new H(f0.f8120a), OriginTag.Companion.serializer(), null};

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public final W3.a serializer() {
            return Song$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C3.g gVar) {
            this();
        }
    }

    public /* synthetic */ Song(int i5, Source source, String str, String str2, String str3, String str4, long j5, String str5, Map map, OriginTag originTag, boolean z4, b0 b0Var) {
        if (15 != (i5 & 15)) {
            S.g(i5, 15, Song$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.source = source;
        this.id = str;
        this.title = str2;
        this.artist = str3;
        if ((i5 & 16) == 0) {
            this.album = "";
        } else {
            this.album = str4;
        }
        if ((i5 & 32) == 0) {
            this.durationMs = 0L;
        } else {
            this.durationMs = j5;
        }
        if ((i5 & 64) == 0) {
            this.coverUrl = null;
        } else {
            this.coverUrl = str5;
        }
        if ((i5 & 128) == 0) {
            this.extra = C1315w.f13648n;
        } else {
            this.extra = map;
        }
        if ((i5 & 256) == 0) {
            this.origin = OriginTag.UNKNOWN;
        } else {
            this.origin = originTag;
        }
        if ((i5 & 512) == 0) {
            this.vip = false;
        } else {
            this.vip = z4;
        }
    }

    public static final /* synthetic */ void write$Self$app_release(Song song, Z3.b bVar, Y3.g gVar) {
        W3.a[] aVarArr = $childSerializers;
        J2.a aVar = (J2.a) bVar;
        aVar.Y(gVar, 0, aVarArr[0], song.source);
        aVar.Z(gVar, 1, song.id);
        aVar.Z(gVar, 2, song.title);
        aVar.Z(gVar, 3, song.artist);
        if (aVar.o(gVar) || !l.a(song.album, "")) {
            aVar.Z(gVar, 4, song.album);
        }
        if (aVar.o(gVar) || song.durationMs != 0) {
            aVar.X(gVar, 5, song.durationMs);
        }
        if (aVar.o(gVar) || song.coverUrl != null) {
            f0 f0Var = f0.f8120a;
            aVar.f(gVar, 6, song.coverUrl);
        }
        if (aVar.o(gVar) || !l.a(song.extra, C1315w.f13648n)) {
            aVar.Y(gVar, 7, aVarArr[7], song.extra);
        }
        if (aVar.o(gVar) || song.origin != OriginTag.UNKNOWN) {
            aVar.Y(gVar, 8, aVarArr[8], song.origin);
        }
        if (aVar.o(gVar) || song.vip) {
            aVar.S(gVar, 9, song.vip);
        }
    }

    public final Source component1() {
        return this.source;
    }

    public final boolean component10() {
        return this.vip;
    }

    public final String component2() {
        return this.id;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.artist;
    }

    public final String component5() {
        return this.album;
    }

    public final long component6() {
        return this.durationMs;
    }

    public final String component7() {
        return this.coverUrl;
    }

    public final Map<String, String> component8() {
        return this.extra;
    }

    public final OriginTag component9() {
        return this.origin;
    }

    public final Song copy(Source source, String str, String str2, String str3, String str4, long j5, String str5, Map<String, String> map, OriginTag originTag, boolean z4) {
        l.f(source, "source");
        l.f(str, "id");
        l.f(str2, "title");
        l.f(str3, "artist");
        l.f(str4, "album");
        l.f(map, "extra");
        l.f(originTag, "origin");
        return new Song(source, str, str2, str3, str4, j5, str5, map, originTag, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Song)) {
            return false;
        }
        Song song = (Song) obj;
        return this.source == song.source && l.a(this.id, song.id) && l.a(this.title, song.title) && l.a(this.artist, song.artist) && l.a(this.album, song.album) && this.durationMs == song.durationMs && l.a(this.coverUrl, song.coverUrl) && l.a(this.extra, song.extra) && this.origin == song.origin && this.vip == song.vip;
    }

    public final String getAlbum() {
        return this.album;
    }

    public final String getArtist() {
        return this.artist;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final String getFirstArtist() {
        return o.N0((String) AbstractC1306n.m0(o.E0(this.artist, new char[]{'/', 12289, '&', ',', 65292}))).toString();
    }

    public final String getId() {
        return this.id;
    }

    public final String getKey() {
        return s.t(this.source.name(), ":", this.id);
    }

    public final OriginTag getOrigin() {
        return this.origin;
    }

    public final Source getSource() {
        return this.source;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean getVip() {
        return this.vip;
    }

    public int hashCode() {
        int b5 = AbstractC0703a.b(s.a(s.a(s.a(s.a(this.source.hashCode() * 31, 31, this.id), 31, this.title), 31, this.artist), 31, this.album), 31, this.durationMs);
        String str = this.coverUrl;
        return Boolean.hashCode(this.vip) + ((this.origin.hashCode() + ((this.extra.hashCode() + ((b5 + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "Song(source=" + this.source + ", id=" + this.id + ", title=" + this.title + ", artist=" + this.artist + ", album=" + this.album + ", durationMs=" + this.durationMs + ", coverUrl=" + this.coverUrl + ", extra=" + this.extra + ", origin=" + this.origin + ", vip=" + this.vip + ")";
    }

    public Song(Source source, String str, String str2, String str3, String str4, long j5, String str5, Map<String, String> map, OriginTag originTag, boolean z4) {
        l.f(source, "source");
        l.f(str, "id");
        l.f(str2, "title");
        l.f(str3, "artist");
        l.f(str4, "album");
        l.f(map, "extra");
        l.f(originTag, "origin");
        this.source = source;
        this.id = str;
        this.title = str2;
        this.artist = str3;
        this.album = str4;
        this.durationMs = j5;
        this.coverUrl = str5;
        this.extra = map;
        this.origin = originTag;
        this.vip = z4;
    }

    public /* synthetic */ Song(Source source, String str, String str2, String str3, String str4, long j5, String str5, Map map, OriginTag originTag, boolean z4, int i5, C3.g gVar) {
        this(source, str, str2, str3, (i5 & 16) != 0 ? "" : str4, (i5 & 32) != 0 ? 0L : j5, (i5 & 64) != 0 ? null : str5, (i5 & 128) != 0 ? C1315w.f13648n : map, (i5 & 256) != 0 ? OriginTag.UNKNOWN : originTag, (i5 & 512) != 0 ? false : z4);
    }
}
