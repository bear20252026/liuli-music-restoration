/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】酷我音源适配
 * 【原始类名】com.liuli.music.data.source.KuwoSource
 */
package com.liuli.music.data.source;

import C3.g;
import C3.l;
import K3.o;
import K3.v;
import b4.m;
import com.liuli.music.data.Http;
import com.liuli.music.data.JsonKt;
import com.liuli.music.data.OriginTag;
import com.liuli.music.data.Song;
import com.liuli.music.data.Source;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class KuwoSource implements MusicSource {
    public static final int $stable = 8;
    private final ConcurrentHashMap<String, String> coverCache;
    private final Http http;
    private final Source source;

    public KuwoSource(Http http) {
        l.f(http, "http");
        this.http = http;
        this.source = Source.KUWO;
        this.coverCache = new ConcurrentHashMap<>();
    }

    private final String albumCover(String str) {
        if (str == null || o.u0(str)) {
            return null;
        }
        Pattern compile = Pattern.compile("^\\d+/");
        l.e(compile, "compile(...)");
        l.f(str, "input");
        String replaceFirst = compile.matcher(str).replaceFirst("");
        l.e(replaceFirst, "replaceFirst(...)");
        return "https://img4.kuwo.cn/star/albumcover/300/".concat(replaceFirst);
    }

    private final Song parseListItem(m mVar) {
        String albumCover;
        String s5 = JsonKt.s(mVar, "id");
        if (s5 == null && (s5 = JsonKt.s(mVar, "rid")) == null) {
            String s6 = JsonKt.s(mVar, "musicrid");
            s5 = s6 != null ? o.B0(s6, "MUSIC_") : null;
            if (s5 == null) {
                return null;
            }
        }
        String str = s5;
        Text text = Text.INSTANCE;
        String s7 = JsonKt.s(mVar, "name");
        if (s7 == null && (s7 = JsonKt.s(mVar, "songName")) == null) {
            return null;
        }
        String clean = text.clean(s7);
        Long l5 = JsonKt.l(mVar, "duration");
        long longValue = l5 != null ? l5.longValue() : 0L;
        Source source = Source.KUWO;
        String s8 = JsonKt.s(mVar, "artist");
        if (s8 == null && (s8 = JsonKt.s(mVar, "artistName")) == null) {
            s8 = "";
        }
        String clean2 = text.clean(s8);
        String s9 = JsonKt.s(mVar, "album");
        String clean3 = text.clean((s9 == null && (s9 = JsonKt.s(mVar, "albumName")) == null) ? "" : s9);
        if (longValue <= 100000) {
            longValue *= 1000;
        }
        long j5 = longValue;
        String s10 = JsonKt.s(mVar, "pic");
        if (s10 != null) {
            String str2 = v.g0(false, s10, "http") ? s10 : null;
            if (str2 != null) {
                albumCover = str2;
                return new Song(source, str, clean, clean2, clean3, j5, albumCover, (Map) null, OriginTag.Companion.guess(clean), false, 640, (g) null);
            }
        }
        albumCover = albumCover(JsonKt.s(mVar, "web_albumpic_short"));
        return new Song(source, str, clean, clean2, clean3, j5, albumCover, (Map) null, OriginTag.Companion.guess(clean), false, 640, (g) null);
    }

    private final Song parseSearchItem(m mVar) {
        String s5 = JsonKt.s(mVar, "MUSICRID");
        if (s5 == null) {
            return null;
        }
        String B02 = o.B0(s5, "MUSIC_");
        Text text = Text.INSTANCE;
        String s6 = JsonKt.s(mVar, "SONGNAME");
        if (s6 == null && (s6 = JsonKt.s(mVar, "NAME")) == null) {
            return null;
        }
        String clean = text.clean(s6);
        String s7 = JsonKt.s(mVar, "PAY");
        if (s7 == null) {
            s7 = "";
        }
        Source source = Source.KUWO;
        String s8 = JsonKt.s(mVar, "ARTIST");
        if (s8 == null) {
            s8 = "";
        }
        String clean2 = text.clean(s8);
        String s9 = JsonKt.s(mVar, "ALBUM");
        String clean3 = text.clean(s9 != null ? s9 : "");
        Long l5 = JsonKt.l(mVar, "DURATION");
        return new Song(source, B02, clean, clean2, clean3, 1000 * (l5 != null ? l5.longValue() : 0L), albumCover(JsonKt.s(mVar, "web_albumpic_short")), (Map) null, OriginTag.Companion.guess(clean), v.g0(false, s7, "16515324") || l.a(JsonKt.s(mVar, "tpay"), "1"), 128, (g) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(10:1|(2:3|(8:5|6|7|8|(1:(1:11)(2:19|20))(3:21|22|(1:24))|12|13|(1:15)(1:17)))|27|6|7|8|(0)(0)|12|13|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x002b, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005b, code lost:
    
        r10 = e3.d.J(r9);
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0063 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object songInfoAndLrc(java.lang.String r9, s3.InterfaceC1488d r10) {
        /*
            r8 = this;
            java.lang.String r0 = "http://m.kuwo.cn/newh5/singles/songinfoandlrc?musicId="
            boolean r1 = r10 instanceof com.liuli.music.data.source.KuwoSource$songInfoAndLrc$1
            if (r1 == 0) goto L16
            r1 = r10
            com.liuli.music.data.source.KuwoSource$songInfoAndLrc$1 r1 = (com.liuli.music.data.source.KuwoSource$songInfoAndLrc$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.label = r2
        L14:
            r5 = r1
            goto L1c
        L16:
            com.liuli.music.data.source.KuwoSource$songInfoAndLrc$1 r1 = new com.liuli.music.data.source.KuwoSource$songInfoAndLrc$1
            r1.<init>(r8, r10)
            goto L14
        L1c:
            java.lang.Object r10 = r5.result
            t3.a r1 = t3.a.f14864n
            int r2 = r5.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            e3.d.a0(r10)     // Catch: java.lang.Throwable -> L2b
            goto L58
        L2b:
            r9 = move-exception
            goto L5b
        L2d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L35:
            e3.d.a0(r10)
            com.liuli.music.data.Http r2 = r8.http     // Catch: java.lang.Throwable -> L2b
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2b
            r10.<init>(r0)     // Catch: java.lang.Throwable -> L2b
            r10.append(r9)     // Catch: java.lang.Throwable -> L2b
            java.lang.String r9 = "&httpsStatus=1"
            r10.append(r9)     // Catch: java.lang.Throwable -> L2b
            java.lang.String r9 = r10.toString()     // Catch: java.lang.Throwable -> L2b
            r5.label = r3     // Catch: java.lang.Throwable -> L2b
            r6 = 2
            r7 = 0
            r4 = 0
            r3 = r9
            java.lang.Object r10 = com.liuli.music.data.Http.getJson$default(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L2b
            if (r10 != r1) goto L58
            return r1
        L58:
            b4.m r10 = (b4.m) r10     // Catch: java.lang.Throwable -> L2b
            goto L5f
        L5b:
            o3.l r10 = e3.d.J(r9)
        L5f:
            boolean r9 = r10 instanceof o3.l
            if (r9 == 0) goto L64
            r10 = 0
        L64:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.KuwoSource.songInfoAndLrc(java.lang.String, s3.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0078 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object cover(com.liuli.music.data.Song r5, s3.InterfaceC1488d r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.liuli.music.data.source.KuwoSource$cover$1
            if (r0 == 0) goto L13
            r0 = r6
            com.liuli.music.data.source.KuwoSource$cover$1 r0 = (com.liuli.music.data.source.KuwoSource$cover$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.liuli.music.data.source.KuwoSource$cover$1 r0 = new com.liuli.music.data.source.KuwoSource$cover$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            t3.a r1 = t3.a.f14864n
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r5 = r0.L$1
            com.liuli.music.data.Song r5 = (com.liuli.music.data.Song) r5
            java.lang.Object r0 = r0.L$0
            com.liuli.music.data.source.KuwoSource r0 = (com.liuli.music.data.source.KuwoSource) r0
            e3.d.a0(r6)
            goto L62
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            e3.d.a0(r6)
            java.lang.String r6 = r5.getCoverUrl()
            if (r6 == 0) goto L41
            return r6
        L41:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r6 = r4.coverCache
            java.lang.String r2 = r5.getId()
            java.lang.Object r6 = r6.get(r2)
            java.lang.String r6 = (java.lang.String) r6
            if (r6 == 0) goto L50
            return r6
        L50:
            java.lang.String r6 = r5.getId()
            r0.L$0 = r4
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r6 = r4.songInfoAndLrc(r6, r0)
            if (r6 != r1) goto L61
            return r1
        L61:
            r0 = r4
        L62:
            b4.m r6 = (b4.m) r6
            java.lang.String r1 = "data"
            java.lang.String r2 = "songinfo"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            b4.m r6 = com.liuli.music.data.JsonKt.path(r6, r1)
            java.lang.String r1 = "pic"
            java.lang.String r6 = com.liuli.music.data.JsonKt.s(r6, r1)
            if (r6 != 0) goto L7a
            r5 = 0
            return r5
        L7a:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r0 = r0.coverCache
            java.lang.String r5 = r5.getId()
            r0.put(r5, r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.KuwoSource.cover(com.liuli.music.data.Song, s3.d):java.lang.Object");
    }

    @Override // com.liuli.music.data.source.MusicSource
    public String extractPlaylistId(String str, String str2) {
        l.f(str, "url");
        l.f(str2, "html");
        Text text = Text.INSTANCE;
        String firstRegex = text.firstRegex(str, "playlist_detail/(\\d+)", "playlist/(\\d+)", "[?&]pid=(\\d+)", "[?&]id=(\\d+)");
        return firstRegex == null ? text.firstRegex(str2, "playlist_detail/(\\d+)", "\"pid\"\\s*:\\s*\"?(\\d+)") : firstRegex;
    }

    @Override // com.liuli.music.data.source.MusicSource
    public Source getSource() {
        return this.source;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a1, code lost:
    
        if (r15 == null) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object lyric(com.liuli.music.data.Song r14, s3.InterfaceC1488d r15) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.KuwoSource.lyric(com.liuli.music.data.Song, s3.d):java.lang.Object");
    }

    @Override // com.liuli.music.data.source.MusicSource
    public boolean owns(String str) {
        l.f(str, "url");
        return o.l0(str, "kuwo.cn");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Type inference failed for: r8v6, types: [p3.v] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.util.List, java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x009f -> B:10:0x00a5). Please report as a decompilation issue!!! */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object playlist(java.lang.String r19, s3.InterfaceC1488d r20) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.KuwoSource.playlist(java.lang.String, s3.d):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:1|(2:3|(4:5|6|7|(1:(1:(7:11|12|13|14|(1:16)|17|(1:28)(4:21|(1:23)(1:27)|24|25))(2:31|32))(10:33|34|35|36|(2:77|(1:79))(1:38)|39|40|(1:42)|43|(3:53|54|(7:56|57|58|59|60|61|(1:63)(11:64|36|(0)(0)|39|40|(0)|43|(1:45)|53|54|(9:73|74|(1:76)|12|13|14|(0)|17|(2:19|28)(1:29))(0)))(0))(4:47|(1:49)(1:52)|50|51)))(9:83|(1:85)|86|(1:88)|89|(1:91)|92|54|(0)(0))))|95|6|7|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:56|57|58|59|60|61|(1:63)(11:64|36|(0)(0)|39|40|(0)|43|(1:45)|53|54|(9:73|74|(1:76)|12|13|14|(0)|17|(2:19|28)(1:29))(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0155, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0156, code lost:
    
        r13 = r1;
        r1 = r4;
        r14 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0159, code lost:
    
        r4 = r17;
        r11 = r18;
        r12 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x016b, code lost:
    
        r0 = e3.d.J(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0036, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01eb, code lost:
    
        r0 = e3.d.J(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x013c A[Catch: all -> 0x005a, TryCatch #3 {all -> 0x005a, blocks: (B:35:0x0055, B:36:0x012a, B:38:0x013c, B:77:0x0147), top: B:34:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0147 A[Catch: all -> 0x005a, TRY_LEAVE, TryCatch #3 {all -> 0x005a, blocks: (B:35:0x0055, B:36:0x012a, B:38:0x013c, B:77:0x0147), top: B:34:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /* JADX WARN: Type inference failed for: r0v12, types: [o3.l] */
    /* JADX WARN: Type inference failed for: r0v26, types: [o3.l] */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v36, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v39, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v18, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x0121 -> B:36:0x012a). Please report as a decompilation issue!!! */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object resolveUrl(com.liuli.music.data.Song r27, com.liuli.music.data.Quality r28, s3.InterfaceC1488d r29) {
        /*
            Method dump skipped, instructions count: 553
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.KuwoSource.resolveUrl(com.liuli.music.data.Song, com.liuli.music.data.Quality, s3.d):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:1|(2:3|(17:5|6|7|(1:(1:10)(2:48|49))(2:50|(1:52)(1:53))|11|12|13|14|(1:16)|17|(3:19|(4:22|(3:24|25|26)(1:28)|27|20)|29)(1:44)|30|(1:43)(1:34)|35|(1:42)|39|40))|54|6|7|(0)(0)|11|12|13|14|(0)|17|(0)(0)|30|(1:32)|43|35|(1:37)|42|39|40) */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0083, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0084, code lost:
    
        r0 = e3.d.J(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r1v4, types: [p3.v] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.List, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object search(java.lang.String r9, int r10, int r11, s3.InterfaceC1488d r12) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.KuwoSource.search(java.lang.String, int, int, s3.d):java.lang.Object");
    }
}
