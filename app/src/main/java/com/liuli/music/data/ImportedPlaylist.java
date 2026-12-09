/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.ImportedPlaylist
 */
package com.liuli.music.data;

import C3.l;
import f1.AbstractC0703a;
import java.util.List;

/* loaded from: classes.dex */
public final class ImportedPlaylist {
    public static final int $stable = 8;
    private final String coverUrl;
    private final String name;
    private final List<Song> songs;
    private final Source source;

    public ImportedPlaylist(String str, String str2, List<Song> list, Source source) {
        l.f(str, "name");
        l.f(list, "songs");
        l.f(source, "source");
        this.name = str;
        this.coverUrl = str2;
        this.songs = list;
        this.source = source;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImportedPlaylist copy$default(ImportedPlaylist importedPlaylist, String str, String str2, List list, Source source, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = importedPlaylist.name;
        }
        if ((i5 & 2) != 0) {
            str2 = importedPlaylist.coverUrl;
        }
        if ((i5 & 4) != 0) {
            list = importedPlaylist.songs;
        }
        if ((i5 & 8) != 0) {
            source = importedPlaylist.source;
        }
        return importedPlaylist.copy(str, str2, list, source);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.coverUrl;
    }

    public final List<Song> component3() {
        return this.songs;
    }

    public final Source component4() {
        return this.source;
    }

    public final ImportedPlaylist copy(String str, String str2, List<Song> list, Source source) {
        l.f(str, "name");
        l.f(list, "songs");
        l.f(source, "source");
        return new ImportedPlaylist(str, str2, list, source);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImportedPlaylist)) {
            return false;
        }
        ImportedPlaylist importedPlaylist = (ImportedPlaylist) obj;
        return l.a(this.name, importedPlaylist.name) && l.a(this.coverUrl, importedPlaylist.coverUrl) && l.a(this.songs, importedPlaylist.songs) && this.source == importedPlaylist.source;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final List<Song> getSongs() {
        return this.songs;
    }

    public final Source getSource() {
        return this.source;
    }

    public int hashCode() {
        int hashCode = this.name.hashCode() * 31;
        String str = this.coverUrl;
        return this.source.hashCode() + AbstractC0703a.c((hashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.songs);
    }

    public String toString() {
        return "ImportedPlaylist(name=" + this.name + ", coverUrl=" + this.coverUrl + ", songs=" + this.songs + ", source=" + this.source + ")";
    }
}
