/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】音源调度中心：聚合搜索、播放地址解析、歌单导入、备用源匹配
 * 【判断依据】界面文案 " 已在设置中暂停，请先到设置启用"
 * 【原始类名】com.liuli.music.data.source.SourceManager
 */
package com.liuli.music.data.source;

import C3.l;
import K3.m;
import K3.o;
import K3.v;
import Q3.AbstractC0448i;
import Q3.B;
import Q3.Q;
import Q3.T;
import Q3.z;
import com.liuli.music.data.AccountRepo;
import com.liuli.music.data.Http;
import com.liuli.music.data.LyricText;
import com.liuli.music.data.OriginTag;
import com.liuli.music.data.Quality;
import com.liuli.music.data.ResolvedUrl;
import com.liuli.music.data.SettingsRepo;
import com.liuli.music.data.Song;
import com.liuli.music.data.Source;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import o3.j;
import p3.AbstractC1288B;
import p3.AbstractC1306n;
import p3.AbstractC1307o;
import p3.AbstractC1308p;
import p3.C1314v;
import p3.C1315w;

/* loaded from: classes.dex */
public final class SourceManager {
    public static final int $stable = 8;
    private final z _resolvedQuality;
    private final AccountRepo accounts;
    private final List<MusicSource> all;
    private final BilibiliSource bilibili;
    private final ConcurrentHashMap<String, String> coverCache;
    private final List<MusicSource> extraSearchable;
    private final FivesingSource fivesing;
    private final Http http;
    private final KugouSource kugou;
    private final KuwoSource kuwo;
    private final ConcurrentHashMap<String, LyricText> lyricCache;
    private final ConcurrentHashMap<String, Song> matchCache;
    private final MiguSource migu;
    private final NeteaseSource netease;
    private final List<MusicSource> primarySearchable;
    private final QianqianSource qianqian;
    private final QishuiSource qishui;
    private final QQSource qq;
    private final Q resolvedQuality;
    private final SettingsRepo settings;
    private final ConcurrentHashMap<String, CachedUrl> urlCache;
    private final m urlRegex;

    /* loaded from: classes.dex */
    public static final class CachedUrl {
        private final long time;
        private final ResolvedUrl url;

        public CachedUrl(ResolvedUrl resolvedUrl, long j5) {
            l.f(resolvedUrl, "url");
            this.url = resolvedUrl;
            this.time = j5;
        }

        public static /* synthetic */ CachedUrl copy$default(CachedUrl cachedUrl, ResolvedUrl resolvedUrl, long j5, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                resolvedUrl = cachedUrl.url;
            }
            if ((i5 & 2) != 0) {
                j5 = cachedUrl.time;
            }
            return cachedUrl.copy(resolvedUrl, j5);
        }

        public final ResolvedUrl component1() {
            return this.url;
        }

        public final long component2() {
            return this.time;
        }

