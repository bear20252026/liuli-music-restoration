/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】QQ 音源适配
 * 【判断依据】界面文案 "QQ音乐歌单" "QQ 歌单不存在或无权访问"
 * 【原始类名】com.liuli.music.data.source.QQSource
 */
package com.liuli.music.data.source;

import B1.s;
import C3.l;
import K3.o;
import K3.v;
import a4.B;
import b4.C;
import b4.e;
import b4.f;
import b4.m;
import b4.n;
import b4.r;
import b4.x;
import b4.y;
import com.liuli.music.data.Http;
import com.liuli.music.data.JsonKt;
import com.liuli.music.data.OriginTag;
import com.liuli.music.data.Quality;
import com.liuli.music.data.Song;
import com.liuli.music.data.Source;
import com.liuli.music.data.source.MusicSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import o3.j;
import o3.z;
import p3.AbstractC1288B;
import p3.AbstractC1306n;
import p3.AbstractC1307o;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class QQSource implements MusicSource {
    public static final int $stable = 8;
    private final List<FileType> fileTypes;
    private final Map<String, String> headers;
    private final Http http;
    private final Source source;

    /* loaded from: classes.dex */
    public static final class FileType {
        private final String ext;
        private final String prefix;
        private final Quality quality;

        public FileType(Quality quality, String str, String str2) {
            l.f(quality, "quality");
            l.f(str, "prefix");
            l.f(str2, "ext");
            this.quality = quality;
            this.prefix = str;
            this.ext = str2;
        }

        public static /* synthetic */ FileType copy$default(FileType fileType, Quality quality, String str, String str2, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                quality = fileType.quality;
            }
            if ((i5 & 2) != 0) {
                str = fileType.prefix;
            }
            if ((i5 & 4) != 0) {
                str2 = fileType.ext;
            }
            return fileType.copy(quality, str, str2);
        }

        public final Quality component1() {
            return this.quality;
        }

        public final String component2() {
            return this.prefix;
        }

        public final String component3() {
            return this.ext;
        }

        public final FileType copy(Quality quality, String str, String str2) {
            l.f(quality, "quality");
            l.f(str, "prefix");
            l.f(str2, "ext");
            return new FileType(quality, str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FileType)) {
                return false;
            }
            FileType fileType = (FileType) obj;
            return this.quality == fileType.quality && l.a(this.prefix, fileType.prefix) && l.a(this.ext, fileType.ext);
        }

        public final String getExt() {
            return this.ext;
        }

        public final String getPrefix() {
            return this.prefix;
        }

        public final Quality getQuality() {
            return this.quality;
        }

        public int hashCode() {
            return this.ext.hashCode() + s.a(this.quality.hashCode() * 31, 31, this.prefix);
        }

        public String toString() {
            Quality quality = this.quality;
            String str = this.prefix;
            String str2 = this.ext;
            StringBuilder sb = new StringBuilder("FileType(quality=");
            sb.append(quality);
            sb.append(", prefix=");
            sb.append(str);
            sb.append(", ext=");
            return s.l(sb, str2, ")");
        }
    }

    public QQSource(Http http) {
        l.f(http, "http");
        this.http = http;
        this.source = Source.QQ;
        this.headers = AbstractC1288B.H(new j("Referer", "https://y.qq.com/"), new j("Origin", "https://y.qq.com"));
        FileType fileType = new FileType(Quality.HIRES, "RS01", ".flac");
        FileType fileType2 = new FileType(Quality.LOSSLESS, "F000", ".flac");
        FileType fileType3 = new FileType(Quality.EXHIGH, "M800", ".mp3");
        FileType fileType4 = new FileType(Quality.HIGH, "C600", ".m4a");
        Quality quality = Quality.STANDARD;
        this.fileTypes = AbstractC1307o.W(fileType, fileType2, fileType3, fileType4, new FileType(quality, "M500", ".mp3"), new FileType(quality, "C400", ".m4a"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object legacySearch(java.lang.String r5, int r6, int r7, s3.InterfaceC1488d r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.liuli.music.data.source.QQSource$legacySearch$1
            if (r0 == 0) goto L13
            r0 = r8
            com.liuli.music.data.source.QQSource$legacySearch$1 r0 = (com.liuli.music.data.source.QQSource$legacySearch$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.liuli.music.data.source.QQSource$legacySearch$1 r0 = new com.liuli.music.data.source.QQSource$legacySearch$1
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.result
            t3.a r1 = t3.a.f14864n
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            int r7 = r0.I$1
            int r6 = r0.I$0
            java.lang.Object r5 = r0.L$0
            com.liuli.music.data.source.QQSource r5 = (com.liuli.music.data.source.QQSource) r5
            e3.d.a0(r8)
            goto L71
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            e3.d.a0(r8)
            com.liuli.music.data.source.Text r8 = com.liuli.music.data.source.Text.INSTANCE
            java.lang.String r5 = r8.enc(r5)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r2 = "https://c.y.qq.com/soso/fcgi-bin/client_search_cp?p="
            r8.<init>(r2)
            r8.append(r6)
            java.lang.String r2 = "&n="
            r8.append(r2)
            r8.append(r7)
            java.lang.String r2 = "&w="
            r8.append(r2)
            java.lang.String r2 = "&format=json&cr=1&new_json=1&aggr=1&t=0"
            java.lang.String r5 = B1.s.l(r8, r5, r2)
            com.liuli.music.data.Http r8 = r4.http
            java.util.Map<java.lang.String, java.lang.String> r2 = r4.headers
            r0.L$0 = r4
            r0.I$0 = r6
            r0.I$1 = r7
            r0.label = r3
            java.lang.Object r8 = r8.getJson(r5, r2, r0)
            if (r8 != r1) goto L70
            return r1
        L70:
            r5 = r4
        L71:
            b4.m r8 = (b4.m) r8
            java.lang.String r0 = "data"
            java.lang.String r1 = "song"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            b4.m r8 = com.liuli.music.data.JsonKt.path(r8, r0)
            java.lang.String r0 = "list"
            b4.e r0 = com.liuli.music.data.JsonKt.a(r8, r0)
            if (r0 == 0) goto La6
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L90:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto La8
            java.lang.Object r2 = r0.next()
            b4.m r2 = (b4.m) r2
            com.liuli.music.data.Song r2 = r5.parseSong(r2)
            if (r2 == 0) goto L90
            r1.add(r2)
            goto L90
        La6:
            p3.v r1 = p3.C1314v.f13647n
        La8:
            java.lang.String r5 = "totalnum"
            java.lang.Integer r5 = com.liuli.music.data.JsonKt.i(r8, r5)
            if (r5 == 0) goto Lb5
            int r5 = r5.intValue()
            goto Lb9
        Lb5:
            int r5 = r1.size()
        Lb9:
            com.liuli.music.data.SearchPage r8 = new com.liuli.music.data.SearchPage
            int r7 = r7 * r6
            if (r7 >= r5) goto Lc6
            boolean r7 = r1.isEmpty()
            r7 = r7 ^ r3
            if (r7 == 0) goto Lc6
            goto Lc7
        Lc6:
            r3 = 0
        Lc7:
            r8.<init>(r1, r5, r6, r3)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.QQSource.legacySearch(java.lang.String, int, int, s3.d):java.lang.Object");
    }

    private final Song parseSong(m mVar) {
        String str;
        int intValue;
        m mVar2;
        String s5 = JsonKt.s(mVar, "mid");
        String str2 = null;
        if (s5 == null && (s5 = JsonKt.s(mVar, "songmid")) == null) {
            return null;
        }
        String str3 = s5;
        Text text = Text.INSTANCE;
        String s6 = JsonKt.s(mVar, "title");
        if (s6 == null && (s6 = JsonKt.s(mVar, "name")) == null && (s6 = JsonKt.s(mVar, "songname")) == null) {
            return null;
        }
        String clean = text.clean(s6);
        e a5 = JsonKt.a(mVar, "singer");
        if (a5 != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = a5.f8700n.iterator();
            while (it.hasNext()) {
                String s7 = JsonKt.s((m) it.next(), "name");
                if (s7 != null) {
                    arrayList.add(s7);
                }
            }
            str = AbstractC1306n.s0(arrayList, "/", null, null, null, 62);
        } else {
            str = "";
        }
        if (a5 != null && (mVar2 = (m) AbstractC1306n.n0(a5)) != null) {
            str2 = JsonKt.s(mVar2, "mid");
        }
        x o5 = JsonKt.o(mVar, "album");
        String s8 = JsonKt.s(o5, "mid");
        if (s8 == null) {
            s8 = JsonKt.s(mVar, "albummid");
        }
        String s9 = JsonKt.s(o5, "name");
        String str4 = (s9 == null && (s9 = JsonKt.s(mVar, "albumname")) == null) ? "" : s9;
        String s10 = JsonKt.s(JsonKt.o(mVar, "file"), "media_mid");
        if (s10 == null && (s10 = JsonKt.s(mVar, "strMediaMid")) == null) {
            s10 = str3;
        }
        x o6 = JsonKt.o(mVar, "pay");
        Integer i5 = JsonKt.i(o6, "pay_play");
        if (i5 != null) {
            intValue = i5.intValue();
        } else {
            Integer i6 = JsonKt.i(o6, "payplay");
            intValue = i6 != null ? i6.intValue() : 0;
        }
        boolean z4 = intValue == 1;
        Source source = Source.QQ;
        Long l5 = JsonKt.l(mVar, "interval");
        return new Song(source, str3, clean, str, str4, (l5 != null ? l5.longValue() : 0L) * 1000, cover(s8, str2), AbstractC1288B.G(new j("mediaMid", s10)), OriginTag.Companion.guess(clean), z4);
    }

    private static final z resolveUrl$lambda$17$lambda$15(String str, String str2, ArrayList arrayList, Song song, y yVar) {
        l.f(yVar, "$this$putJsonObject");
        J2.a.p0(yVar, "module", "vkey.GetVkeyServer");
        J2.a.p0(yVar, "method", "CgiGetVkey");
        y yVar2 = new y();
        resolveUrl$lambda$17$lambda$15$lambda$14(str, str2, arrayList, song, yVar2);
        yVar.a(new x(yVar2.f8752a), "param");
        return z.f13166a;
    }

    private static final z resolveUrl$lambda$17$lambda$15$lambda$14(String str, String str2, ArrayList arrayList, Song song, y yVar) {
        l.f(yVar, "$this$putJsonObject");
        J2.a.p0(yVar, "guid", str);
        f fVar = new f();
        resolveUrl$lambda$17$lambda$15$lambda$14$lambda$9(arrayList, song, fVar);
        yVar.a(new e(fVar.f8701a), "songmid");
        f fVar2 = new f();
        resolveUrl$lambda$17$lambda$15$lambda$14$lambda$11(arrayList, fVar2);
        yVar.a(new e(fVar2.f8701a), "songtype");
        J2.a.p0(yVar, "uin", str2);
        J2.a.o0(yVar, "loginflag", 1);
        J2.a.p0(yVar, "platform", "20");
        f fVar3 = new f();
        resolveUrl$lambda$17$lambda$15$lambda$14$lambda$13(arrayList, fVar3);
        yVar.a(new e(fVar3.f8701a), "filename");
        return z.f13166a;
    }

    private static final z resolveUrl$lambda$17$lambda$15$lambda$14$lambda$11(ArrayList arrayList, f fVar) {
        l.f(fVar, "$this$putJsonArray");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            B b5 = n.f8740a;
            fVar.f8701a.add(new r(0, false));
        }
        return z.f13166a;
    }

    private static final z resolveUrl$lambda$17$lambda$15$lambda$14$lambda$13(ArrayList arrayList, f fVar) {
        l.f(fVar, "$this$putJsonArray");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C a5 = n.a((String) ((j) it.next()).f13146o);
            l.f(a5, "element");
            fVar.f8701a.add(a5);
        }
        return z.f13166a;
    }

    private static final z resolveUrl$lambda$17$lambda$15$lambda$14$lambda$9(ArrayList arrayList, Song song, f fVar) {
        l.f(fVar, "$this$putJsonArray");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C a5 = n.a(song.getId());
            l.f(a5, "element");
            fVar.f8701a.add(a5);
        }
        return z.f13166a;
    }

    private static final z resolveUrl$lambda$17$lambda$16(String str, y yVar) {
        l.f(yVar, "$this$putJsonObject");
        Long j02 = v.j0(str);
        J2.a.o0(yVar, "uin", Long.valueOf(j02 != null ? j02.longValue() : 0L));
        J2.a.p0(yVar, "format", "json");
        J2.a.o0(yVar, "ct", 24);
        J2.a.o0(yVar, "cv", 0);
        return z.f13166a;
    }

    private static final z search$lambda$4$lambda$1(String str, y yVar) {
        l.f(yVar, "$this$putJsonObject");
        J2.a.p0(yVar, "ct", "19");
        J2.a.p0(yVar, "cv", "1859");
        J2.a.p0(yVar, "uin", str);
        return z.f13166a;
    }

    private static final z search$lambda$4$lambda$3(int i5, int i6, String str, y yVar) {
        l.f(yVar, "$this$putJsonObject");
        J2.a.p0(yVar, "method", "DoSearchForQQMusicDesktop");
        J2.a.p0(yVar, "module", "music.search.SearchCgiService");
        y yVar2 = new y();
        search$lambda$4$lambda$3$lambda$2(i5, i6, str, yVar2);
        yVar.a(new x(yVar2.f8752a), "param");
        return z.f13166a;
    }

    private static final z search$lambda$4$lambda$3$lambda$2(int i5, int i6, String str, y yVar) {
        l.f(yVar, "$this$putJsonObject");
        J2.a.o0(yVar, "grp", 1);
        J2.a.o0(yVar, "num_per_page", Integer.valueOf(i5));
        J2.a.o0(yVar, "page_num", Integer.valueOf(i6));
        J2.a.p0(yVar, "query", str);
        J2.a.o0(yVar, "search_type", 0);
        return z.f13166a;
    }

    @Override // com.liuli.music.data.source.MusicSource
    public Object cover(Song song, InterfaceC1488d interfaceC1488d) {
        return MusicSource.DefaultImpls.cover(this, song, interfaceC1488d);
    }

    @Override // com.liuli.music.data.source.MusicSource
    public String extractPlaylistId(String str, String str2) {
        l.f(str, "url");
        l.f(str2, "html");
        Text text = Text.INSTANCE;
        String firstRegex = text.firstRegex(str, "playlist/(\\d+)", "[?&]id=(\\d+)", "disstid=(\\d+)", "dissid=(\\d+)");
        return firstRegex == null ? text.firstRegex(str2, "\"disstid\"\\s*:\\s*\"?(\\d+)", "\"tid\"\\s*:\\s*\"?(\\d+)", "dissid=(\\d+)") : firstRegex;
    }

    @Override // com.liuli.music.data.source.MusicSource
    public Source getSource() {
        return this.source;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0066 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object lyric(com.liuli.music.data.Song r7, s3.InterfaceC1488d r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.liuli.music.data.source.QQSource$lyric$1
            if (r0 == 0) goto L13
            r0 = r8
            com.liuli.music.data.source.QQSource$lyric$1 r0 = (com.liuli.music.data.source.QQSource$lyric$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.liuli.music.data.source.QQSource$lyric$1 r0 = new com.liuli.music.data.source.QQSource$lyric$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            t3.a r1 = t3.a.f14864n
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            e3.d.a0(r8)
            goto L56
        L27:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L2f:
            e3.d.a0(r8)
            java.lang.String r7 = r7.getId()
            java.lang.String r8 = "https://c.y.qq.com/lyric/fcgi-bin/fcg_query_lyric_new.fcg?songmid="
            java.lang.String r2 = "&format=json&g_tk=5381"
            java.lang.String r7 = B1.s.i(r8, r7, r2)
            com.liuli.music.data.Http r8 = r6.http
            o3.j r2 = new o3.j
            java.lang.String r4 = "Referer"
            java.lang.String r5 = "https://y.qq.com/portal/player.html"
            r2.<init>(r4, r5)
            java.util.Map r2 = p3.AbstractC1288B.G(r2)
            r0.label = r3
            java.lang.Object r8 = r8.getJson(r7, r2, r0)
            if (r8 != r1) goto L56
            return r1
        L56:
            b4.m r8 = (b4.m) r8
            com.liuli.music.data.source.Text r7 = com.liuli.music.data.source.Text.INSTANCE
            java.lang.String r0 = "lyric"
            java.lang.String r0 = com.liuli.music.data.JsonKt.s(r8, r0)
            java.lang.String r0 = r7.b64decode(r0)
            if (r0 != 0) goto L68
            r7 = 0
            return r7
        L68:
            com.liuli.music.data.LyricText r1 = new com.liuli.music.data.LyricText
            java.lang.String r2 = "trans"
            java.lang.String r8 = com.liuli.music.data.JsonKt.s(r8, r2)
            java.lang.String r7 = r7.b64decode(r8)
            r1.<init>(r0, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.QQSource.lyric(com.liuli.music.data.Song, s3.d):java.lang.Object");
    }

    @Override // com.liuli.music.data.source.MusicSource
    public boolean owns(String str) {
        l.f(str, "url");
        return o.l0(str, "qq.com");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object playlist(java.lang.String r7, s3.InterfaceC1488d r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.liuli.music.data.source.QQSource$playlist$1
            if (r0 == 0) goto L13
            r0 = r8
            com.liuli.music.data.source.QQSource$playlist$1 r0 = (com.liuli.music.data.source.QQSource$playlist$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.liuli.music.data.source.QQSource$playlist$1 r0 = new com.liuli.music.data.source.QQSource$playlist$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            t3.a r1 = t3.a.f14864n
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r7 = r0.L$0
            com.liuli.music.data.source.QQSource r7 = (com.liuli.music.data.source.QQSource) r7
            e3.d.a0(r8)
            goto L64
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L33:
            e3.d.a0(r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r2 = "https://c.y.qq.com/qzone/fcg-bin/fcg_ucc_getcdinfo_byids_cp.fcg?type=1&json=1&utf8=1&onlysong=0&new_format=1&disstid="
            r8.<init>(r2)
            r8.append(r7)
            java.lang.String r7 = "&loginUin=0&hostUin=0&format=json&inCharset=utf8&outCharset=utf-8&notice=0&platform=yqq.json&needNewCode=0"
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            com.liuli.music.data.Http r8 = r6.http
            o3.j r2 = new o3.j
            java.lang.String r4 = "Referer"
            java.lang.String r5 = "https://y.qq.com/n/yqq/playlist"
            r2.<init>(r4, r5)
            java.util.Map r2 = p3.AbstractC1288B.G(r2)
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r8 = r8.getJson(r7, r2, r0)
            if (r8 != r1) goto L63
            return r1
        L63:
            r7 = r6
        L64:
            b4.m r8 = (b4.m) r8
            java.lang.String r0 = "cdlist"
            b4.e r8 = com.liuli.music.data.JsonKt.a(r8, r0)
            if (r8 == 0) goto Lbd
            java.lang.Object r8 = p3.AbstractC1306n.n0(r8)
            b4.m r8 = (b4.m) r8
            if (r8 == 0) goto Lbd
            java.lang.String r0 = "songlist"
            b4.e r0 = com.liuli.music.data.JsonKt.a(r8, r0)
            if (r0 == 0) goto L9d
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L87:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L9f
            java.lang.Object r2 = r0.next()
            b4.m r2 = (b4.m) r2
            com.liuli.music.data.Song r2 = r7.parseSong(r2)
            if (r2 == 0) goto L87
            r1.add(r2)
            goto L87
        L9d:
            p3.v r1 = p3.C1314v.f13647n
        L9f:
            com.liuli.music.data.ImportedPlaylist r7 = new com.liuli.music.data.ImportedPlaylist
            com.liuli.music.data.source.Text r0 = com.liuli.music.data.source.Text.INSTANCE
            java.lang.String r2 = "dissname"
            java.lang.String r2 = com.liuli.music.data.JsonKt.s(r8, r2)
            if (r2 != 0) goto Lad
            java.lang.String r2 = "QQ音乐歌单"
        Lad:
            java.lang.String r0 = r0.clean(r2)
            java.lang.String r2 = "logo"
            java.lang.String r8 = com.liuli.music.data.JsonKt.s(r8, r2)
            com.liuli.music.data.Source r2 = com.liuli.music.data.Source.QQ
            r7.<init>(r0, r8, r1, r2)
            return r7
        Lbd:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "QQ 歌单不存在或无权访问"
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.QQSource.playlist(java.lang.String, s3.d):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x01a4, code lost:
    
        if (r5 != null) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01b0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object resolveUrl(com.liuli.music.data.Song r23, com.liuli.music.data.Quality r24, s3.InterfaceC1488d r25) {
        /*
            Method dump skipped, instructions count: 724
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.QQSource.resolveUrl(com.liuli.music.data.Song, com.liuli.music.data.Quality, s3.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object search(java.lang.String r19, int r20, int r21, s3.InterfaceC1488d r22) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.QQSource.search(java.lang.String, int, int, s3.d):java.lang.Object");
    }

    private final String cover(String str, String str2) {
        if (str != null && !o.u0(str)) {
            return s.i("https://y.gtimg.cn/music/photo_new/T002R300x300M000", str, ".jpg");
        }
        if (str2 == null || o.u0(str2)) {
            return null;
        }
        return s.i("https://y.gtimg.cn/music/photo_new/T001R300x300M000", str2, ".jpg");
    }
}
