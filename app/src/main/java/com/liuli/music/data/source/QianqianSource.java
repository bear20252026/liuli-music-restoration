/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】千千音源适配
 * 【原始类名】com.liuli.music.data.source.QianqianSource
 */
package com.liuli.music.data.source;

import C3.g;
import C3.l;
import K3.o;
import L2.CookieProvider;
import b4.e;
import b4.m;
import com.liuli.music.data.Http;
import com.liuli.music.data.JsonKt;
import com.liuli.music.data.Song;
import com.liuli.music.data.Source;
import com.liuli.music.data.source.MusicSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import o3.j;
import p3.AbstractC1288B;
import p3.AbstractC1306n;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class QianqianSource implements MusicSource {

    @Deprecated
    public static final String APP_ID = "16073360";

    @Deprecated
    public static final String REFERER = "https://music.91q.com/player";

    @Deprecated
    public static final String SECRET = "0b50b02fd0d73a9c4c8c3a781c30845f";
    private final Map<String, String> headers;
    private final Http http;
    private final Source source;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }
    }

    public QianqianSource(Http http) {
        l.f(http, "http");
        this.http = http;
        this.source = Source.QIANQIAN;
        this.headers = AbstractC1288B.G(new j("Referer", REFERER));
    }

    public static /* synthetic */ CharSequence a(Map.Entry entry) {
        return signedQuery$lambda$1(entry);
    }

    public static /* synthetic */ CharSequence b(Map.Entry entry) {
        return signedQuery$lambda$0(entry);
    }

    private final String joinArtists(m mVar) {
        e a5 = JsonKt.a(mVar, "artist");
        if (a5 == null) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        List list = a5.f8700n;
        for (Object obj : list) {
            Integer i5 = JsonKt.i((m) obj, "artistType");
            if ((i5 != null ? i5.intValue() : 0) == 38) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String s5 = JsonKt.s((m) it.next(), "name");
            String obj2 = s5 != null ? o.N0(s5).toString() : null;
            if (obj2 != null) {
                arrayList2.add(obj2);
            }
        }
        List j02 = AbstractC1306n.j0(arrayList2);
        if (j02.isEmpty()) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                String s6 = JsonKt.s((m) it2.next(), "name");
                String obj3 = s6 != null ? o.N0(s6).toString() : null;
                if (obj3 != null) {
                    arrayList3.add(obj3);
                }
            }
            j02 = AbstractC1306n.j0(arrayList3);
        }
        return AbstractC1306n.s0(j02, "/", null, null, null, 62);
    }

    private final String signedQuery(Map<String, String> map) {
        TreeMap treeMap = new TreeMap(map);
        treeMap.put("appid", APP_ID);
        treeMap.put("timestamp", String.valueOf(System.currentTimeMillis() / 1000));
        Set entrySet = treeMap.entrySet();
        l.e(entrySet, "<get-entries>(...)");
        treeMap.put("sign", Text.INSTANCE.md5(AbstractC1306n.s0(entrySet, "&", null, null, new CookieProvider(11), 30).concat(SECRET)));
        Set entrySet2 = treeMap.entrySet();
        l.e(entrySet2, "<get-entries>(...)");
        return AbstractC1306n.s0(entrySet2, "&", null, null, new CookieProvider(12), 30);
    }

    public static final CharSequence signedQuery$lambda$0(Map.Entry entry) {
        l.f(entry, "it");
        return entry.getKey() + "=" + entry.getValue();
    }

    public static final CharSequence signedQuery$lambda$1(Map.Entry entry) {
        l.f(entry, "it");
        Object key = entry.getKey();
        Text text = Text.INSTANCE;
        Object value = entry.getValue();
        l.e(value, "<get-value>(...)");
        return key + "=" + text.enc((String) value);
    }

    @Override // com.liuli.music.data.source.MusicSource
    public Object cover(Song song, InterfaceC1488d interfaceC1488d) {
        return MusicSource.DefaultImpls.cover(this, song, interfaceC1488d);
    }

    @Override // com.liuli.music.data.source.MusicSource
    public String extractPlaylistId(String str, String str2) {
        l.f(str, "url");
        l.f(str2, "html");
        return Text.INSTANCE.firstRegex(str, "songlist/(\\d+)", "[?&]id=(\\d+)");
    }

    @Override // com.liuli.music.data.source.MusicSource
    public Source getSource() {
        return this.source;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(7:5|6|7|(1:(1:(7:11|12|13|(1:15)|16|(3:18|(1:20)|(2:22|23))|25)(2:27|28))(1:29))(5:43|(2:45|(1:47))|53|49|(1:51)(1:52))|30|(3:36|(1:38)|(7:40|(1:42)|12|13|(0)|16|(0)))|25))|56|6|7|(0)(0)|30|(5:32|34|36|(0)|(0))|25) */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0059, code lost:
    
        if (r9 == null) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x002c, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00be, code lost:
    
        r9 = e3.d.J(r8);
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ac A[Catch: all -> 0x002c, TRY_ENTER, TryCatch #0 {all -> 0x002c, blocks: (B:11:0x0027, B:12:0x00bb, B:40:0x00ac), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object lyric(com.liuli.music.data.Song r8, s3.InterfaceC1488d r9) {
        /*
            Method dump skipped, instructions count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.QianqianSource.lyric(com.liuli.music.data.Song, s3.d):java.lang.Object");
    }

    @Override // com.liuli.music.data.source.MusicSource
    public boolean owns(String str) {
        l.f(str, "url");
        return o.l0(str, "music.91q.com") || o.l0(str, "music.taihe.com");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x014d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object playlist(java.lang.String r28, s3.InterfaceC1488d r29) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.QianqianSource.playlist(java.lang.String, s3.d):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x0068, code lost:
    
        if (r0 == null) goto L128;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01e7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x0118 -> B:12:0x0119). Please report as a decompilation issue!!! */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object resolveUrl(com.liuli.music.data.Song r23, com.liuli.music.data.Quality r24, s3.InterfaceC1488d r25) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.QianqianSource.resolveUrl(com.liuli.music.data.Song, com.liuli.music.data.Quality, s3.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object search(java.lang.String r26, int r27, int r28, s3.InterfaceC1488d r29) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.QianqianSource.search(java.lang.String, int, int, s3.d):java.lang.Object");
    }
}
