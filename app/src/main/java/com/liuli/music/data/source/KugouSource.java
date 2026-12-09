/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】酷狗音源适配
 * 【判断依据】界面文案 "酷狗歌单" "这个酷狗分享链接暂时解析不了，可以在酷狗里复制“歌单链接”再试"
 * 【原始类名】com.liuli.music.data.source.KugouSource
 */
package com.liuli.music.data.source;

import C3.l;
import J3.m;
import K3.h;
import K3.j;
import K3.o;
import L2.CookieProvider;
import com.liuli.music.data.Http;
import com.liuli.music.data.JsonKt;
import com.liuli.music.data.Song;
import com.liuli.music.data.Source;
import e3.d;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p3.C1314v;

/* loaded from: classes.dex */
public final class KugouSource implements MusicSource {
    public static final int $stable = 8;
    private final ConcurrentHashMap<String, String> coverCache;
    private final Http http;
    private final Source source;

    public KugouSource(Http http) {
        l.f(http, "http");
        this.http = http;
        this.source = Source.KUGOU;
        this.coverCache = new ConcurrentHashMap<>();
    }

    public static /* synthetic */ String a(Song song) {
        return scanSongs$lambda$30(song);
    }

    public static /* synthetic */ Song b(KugouSource kugouSource, h hVar) {
        return scanSongs$lambda$29(kugouSource, hVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x007f -> B:12:0x0082). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collectionPlaylist(java.lang.String r11, s3.InterfaceC1488d r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.liuli.music.data.source.KugouSource$collectionPlaylist$1
            if (r0 == 0) goto L13
            r0 = r12
            com.liuli.music.data.source.KugouSource$collectionPlaylist$1 r0 = (com.liuli.music.data.source.KugouSource$collectionPlaylist$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.liuli.music.data.source.KugouSource$collectionPlaylist$1 r0 = new com.liuli.music.data.source.KugouSource$collectionPlaylist$1
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.result
            t3.a r1 = t3.a.f14864n
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r11 = r0.L$1
            java.util.Iterator r11 = (java.util.Iterator) r11
            java.lang.Object r2 = r0.L$0
            com.liuli.music.data.source.KugouSource r2 = (com.liuli.music.data.source.KugouSource) r2
            e3.d.a0(r12)     // Catch: java.lang.Throwable -> L2f
            goto L82
        L2f:
            r12 = move-exception
            goto L89
        L31:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L39:
            e3.d.a0(r12)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r2 = "https://m.kugou.com/songlist/"
            r12.<init>(r2)
            r12.append(r11)
            java.lang.String r2 = "/"
            r12.append(r2)
            java.lang.String r12 = r12.toString()
            java.lang.String r4 = "https://www.kugou.com/songlist/"
            java.lang.String r11 = B1.s.i(r4, r11, r2)
            java.lang.String[] r11 = new java.lang.String[]{r12, r11}
            java.util.List r11 = p3.AbstractC1307o.W(r11)
            java.util.Iterator r11 = r11.iterator()
            r2 = r10
        L62:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto Lc6
            java.lang.Object r12 = r11.next()
            r5 = r12
            java.lang.String r5 = (java.lang.String) r5
            com.liuli.music.data.Http r4 = r2.http     // Catch: java.lang.Throwable -> L2f
            r0.L$0 = r2     // Catch: java.lang.Throwable -> L2f
            r0.L$1 = r11     // Catch: java.lang.Throwable -> L2f
            r0.label = r3     // Catch: java.lang.Throwable -> L2f
            r8 = 2
            r9 = 0
            r6 = 0
            r7 = r0
            java.lang.Object r12 = com.liuli.music.data.Http.resolvePage$default(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L2f
            if (r12 != r1) goto L82
            return r1
        L82:
            o3.j r12 = (o3.j) r12     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r12 = r12.f13146o     // Catch: java.lang.Throwable -> L2f
            java.lang.String r12 = (java.lang.String) r12     // Catch: java.lang.Throwable -> L2f
            goto L8d
        L89:
            o3.l r12 = e3.d.J(r12)
        L8d:
            boolean r4 = r12 instanceof o3.l
            r5 = 0
            if (r4 == 0) goto L93
            r12 = r5
        L93:
            java.lang.String r12 = (java.lang.String) r12
            if (r12 != 0) goto L98
            goto L62
        L98:
            java.util.List r4 = r2.scanSongs(r12)
            boolean r6 = r4.isEmpty()
            r6 = r6 ^ r3
            if (r6 == 0) goto L62
            com.liuli.music.data.source.Text r11 = com.liuli.music.data.source.Text.INSTANCE
            java.lang.String r0 = "<title>(.*?)</title>"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.lang.String r12 = r11.firstRegex(r12, r0)
            if (r12 == 0) goto Lbc
            java.lang.String r11 = r11.clean(r12)
            java.lang.String r12 = "_"
            java.lang.String r11 = K3.o.K0(r11, r12)
            goto Lbe
        Lbc:
            java.lang.String r11 = "酷狗歌单"
        Lbe:
            com.liuli.music.data.ImportedPlaylist r12 = new com.liuli.music.data.ImportedPlaylist
            com.liuli.music.data.Source r0 = com.liuli.music.data.Source.KUGOU
            r12.<init>(r11, r5, r4, r0)
            return r12
        Lc6:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "这个酷狗分享链接暂时解析不了，可以在酷狗里复制“歌单链接”再试"
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.KugouSource.collectionPlaylist(java.lang.String, s3.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0182  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.liuli.music.data.Song parseSong(b4.m r17) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.KugouSource.parseSong(b4.m):com.liuli.music.data.Song");
    }

    public static final Song scanSongs$lambda$29(KugouSource kugouSource, h hVar) {
        Object J4;
        l.f(hVar, "m");
        try {
            String group = ((j) hVar).f4690a.group();
            l.e(group, "group(...)");
            J4 = kugouSource.parseSong(JsonKt.parseJson(group));
        } catch (Throwable th) {
            J4 = d.J(th);
        }
        if (J4 instanceof o3.l) {
            J4 = null;
        }
        return (Song) J4;
    }

    public static final String scanSongs$lambda$30(Song song) {
        l.f(song, "it");
        return song.getId();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:1|(2:3|(8:5|6|7|8|(1:(1:11)(2:19|20))(3:21|22|(1:24))|12|13|(1:15)(1:17)))|27|6|7|8|(0)(0)|12|13|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x002b, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0056, code lost:
    
        r10 = e3.d.J(r9);
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005e A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object songInfo(java.lang.String r9, s3.InterfaceC1488d r10) {
        /*
            r8 = this;
            java.lang.String r0 = "https://m.kugou.com/app/i/getSongInfo.php?cmd=playInfo&hash="
            boolean r1 = r10 instanceof com.liuli.music.data.source.KugouSource$songInfo$1
            if (r1 == 0) goto L16
            r1 = r10
            com.liuli.music.data.source.KugouSource$songInfo$1 r1 = (com.liuli.music.data.source.KugouSource$songInfo$1) r1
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
            com.liuli.music.data.source.KugouSource$songInfo$1 r1 = new com.liuli.music.data.source.KugouSource$songInfo$1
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
            goto L53
        L2b:
            r9 = move-exception
            goto L56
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
            java.lang.String r9 = r10.toString()     // Catch: java.lang.Throwable -> L2b
            r5.label = r3     // Catch: java.lang.Throwable -> L2b
            r6 = 2
            r7 = 0
            r4 = 0
            r3 = r9
            java.lang.Object r10 = com.liuli.music.data.Http.getJson$default(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L2b
            if (r10 != r1) goto L53
            return r1
        L53:
            b4.m r10 = (b4.m) r10     // Catch: java.lang.Throwable -> L2b
            goto L5a
        L56:
            o3.l r10 = e3.d.J(r9)
        L5a:
            boolean r9 = r10 instanceof o3.l
            if (r9 == 0) goto L5f
            r10 = 0
        L5f:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.KugouSource.songInfo(java.lang.String, s3.d):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:1|(2:3|(11:5|6|7|8|(1:(1:11)(2:45|46))(5:47|(1:55)|51|52|(1:54))|12|13|(1:15)|16|(4:24|(1:26)(1:42)|(1:28)(1:41)|(3:30|(1:32)|(4:34|(2:36|(1:38))|39|40)))|43))|58|6|7|8|(0)(0)|12|13|(0)|16|(1:18)(7:20|22|24|(0)(0)|(0)(0)|(0)|43)) */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0029, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x008a, code lost:
    
        r11 = e3.d.J(r9);
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object trackerUrl(java.lang.String r9, java.lang.String r10, s3.InterfaceC1488d r11) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.KugouSource.trackerUrl(java.lang.String, java.lang.String, s3.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007e A[RETURN] */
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
            boolean r0 = r6 instanceof com.liuli.music.data.source.KugouSource$cover$1
            if (r0 == 0) goto L13
            r0 = r6
            com.liuli.music.data.source.KugouSource$cover$1 r0 = (com.liuli.music.data.source.KugouSource$cover$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.liuli.music.data.source.KugouSource$cover$1 r0 = new com.liuli.music.data.source.KugouSource$cover$1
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
            com.liuli.music.data.source.KugouSource r0 = (com.liuli.music.data.source.KugouSource) r0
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
            java.lang.Object r6 = r4.songInfo(r6, r0)
            if (r6 != r1) goto L61
            return r1
        L61:
            r0 = r4
        L62:
            b4.m r6 = (b4.m) r6
            java.lang.String r1 = "imgUrl"
            java.lang.String r6 = com.liuli.music.data.JsonKt.s(r6, r1)
            if (r6 == 0) goto L7e
            java.lang.String r1 = "{size}"
            java.lang.String r2 = "400"
            java.lang.String r6 = K3.v.e0(r6, r1, r2)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r0 = r0.coverCache
            java.lang.String r5 = r5.getId()
            r0.put(r5, r6)
            return r6
        L7e:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.KugouSource.cover(com.liuli.music.data.Song, s3.d):java.lang.Object");
    }

    @Override // com.liuli.music.data.source.MusicSource
    public String extractPlaylistId(String str, String str2) {
        l.f(str, "url");
        l.f(str2, "html");
        Text text = Text.INSTANCE;
        String firstRegex = text.firstRegex(str, "special/single/(\\d+)", "specialid=(\\d+)", "global_collection_id=([\\w_]+)", "(collection_\\d+_\\d+_\\d+_\\d+)");
        return firstRegex == null ? text.firstRegex(str2, "\"specialid\"\\s*:\\s*\"?(\\d+)", "(collection_\\d+_\\d+_\\d+_\\d+)", "global_collection_id\"?\\s*[:=]\\s*\"?([\\w_]+)") : firstRegex;
    }

    @Override // com.liuli.music.data.source.MusicSource
    public Source getSource() {
        return this.source;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object lyric(com.liuli.music.data.Song r11, s3.InterfaceC1488d r12) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.KugouSource.lyric(com.liuli.music.data.Song, s3.d):java.lang.Object");
    }

    @Override // com.liuli.music.data.source.MusicSource
    public boolean owns(String str) {
        l.f(str, "url");
        return o.l0(str, "kugou.com");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Type inference failed for: r5v13, types: [p3.v] */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.util.List, java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x014d -> B:12:0x0158). Please report as a decompilation issue!!! */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object playlist(java.lang.String r22, s3.InterfaceC1488d r23) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.KugouSource.playlist(java.lang.String, s3.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01ad A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0179 -> B:11:0x017e). Please report as a decompilation issue!!! */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object resolveUrl(com.liuli.music.data.Song r21, com.liuli.music.data.Quality r22, s3.InterfaceC1488d r23) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.KugouSource.resolveUrl(com.liuli.music.data.Song, com.liuli.music.data.Quality, s3.d):java.lang.Object");
    }

    public final List<Song> scanSongs(String str) {
        l.f(str, "html");
        J3.h w02 = m.w0(K3.m.c(new K3.m("\\{[^{}]*\"(?:hash|FileHash)\"\\s*:\\s*\"[0-9A-Fa-f]{32}\"[^{}]*\\}"), str), new N2.b(7, this));
        J3.b bVar = new J3.b(w02.iterator(), new CookieProvider(7));
        if (!bVar.hasNext()) {
            return C1314v.f13647n;
        }
        Object next = bVar.next();
        if (!bVar.hasNext()) {
            return e4.l.G(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (bVar.hasNext()) {
            arrayList.add(bVar.next());
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object search(java.lang.String r9, int r10, int r11, s3.InterfaceC1488d r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof com.liuli.music.data.source.KugouSource$search$1
            if (r0 == 0) goto L14
            r0 = r12
            com.liuli.music.data.source.KugouSource$search$1 r0 = (com.liuli.music.data.source.KugouSource$search$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            com.liuli.music.data.source.KugouSource$search$1 r0 = new com.liuli.music.data.source.KugouSource$search$1
            r0.<init>(r8, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r4.result
            t3.a r0 = t3.a.f14864n
            int r1 = r4.label
            r7 = 1
            if (r1 == 0) goto L39
            if (r1 != r7) goto L31
            int r11 = r4.I$1
            int r10 = r4.I$0
            java.lang.Object r9 = r4.L$0
            com.liuli.music.data.source.KugouSource r9 = (com.liuli.music.data.source.KugouSource) r9
            e3.d.a0(r12)
            goto L7a
        L31:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L39:
            e3.d.a0(r12)
            com.liuli.music.data.source.Text r12 = com.liuli.music.data.source.Text.INSTANCE
            java.lang.String r9 = r12.enc(r9)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r1 = "http://mobilecdn.kugou.com/api/v3/search/song?format=json&keyword="
            r12.<init>(r1)
            r12.append(r9)
            java.lang.String r9 = "&page="
            r12.append(r9)
            r12.append(r10)
            java.lang.String r9 = "&pagesize="
            r12.append(r9)
            r12.append(r11)
            java.lang.String r9 = "&showtype=1"
            r12.append(r9)
            java.lang.String r2 = r12.toString()
            com.liuli.music.data.Http r1 = r8.http
            r4.L$0 = r8
            r4.I$0 = r10
            r4.I$1 = r11
            r4.label = r7
            r3 = 0
            r5 = 2
            r6 = 0
            java.lang.Object r12 = com.liuli.music.data.Http.getJson$default(r1, r2, r3, r4, r5, r6)
            if (r12 != r0) goto L79
            return r0
        L79:
            r9 = r8
        L7a:
            b4.m r12 = (b4.m) r12
            java.lang.String r0 = "data"
            b4.x r12 = com.liuli.music.data.JsonKt.o(r12, r0)
            java.lang.String r0 = "info"
            b4.e r0 = com.liuli.music.data.JsonKt.a(r12, r0)
            if (r0 == 0) goto La9
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L93:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto Lab
            java.lang.Object r2 = r0.next()
            b4.m r2 = (b4.m) r2
            com.liuli.music.data.Song r2 = r9.parseSong(r2)
            if (r2 == 0) goto L93
            r1.add(r2)
            goto L93
        La9:
            p3.v r1 = p3.C1314v.f13647n
        Lab:
            java.lang.String r9 = "total"
            java.lang.Integer r9 = com.liuli.music.data.JsonKt.i(r12, r9)
            if (r9 == 0) goto Lb8
            int r9 = r9.intValue()
            goto Lbc
        Lb8:
            int r9 = r1.size()
        Lbc:
            com.liuli.music.data.SearchPage r12 = new com.liuli.music.data.SearchPage
            int r11 = r11 * r10
            if (r11 >= r9) goto Lc9
            boolean r11 = r1.isEmpty()
            r11 = r11 ^ r7
            if (r11 == 0) goto Lc9
            goto Lca
        Lc9:
            r7 = 0
        Lca:
            r12.<init>(r1, r9, r10, r7)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.KugouSource.search(java.lang.String, int, int, s3.d):java.lang.Object");
    }
}
