/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】汽水音乐音源（无公开播放接口，播放时匹配同名歌曲）
 * 【判断依据】界面文案 "汽水音乐歌单" "汽水音乐分享页解析失败，请确认链接是“分享歌单”复制出来的"
 * 【原始类名】com.liuli.music.data.source.QishuiSource
 */
package com.liuli.music.data.source;

import B1.s;
import C3.g;
import C3.l;
import C3.w;
import K3.o;
import K3.v;
import b4.C;
import b4.e;
import b4.m;
import b4.x;
import com.liuli.music.data.Http;
import com.liuli.music.data.ImportedPlaylist;
import com.liuli.music.data.JsonKt;
import com.liuli.music.data.OriginTag;
import com.liuli.music.data.Quality;
import com.liuli.music.data.SearchPage;
import com.liuli.music.data.Song;
import com.liuli.music.data.Source;
import com.liuli.music.data.source.MusicSource;
import e3.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import o3.z;
import p3.AbstractC1306n;
import p3.AbstractC1307o;
import p3.C1314v;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class QishuiSource implements MusicSource {
    public static final int $stable = 8;
    private final Http http;
    private final Source source;

    public QishuiSource(Http http) {
        l.f(http, "http");
        this.http = http;
        this.source = Source.QISHUI;
    }

    private final String coverOf(x xVar) {
        String a5;
        if (xVar == null) {
            return null;
        }
        e a6 = JsonKt.a(xVar, "urls");
        m mVar = a6 != null ? (m) AbstractC1306n.n0(a6) : null;
        C c5 = mVar instanceof C ? (C) mVar : null;
        if (c5 == null || (a5 = c5.a()) == null) {
            return null;
        }
        String s5 = JsonKt.s(xVar, "uri");
        return (s5 == null || v.Y(false, a5, ".jpg") || v.Y(false, a5, ".png") || v.Y(false, a5, ".webp")) ? a5 : s.t(a5, s5, "~c5_375x375.jpg");
    }

    private final String extractRouterData(String str) {
        Object obj;
        Iterator it = AbstractC1307o.W("_ROUTER_DATA = ", "_ROUTER_DATA=", "__INITIAL_STATE__ = ", "__INITIAL_STATE__=").iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (o.l0(str, (String) obj)) {
                break;
            }
        }
        String str2 = (String) obj;
        if (str2 == null) {
            return null;
        }
        int length = str2.length() + o.s0(str, str2, 0, false, 6);
        int s02 = o.s0(str, "</script>", length, false, 4);
        Integer valueOf = Integer.valueOf(s02);
        if (s02 <= 0) {
            valueOf = null;
        }
        if (valueOf == null) {
            return null;
        }
        String substring = str.substring(length, valueOf.intValue());
        l.e(substring, "substring(...)");
        return o.O0(o.N0(substring).toString(), ';');
    }

    private final boolean has(x xVar, String str) {
        return xVar.containsKey(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z parseSharePage$lambda$1(QishuiSource qishuiSource, LinkedHashMap linkedHashMap, w wVar, w wVar2, x xVar) {
        l.f(xVar, "obj");
        Song song = qishuiSource.toSong(xVar);
        if (song != null) {
            linkedHashMap.putIfAbsent(song.getId(), song);
        } else if (wVar.f1301n == null && JsonKt.s(xVar, "title") != null && (qishuiSource.has(xVar, "cover_url") || qishuiSource.has(xVar, "url_cover"))) {
            wVar.f1301n = JsonKt.s(xVar, "title");
            x o5 = JsonKt.o(xVar, "url_cover");
            if (o5 == null) {
                o5 = JsonKt.o(xVar, "cover_url");
            }
            wVar2.f1301n = qishuiSource.coverOf(o5);
        }
        return z.f13166a;
    }

    private final Song toSong(x xVar) {
        String s5;
        String s6;
        e a5 = JsonKt.a(xVar, "artists");
        if (a5 == null || (s5 = JsonKt.s(xVar, "name")) == null || (s6 = JsonKt.s(xVar, "id")) == null) {
            return null;
        }
        if (!xVar.containsKey("duration") && !xVar.containsKey("album")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (m mVar : a5.f8700n) {
            String s7 = JsonKt.s(mVar instanceof x ? (x) mVar : null, "name");
            if (s7 != null) {
                arrayList.add(s7);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        x o5 = JsonKt.o(xVar, "album");
        Long l5 = JsonKt.l(xVar, "duration");
        long longValue = l5 != null ? l5.longValue() : 0L;
        Source source = Source.QISHUI;
        String clean = Text.INSTANCE.clean(s5);
        String s02 = AbstractC1306n.s0(arrayList, "/", null, null, null, 62);
        String s8 = JsonKt.s(o5, "name");
        if (s8 == null) {
            s8 = "";
        }
        String str = s8;
        if (1 <= longValue && longValue < 10001) {
            longValue *= 1000;
        }
        return new Song(source, s6, clean, s02, str, longValue, coverOf(JsonKt.o(o5, "url_cover")), (Map) null, OriginTag.Companion.guess(s5), false, 640, (g) null);
    }

    @Override // com.liuli.music.data.source.MusicSource
    public Object cover(Song song, InterfaceC1488d interfaceC1488d) {
        return MusicSource.DefaultImpls.cover(this, song, interfaceC1488d);
    }

    @Override // com.liuli.music.data.source.MusicSource
    public String extractPlaylistId(String str, String str2) {
        l.f(str, "url");
        l.f(str2, "html");
        String firstRegex = Text.INSTANCE.firstRegex(str, "playlist_id=(\\d+)");
        if (firstRegex != null) {
            return firstRegex;
        }
        if (parseSharePage(str2) != null) {
            return str;
        }
        return null;
    }

    @Override // com.liuli.music.data.source.MusicSource
    public Source getSource() {
        return this.source;
    }

    @Override // com.liuli.music.data.source.MusicSource
    public Object lyric(Song song, InterfaceC1488d interfaceC1488d) {
        return null;
    }

    @Override // com.liuli.music.data.source.MusicSource
    public boolean owns(String str) {
        l.f(str, "url");
        return o.l0(str, "qishui") || o.l0(str, "music.douyin.com");
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [C3.w, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [C3.w, java.lang.Object] */
    public final ImportedPlaylist parseSharePage(String str) {
        Object J4;
        l.f(str, "html");
        String extractRouterData = extractRouterData(str);
        if (extractRouterData == null) {
            return null;
        }
        try {
            J4 = JsonKt.parseJson(extractRouterData);
        } catch (Throwable th) {
            J4 = d.J(th);
        }
        if (J4 instanceof o3.l) {
            J4 = null;
        }
        m mVar = (m) J4;
        if (mVar == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ?? obj = new Object();
        ?? obj2 = new Object();
        JsonKt.walkObjects(mVar, new b(this, linkedHashMap, obj, obj2, 0));
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        String str2 = (String) obj.f1301n;
        if (str2 == null) {
            Text text = Text.INSTANCE;
            String firstRegex = text.firstRegex(str, "<title>(.*?)</title>");
            String clean = firstRegex != null ? text.clean(firstRegex) : null;
            str2 = clean == null ? "汽水音乐歌单" : clean;
        }
        String str3 = (String) obj2.f1301n;
        Collection values = linkedHashMap.values();
        l.e(values, "<get-values>(...)");
        return new ImportedPlaylist(str2, str3, AbstractC1306n.F0(values), Source.QISHUI);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0066 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object playlist(java.lang.String r8, s3.InterfaceC1488d r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.liuli.music.data.source.QishuiSource$playlist$1
            if (r0 == 0) goto L14
            r0 = r9
            com.liuli.music.data.source.QishuiSource$playlist$1 r0 = (com.liuli.music.data.source.QishuiSource$playlist$1) r0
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
            com.liuli.music.data.source.QishuiSource$playlist$1 r0 = new com.liuli.music.data.source.QishuiSource$playlist$1
            r0.<init>(r7, r9)
            goto L12
        L1a:
            java.lang.Object r9 = r4.result
            t3.a r0 = t3.a.f14864n
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2d
            java.lang.Object r8 = r4.L$0
            com.liuli.music.data.source.QishuiSource r8 = (com.liuli.music.data.source.QishuiSource) r8
            e3.d.a0(r9)
            goto L5a
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L35:
            e3.d.a0(r9)
            r9 = 0
            java.lang.String r1 = "http"
            boolean r9 = K3.v.g0(r9, r8, r1)
            if (r9 == 0) goto L42
            goto L48
        L42:
            java.lang.String r9 = "https://music.douyin.com/qishui/share/playlist?playlist_id="
            java.lang.String r8 = r9.concat(r8)
        L48:
            com.liuli.music.data.Http r1 = r7.http
            r4.L$0 = r7
            r4.label = r2
            r5 = 2
            r6 = 0
            r3 = 0
            r2 = r8
            java.lang.Object r9 = com.liuli.music.data.Http.resolvePage$default(r1, r2, r3, r4, r5, r6)
            if (r9 != r0) goto L59
            return r0
        L59:
            r8 = r7
        L5a:
            o3.j r9 = (o3.j) r9
            java.lang.Object r9 = r9.f13146o
            java.lang.String r9 = (java.lang.String) r9
            com.liuli.music.data.ImportedPlaylist r8 = r8.parseSharePage(r9)
            if (r8 == 0) goto L67
            return r8
        L67:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "汽水音乐分享页解析失败，请确认链接是“分享歌单”复制出来的"
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.QishuiSource.playlist(java.lang.String, s3.d):java.lang.Object");
    }

    @Override // com.liuli.music.data.source.MusicSource
    public Object resolveUrl(Song song, Quality quality, InterfaceC1488d interfaceC1488d) {
        return null;
    }

    @Override // com.liuli.music.data.source.MusicSource
    public Object search(String str, int i5, int i6, InterfaceC1488d interfaceC1488d) {
        return new SearchPage(C1314v.f13647n, 0, i5, false);
    }
}
