/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "我喜欢的音乐"
 * 【原始类名】com.liuli.music.data.LibraryData
 */
package com.liuli.music.data;

import B1.s;
import C3.l;
import a4.C0483c;
import a4.F;
import a4.H;
import a4.b0;
import a4.f0;
import f1.AbstractC0703a;
import java.util.List;
import java.util.Map;
import p.AbstractC1254i;
import p3.C1314v;
import p3.C1315w;

@W3.e
/* loaded from: classes.dex */
public final class LibraryData {
    private static final W3.a[] $childSerializers;
    private final List<DownloadedSong> downloads;
    private final int lastIndex;
    private final long lastPositionMs;
    private final List<Song> lastQueue;
    private final long listenMs;
    private final Map<String, Integer> playCount;
    private final List<UserPlaylist> playlists;
    private final List<Song> recent;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public final W3.a serializer() {
            return LibraryData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C3.g gVar) {
            this();
        }
    }

    static {
        C0483c c0483c = new C0483c(UserPlaylist$$serializer.INSTANCE);
        Song$$serializer song$$serializer = Song$$serializer.INSTANCE;
        C0483c c0483c2 = new C0483c(song$$serializer);
        C0483c c0483c3 = new C0483c(DownloadedSong$$serializer.INSTANCE);
        f0 f0Var = f0.f8120a;
        $childSerializers = new W3.a[]{c0483c, c0483c2, c0483c3, null, new H(F.f8066a), new C0483c(song$$serializer), null, null};
    }

    public LibraryData() {
        this((List) null, (List) null, (List) null, 0L, (Map) null, (List) null, 0, 0L, 255, (C3.g) null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x002a, code lost:
    
        if (C3.l.a(r16.playlists, e4.l.G(new com.liuli.music.data.UserPlaylist(com.liuli.music.data.LibraryRepo.LIKED_ID, "我喜欢的音乐", (java.lang.String) null, (java.lang.String) null, (java.util.List) null, 0, (java.lang.String) null, 124, (C3.g) null))) == false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final /* synthetic */ void write$Self$app_release(com.liuli.music.data.LibraryData r16, Z3.b r17, Y3.g r18) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.LibraryData.write$Self$app_release(com.liuli.music.data.LibraryData, Z3.b, Y3.g):void");
    }

    public final List<UserPlaylist> component1() {
        return this.playlists;
    }

    public final List<Song> component2() {
        return this.recent;
    }

    public final List<DownloadedSong> component3() {
        return this.downloads;
    }

    public final long component4() {
        return this.listenMs;
    }

    public final Map<String, Integer> component5() {
        return this.playCount;
    }

    public final List<Song> component6() {
        return this.lastQueue;
    }

    public final int component7() {
        return this.lastIndex;
    }

    public final long component8() {
        return this.lastPositionMs;
    }

    public final LibraryData copy(List<UserPlaylist> list, List<Song> list2, List<DownloadedSong> list3, long j5, Map<String, Integer> map, List<Song> list4, int i5, long j6) {
        l.f(list, "playlists");
        l.f(list2, "recent");
        l.f(list3, "downloads");
        l.f(map, "playCount");
        l.f(list4, "lastQueue");
        return new LibraryData(list, list2, list3, j5, map, list4, i5, j6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LibraryData)) {
            return false;
        }
        LibraryData libraryData = (LibraryData) obj;
        return l.a(this.playlists, libraryData.playlists) && l.a(this.recent, libraryData.recent) && l.a(this.downloads, libraryData.downloads) && this.listenMs == libraryData.listenMs && l.a(this.playCount, libraryData.playCount) && l.a(this.lastQueue, libraryData.lastQueue) && this.lastIndex == libraryData.lastIndex && this.lastPositionMs == libraryData.lastPositionMs;
    }

    public final List<DownloadedSong> getDownloads() {
        return this.downloads;
    }

    public final int getLastIndex() {
        return this.lastIndex;
    }

    public final long getLastPositionMs() {
        return this.lastPositionMs;
    }

    public final List<Song> getLastQueue() {
        return this.lastQueue;
    }

    public final long getListenMs() {
        return this.listenMs;
    }

    public final Map<String, Integer> getPlayCount() {
        return this.playCount;
    }

    public final List<UserPlaylist> getPlaylists() {
        return this.playlists;
    }

    public final List<Song> getRecent() {
        return this.recent;
    }

    public int hashCode() {
        return Long.hashCode(this.lastPositionMs) + AbstractC1254i.a(this.lastIndex, AbstractC0703a.c((this.playCount.hashCode() + AbstractC0703a.b(AbstractC0703a.c(AbstractC0703a.c(this.playlists.hashCode() * 31, 31, this.recent), 31, this.downloads), 31, this.listenMs)) * 31, 31, this.lastQueue), 31);
    }

    public String toString() {
        List<UserPlaylist> list = this.playlists;
        List<Song> list2 = this.recent;
        List<DownloadedSong> list3 = this.downloads;
        long j5 = this.listenMs;
        Map<String, Integer> map = this.playCount;
        List<Song> list4 = this.lastQueue;
        int i5 = this.lastIndex;
        long j6 = this.lastPositionMs;
        StringBuilder sb = new StringBuilder("LibraryData(playlists=");
        sb.append(list);
        sb.append(", recent=");
        sb.append(list2);
        sb.append(", downloads=");
        sb.append(list3);
        sb.append(", listenMs=");
        sb.append(j5);
        sb.append(", playCount=");
        sb.append(map);
        sb.append(", lastQueue=");
        sb.append(list4);
        sb.append(", lastIndex=");
        sb.append(i5);
        sb.append(", lastPositionMs=");
        return s.f(j6, ")", sb);
    }

    public /* synthetic */ LibraryData(int i5, List list, List list2, List list3, long j5, Map map, List list4, int i6, long j6, b0 b0Var) {
        this.playlists = (i5 & 1) == 0 ? e4.l.G(new UserPlaylist(LibraryRepo.LIKED_ID, "我喜欢的音乐", (String) null, (String) null, (List) null, 0L, (String) null, 124, (C3.g) null)) : list;
        int i7 = i5 & 2;
        C1314v c1314v = C1314v.f13647n;
        if (i7 == 0) {
            this.recent = c1314v;
        } else {
            this.recent = list2;
        }
        if ((i5 & 4) == 0) {
            this.downloads = c1314v;
        } else {
            this.downloads = list3;
        }
        if ((i5 & 8) == 0) {
            this.listenMs = 0L;
        } else {
            this.listenMs = j5;
        }
        this.playCount = (i5 & 16) == 0 ? C1315w.f13648n : map;
        if ((i5 & 32) == 0) {
            this.lastQueue = c1314v;
        } else {
            this.lastQueue = list4;
        }
        this.lastIndex = (i5 & 64) == 0 ? 0 : i6;
        if ((i5 & 128) == 0) {
            this.lastPositionMs = 0L;
        } else {
            this.lastPositionMs = j6;
        }
    }

    public LibraryData(List<UserPlaylist> list, List<Song> list2, List<DownloadedSong> list3, long j5, Map<String, Integer> map, List<Song> list4, int i5, long j6) {
        l.f(list, "playlists");
        l.f(list2, "recent");
        l.f(list3, "downloads");
        l.f(map, "playCount");
        l.f(list4, "lastQueue");
        this.playlists = list;
        this.recent = list2;
        this.downloads = list3;
        this.listenMs = j5;
        this.playCount = map;
        this.lastQueue = list4;
        this.lastIndex = i5;
        this.lastPositionMs = j6;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ LibraryData(java.util.List r14, java.util.List r15, java.util.List r16, long r17, java.util.Map r19, java.util.List r20, int r21, long r22, int r24, C3.g r25) {
        /*
            r13 = this;
            r0 = r24
            r1 = r0 & 1
            if (r1 == 0) goto L1e
            com.liuli.music.data.UserPlaylist r1 = new com.liuli.music.data.UserPlaylist
            r11 = 124(0x7c, float:1.74E-43)
            r12 = 0
            java.lang.String r3 = "liked"
            java.lang.String r4 = "我喜欢的音乐"
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r10 = 0
            r2 = r1
            r2.<init>(r3, r4, r5, r6, r7, r8, r10, r11, r12)
            java.util.List r1 = e4.l.G(r1)
            goto L1f
        L1e:
            r1 = r14
        L1f:
            r2 = r0 & 2
            p3.v r3 = p3.C1314v.f13647n
            if (r2 == 0) goto L27
            r2 = r3
            goto L28
        L27:
            r2 = r15
        L28:
            r4 = r0 & 4
            if (r4 == 0) goto L2e
            r4 = r3
            goto L30
        L2e:
            r4 = r16
        L30:
            r5 = r0 & 8
            r6 = 0
            if (r5 == 0) goto L38
            r8 = r6
            goto L3a
        L38:
            r8 = r17
        L3a:
            r5 = r0 & 16
            if (r5 == 0) goto L41
            p3.w r5 = p3.C1315w.f13648n
            goto L43
        L41:
            r5 = r19
        L43:
            r10 = r0 & 32
            if (r10 == 0) goto L48
            goto L4a
        L48:
            r3 = r20
        L4a:
            r10 = r0 & 64
            if (r10 == 0) goto L50
            r10 = 0
            goto L52
        L50:
            r10 = r21
        L52:
            r0 = r0 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L57
            goto L59
        L57:
            r6 = r22
        L59:
            r14 = r13
            r15 = r1
            r16 = r2
            r17 = r4
            r18 = r8
            r20 = r5
            r21 = r3
            r22 = r10
            r23 = r6
            r14.<init>(r15, r16, r17, r18, r20, r21, r22, r23)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.LibraryData.<init>(java.util.List, java.util.List, java.util.List, long, java.util.Map, java.util.List, int, long, int, C3.g):void");
    }
}
