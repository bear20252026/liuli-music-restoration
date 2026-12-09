/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】曲库仓储：收藏夹、喜欢、播放列表持久化
 * 【判断依据】界面文案 "新建收藏夹"
 * 【原始类名】com.liuli.music.data.LibraryRepo
 */
package com.liuli.music.data;

import C3.l;
import K3.o;
import L2.D;
import N3.AbstractC0419y;
import N3.G;
import N3.InterfaceC0417w;
import N3.Y;
import Q3.AbstractC0448i;
import Q3.B;
import Q3.Q;
import Q3.T;
import Q3.z;
import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import p3.AbstractC1288B;
import p3.AbstractC1291E;
import p3.AbstractC1306n;
import p3.AbstractC1308p;
import p3.AbstractC1312t;
import p3.C1314v;
import p3.C1316x;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class LibraryRepo {
    public static final String LIKED_ID = "liked";
    private final z _data;
    private final z _downloadedKeys;
    private final z _liked;
    private final Q data;
    private final Q downloadedKeys;
    private final File file;
    private final Q likedKeys;
    private volatile boolean loaded;
    private final Object lock;
    private Y saveJob;
    private final InterfaceC0417w scope;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(C3.g gVar) {
            this();
        }
    }

    public LibraryRepo(Context context, InterfaceC0417w interfaceC0417w) {
        l.f(context, "context");
        l.f(interfaceC0417w, "scope");
        this.scope = interfaceC0417w;
        this.file = new File(context.getFilesDir(), "library.json");
        T b5 = AbstractC0448i.b(new LibraryData((List) null, (List) null, (List) null, 0L, (Map) null, (List) null, 0, 0L, 255, (C3.g) null));
        this._data = b5;
        this.data = new B(b5);
        C1316x c1316x = C1316x.f13649n;
        T b6 = AbstractC0448i.b(c1316x);
        this._liked = b6;
        this.likedKeys = new B(b6);
        T b7 = AbstractC0448i.b(c1316x);
        this._downloadedKeys = b7;
        this.downloadedKeys = new B(b7);
        this.lock = new Object();
    }

    public static final LibraryData addDownload$lambda$27(DownloadedSong downloadedSong, LibraryData libraryData) {
        LibraryData copy;
        l.f(libraryData, "data");
        List G4 = e4.l.G(downloadedSong);
        List<DownloadedSong> downloads = libraryData.getDownloads();
        ArrayList arrayList = new ArrayList();
        for (Object obj : downloads) {
            if (!l.a(((DownloadedSong) obj).getSong().getKey(), downloadedSong.getSong().getKey())) {
                arrayList.add(obj);
            }
        }
        copy = libraryData.copy((r23 & 1) != 0 ? libraryData.playlists : null, (r23 & 2) != 0 ? libraryData.recent : null, (r23 & 4) != 0 ? libraryData.downloads : AbstractC1306n.x0(G4, arrayList), (r23 & 8) != 0 ? libraryData.listenMs : 0L, (r23 & 16) != 0 ? libraryData.playCount : null, (r23 & 32) != 0 ? libraryData.lastQueue : null, (r23 & 64) != 0 ? libraryData.lastIndex : 0, (r23 & 128) != 0 ? libraryData.lastPositionMs : 0L);
        return copy;
    }

    public static final LibraryData addListen$lambda$23(long j5, LibraryData libraryData) {
        LibraryData copy;
        l.f(libraryData, "it");
        copy = libraryData.copy((r23 & 1) != 0 ? libraryData.playlists : null, (r23 & 2) != 0 ? libraryData.recent : null, (r23 & 4) != 0 ? libraryData.downloads : null, (r23 & 8) != 0 ? libraryData.listenMs : libraryData.getListenMs() + j5, (r23 & 16) != 0 ? libraryData.playCount : null, (r23 & 32) != 0 ? libraryData.lastQueue : null, (r23 & 64) != 0 ? libraryData.lastIndex : 0, (r23 & 128) != 0 ? libraryData.lastPositionMs : 0L);
        return copy;
    }

    public static final LibraryData addRecent$lambda$21(Song song, LibraryData libraryData) {
        LibraryData copy;
        l.f(libraryData, "d");
        List G4 = e4.l.G(song);
        List<Song> recent = libraryData.getRecent();
        ArrayList arrayList = new ArrayList();
        for (Object obj : recent) {
            if (!l.a(((Song) obj).getKey(), song.getKey())) {
                arrayList.add(obj);
            }
        }
        List B02 = AbstractC1306n.B0(AbstractC1306n.x0(G4, arrayList), 300);
        Map<String, Integer> playCount = libraryData.getPlayCount();
        String key = song.getKey();
        Integer num = libraryData.getPlayCount().get(song.getKey());
        copy = libraryData.copy((r23 & 1) != 0 ? libraryData.playlists : null, (r23 & 2) != 0 ? libraryData.recent : B02, (r23 & 4) != 0 ? libraryData.downloads : null, (r23 & 8) != 0 ? libraryData.listenMs : 0L, (r23 & 16) != 0 ? libraryData.playCount : AbstractC1288B.I(playCount, new o3.j(key, Integer.valueOf((num != null ? num.intValue() : 0) + 1))), (r23 & 32) != 0 ? libraryData.lastQueue : null, (r23 & 64) != 0 ? libraryData.lastIndex : 0, (r23 & 128) != 0 ? libraryData.lastPositionMs : 0L);
        return copy;
    }

    public static final LibraryData addToPlaylist$lambda$16(String str, List list, LibraryData libraryData) {
        LibraryData copy;
        l.f(libraryData, "d");
        List<UserPlaylist> playlists = libraryData.getPlaylists();
        ArrayList arrayList = new ArrayList(AbstractC1308p.c0(playlists, 10));
        for (UserPlaylist userPlaylist : playlists) {
            if (l.a(userPlaylist.getId(), str)) {
                List<Song> songs = userPlaylist.getSongs();
                ArrayList arrayList2 = new ArrayList(AbstractC1308p.c0(songs, 10));
                Iterator<T> it = songs.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((Song) it.next()).getKey());
                }
                HashSet D02 = AbstractC1306n.D0(arrayList2);
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : list) {
                    if (!D02.contains(((Song) obj).getKey())) {
                        arrayList3.add(obj);
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (hashSet.add(((Song) next).getKey())) {
                        arrayList4.add(next);
                    }
                }
                userPlaylist = userPlaylist.copy((r18 & 1) != 0 ? userPlaylist.id : null, (r18 & 2) != 0 ? userPlaylist.name : null, (r18 & 4) != 0 ? userPlaylist.desc : null, (r18 & 8) != 0 ? userPlaylist.coverUrl : null, (r18 & 16) != 0 ? userPlaylist.songs : AbstractC1306n.x0(arrayList4, userPlaylist.getSongs()), (r18 & 32) != 0 ? userPlaylist.createdAt : 0L, (r18 & 64) != 0 ? userPlaylist.importedFrom : null);
            }
            arrayList.add(userPlaylist);
        }
        copy = libraryData.copy((r23 & 1) != 0 ? libraryData.playlists : arrayList, (r23 & 2) != 0 ? libraryData.recent : null, (r23 & 4) != 0 ? libraryData.downloads : null, (r23 & 8) != 0 ? libraryData.listenMs : 0L, (r23 & 16) != 0 ? libraryData.playCount : null, (r23 & 32) != 0 ? libraryData.lastQueue : null, (r23 & 64) != 0 ? libraryData.lastIndex : 0, (r23 & 128) != 0 ? libraryData.lastPositionMs : 0L);
        return copy;
    }

    public static final LibraryData clearRecent$lambda$22(LibraryData libraryData) {
        LibraryData copy;
        l.f(libraryData, "it");
        copy = libraryData.copy((r23 & 1) != 0 ? libraryData.playlists : null, (r23 & 2) != 0 ? libraryData.recent : C1314v.f13647n, (r23 & 4) != 0 ? libraryData.downloads : null, (r23 & 8) != 0 ? libraryData.listenMs : 0L, (r23 & 16) != 0 ? libraryData.playCount : null, (r23 & 32) != 0 ? libraryData.lastQueue : null, (r23 & 64) != 0 ? libraryData.lastIndex : 0, (r23 & 128) != 0 ? libraryData.lastPositionMs : 0L);
        return copy;
    }

    public static /* synthetic */ String createPlaylist$default(LibraryRepo libraryRepo, String str, String str2, List list, String str3, String str4, int i5, Object obj) {
        String str5 = (i5 & 2) != 0 ? "" : str2;
        if ((i5 & 4) != 0) {
            list = C1314v.f13647n;
        }
        List list2 = list;
        if ((i5 & 8) != 0) {
            str3 = null;
        }
        return libraryRepo.createPlaylist(str, str5, list2, str3, (i5 & 16) != 0 ? "" : str4);
    }

    public static final LibraryData createPlaylist$lambda$7(String str, String str2, String str3, String str4, List list, String str5, LibraryData libraryData) {
        LibraryData copy;
        l.f(libraryData, "d");
        List<UserPlaylist> playlists = libraryData.getPlaylists();
        String str6 = o.u0(str2) ? "新建收藏夹" : str2;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (hashSet.add(((Song) obj).getKey())) {
                arrayList.add(obj);
            }
        }
        copy = libraryData.copy((r23 & 1) != 0 ? libraryData.playlists : AbstractC1306n.y0(playlists, new UserPlaylist(str, str6, str3, str4, arrayList, 0L, str5, 32, (C3.g) null)), (r23 & 2) != 0 ? libraryData.recent : null, (r23 & 4) != 0 ? libraryData.downloads : null, (r23 & 8) != 0 ? libraryData.listenMs : 0L, (r23 & 16) != 0 ? libraryData.playCount : null, (r23 & 32) != 0 ? libraryData.lastQueue : null, (r23 & 64) != 0 ? libraryData.lastIndex : 0, (r23 & 128) != 0 ? libraryData.lastPositionMs : 0L);
        return copy;
    }

    public static final LibraryData deletePlaylist$lambda$11(String str, LibraryData libraryData) {
        LibraryData copy;
        l.f(libraryData, "d");
        List<UserPlaylist> playlists = libraryData.getPlaylists();
        ArrayList arrayList = new ArrayList();
        for (Object obj : playlists) {
            if (!l.a(((UserPlaylist) obj).getId(), str)) {
                arrayList.add(obj);
            }
        }
        copy = libraryData.copy((r23 & 1) != 0 ? libraryData.playlists : arrayList, (r23 & 2) != 0 ? libraryData.recent : null, (r23 & 4) != 0 ? libraryData.downloads : null, (r23 & 8) != 0 ? libraryData.listenMs : 0L, (r23 & 16) != 0 ? libraryData.playCount : null, (r23 & 32) != 0 ? libraryData.lastQueue : null, (r23 & 64) != 0 ? libraryData.lastIndex : 0, (r23 & 128) != 0 ? libraryData.lastPositionMs : 0L);
        return copy;
    }

    private final void mutate(B3.c cVar) {
        synchronized (this.lock) {
            set$default(this, (LibraryData) cVar.invoke(((T) this._data).getValue()), false, 2, null);
        }
    }

    public static final LibraryData removeDownload$lambda$29(String str, LibraryData libraryData) {
        LibraryData copy;
        l.f(libraryData, "d");
        List<DownloadedSong> downloads = libraryData.getDownloads();
        ArrayList arrayList = new ArrayList();
        for (Object obj : downloads) {
            if (!l.a(((DownloadedSong) obj).getSong().getKey(), str)) {
                arrayList.add(obj);
            }
        }
        copy = libraryData.copy((r23 & 1) != 0 ? libraryData.playlists : null, (r23 & 2) != 0 ? libraryData.recent : null, (r23 & 4) != 0 ? libraryData.downloads : arrayList, (r23 & 8) != 0 ? libraryData.listenMs : 0L, (r23 & 16) != 0 ? libraryData.playCount : null, (r23 & 32) != 0 ? libraryData.lastQueue : null, (r23 & 64) != 0 ? libraryData.lastIndex : 0, (r23 & 128) != 0 ? libraryData.lastPositionMs : 0L);
        return copy;
    }

    public static final LibraryData removeFromPlaylist$lambda$19(List list, String str, LibraryData libraryData) {
        LibraryData copy;
        l.f(libraryData, "d");
        HashSet D02 = AbstractC1306n.D0(list);
        List<UserPlaylist> playlists = libraryData.getPlaylists();
        ArrayList arrayList = new ArrayList(AbstractC1308p.c0(playlists, 10));
        for (UserPlaylist userPlaylist : playlists) {
            if (l.a(userPlaylist.getId(), str)) {
                List<Song> songs = userPlaylist.getSongs();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : songs) {
                    if (!D02.contains(((Song) obj).getKey())) {
                        arrayList2.add(obj);
                    }
                }
                userPlaylist = userPlaylist.copy((r18 & 1) != 0 ? userPlaylist.id : null, (r18 & 2) != 0 ? userPlaylist.name : null, (r18 & 4) != 0 ? userPlaylist.desc : null, (r18 & 8) != 0 ? userPlaylist.coverUrl : null, (r18 & 16) != 0 ? userPlaylist.songs : arrayList2, (r18 & 32) != 0 ? userPlaylist.createdAt : 0L, (r18 & 64) != 0 ? userPlaylist.importedFrom : null);
            }
            arrayList.add(userPlaylist);
        }
        copy = libraryData.copy((r23 & 1) != 0 ? libraryData.playlists : arrayList, (r23 & 2) != 0 ? libraryData.recent : null, (r23 & 4) != 0 ? libraryData.downloads : null, (r23 & 8) != 0 ? libraryData.listenMs : 0L, (r23 & 16) != 0 ? libraryData.playCount : null, (r23 & 32) != 0 ? libraryData.lastQueue : null, (r23 & 64) != 0 ? libraryData.lastIndex : 0, (r23 & 128) != 0 ? libraryData.lastPositionMs : 0L);
        return copy;
    }

    public static final LibraryData renamePlaylist$lambda$9(String str, String str2, String str3, LibraryData libraryData) {
        LibraryData copy;
        l.f(libraryData, "d");
        List<UserPlaylist> playlists = libraryData.getPlaylists();
        ArrayList arrayList = new ArrayList(AbstractC1308p.c0(playlists, 10));
        for (UserPlaylist userPlaylist : playlists) {
            if (l.a(userPlaylist.getId(), str)) {
                userPlaylist = userPlaylist.copy((r18 & 1) != 0 ? userPlaylist.id : null, (r18 & 2) != 0 ? userPlaylist.name : str2, (r18 & 4) != 0 ? userPlaylist.desc : str3, (r18 & 8) != 0 ? userPlaylist.coverUrl : null, (r18 & 16) != 0 ? userPlaylist.songs : null, (r18 & 32) != 0 ? userPlaylist.createdAt : 0L, (r18 & 64) != 0 ? userPlaylist.importedFrom : null);
            }
            arrayList.add(userPlaylist);
        }
        copy = libraryData.copy((r23 & 1) != 0 ? libraryData.playlists : arrayList, (r23 & 2) != 0 ? libraryData.recent : null, (r23 & 4) != 0 ? libraryData.downloads : null, (r23 & 8) != 0 ? libraryData.listenMs : 0L, (r23 & 16) != 0 ? libraryData.playCount : null, (r23 & 32) != 0 ? libraryData.lastQueue : null, (r23 & 64) != 0 ? libraryData.lastIndex : 0, (r23 & 128) != 0 ? libraryData.lastPositionMs : 0L);
        return copy;
    }

    public static final LibraryData saveQueue$lambda$24(List list, int i5, long j5, LibraryData libraryData) {
        LibraryData copy;
        l.f(libraryData, "it");
        copy = libraryData.copy((r23 & 1) != 0 ? libraryData.playlists : null, (r23 & 2) != 0 ? libraryData.recent : null, (r23 & 4) != 0 ? libraryData.downloads : null, (r23 & 8) != 0 ? libraryData.listenMs : 0L, (r23 & 16) != 0 ? libraryData.playCount : null, (r23 & 32) != 0 ? libraryData.lastQueue : AbstractC1306n.B0(list, 500), (r23 & 64) != 0 ? libraryData.lastIndex : i5, (r23 & 128) != 0 ? libraryData.lastPositionMs : j5);
        return copy;
    }

    private final void scheduleSave() {
        Y y2 = this.saveJob;
        if (y2 != null) {
            y2.c(null);
        }
        InterfaceC0417w interfaceC0417w = this.scope;
        U3.e eVar = G.f6020a;
        this.saveJob = AbstractC0419y.s(interfaceC0417w, U3.d.f7299p, null, new LibraryRepo$scheduleSave$1(this, null), 2);
    }

    public final void set(LibraryData libraryData, boolean z4) {
        Object obj;
        Object obj2;
        List<Song> songs;
        ((T) this._data).l(libraryData);
        z zVar = this._liked;
        Iterator<T> it = libraryData.getPlaylists().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (l.a(((UserPlaylist) obj).getId(), LIKED_ID)) {
                    break;
                }
            }
        }
        UserPlaylist userPlaylist = (UserPlaylist) obj;
        if (userPlaylist == null || (songs = userPlaylist.getSongs()) == null) {
            obj2 = C1316x.f13649n;
        } else {
            ArrayList arrayList = new ArrayList(AbstractC1308p.c0(songs, 10));
            Iterator<T> it2 = songs.iterator();
            while (it2.hasNext()) {
                arrayList.add(((Song) it2.next()).getKey());
            }
            obj2 = AbstractC1306n.D0(arrayList);
        }
        T t4 = (T) zVar;
        t4.getClass();
        t4.m(null, obj2);
        z zVar2 = this._downloadedKeys;
        List<DownloadedSong> downloads = libraryData.getDownloads();
        ArrayList arrayList2 = new ArrayList(AbstractC1308p.c0(downloads, 10));
        Iterator<T> it3 = downloads.iterator();
        while (it3.hasNext()) {
            arrayList2.add(((DownloadedSong) it3.next()).getSong().getKey());
        }
        HashSet D02 = AbstractC1306n.D0(arrayList2);
        T t5 = (T) zVar2;
        t5.getClass();
        t5.m(null, D02);
        if (z4) {
            scheduleSave();
        }
    }

    public static /* synthetic */ void set$default(LibraryRepo libraryRepo, LibraryData libraryData, boolean z4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            z4 = true;
        }
        libraryRepo.set(libraryData, z4);
    }

    public final void addDownload(DownloadedSong downloadedSong) {
        l.f(downloadedSong, "d");
        mutate(new N2.b(5, downloadedSong));
    }

    public final void addListen(long j5) {
        mutate(new h(j5, 0));
    }

    public final void addRecent(Song song) {
        l.f(song, "song");
        mutate(new N2.b(6, song));
    }

    public final void addToPlaylist(String str, List<Song> list) {
        l.f(str, "id");
        l.f(list, "songs");
        mutate(new g(str, list));
    }

    public final void clearRecent() {
        mutate(new d(1));
    }

    public final String createPlaylist(final String str, final String str2, final List<Song> list, final String str3, final String str4) {
        l.f(str, "name");
        l.f(str2, "desc");
        l.f(list, "songs");
        l.f(str4, "from");
        final String uuid = UUID.randomUUID().toString();
        l.e(uuid, "toString(...)");
        mutate(new B3.c() { // from class: com.liuli.music.data.j
            @Override // B3.c
            public final Object invoke(Object obj) {
                LibraryData createPlaylist$lambda$7;
                createPlaylist$lambda$7 = LibraryRepo.createPlaylist$lambda$7(uuid, str, str2, str3, list, str4, (LibraryData) obj);
                return createPlaylist$lambda$7;
            }
        });
        return uuid;
    }

    public final void deletePlaylist(String str) {
        l.f(str, "id");
        if (str.equals(LIKED_ID)) {
            return;
        }
        mutate(new D(str, 2));
    }

    public final DownloadedSong download(String str) {
        Object obj;
        l.f(str, "key");
        Iterator<T> it = ((LibraryData) ((T) this._data).getValue()).getDownloads().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (l.a(((DownloadedSong) obj).getSong().getKey(), str)) {
                break;
            }
        }
        return (DownloadedSong) obj;
    }

    public final Q getData() {
        return this.data;
    }

    public final Q getDownloadedKeys() {
        return this.downloadedKeys;
    }

    public final Q getLikedKeys() {
        return this.likedKeys;
    }

    public final boolean getLoaded() {
        return this.loaded;
    }

    public final boolean isLiked(Song song) {
        l.f(song, "song");
        return ((Set) ((T) this._liked).getValue()).contains(song.getKey());
    }

    public final Object load(InterfaceC1488d interfaceC1488d) {
        U3.e eVar = G.f6020a;
        Object B4 = AbstractC0419y.B(U3.d.f7299p, new LibraryRepo$load$2(this, null), interfaceC1488d);
        return B4 == t3.a.f14864n ? B4 : o3.z.f13166a;
    }

    public final UserPlaylist playlist(String str) {
        Object obj;
        l.f(str, "id");
        Iterator<T> it = ((LibraryData) ((T) this._data).getValue()).getPlaylists().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (l.a(((UserPlaylist) obj).getId(), str)) {
                break;
            }
        }
        return (UserPlaylist) obj;
    }

    public final void removeDownload(String str) {
        l.f(str, "key");
        mutate(new D(str, 3));
    }

    public final void removeFromPlaylist(String str, List<String> list) {
        l.f(str, "id");
        l.f(list, "keys");
        mutate(new g(list, str));
    }

    public final void renamePlaylist(String str, String str2, String str3) {
        l.f(str, "id");
        l.f(str2, "name");
        l.f(str3, "desc");
        mutate(new b(str, 3, str2, str3));
    }

    public final void saveQueue(final List<Song> list, final int i5, final long j5) {
        l.f(list, "queue");
        mutate(new B3.c() { // from class: com.liuli.music.data.i
            @Override // B3.c
            public final Object invoke(Object obj) {
                LibraryData saveQueue$lambda$24;
                saveQueue$lambda$24 = LibraryRepo.saveQueue$lambda$24(list, i5, j5, (LibraryData) obj);
                return saveQueue$lambda$24;
            }
        });
    }

    public final List<Song> tasteSeeds() {
        final LibraryData libraryData = (LibraryData) ((T) this._data).getValue();
        List<UserPlaylist> playlists = libraryData.getPlaylists();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = playlists.iterator();
        while (it.hasNext()) {
            AbstractC1312t.e0(arrayList, ((UserPlaylist) it.next()).getSongs());
        }
        ArrayList x02 = AbstractC1306n.x0(arrayList, AbstractC1306n.B0(AbstractC1306n.A0(libraryData.getRecent(), new Comparator() { // from class: com.liuli.music.data.LibraryRepo$tasteSeeds$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t4, T t5) {
                Integer num = LibraryData.this.getPlayCount().get(((Song) t5).getKey());
                Integer valueOf = Integer.valueOf(num != null ? num.intValue() : 0);
                Integer num2 = LibraryData.this.getPlayCount().get(((Song) t4).getKey());
                return AbstractC1291E.k(valueOf, Integer.valueOf(num2 != null ? num2.intValue() : 0));
            }
        }), 50));
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = x02.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (hashSet.add(((Song) next).getKey())) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    public final boolean toggleLike(Song song) {
        l.f(song, "song");
        boolean isLiked = isLiked(song);
        if (isLiked) {
            removeFromPlaylist(LIKED_ID, e4.l.G(song.getKey()));
        } else {
            addToPlaylist(LIKED_ID, e4.l.G(song));
        }
        return !isLiked;
    }
}
