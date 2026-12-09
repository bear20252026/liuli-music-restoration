/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.PlaylistInfo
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
public final class PlaylistInfo {
    public static final int $stable = 0;
    private final String coverUrl;
    private final String desc;
    private final String id;
    private final String name;
    private final long playCount;
    private final Source source;
    private final String updateText;
    public static final Companion Companion = new Companion(null);
    private static final W3.a[] $childSerializers = {Source.Companion.serializer(), null, null, null, null, null, null};

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public final W3.a serializer() {
            return PlaylistInfo$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C3.g gVar) {
            this();
        }
    }

    public /* synthetic */ PlaylistInfo(int i5, Source source, String str, String str2, String str3, long j5, String str4, String str5, b0 b0Var) {
        if (7 != (i5 & 7)) {
            S.g(i5, 7, PlaylistInfo$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.source = source;
        this.id = str;
        this.name = str2;
        if ((i5 & 8) == 0) {
            this.coverUrl = null;
        } else {
            this.coverUrl = str3;
        }
        if ((i5 & 16) == 0) {
            this.playCount = 0L;
        } else {
            this.playCount = j5;
        }
        if ((i5 & 32) == 0) {
            this.desc = "";
        } else {
            this.desc = str4;
        }
        if ((i5 & 64) == 0) {
            this.updateText = "";
        } else {
            this.updateText = str5;
        }
    }

    public static final /* synthetic */ void write$Self$app_release(PlaylistInfo playlistInfo, Z3.b bVar, Y3.g gVar) {
        J2.a aVar = (J2.a) bVar;
        aVar.Y(gVar, 0, $childSerializers[0], playlistInfo.source);
        aVar.Z(gVar, 1, playlistInfo.id);
        aVar.Z(gVar, 2, playlistInfo.name);
        if (aVar.o(gVar) || playlistInfo.coverUrl != null) {
            f0 f0Var = f0.f8120a;
            aVar.f(gVar, 3, playlistInfo.coverUrl);
        }
        if (aVar.o(gVar) || playlistInfo.playCount != 0) {
            aVar.X(gVar, 4, playlistInfo.playCount);
        }
        if (aVar.o(gVar) || !l.a(playlistInfo.desc, "")) {
            aVar.Z(gVar, 5, playlistInfo.desc);
        }
        if (!aVar.o(gVar) && l.a(playlistInfo.updateText, "")) {
            return;
        }
        aVar.Z(gVar, 6, playlistInfo.updateText);
    }

    public final Source component1() {
        return this.source;
    }

    public final String component2() {
        return this.id;
    }

    public final String component3() {
        return this.name;
    }

    public final String component4() {
        return this.coverUrl;
    }

    public final long component5() {
        return this.playCount;
    }

    public final String component6() {
        return this.desc;
    }

    public final String component7() {
        return this.updateText;
    }

    public final PlaylistInfo copy(Source source, String str, String str2, String str3, long j5, String str4, String str5) {
        l.f(source, "source");
        l.f(str, "id");
        l.f(str2, "name");
        l.f(str4, "desc");
        l.f(str5, "updateText");
        return new PlaylistInfo(source, str, str2, str3, j5, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlaylistInfo)) {
            return false;
        }
        PlaylistInfo playlistInfo = (PlaylistInfo) obj;
        return this.source == playlistInfo.source && l.a(this.id, playlistInfo.id) && l.a(this.name, playlistInfo.name) && l.a(this.coverUrl, playlistInfo.coverUrl) && this.playCount == playlistInfo.playCount && l.a(this.desc, playlistInfo.desc) && l.a(this.updateText, playlistInfo.updateText);
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final long getPlayCount() {
        return this.playCount;
    }

    public final Source getSource() {
        return this.source;
    }

    public final String getUpdateText() {
        return this.updateText;
    }

    public int hashCode() {
        int a5 = s.a(s.a(this.source.hashCode() * 31, 31, this.id), 31, this.name);
        String str = this.coverUrl;
        return this.updateText.hashCode() + s.a(AbstractC0703a.b((a5 + (str == null ? 0 : str.hashCode())) * 31, 31, this.playCount), 31, this.desc);
    }

    public String toString() {
        return "PlaylistInfo(source=" + this.source + ", id=" + this.id + ", name=" + this.name + ", coverUrl=" + this.coverUrl + ", playCount=" + this.playCount + ", desc=" + this.desc + ", updateText=" + this.updateText + ")";
    }

    public PlaylistInfo(Source source, String str, String str2, String str3, long j5, String str4, String str5) {
        l.f(source, "source");
        l.f(str, "id");
        l.f(str2, "name");
        l.f(str4, "desc");
        l.f(str5, "updateText");
        this.source = source;
        this.id = str;
        this.name = str2;
        this.coverUrl = str3;
        this.playCount = j5;
        this.desc = str4;
        this.updateText = str5;
    }

    public /* synthetic */ PlaylistInfo(Source source, String str, String str2, String str3, long j5, String str4, String str5, int i5, C3.g gVar) {
        this(source, str, str2, (i5 & 8) != 0 ? null : str3, (i5 & 16) != 0 ? 0L : j5, (i5 & 32) != 0 ? "" : str4, (i5 & 64) != 0 ? "" : str5);
    }
}