        public final CachedUrl copy(ResolvedUrl resolvedUrl, long j5) {
            l.f(resolvedUrl, "url");
            return new CachedUrl(resolvedUrl, j5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CachedUrl)) {
                return false;
            }
            CachedUrl cachedUrl = (CachedUrl) obj;
            return l.a(this.url, cachedUrl.url) && this.time == cachedUrl.time;
        }

        public final long getTime() {
            return this.time;
        }

        public final ResolvedUrl getUrl() {
            return this.url;
        }

        public int hashCode() {
            return Long.hashCode(this.time) + (this.url.hashCode() * 31);
        }

        public String toString() {
            return "CachedUrl(url=" + this.url + ", time=" + this.time + ")";
        }
    }

    public SourceManager(Http http, AccountRepo accountRepo, SettingsRepo settingsRepo) {
        l.f(http, "http");
        l.f(accountRepo, "accounts");
        l.f(settingsRepo, "settings");
        this.http = http;
        this.accounts = accountRepo;
        this.settings = settingsRepo;
        NeteaseSource neteaseSource = new NeteaseSource(http);
        this.netease = neteaseSource;
        QQSource qQSource = new QQSource(http);
        this.qq = qQSource;
        KugouSource kugouSource = new KugouSource(http);
        this.kugou = kugouSource;
        KuwoSource kuwoSource = new KuwoSource(http);
        this.kuwo = kuwoSource;
        BilibiliSource bilibiliSource = new BilibiliSource(http);
        this.bilibili = bilibiliSource;
        MiguSource miguSource = new MiguSource(http);
        this.migu = miguSource;
        FivesingSource fivesingSource = new FivesingSource(http);
        this.fivesing = fivesingSource;
        QianqianSource qianqianSource = new QianqianSource(http);
        this.qianqian = qianqianSource;
        QishuiSource qishuiSource = new QishuiSource(http);
        this.qishui = qishuiSource;
        List<MusicSource> W4 = AbstractC1307o.W(neteaseSource, qQSource, kugouSource, kuwoSource);
        this.primarySearchable = W4;
        List<MusicSource> W5 = AbstractC1307o.W(bilibiliSource, fivesingSource, qianqianSource, miguSource);
        this.extraSearchable = W5;
        this.all = AbstractC1306n.x0(AbstractC1306n.x0(W4, W5), e4.l.G(qishuiSource));
        this.urlCache = new ConcurrentHashMap<>();
        this.matchCache = new ConcurrentHashMap<>();
        this.lyricCache = new ConcurrentHashMap<>();
        this.coverCache = new ConcurrentHashMap<>();
        T b5 = AbstractC0448i.b(C1315w.f13648n);
        this._resolvedQuality = b5;
        this.resolvedQuality = new B(b5);
        this.urlRegex = new m("https?://[\\w\\-._~:/?#\\[\\]@!$&'()*+,;=%]+");
    }

    private static final boolean invalidate$lambda$21(Song song, String str) {
        l.f(str, "it");
        return v.g0(false, str, song.getKey());
    }

    private final List<Song> markOrigins(List<Song> list) {
        String str;
        Object obj;
        Object obj2;
        String firstArtist;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj3 : list) {
            String normTitle = Text.INSTANCE.normTitle(((Song) obj3).getTitle());
            Object obj4 = linkedHashMap.get(normTitle);
            if (obj4 == null) {
                obj4 = new ArrayList();
                linkedHashMap.put(normTitle, obj4);
            }
            ((List) obj4).add(obj3);
        }
        ArrayList arrayList = new ArrayList(AbstractC1308p.c0(list, 10));
        for (Song song : list) {
            if (song.getOrigin() == OriginTag.UNKNOWN) {
                List list2 = (List) linkedHashMap.get(Text.INSTANCE.normTitle(song.getTitle()));
                if (list2 == null) {
                    list2 = C1314v.f13647n;
                }
                Iterator it = list2.iterator();
                while (true) {
                    str = null;
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (((Song) obj).getOrigin() == OriginTag.ORIGINAL) {
                        break;
                    }
                }
                Song song2 = (Song) obj;
                if (song2 == null || (firstArtist = song2.getFirstArtist()) == null) {
                    Iterator it2 = list2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it2.next();
                        if (((Song) obj2).getOrigin() == OriginTag.UNKNOWN) {
                            break;
                        }
                    }
                    Song song3 = (Song) obj2;
                    if (song3 != null) {
                        str = song3.getFirstArtist();
                    }
                } else {
                    str = firstArtist;
                }
                if (list2.size() >= 2 || song2 != null) {
                    if (str != null && sameArtist(song.getFirstArtist(), str)) {
                        song = song.copy((r24 & 1) != 0 ? song.source : null, (r24 & 2) != 0 ? song.id : null, (r24 & 4) != 0 ? song.title : null, (r24 & 8) != 0 ? song.artist : null, (r24 & 16) != 0 ? song.album : null, (r24 & 32) != 0 ? song.durationMs : 0L, (r24 & 64) != 0 ? song.coverUrl : null, (r24 & 128) != 0 ? song.extra : null, (r24 & 256) != 0 ? song.origin : OriginTag.ORIGINAL, (r24 & 512) != 0 ? song.vip : false);
                    } else if (str != null) {
                        song = song.copy((r24 & 1) != 0 ? song.source : null, (r24 & 2) != 0 ? song.id : null, (r24 & 4) != 0 ? song.title : null, (r24 & 8) != 0 ? song.artist : null, (r24 & 16) != 0 ? song.album : null, (r24 & 32) != 0 ? song.durationMs : 0L, (r24 & 64) != 0 ? song.coverUrl : null, (r24 & 128) != 0 ? song.extra : null, (r24 & 256) != 0 ? song.origin : OriginTag.COVER, (r24 & 512) != 0 ? song.vip : false);
                    }
                }
            }
            arrayList.add(song);
        }
        return arrayList;
    }

    private final void publishQuality(String str, Quality quality) {
        T t4;
        Object value;
        Map map;
        z zVar = this._resolvedQuality;
        do {
            t4 = (T) zVar;
            value = t4.getValue();
            map = (Map) value;
            if (map.get(str) != quality) {
                map = AbstractC1288B.I(map, new j(str, quality));
            }
        } while (!t4.k(value, map));
    }

    private final boolean sameArtist(String str, String str2) {
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        l.e(lowerCase, "toLowerCase(...)");
        String e02 = v.e0(lowerCase, " ", "");
        String lowerCase2 = str2.toLowerCase(locale);
        l.e(lowerCase2, "toLowerCase(...)");
        String e03 = v.e0(lowerCase2, " ", "");
        return e02.length() > 0 && e03.length() > 0 && (e02.equals(e03) || o.l0(e03, e02) || o.l0(e02, e03));
    }

    private final double score(Song song, Song song2) {
        Text text = Text.INSTANCE;
        String normTitle = text.normTitle(song.getTitle());
        String normTitle2 = text.normTitle(song2.getTitle());
        double d5 = 0.0d;
        if (l.a(normTitle, normTitle2)) {
            d5 = 0.0d + 3;
        } else if (normTitle.length() > 0 && (o.l0(normTitle2, normTitle) || o.l0(normTitle, normTitle2))) {
            d5 = 1.5d;
        }
        if (sameArtist(song.getFirstArtist(), song2.getFirstArtist())) {
            d5 += 2;
        }
        if (song.getDurationMs() > 0 && song2.getDurationMs() > 0 && Math.abs(song.getDurationMs() - song2.getDurationMs()) < 5000) {
            d5++;
        }
        if (song2.getOrigin() == OriginTag.UNKNOWN || song2.getOrigin() == OriginTag.ORIGINAL) {
            d5 += 0.5d;
        }
        return song2.getVip() ? d5 - 0.5d : d5;
    }

    public final String cachedCover(String str) {
        l.f(str, "key");
        return this.coverCache.get(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object cover(com.liuli.music.data.Song r6, s3.InterfaceC1488d r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.liuli.music.data.source.SourceManager$cover$1
            if (r0 == 0) goto L13
            r0 = r7
            com.liuli.music.data.source.SourceManager$cover$1 r0 = (com.liuli.music.data.source.SourceManager$cover$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.liuli.music.data.source.SourceManager$cover$1 r0 = new com.liuli.music.data.source.SourceManager$cover$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            t3.a r1 = t3.a.f14864n
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r6 = r0.L$1
            com.liuli.music.data.Song r6 = (com.liuli.music.data.Song) r6
            java.lang.Object r0 = r0.L$0
            com.liuli.music.data.source.SourceManager r0 = (com.liuli.music.data.source.SourceManager) r0
            e3.d.a0(r7)     // Catch: java.lang.Throwable -> L30
            goto L7f
        L30:
            r7 = move-exception
            goto L88
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            e3.d.a0(r7)
            java.lang.String r7 = r6.getCoverUrl()
            if (r7 == 0) goto L58
            boolean r2 = K3.o.u0(r7)
            r2 = r2 ^ r3
            if (r2 == 0) goto L4b
            goto L4c
        L4b:
            r7 = r4
        L4c:
            if (r7 == 0) goto L58
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r0 = r5.coverCache
            java.lang.String r6 = r6.getKey()
            r0.put(r6, r7)
            return r7
        L58:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r7 = r5.coverCache
            java.lang.String r2 = r6.getKey()
            java.lang.Object r7 = r7.get(r2)
            java.lang.String r7 = (java.lang.String) r7
            if (r7 == 0) goto L67
            return r7
        L67:
            com.liuli.music.data.Source r7 = r6.getSource()     // Catch: java.lang.Throwable -> L82
            com.liuli.music.data.source.MusicSource r7 = r5.of(r7)     // Catch: java.lang.Throwable -> L82
            if (r7 == 0) goto L85
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L82
            r0.L$1 = r6     // Catch: java.lang.Throwable -> L82
            r0.label = r3     // Catch: java.lang.Throwable -> L82
            java.lang.Object r7 = r7.cover(r6, r0)     // Catch: java.lang.Throwable -> L82
            if (r7 != r1) goto L7e
            return r1
        L7e:
            r0 = r5
        L7f:
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> L30
            goto L8c
        L82:
            r7 = move-exception
            r0 = r5
            goto L88
        L85:
            r0 = r5
            r7 = r4
            goto L8c
        L88:
            o3.l r7 = e3.d.J(r7)
        L8c:
            boolean r1 = r7 instanceof o3.l
            if (r1 == 0) goto L91
            r7 = r4
        L91:
            java.lang.String r7 = (java.lang.String) r7
            if (r7 == 0) goto L9d
            boolean r1 = K3.o.u0(r7)
            r1 = r1 ^ r3
            if (r1 == 0) goto L9d
            r4 = r7
        L9d:
            if (r4 == 0) goto La8
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r7 = r0.coverCache
            java.lang.String r6 = r6.getKey()
            r7.put(r6, r4)
        La8:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.SourceManager.cover(com.liuli.music.data.Song, s3.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x021d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x01bc -> B:10:0x01c1). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object findAlternative(com.liuli.music.data.Song r19, s3.InterfaceC1488d r20) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.SourceManager.findAlternative(com.liuli.music.data.Song, s3.d):java.lang.Object");
    }

    public final BilibiliSource getBilibili() {
        return this.bilibili;
    }

    public final FivesingSource getFivesing() {
        return this.fivesing;
    }

    public final KugouSource getKugou() {
        return this.kugou;
    }

    public final KuwoSource getKuwo() {
        return this.kuwo;
    }

    public final MiguSource getMigu() {
        return this.migu;
    }

    public final NeteaseSource getNetease() {
        return this.netease;
    }

    public final QianqianSource getQianqian() {
        return this.qianqian;
    }

    public final QishuiSource getQishui() {
        return this.qishui;
    }

    public final QQSource getQq() {
        return this.qq;
    }

    public final Q getResolvedQuality() {
        return this.resolvedQuality;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object importFromShare(java.lang.String r14, s3.InterfaceC1488d r15) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.SourceManager.importFromShare(java.lang.String, s3.d):java.lang.Object");
    }

    public final void invalidate(Song song) {
        T t4;
        Object value;
        Map M4;
        l.f(song, "song");
        Set<String> keySet = this.urlCache.keySet();
        l.e(keySet, "<get-keys>(...)");
        Iterator<T> it = keySet.iterator();
        while (it.hasNext()) {
            if (Boolean.valueOf(invalidate$lambda$21(song, (String) it.next())).booleanValue()) {
                it.remove();
            }
        }
        z zVar = this._resolvedQuality;
        do {
            t4 = (T) zVar;
            value = t4.getValue();
            Map map = (Map) value;
            Object key = song.getKey();
            l.f(map, "<this>");
            M4 = AbstractC1288B.M(map);
            M4.remove(key);
            int size = M4.size();
            if (size == 0) {
                M4 = C1315w.f13648n;
            } else if (size == 1) {
                M4 = AbstractC1288B.N(M4);
            }
        } while (!t4.k(value, M4));
    }

    public final boolean isEnabled(Source source) {
        l.f(source, "source");
        return this.settings.getValue().isSourceEnabled(source);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object lyric(com.liuli.music.data.Song r9, s3.InterfaceC1488d r10) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.SourceManager.lyric(com.liuli.music.data.Song, s3.d):java.lang.Object");
    }

    public final MusicSource of(Source source) {
        Object obj;
        l.f(source, "source");
        Iterator<T> it = this.all.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((MusicSource) obj).getSource() == source) {
                break;
            }
        }
        return (MusicSource) obj;
    }

    public final List<MusicSource> orderedSearchSources() {
        Set J02 = AbstractC1306n.J0(this.accounts.getValue().loggedSources());
        ArrayList x02 = AbstractC1306n.x0(this.primarySearchable, this.extraSearchable);
        ArrayList arrayList = new ArrayList();
        Iterator it = x02.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (isEnabled(((MusicSource) next).getSource())) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty()) {
            arrayList = AbstractC1306n.x0(this.primarySearchable, this.extraSearchable);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (J02.contains(((MusicSource) obj).getSource())) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!J02.contains(((MusicSource) obj2).getSource())) {
                arrayList3.add(obj2);
            }
        }
        return AbstractC1306n.x0(arrayList2, arrayList3);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:13|(3:14|15|16)|17|18|19|20|(1:22)|23|(1:93)(1:25)|27|28) */
    /* JADX WARN: Can't wrap try/catch for region: R(15:1|(2:3|(12:5|6|(1:(1:(1:(1:(1:(13:13|14|15|16|17|18|19|20|(1:22)|23|(1:93)(1:25)|27|28)(2:99|100))(11:101|102|103|104|80|35|36|(1:38)|39|(1:72)|(2:45|28)(3:46|47|(8:49|50|51|52|53|54|55|(1:57)(10:59|17|18|19|20|(0)|23|(0)(0)|27|28))(7:67|20|(0)|23|(0)(0)|27|28))))(13:108|109|110|111|112|113|(1:115)|116|(1:134)|(7:123|(4:126|(2:128|129)(1:131)|130|124)|132|133|30|(2:32|(16:73|74|75|76|77|(1:79)|80|35|36|(0)|39|(1:41)|72|(0)|45|28)(10:34|35|36|(0)|39|(0)|72|(0)|45|28))|87)|(1:89)|(1:91)|92))(7:138|139|(3:142|143|(2:145|(1:147)(8:148|111|112|113|(0)|116|(1:118)|134))(6:150|113|(0)|116|(0)|134))|(8:121|123|(1:124)|132|133|30|(0)|87)|(0)|(0)|92))(4:153|154|155|156))(2:182|(2:188|(3:191|192|(1:194)(1:195))(7:190|159|160|(1:162)|163|(1:174)(1:167)|(2:169|(1:171)(7:172|139|(3:142|143|(0)(0))|(0)|(0)|(0)|92))(6:173|(0)|(0)|(0)|(0)|92)))(2:186|187))|157|158|159|160|(0)|163|(1:165)|174|(0)(0)))|199|6|(0)(0)|157|158|159|160|(0)|163|(0)|174|(0)(0)|(2:(0)|(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(16:(1:73)|74|75|76|77|(1:79)|80|35|36|(0)|39|(1:41)|72|(0)|45|28) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:49|50|51|52|53|54|55|(1:57)(10:59|17|18|19|20|(0)|23|(0)(0)|27|28)) */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0168, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0169, code lost:
    
        r18 = r13;
        r13 = r2;
        r2 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x030f, code lost:
    
        if ((!r0.getTrial()) == false) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x031c, code lost:
    
        if (r0 != null) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x02e4, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x02e5, code lost:
    
        r3 = r6;
        r6 = r9;
        r9 = r10;
        r10 = r13;
        r13 = r14;
        r14 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x02ec, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x028c, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x02e2, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01c9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01d5 A[Catch: all -> 0x01f3, TRY_LEAVE, TryCatch #1 {all -> 0x01f3, blocks: (B:143:0x01cb, B:145:0x01d5), top: B:142:0x01cb }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0314  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x02d9 -> B:17:0x02df). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x02f6 -> B:19:0x02fa). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x02f2 -> B:20:0x0300). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object resolve(com.liuli.music.data.Song r21, com.liuli.music.data.Quality r22, s3.InterfaceC1488d r23) {
        /*
            Method dump skipped, instructions count: 831
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.SourceManager.resolve(com.liuli.music.data.Song, com.liuli.music.data.Quality, s3.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object search(java.lang.String r11, com.liuli.music.data.Source r12, int r13, int r14, s3.InterfaceC1488d r15) {
        /*
            r10 = this;
            boolean r0 = r15 instanceof com.liuli.music.data.source.SourceManager$search$1
            if (r0 == 0) goto L13
            r0 = r15
            com.liuli.music.data.source.SourceManager$search$1 r0 = (com.liuli.music.data.source.SourceManager$search$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.liuli.music.data.source.SourceManager$search$1 r0 = new com.liuli.music.data.source.SourceManager$search$1
            r0.<init>(r10, r15)
        L18:
            java.lang.Object r15 = r0.result
            t3.a r1 = t3.a.f14864n
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r11 = r0.L$0
            com.liuli.music.data.source.SourceManager r11 = (com.liuli.music.data.source.SourceManager) r11
            e3.d.a0(r15)
            goto L87
        L2e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L36:
            java.lang.Object r11 = r0.L$0
            com.liuli.music.data.source.SourceManager r11 = (com.liuli.music.data.source.SourceManager) r11
            e3.d.a0(r15)
            goto L5c
        L3e:
            e3.d.a0(r15)
            if (r12 == 0) goto L70
            boolean r15 = r10.isEnabled(r12)
            if (r15 == 0) goto L60
            com.liuli.music.data.source.MusicSource r12 = r10.of(r12)
            C3.l.c(r12)
            r0.L$0 = r10
            r0.label = r4
            java.lang.Object r15 = r12.search(r11, r13, r14, r0)
            if (r15 != r1) goto L5b
            return r1
        L5b:
            r11 = r10
        L5c:
            com.liuli.music.data.SearchPage r15 = (com.liuli.music.data.SearchPage) r15
        L5e:
            r0 = r15
            goto L8a
        L60:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = r12.getLabel()
            java.lang.String r13 = " 已在设置中暂停，请先到设置启用"
            java.lang.String r12 = B1.s.h(r12, r13)
            r11.<init>(r12)
            throw r11
        L70:
            com.liuli.music.data.source.SourceManager$search$page0$1 r12 = new com.liuli.music.data.source.SourceManager$search$page0$1
            r9 = 0
            r4 = r12
            r5 = r10
            r6 = r14
            r7 = r13
            r8 = r11
            r4.<init>(r5, r6, r7, r8, r9)
            r0.L$0 = r10
            r0.label = r3
            java.lang.Object r15 = N3.AbstractC0419y.f(r12, r0)
            if (r15 != r1) goto L86
            return r1
        L86:
            r11 = r10
        L87:
            com.liuli.music.data.SearchPage r15 = (com.liuli.music.data.SearchPage) r15
            goto L5e
        L8a:
            java.util.List r12 = r0.getSongs()
            java.util.List r1 = r11.markOrigins(r12)
            r5 = 14
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            com.liuli.music.data.SearchPage r11 = com.liuli.music.data.SearchPage.copy$default(r0, r1, r2, r3, r4, r5, r6)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.SourceManager.search(java.lang.String, com.liuli.music.data.Source, int, int, s3.d):java.lang.Object");
    }
}
