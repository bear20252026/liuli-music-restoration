/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】网易云音源：weapi 加密、搜索、歌单、歌词、播放地址
 * 【判断依据】界面文案 "网易云歌单" "歌单不存在、已删除或是私密歌单"
 * 【原始类名】com.liuli.music.data.source.NeteaseSource
 */
package com.liuli.music.data.source;

import C3.g;
import C3.l;
import K3.o;
import a4.B;
import b4.e;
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
import java.util.Map;
import o3.j;
import o3.z;
import p3.AbstractC1288B;
import p3.AbstractC1306n;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class NeteaseSource implements MusicSource {
    public static final int $stable = 8;
    private final Map<String, String> headers;
    private final Http http;
    private final Source source;

    /* loaded from: classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Quality.values().length];
            try {
                iArr[Quality.STANDARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Quality.HIGH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Quality.EXHIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Quality.LOSSLESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Quality.HIRES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public NeteaseSource(Http http) {
        l.f(http, "http");
        this.http = http;
        this.source = Source.NETEASE;
        this.headers = AbstractC1288B.H(new j("Referer", "https://music.163.com/"), new j("Origin", "https://music.163.com"));
    }

    public static /* synthetic */ z c(Song song, String str, y yVar) {
        return resolveUrl$lambda$7(song, str, yVar);
    }

    public static /* synthetic */ CharSequence d(String str) {
        return songDetails$lambda$11(str);
    }

    public static /* synthetic */ z g(y yVar) {
        return hotSearch$lambda$25(yVar);
    }

    public static final z hotSearch$lambda$25(y yVar) {
        l.f(yVar, "$this$weapi");
        J2.a.o0(yVar, "type", 1111);
        return z.f13166a;
    }

    public static /* synthetic */ z i(y yVar) {
        return toplists$lambda$19(yVar);
    }

    public static final z playlistMeta$lambda$9(String str, y yVar) {
        l.f(yVar, "$this$weapi");
        J2.a.p0(yVar, "id", str);
        J2.a.o0(yVar, "n", 100000);
        J2.a.o0(yVar, "s", 8);
        return z.f13166a;
    }

    public static final z resolveUrl$lambda$7(Song song, String str, y yVar) {
        l.f(yVar, "$this$weapi");
        J2.a.p0(yVar, "ids", "[" + song.getId() + "]");
        J2.a.p0(yVar, "level", str);
        J2.a.p0(yVar, "encodeType", "flac");
        return z.f13166a;
    }

    public static final z search$lambda$3(String str, int i5, int i6, y yVar) {
        l.f(yVar, "$this$weapi");
        J2.a.p0(yVar, "s", str);
        J2.a.o0(yVar, "type", 1);
        J2.a.o0(yVar, "limit", Integer.valueOf(i5));
        J2.a.o0(yVar, "offset", Integer.valueOf((i6 - 1) * i5));
        return z.f13166a;
    }

    public static final z simiSongs$lambda$21(String str, y yVar) {
        l.f(yVar, "$this$weapi");
        J2.a.p0(yVar, "songid", str);
        J2.a.o0(yVar, "limit", 20);
        J2.a.o0(yVar, "offset", 0);
        return z.f13166a;
    }

    public static final CharSequence songDetails$lambda$11(String str) {
        l.f(str, "it");
        return "{\"id\":" + str + "}";
    }

    public static final z songDetails$lambda$12(String str, y yVar) {
        l.f(yVar, "$this$weapi");
        J2.a.p0(yVar, "c", str);
        return z.f13166a;
    }

    public static final z topPlaylists$lambda$17(String str, int i5, int i6, y yVar) {
        l.f(yVar, "$this$weapi");
        J2.a.p0(yVar, "cat", str);
        J2.a.p0(yVar, "order", "hot");
        J2.a.o0(yVar, "limit", Integer.valueOf(i5));
        J2.a.o0(yVar, "offset", Integer.valueOf(i6));
        Boolean bool = Boolean.TRUE;
        B b5 = n.f8740a;
        yVar.a(new r(bool, false), "total");
        return z.f13166a;
    }

    public static final z toplists$lambda$19(y yVar) {
        l.f(yVar, "$this$weapi");
        return z.f13166a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object weapi(java.lang.String r11, B3.c r12, s3.InterfaceC1488d r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof com.liuli.music.data.source.NeteaseSource$weapi$1
            if (r0 == 0) goto L13
            r0 = r13
            com.liuli.music.data.source.NeteaseSource$weapi$1 r0 = (com.liuli.music.data.source.NeteaseSource$weapi$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.liuli.music.data.source.NeteaseSource$weapi$1 r0 = new com.liuli.music.data.source.NeteaseSource$weapi$1
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.result
            t3.a r1 = t3.a.f14864n
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            e3.d.a0(r13)
            goto L92
        L27:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L2f:
            e3.d.a0(r13)
            com.liuli.music.data.Http r13 = r10.http
            B3.c r13 = r13.getCookieProvider()
            if (r13 == 0) goto L44
            java.lang.String r2 = "music.163.com"
            java.lang.Object r13 = r13.invoke(r2)
            java.lang.String r13 = (java.lang.String) r13
            if (r13 != 0) goto L46
        L44:
            java.lang.String r13 = ""
        L46:
            com.liuli.music.data.AccountRepo$Companion r2 = com.liuli.music.data.AccountRepo.Companion
            java.lang.String r13 = r2.neteaseCsrf(r13)
            b4.y r2 = new b4.y
            r2.<init>()
            r12.invoke(r2)
            java.lang.String r12 = "csrf_token"
            J2.a.p0(r2, r12, r13)
            java.util.LinkedHashMap r12 = r2.f8752a
            java.lang.String r13 = "content"
            C3.l.f(r12, r13)
            com.liuli.music.data.Http r13 = r10.http
            java.lang.String r2 = "https://music.163.com"
            java.lang.String r11 = f1.AbstractC0703a.h(r2, r11)
            com.liuli.music.data.source.Weapi r2 = com.liuli.music.data.source.Weapi.INSTANCE
            java.util.Set r12 = r12.entrySet()
            r4 = r12
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            L2.c r8 = new L2.c
            r12 = 6
            r8.<init>(r12)
            java.lang.String r5 = ","
            r9 = 24
            java.lang.String r6 = "{"
            java.lang.String r7 = "}"
            java.lang.String r12 = p3.AbstractC1306n.s0(r4, r5, r6, r7, r8, r9)
            java.util.Map r12 = r2.encrypt(r12)
            java.util.Map<java.lang.String, java.lang.String> r2 = r10.headers
            r0.label = r3
            java.lang.Object r13 = r13.postForm(r11, r12, r2, r0)
            if (r13 != r1) goto L92
            return r1
        L92:
            java.lang.String r13 = (java.lang.String) r13
            b4.m r11 = com.liuli.music.data.JsonKt.parseJson(r13)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.NeteaseSource.weapi(java.lang.String, B3.c, s3.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object banners(s3.InterfaceC1488d r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.liuli.music.data.source.NeteaseSource$banners$1
            if (r0 == 0) goto L13
            r0 = r8
            com.liuli.music.data.source.NeteaseSource$banners$1 r0 = (com.liuli.music.data.source.NeteaseSource$banners$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.liuli.music.data.source.NeteaseSource$banners$1 r0 = new com.liuli.music.data.source.NeteaseSource$banners$1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.result
            t3.a r1 = t3.a.f14864n
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            e3.d.a0(r8)
            goto L41
        L27:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L2f:
            e3.d.a0(r8)
            com.liuli.music.data.Http r8 = r7.http
            java.util.Map<java.lang.String, java.lang.String> r2 = r7.headers
            r0.label = r3
            java.lang.String r3 = "https://music.163.com/api/v2/banner/get?clientType=pc"
            java.lang.Object r8 = r8.getJson(r3, r2, r0)
            if (r8 != r1) goto L41
            return r1
        L41:
            b4.m r8 = (b4.m) r8
            java.lang.String r0 = "banners"
            b4.e r8 = com.liuli.music.data.JsonKt.a(r8, r0)
            if (r8 == 0) goto L99
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r8 = r8.iterator()
        L54:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L9b
            java.lang.Object r1 = r8.next()
            b4.m r1 = (b4.m) r1
            java.lang.String r2 = "imageUrl"
            java.lang.String r2 = com.liuli.music.data.JsonKt.s(r1, r2)
            if (r2 != 0) goto L6a
            r1 = 0
            goto L93
        L6a:
            com.liuli.music.data.Banner r3 = new com.liuli.music.data.Banner
            java.lang.String r4 = "typeTitle"
            java.lang.String r4 = com.liuli.music.data.JsonKt.s(r1, r4)
            if (r4 != 0) goto L76
            java.lang.String r4 = ""
        L76:
            java.lang.String r5 = "targetType"
            java.lang.Long r5 = com.liuli.music.data.JsonKt.l(r1, r5)
            if (r5 == 0) goto L84
            long r5 = r5.longValue()
            int r5 = (int) r5
            goto L85
        L84:
            r5 = 0
        L85:
            java.lang.String r6 = "targetId"
            java.lang.String r1 = com.liuli.music.data.JsonKt.s(r1, r6)
            if (r1 != 0) goto L8f
            java.lang.String r1 = "0"
        L8f:
            r3.<init>(r2, r4, r5, r1)
            r1 = r3
        L93:
            if (r1 == 0) goto L54
            r0.add(r1)
            goto L54
        L99:
            p3.v r0 = p3.C1314v.f13647n
        L9b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.NeteaseSource.banners(s3.d):java.lang.Object");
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
        String firstRegex = text.firstRegex(str, "playlist[/?][^\\s]*?id=(\\d+)", "/playlist/(\\d+)", "[?&]id=(\\d+)");
        return firstRegex == null ? text.firstRegex(str2, "playlist\\?id=(\\d+)", "\"playlistId\"\\s*:\\s*\"?(\\d+)") : firstRegex;
    }

    @Override // com.liuli.music.data.source.MusicSource
    public Source getSource() {
        return this.source;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object hotSearch(s3.InterfaceC1488d r11) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.NeteaseSource.hotSearch(s3.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0065 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object lyric(com.liuli.music.data.Song r6, s3.InterfaceC1488d r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.liuli.music.data.source.NeteaseSource$lyric$1
            if (r0 == 0) goto L13
            r0 = r7
            com.liuli.music.data.source.NeteaseSource$lyric$1 r0 = (com.liuli.music.data.source.NeteaseSource$lyric$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.liuli.music.data.source.NeteaseSource$lyric$1 r0 = new com.liuli.music.data.source.NeteaseSource$lyric$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            t3.a r1 = t3.a.f14864n
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            e3.d.a0(r7)
            goto L4b
        L27:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2f:
            e3.d.a0(r7)
            com.liuli.music.data.Http r7 = r5.http
            java.lang.String r6 = r6.getId()
            java.lang.String r2 = "https://music.163.com/api/song/lyric?id="
            java.lang.String r4 = "&lv=1&kv=1&tv=-1"
            java.lang.String r6 = B1.s.i(r2, r6, r4)
            java.util.Map<java.lang.String, java.lang.String> r2 = r5.headers
            r0.label = r3
            java.lang.Object r7 = r7.getJson(r6, r2, r0)
            if (r7 != r1) goto L4b
            return r1
        L4b:
            b4.m r7 = (b4.m) r7
            java.lang.String r6 = "lrc"
            b4.x r6 = com.liuli.music.data.JsonKt.o(r7, r6)
            java.lang.String r0 = "lyric"
            java.lang.String r6 = com.liuli.music.data.JsonKt.s(r6, r0)
            java.lang.String r1 = "tlyric"
            b4.x r7 = com.liuli.music.data.JsonKt.o(r7, r1)
            java.lang.String r7 = com.liuli.music.data.JsonKt.s(r7, r0)
            if (r6 != 0) goto L67
            r6 = 0
            goto L6d
        L67:
            com.liuli.music.data.LyricText r0 = new com.liuli.music.data.LyricText
            r0.<init>(r6, r7)
            r6 = r0
        L6d:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.NeteaseSource.lyric(com.liuli.music.data.Song, s3.d):java.lang.Object");
    }

    @Override // com.liuli.music.data.source.MusicSource
    public boolean owns(String str) {
        l.f(str, "url");
        return o.l0(str, "163.com") || o.l0(str, "163cn.tv");
    }

    public final Song parseSong$app_release(m mVar) {
        String s5;
        String str;
        OriginTag guess;
        l.f(mVar, "j");
        String s6 = JsonKt.s(mVar, "id");
        if (s6 == null || (s5 = JsonKt.s(mVar, "name")) == null) {
            return null;
        }
        e a5 = JsonKt.a(mVar, "ar");
        if (a5 == null) {
            a5 = JsonKt.a(mVar, "artists");
        }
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
        x o5 = JsonKt.o(mVar, "al");
        if (o5 == null) {
            o5 = JsonKt.o(mVar, "album");
        }
        Long l5 = JsonKt.l(mVar, "dt");
        long longValue = (l5 == null && (l5 = JsonKt.l(mVar, "duration")) == null) ? 0L : l5.longValue();
        Long l6 = JsonKt.l(mVar, "fee");
        int longValue2 = l6 != null ? (int) l6.longValue() : 0;
        Long l7 = JsonKt.l(mVar, "originCoverType");
        Integer valueOf = l7 != null ? Integer.valueOf((int) l7.longValue()) : null;
        if (valueOf != null && valueOf.intValue() == 1) {
            OriginTag guess2 = OriginTag.Companion.guess(s5);
            OriginTag originTag = guess2 != OriginTag.UNKNOWN ? guess2 : null;
            guess = originTag == null ? OriginTag.ORIGINAL : originTag;
        } else {
            guess = (valueOf != null && valueOf.intValue() == 2) ? OriginTag.COVER : OriginTag.Companion.guess(s5);
        }
        Source source = Source.NETEASE;
        String s8 = JsonKt.s(o5, "name");
        return new Song(source, s6, s5, str, s8 == null ? "" : s8, longValue, JsonKt.s(o5, "picUrl"), (Map) null, guess, longValue2 == 1 || longValue2 == 4, 128, (g) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object playlist(java.lang.String r6, s3.InterfaceC1488d r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.liuli.music.data.source.NeteaseSource$playlist$1
            if (r0 == 0) goto L13
            r0 = r7
            com.liuli.music.data.source.NeteaseSource$playlist$1 r0 = (com.liuli.music.data.source.NeteaseSource$playlist$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.liuli.music.data.source.NeteaseSource$playlist$1 r0 = new com.liuli.music.data.source.NeteaseSource$playlist$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            t3.a r1 = t3.a.f14864n
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r6 = r0.L$1
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r0 = r0.L$0
            java.lang.String r0 = (java.lang.String) r0
            e3.d.a0(r7)
            goto L72
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            java.lang.Object r6 = r0.L$0
            com.liuli.music.data.source.NeteaseSource r6 = (com.liuli.music.data.source.NeteaseSource) r6
            e3.d.a0(r7)
            goto L51
        L42:
            e3.d.a0(r7)
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r7 = r5.playlistMeta(r6, r0)
            if (r7 != r1) goto L50
            return r1
        L50:
            r6 = r5
        L51:
            o3.j r7 = (o3.j) r7
            java.lang.Object r2 = r7.f13145n
            com.liuli.music.data.PlaylistInfo r2 = (com.liuli.music.data.PlaylistInfo) r2
            java.lang.Object r7 = r7.f13146o
            java.util.List r7 = (java.util.List) r7
            java.lang.String r4 = r2.getName()
            java.lang.String r2 = r2.getCoverUrl()
            r0.L$0 = r4
            r0.L$1 = r2
            r0.label = r3
            java.lang.Object r7 = r6.songDetails(r7, r0)
            if (r7 != r1) goto L70
            return r1
        L70:
            r6 = r2
            r0 = r4
        L72:
            java.util.List r7 = (java.util.List) r7
            com.liuli.music.data.Source r1 = com.liuli.music.data.Source.NETEASE
            com.liuli.music.data.ImportedPlaylist r2 = new com.liuli.music.data.ImportedPlaylist
            r2.<init>(r0, r6, r7, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.NeteaseSource.playlist(java.lang.String, s3.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object playlistMeta(java.lang.String r14, s3.InterfaceC1488d r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof com.liuli.music.data.source.NeteaseSource$playlistMeta$1
            if (r0 == 0) goto L13
            r0 = r15
            com.liuli.music.data.source.NeteaseSource$playlistMeta$1 r0 = (com.liuli.music.data.source.NeteaseSource$playlistMeta$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.liuli.music.data.source.NeteaseSource$playlistMeta$1 r0 = new com.liuli.music.data.source.NeteaseSource$playlistMeta$1
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.result
            t3.a r1 = t3.a.f14864n
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            java.lang.Object r14 = r0.L$0
            java.lang.String r14 = (java.lang.String) r14
            e3.d.a0(r15)
        L2a:
            r4 = r14
            goto L4a
        L2c:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L34:
            e3.d.a0(r15)
            L2.D r15 = new L2.D
            r2 = 6
            r15.<init>(r14, r2)
            r0.L$0 = r14
            r0.label = r3
            java.lang.String r2 = "/weapi/v6/playlist/detail"
            java.lang.Object r15 = r13.weapi(r2, r15, r0)
            if (r15 != r1) goto L2a
            return r1
        L4a:
            b4.m r15 = (b4.m) r15
            java.lang.String r14 = "playlist"
            b4.x r14 = com.liuli.music.data.JsonKt.o(r15, r14)
            if (r14 == 0) goto Lbe
            java.lang.String r15 = "trackIds"
            b4.e r15 = com.liuli.music.data.JsonKt.a(r14, r15)
            if (r15 == 0) goto L7d
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r15 = r15.iterator()
        L65:
            boolean r1 = r15.hasNext()
            if (r1 == 0) goto L7f
            java.lang.Object r1 = r15.next()
            b4.m r1 = (b4.m) r1
            java.lang.String r2 = "id"
            java.lang.String r1 = com.liuli.music.data.JsonKt.s(r1, r2)
            if (r1 == 0) goto L65
            r0.add(r1)
            goto L65
        L7d:
            p3.v r0 = p3.C1314v.f13647n
        L7f:
            com.liuli.music.data.PlaylistInfo r15 = new com.liuli.music.data.PlaylistInfo
            com.liuli.music.data.Source r3 = com.liuli.music.data.Source.NETEASE
            java.lang.String r1 = "name"
            java.lang.String r1 = com.liuli.music.data.JsonKt.s(r14, r1)
            if (r1 != 0) goto L8d
            java.lang.String r1 = "网易云歌单"
        L8d:
            r5 = r1
            java.lang.String r1 = "coverImgUrl"
            java.lang.String r6 = com.liuli.music.data.JsonKt.s(r14, r1)
            java.lang.String r1 = "playCount"
            java.lang.Long r1 = com.liuli.music.data.JsonKt.l(r14, r1)
            if (r1 == 0) goto La2
            long r1 = r1.longValue()
        La0:
            r7 = r1
            goto La5
        La2:
            r1 = 0
            goto La0
        La5:
            java.lang.String r1 = "description"
            java.lang.String r14 = com.liuli.music.data.JsonKt.s(r14, r1)
            if (r14 != 0) goto Laf
            java.lang.String r14 = ""
        Laf:
            r9 = r14
            r11 = 64
            r12 = 0
            r10 = 0
            r2 = r15
            r2.<init>(r3, r4, r5, r6, r7, r9, r10, r11, r12)
            o3.j r14 = new o3.j
            r14.<init>(r15, r0)
            return r14
        Lbe:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "歌单不存在、已删除或是私密歌单"
            java.lang.String r15 = r15.toString()
            r14.<init>(r15)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.NeteaseSource.playlistMeta(java.lang.String, s3.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object resolveUrl(com.liuli.music.data.Song r16, com.liuli.music.data.Quality r17, s3.InterfaceC1488d r18) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.NeteaseSource.resolveUrl(com.liuli.music.data.Song, com.liuli.music.data.Quality, s3.d):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:1|(2:3|(11:5|6|(1:(1:(14:10|11|12|13|14|(1:16)|17|(1:21)|22|(1:24)(1:33)|25|(1:32)|29|30)(2:37|38))(1:39))(2:68|(1:70)(1:71))|40|(4:42|(4:45|(3:47|48|49)(1:51)|50|43)|52|53)(1:67)|54|55|(2:58|56)|59|60|(1:62)(13:63|13|14|(0)|17|(2:19|21)|22|(0)(0)|25|(1:27)|32|29|30)))|72|6|(0)(0)|40|(0)(0)|54|55|(1:56)|59|60|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00c1, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00c2, code lost:
    
        r0 = r12;
        r12 = r9;
        r9 = r11;
        r11 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3 A[Catch: all -> 0x00c1, LOOP:1: B:56:0x00ad->B:58:0x00b3, LOOP_END, TryCatch #0 {all -> 0x00c1, blocks: (B:55:0x009e, B:56:0x00ad, B:58:0x00b3, B:60:0x00c7), top: B:54:0x009e }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object search(java.lang.String r9, int r10, int r11, s3.InterfaceC1488d r12) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.NeteaseSource.search(java.lang.String, int, int, s3.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object simiSongs(java.lang.String r5, s3.InterfaceC1488d r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.liuli.music.data.source.NeteaseSource$simiSongs$1
            if (r0 == 0) goto L13
            r0 = r6
            com.liuli.music.data.source.NeteaseSource$simiSongs$1 r0 = (com.liuli.music.data.source.NeteaseSource$simiSongs$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.liuli.music.data.source.NeteaseSource$simiSongs$1 r0 = new com.liuli.music.data.source.NeteaseSource$simiSongs$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            t3.a r1 = t3.a.f14864n
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r5 = r0.L$0
            com.liuli.music.data.source.NeteaseSource r5 = (com.liuli.music.data.source.NeteaseSource) r5
            e3.d.a0(r6)
            goto L4a
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            e3.d.a0(r6)
            L2.D r6 = new L2.D
            r2 = 5
            r6.<init>(r5, r2)
            r0.L$0 = r4
            r0.label = r3
            java.lang.String r5 = "/weapi/v1/discovery/simiSong"
            java.lang.Object r6 = r4.weapi(r5, r6, r0)
            if (r6 != r1) goto L49
            return r1
        L49:
            r5 = r4
        L4a:
            b4.m r6 = (b4.m) r6
            java.lang.String r0 = "songs"
            b4.e r6 = com.liuli.music.data.JsonKt.a(r6, r0)
            if (r6 == 0) goto L73
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r6 = r6.iterator()
        L5d:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L75
            java.lang.Object r1 = r6.next()
            b4.m r1 = (b4.m) r1
            com.liuli.music.data.Song r1 = r5.parseSong$app_release(r1)
            if (r1 == 0) goto L5d
            r0.add(r1)
            goto L5d
        L73:
            p3.v r0 = p3.C1314v.f13647n
        L75:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.NeteaseSource.simiSongs(java.lang.String, s3.d):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00dc A[LOOP:1: B:27:0x00d6->B:29:0x00dc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0107 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r6v3, types: [p3.v] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x008e -> B:10:0x0091). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object songDetails(java.util.List<java.lang.String> r13, s3.InterfaceC1488d r14) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.NeteaseSource.songDetails(java.util.List, s3.d):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Type inference failed for: r20v0, types: [com.liuli.music.data.source.NeteaseSource] */
    /* JADX WARN: Type inference failed for: r5v3, types: [p3.v] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object topPlaylists(java.lang.String r21, int r22, int r23, s3.InterfaceC1488d r24) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.NeteaseSource.topPlaylists(java.lang.String, int, int, s3.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object toplists(s3.InterfaceC1488d r15) {
        /*
            r14 = this;
            boolean r0 = r15 instanceof com.liuli.music.data.source.NeteaseSource$toplists$1
            if (r0 == 0) goto L13
            r0 = r15
            com.liuli.music.data.source.NeteaseSource$toplists$1 r0 = (com.liuli.music.data.source.NeteaseSource$toplists$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.liuli.music.data.source.NeteaseSource$toplists$1 r0 = new com.liuli.music.data.source.NeteaseSource$toplists$1
            r0.<init>(r14, r15)
        L18:
            java.lang.Object r15 = r0.result
            t3.a r1 = t3.a.f14864n
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            e3.d.a0(r15)
            goto L44
        L27:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L2f:
            e3.d.a0(r15)
            L2.c r15 = new L2.c
            r2 = 9
            r15.<init>(r2)
            r0.label = r3
            java.lang.String r2 = "/weapi/toplist"
            java.lang.Object r15 = r14.weapi(r2, r15, r0)
            if (r15 != r1) goto L44
            return r1
        L44:
            b4.m r15 = (b4.m) r15
            java.lang.String r0 = "list"
            b4.e r15 = com.liuli.music.data.JsonKt.a(r15, r0)
            if (r15 == 0) goto Lb2
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r15 = r15.iterator()
        L57:
            boolean r1 = r15.hasNext()
            if (r1 == 0) goto Lb4
            java.lang.Object r1 = r15.next()
            b4.m r1 = (b4.m) r1
            com.liuli.music.data.Source r3 = com.liuli.music.data.Source.NETEASE
            java.lang.String r2 = "id"
            java.lang.String r4 = com.liuli.music.data.JsonKt.s(r1, r2)
            if (r4 != 0) goto L6f
            r1 = 0
            goto Lac
        L6f:
            java.lang.String r2 = "name"
            java.lang.String r2 = com.liuli.music.data.JsonKt.s(r1, r2)
            java.lang.String r5 = ""
            if (r2 != 0) goto L7b
            r6 = r5
            goto L7c
        L7b:
            r6 = r2
        L7c:
            java.lang.String r2 = "coverImgUrl"
            java.lang.String r7 = com.liuli.music.data.JsonKt.s(r1, r2)
            java.lang.String r2 = "playCount"
            java.lang.Long r2 = com.liuli.music.data.JsonKt.l(r1, r2)
            if (r2 == 0) goto L8f
            long r8 = r2.longValue()
            goto L91
        L8f:
            r8 = 0
        L91:
            java.lang.String r2 = "updateFrequency"
            java.lang.String r1 = com.liuli.music.data.JsonKt.s(r1, r2)
            if (r1 != 0) goto L9b
            r10 = r5
            goto L9c
        L9b:
            r10 = r1
        L9c:
            com.liuli.music.data.PlaylistInfo r1 = new com.liuli.music.data.PlaylistInfo
            r11 = 0
            r12 = 32
            r13 = 0
            r2 = r1
            r5 = r6
            r6 = r7
            r7 = r8
            r9 = r11
            r11 = r12
            r12 = r13
            r2.<init>(r3, r4, r5, r6, r7, r9, r10, r11, r12)
        Lac:
            if (r1 == 0) goto L57
            r0.add(r1)
            goto L57
        Lb2:
            p3.v r0 = p3.C1314v.f13647n
        Lb4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.NeteaseSource.toplists(s3.d):java.lang.Object");
    }
}
