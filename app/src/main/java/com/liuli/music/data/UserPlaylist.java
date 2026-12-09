/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.UserPlaylist
 */
package com.liuli.music.data;

import B1.s;
import C3.l;
import a4.C0483c;
import a4.S;
import a4.b0;
import a4.f0;
import f1.AbstractC0703a;
import java.util.List;
import p3.C1314v;

@W3.e
/* loaded from: classes.dex */
public final class UserPlaylist {
    private final String coverUrl;
    private final long createdAt;
    private final String desc;
    private final String id;
    private final String importedFrom;
    private final String name;
    private final List<Song> songs;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final W3.a[] $childSerializers = {null, null, null, null, new C0483c(Song$$serializer.INSTANCE), null, null};

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public final W3.a serializer() {
            return UserPlaylist$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C3.g gVar) {
            this();
        }
    }

    public /* synthetic */ UserPlaylist(int i5, String str, String str2, String str3, String str4, List list, long j5, String str5, b0 b0Var) {
        if (3 != (i5 & 3)) {
            S.g(i5, 3, UserPlaylist$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.id = str;
        this.name = str2;
        if ((i5 & 4) == 0) {
            this.desc = "";
        } else {
            this.desc = str3;
        }
        if ((i5 & 8) == 0) {
            this.coverUrl = null;
        } else {
            this.coverUrl = str4;
        }
        if ((i5 & 16) == 0) {
            this.songs = C1314v.f13647n;
        } else {
            this.songs = list;
        }
        if ((i5 & 32) == 0) {
            this.createdAt = System.currentTimeMillis();
        } else {
            this.createdAt = j5;
        }
        if ((i5 & 64) == 0) {
            this.importedFrom = "";
        } else {
            this.importedFrom = str5;
        }
    }

    public static final /* synthetic */ void write$Self$app_release(UserPlaylist userPlaylist, Z3.b bVar, Y3.g gVar) {
        W3.a[] aVarArr = $childSerializers;
        J2.a aVar = (J2.a) bVar;
        aVar.Z(gVar, 0, userPlaylist.id);
        aVar.Z(gVar, 1, userPlaylist.name);
        if (aVar.o(gVar) || !l.a(userPlaylist.desc, "")) {
            aVar.Z(gVar, 2, userPlaylist.desc);
        }
        if (aVar.o(gVar) || userPlaylist.coverUrl != null) {
            f0 f0Var = f0.f8120a;
            aVar.f(gVar, 3, userPlaylist.coverUrl);
        }
        if (aVar.o(gVar) || !l.a(userPlaylist.songs, C1314v.f13647n)) {
            aVar.Y(gVar, 4, aVarArr[4], userPlaylist.songs);
        }
        if (aVar.o(gVar) || userPlaylist.createdAt != System.currentTimeMillis()) {
            aVar.X(gVar, 5, userPlaylist.createdAt);
        }
        if (!aVar.o(gVar) && l.a(userPlaylist.importedFrom, "")) {
            return;
        }
        aVar.Z(gVar, 6, userPlaylist.importedFrom);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.desc;
    }

    public final String component4() {
        return this.coverUrl;
    }

    public final List<Song> component5() {
        return this.songs;
    }

    public final long component6() {
        return this.createdAt;
    }

    public final String component7() {
        return this.importedFrom;
    }

    public final UserPlaylist copy(String str, String str2, String str3, String str4, List<Song> list, long j5, String str5) {
        l.f(str, "id");
        l.f(str2, "name");
        l.f(str3, "desc");
        l.f(list, "songs");
        l.f(str5, "importedFrom");
        return new UserPlaylist(str, str2, str3, str4, list, j5, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserPlaylist)) {
            return false;
        }
        UserPlaylist userPlaylist = (UserPlaylist) obj;
        return l.a(this.id, userPlaylist.id) && l.a(this.name, userPlaylist.name) && l.a(this.desc, userPlaylist.desc) && l.a(this.coverUrl, userPlaylist.coverUrl) && l.a(this.songs, userPlaylist.songs) && this.createdAt == userPlaylist.createdAt && l.a(this.importedFrom, userPlaylist.importedFrom);
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getId() {
        return this.id;
    }

    public final String getImportedFrom() {
        return this.importedFrom;
    }

    public final String getName() {
        return this.name;
    }

    public final List<Song> getSongs() {
        return this.songs;
    }

    public int hashCode() {
        int a5 = s.a(s.a(this.id.hashCode() * 31, 31, this.name), 31, this.desc);
        String str = this.coverUrl;
        return this.importedFrom.hashCode() + AbstractC0703a.b(AbstractC0703a.c((a5 + (str == null ? 0 : str.hashCode())) * 31, 31, this.songs), 31, this.createdAt);
    }

    public String toString() {
        return "UserPlaylist(id=" + this.id + ", name=" + this.name + ", desc=" + this.desc + ", coverUrl=" + this.coverUrl + ", songs=" + this.songs + ", createdAt=" + this.createdAt + ", importedFrom=" + this.importedFrom + ")";
    }

    public UserPlaylist(String str, String str2, String str3, String str4, List<Song> list, long j5, String str5) {
        l.f(str, "id");
        l.f(str2, "name");
        l.f(str3, "desc");
        l.f(list, "songs");
        l.f(str5, "importedFrom");
        this.id = str;
        this.name = str2;
        this.desc = str3;
        this.coverUrl = str4;
        this.songs = list;
        this.createdAt = j5;
        this.importedFrom = str5;
    }

    public /* synthetic */ UserPlaylist(String str, String str2, String str3, String str4, List list, long j5, String str5, int i5, C3.g gVar) {
        this(str, str2, (i5 & 4) != 0 ? "" : str3, (i5 & 8) != 0 ? null : str4, (i5 & 16) != 0 ? C1314v.f13647n : list, (i5 & 32) != 0 ? System.currentTimeMillis() : j5, (i5 & 64) != 0 ? "" : str5);
    }
}
