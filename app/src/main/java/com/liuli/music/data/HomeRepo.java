/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】首页数据：Banner、分类歌单、每日推荐、榜单，含分阶段刷新
 * 【原始类名】com.liuli.music.data.HomeRepo
 */
package com.liuli.music.data;

import B1.s;
import C3.l;
import N3.AbstractC0419y;
import N3.G;
import Q3.AbstractC0448i;
import Q3.B;
import Q3.Q;
import Q3.T;
import Q3.z;
import a.AbstractC0474a;
import a4.f0;
import android.content.Context;
import com.liuli.music.data.Timed;
import com.liuli.music.data.source.SourceManager;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import p3.C1314v;
import p3.C1315w;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class HomeRepo {
    private static final long HOUR = 3600000;
    private final z _banners;
    private final z _catPlaylists;
    private final z _daily;
    private final z _hot;
    private final z _ready;
    private final z _refreshing;
    private final z _stage;
    private final z _toplists;
    private final W3.a bannerSer;
    private final Q banners;
    private final Q catPlaylists;
    private final Q daily;
    private final W3.a dailySer;
    private final File dir;
    private boolean hadCache;
    private final Q hotSearch;
    private final W3.a plSer;
    private final Q ready;
    private final RecommendEngine recommend;
    private final V3.a refreshLock;
    private final Q refreshing;
    private final W3.a songListSer;
    private final SourceManager sources;
    private final Q stage;
    private final W3.a strSer;
    private final Q toplists;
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

    public HomeRepo(Context context, SourceManager sourceManager, RecommendEngine recommendEngine) {
        l.f(context, "context");
        l.f(sourceManager, "sources");
        l.f(recommendEngine, "recommend");
        this.sources = sourceManager;
        this.recommend = recommendEngine;
        File file = new File(context.getFilesDir(), "home_cache");
        file.mkdirs();
        this.dir = file;
        C1314v c1314v = C1314v.f13647n;
        T b5 = AbstractC0448i.b(c1314v);
        this._banners = b5;
        this.banners = new B(b5);
        T b6 = AbstractC0448i.b(c1314v);
        this._toplists = b6;
        this.toplists = new B(b6);
        T b7 = AbstractC0448i.b(C1315w.f13648n);
        this._catPlaylists = b7;
        this.catPlaylists = new B(b7);
        T b8 = AbstractC0448i.b(null);
        this._daily = b8;
        this.daily = new B(b8);
        T b9 = AbstractC0448i.b(c1314v);
        this._hot = b9;
        this.hotSearch = new B(b9);
        T b10 = AbstractC0448i.b(LoadStage.LIBRARY);
        this._stage = b10;
        this.stage = new B(b10);
        T b11 = AbstractC0448i.b(Boolean.FALSE);
        this._ready = b11;
        this.ready = new B(b11);
        T b12 = AbstractC0448i.b(null);
        this._refreshing = b12;
        this.refreshing = new B(b12);
        this.refreshLock = V3.d.a();
        Timed.Companion companion = Timed.Companion;
        this.bannerSer = companion.serializer(AbstractC0474a.c(Banner.Companion.serializer()));
        this.plSer = companion.serializer(AbstractC0474a.c(PlaylistInfo.Companion.serializer()));
        this.dailySer = companion.serializer(DailyData.Companion.serializer());
        this.strSer = companion.serializer(AbstractC0474a.c(f0.f8120a));
        this.songListSer = companion.serializer(AbstractC0474a.c(Song.Companion.serializer()));
    }

    private final boolean fresh(Timed<?> timed, long j5) {
        return timed != null && System.currentTimeMillis() - timed.getTime() < j5;
    }

    public static /* synthetic */ Object loadStyle$default(HomeRepo homeRepo, StyleDef styleDef, boolean z4, InterfaceC1488d interfaceC1488d, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            z4 = false;
        }
        return homeRepo.loadStyle(styleDef, z4, interfaceC1488d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> Timed<T> read(String str, W3.a aVar) {
        Object J4;
        File file = new File(this.dir, s.h(str, ".json"));
        if (!file.exists()) {
            return null;
        }
        try {
            J4 = (Timed) JsonKt.getAppJson().a(z3.h.D(file), aVar);
        } catch (Throwable th) {
            J4 = e3.d.J(th);
        }
        return (Timed) (J4 instanceof o3.l ? null : J4);
    }

    public static /* synthetic */ Object refreshGradually$default(HomeRepo homeRepo, boolean z4, InterfaceC1488d interfaceC1488d, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z4 = false;
        }
        return homeRepo.refreshGradually(z4, interfaceC1488d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object section(java.lang.String r5, B3.c r6, s3.InterfaceC1488d r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.liuli.music.data.HomeRepo$section$1
            if (r0 == 0) goto L13
            r0 = r7
            com.liuli.music.data.HomeRepo$section$1 r0 = (com.liuli.music.data.HomeRepo$section$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.liuli.music.data.HomeRepo$section$1 r0 = new com.liuli.music.data.HomeRepo$section$1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.result
            t3.a r1 = t3.a.f14864n
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.L$0
            com.liuli.music.data.HomeRepo r5 = (com.liuli.music.data.HomeRepo) r5
            e3.d.a0(r7)     // Catch: java.lang.Throwable -> L2b
            goto L51
        L2b:
            r6 = move-exception
            goto L4e
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            e3.d.a0(r7)
            Q3.z r7 = r4._refreshing
            Q3.T r7 = (Q3.T) r7
            r7.l(r5)
            r0.L$0 = r4     // Catch: java.lang.Throwable -> L4c
            r0.label = r3     // Catch: java.lang.Throwable -> L4c
            java.lang.Object r5 = r6.invoke(r0)     // Catch: java.lang.Throwable -> L4c
            if (r5 != r1) goto L4a
            return r1
        L4a:
            r5 = r4
            goto L51
        L4c:
            r6 = move-exception
            r5 = r4
        L4e:
            e3.d.J(r6)
        L51:
            Q3.z r5 = r5._refreshing
            r6 = 0
            Q3.T r5 = (Q3.T) r5
            r5.l(r6)
            o3.z r5 = o3.z.f13166a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.HomeRepo.section(java.lang.String, B3.c, s3.d):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> void write(String str, W3.a aVar, T t4) {
        try {
            z3.h.F(new File(this.dir, str + ".json"), JsonKt.getAppJson().b(aVar, new Timed(System.currentTimeMillis(), t4)));
        } catch (Throwable th) {
            e3.d.J(th);
        }
    }

    public final List<Song> cachedStyle(String str) {
        l.f(str, "id");
        Timed read = read("style_".concat(str), this.songListSer);
        if (read != null) {
            return (List) read.getData();
        }
        return null;
    }

    public final void clearDiskCache() {
        File[] listFiles = this.dir.listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                file.delete();
            }
        }
    }

    public final long diskCacheSize() {
        File[] listFiles = this.dir.listFiles();
        long j5 = 0;
        if (listFiles != null) {
            for (File file : listFiles) {
                j5 += file.length();
            }
        }
        return j5;
    }

    public final Q getBanners() {
        return this.banners;
    }

    public final Q getCatPlaylists() {
        return this.catPlaylists;
    }

    public final Q getDaily() {
        return this.daily;
    }

    public final boolean getHadCache() {
        return this.hadCache;
    }

    public final Q getHotSearch() {
        return this.hotSearch;
    }

    public final Q getReady() {
        return this.ready;
    }

    public final Q getRefreshing() {
        return this.refreshing;
    }

    public final Q getStage() {
        return this.stage;
    }

    public final Q getToplists() {
        return this.toplists;
    }

    public final Object loadCache(InterfaceC1488d interfaceC1488d) {
        U3.e eVar = G.f6020a;
        Object B4 = AbstractC0419y.B(U3.d.f7299p, new HomeRepo$loadCache$2(this, null), interfaceC1488d);
        return B4 == t3.a.f14864n ? B4 : o3.z.f13166a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadStyle(com.liuli.music.data.StyleDef r8, boolean r9, s3.InterfaceC1488d r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.liuli.music.data.HomeRepo$loadStyle$1
            if (r0 == 0) goto L13
            r0 = r10
            com.liuli.music.data.HomeRepo$loadStyle$1 r0 = (com.liuli.music.data.HomeRepo$loadStyle$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.liuli.music.data.HomeRepo$loadStyle$1 r0 = new com.liuli.music.data.HomeRepo$loadStyle$1
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.result
            t3.a r1 = t3.a.f14864n
            int r2 = r0.label
            java.lang.String r3 = "style_"
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 != r4) goto L31
            java.lang.Object r8 = r0.L$1
            com.liuli.music.data.StyleDef r8 = (com.liuli.music.data.StyleDef) r8
            java.lang.Object r9 = r0.L$0
            com.liuli.music.data.HomeRepo r9 = (com.liuli.music.data.HomeRepo) r9
            e3.d.a0(r10)
            goto L7d
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L39:
            e3.d.a0(r10)
            java.lang.String r10 = r8.getId()
            java.lang.String r10 = f1.AbstractC0703a.h(r3, r10)
            W3.a r2 = r7.songListSer
            com.liuli.music.data.Timed r10 = r7.read(r10, r2)
            if (r9 != 0) goto L69
            if (r10 == 0) goto L69
            r5 = 72000000(0x44aa200, double:3.55727265E-316)
            boolean r9 = r7.fresh(r10, r5)
            if (r9 == 0) goto L69
            java.lang.Object r9 = r10.getData()
            java.util.Collection r9 = (java.util.Collection) r9
            boolean r9 = r9.isEmpty()
            r9 = r9 ^ r4
            if (r9 == 0) goto L69
            java.lang.Object r8 = r10.getData()
            return r8
        L69:
            com.liuli.music.data.RecommendEngine r9 = r7.recommend
            java.lang.String r10 = r7.today()
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r4
            java.lang.Object r10 = r9.buildStyle(r8, r10, r0)
            if (r10 != r1) goto L7c
            return r1
        L7c:
            r9 = r7
        L7d:
            java.util.List r10 = (java.util.List) r10
            boolean r0 = r10.isEmpty()
            r0 = r0 ^ r4
            if (r0 == 0) goto L93
            java.lang.String r8 = r8.getId()
            java.lang.String r8 = f1.AbstractC0703a.h(r3, r8)
            W3.a r0 = r9.songListSer
            r9.write(r8, r0, r10)
        L93:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.HomeRepo.loadStyle(com.liuli.music.data.StyleDef, boolean, s3.d):java.lang.Object");
    }

    public final void markReady() {
        z zVar = this._ready;
        Boolean bool = Boolean.TRUE;
        T t4 = (T) zVar;
        t4.getClass();
        t4.m(null, bool);
    }

    public final Object refreshDaily(InterfaceC1488d interfaceC1488d) {
        Object section = section("daily", new HomeRepo$refreshDaily$2(this, null), interfaceC1488d);
        return section == t3.a.f14864n ? section : o3.z.f13166a;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0029. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x00d9: MOVE (r2 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:139:0x00d9 */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0167 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0154 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x02cb A[Catch: all -> 0x0041, TryCatch #0 {all -> 0x0041, blocks: (B:13:0x003c, B:14:0x02e2, B:24:0x02bb, B:26:0x02cb, B:39:0x026f, B:41:0x0287, B:43:0x0293, B:44:0x0299, B:48:0x02a6, B:58:0x0259, B:80:0x01f2, B:81:0x01ff), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0287 A[Catch: all -> 0x0041, TryCatch #0 {all -> 0x0041, blocks: (B:13:0x003c, B:14:0x02e2, B:24:0x02bb, B:26:0x02cb, B:39:0x026f, B:41:0x0287, B:43:0x0293, B:44:0x0299, B:48:0x02a6, B:58:0x0259, B:80:0x01f2, B:81:0x01ff), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02b7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0268 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x018f A[Catch: all -> 0x007d, TryCatch #6 {all -> 0x007d, blocks: (B:56:0x0076, B:68:0x0189, B:70:0x018f, B:72:0x01ae, B:75:0x01c0, B:88:0x021d, B:91:0x022a, B:95:0x023d, B:112:0x0175, B:116:0x0156, B:121:0x011b, B:124:0x0124, B:126:0x0135, B:128:0x013e), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01f2 A[Catch: all -> 0x0041, TRY_ENTER, TryCatch #0 {all -> 0x0041, blocks: (B:13:0x003c, B:14:0x02e2, B:24:0x02bb, B:26:0x02cb, B:39:0x026f, B:41:0x0287, B:43:0x0293, B:44:0x0299, B:48:0x02a6, B:58:0x0259, B:80:0x01f2, B:81:0x01ff), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0214 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x021c  */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x0215 -> B:66:0x0219). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x01b9 -> B:67:0x01bc). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object refreshGradually(boolean r19, s3.InterfaceC1488d r20) {
        /*
            Method dump skipped, instructions count: 788
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.HomeRepo.refreshGradually(boolean, s3.d):java.lang.Object");
    }

    public final void setStage(LoadStage loadStage) {
        l.f(loadStage, "s");
        T t4 = (T) this._stage;
        t4.getClass();
        t4.m(null, loadStage);
    }

    public final String today() {
        String format = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA).format(new Date());
        l.e(format, "format(...)");
        return format;
    }
}
