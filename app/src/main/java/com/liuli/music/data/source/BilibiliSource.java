/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】B 站音源：cid 解析、音视频流提取
 * 【原始类名】com.liuli.music.data.source.BilibiliSource
 */
package com.liuli.music.data.source;

import C3.g;
import C3.l;
import K3.o;
import K3.v;
import V3.d;
import b4.C;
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
import java.util.concurrent.ConcurrentHashMap;
import p3.AbstractC1306n;
import q3.C1362b;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class BilibiliSource implements MusicSource {

    @Deprecated
    public static final String BILI_UA = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36";

    @Deprecated
    public static final String REFERER = "https://www.bilibili.com/";
    private volatile String cachedBuvid;
    private final ConcurrentHashMap<String, String> cidCache;
    private final Http http;
    private final Source source;
    private final V3.a spiMutex;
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

    public BilibiliSource(Http http) {
        l.f(http, "http");
        this.http = http;
        this.source = Source.BILIBILI;
        this.cidCache = new ConcurrentHashMap<>();
        this.spiMutex = d.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object apiHeaders(boolean r7, s3.InterfaceC1488d r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.liuli.music.data.source.BilibiliSource$apiHeaders$1
            if (r0 == 0) goto L13
            r0 = r8
            com.liuli.music.data.source.BilibiliSource$apiHeaders$1 r0 = (com.liuli.music.data.source.BilibiliSource$apiHeaders$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.liuli.music.data.source.BilibiliSource$apiHeaders$1 r0 = new com.liuli.music.data.source.BilibiliSource$apiHeaders$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            t3.a r1 = t3.a.f14864n
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            int r7 = r0.I$0
            java.lang.Object r1 = r0.L$2
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r0.L$1
            o3.j[] r2 = (o3.j[]) r2
            java.lang.Object r0 = r0.L$0
            o3.j[] r0 = (o3.j[]) r0
            e3.d.a0(r8)
            goto L72
        L35:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3d:
            e3.d.a0(r8)
            r8 = 3
            o3.j[] r2 = new o3.j[r8]
            o3.j r8 = new o3.j
            java.lang.String r4 = "User-Agent"
            java.lang.String r5 = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36"
            r8.<init>(r4, r5)
            r4 = 0
            r2[r4] = r8
            o3.j r8 = new o3.j
            java.lang.String r4 = "Referer"
            java.lang.String r5 = "https://www.bilibili.com/"
            r8.<init>(r4, r5)
            r2[r3] = r8
            r0.L$0 = r2
            r0.L$1 = r2
            java.lang.String r8 = "Cookie"
            r0.L$2 = r8
            r4 = 2
            r0.I$0 = r4
            r0.label = r3
            java.lang.Object r7 = r6.cookieHeader(r7, r0)
            if (r7 != r1) goto L6e
            return r1
        L6e:
            r1 = r8
            r0 = r2
            r8 = r7
            r7 = r4
        L72:
            o3.j r3 = new o3.j
            r3.<init>(r1, r8)
            r2[r7] = r3
            java.util.Map r7 = p3.AbstractC1288B.H(r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.BilibiliSource.apiHeaders(boolean, s3.d):java.lang.Object");
    }

    public static /* synthetic */ Object apiHeaders$default(BilibiliSource bilibiliSource, boolean z4, InterfaceC1488d interfaceC1488d, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z4 = false;
        }
        return bilibiliSource.apiHeaders(z4, interfaceC1488d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(10:1|(2:3|(7:5|6|(1:(1:(24:10|11|12|13|(1:15)|16|(1:18)|19|(1:21)(1:54)|(1:23)(1:53)|24|(1:26)(1:52)|(1:28)(1:51)|29|30|31|(1:33)|34|(1:36)(1:49)|37|(1:39)(1:48)|40|41|42)(2:61|62))(1:63))(3:76|(1:95)(1:82)|(1:(2:91|(1:93)(1:94))(1:90))(1:86))|(2:73|74)|65|66|(1:68)(22:69|13|(0)|16|(0)|19|(0)(0)|(0)(0)|24|(0)(0)|(0)(0)|29|30|31|(0)|34|(0)(0)|37|(0)(0)|40|41|42)))|96|6|(0)(0)|(0)|65|66|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0147, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0148, code lost:
    
        r8 = r2;
        r7 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00b3, code lost:
    
        if (r0 != null) goto L89;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x011a A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:12:0x003f, B:13:0x00db, B:16:0x00ee, B:19:0x0107, B:23:0x011a, B:24:0x0120, B:28:0x012b, B:29:0x0131), top: B:11:0x003f }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x012b A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:12:0x003f, B:13:0x00db, B:16:0x00ee, B:19:0x0107, B:23:0x011a, B:24:0x0120, B:28:0x012b, B:29:0x0131), top: B:11:0x003f }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8, types: [V3.a] */
    /* JADX WARN: Type inference failed for: r9v8, types: [V3.a] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object cookieHeader(boolean r19, s3.InterfaceC1488d r20) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.BilibiliSource.cookieHeader(boolean, s3.d):java.lang.Object");
    }

    public static /* synthetic */ Object cookieHeader$default(BilibiliSource bilibiliSource, boolean z4, InterfaceC1488d interfaceC1488d, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z4 = false;
        }
        return bilibiliSource.cookieHeader(z4, interfaceC1488d);
    }

    private final String normalizeCover(String str) {
        String obj = str != null ? o.N0(str).toString() : null;
        if (obj == null) {
            obj = "";
        }
        if (obj.length() == 0) {
            return null;
        }
        return v.g0(false, obj, "//") ? "https:".concat(obj) : v.g0(false, obj, "http://") ? "https://".concat(o.B0(obj, "http://")) : obj;
    }

    private final long parseDurationMs(String str) {
        long longValue;
        if (str == null || o.u0(str)) {
            return 0L;
        }
        List E02 = o.E0(o.N0(str).toString(), new char[]{':'});
        ArrayList arrayList = new ArrayList();
        Iterator it = E02.iterator();
        while (it.hasNext()) {
            Long j02 = v.j0((String) it.next());
            if (j02 != null) {
                arrayList.add(j02);
            }
        }
        int size = arrayList.size();
        if (size == 1) {
            longValue = ((Number) arrayList.get(0)).longValue();
        } else {
            if (size != 2) {
                if (size != 3) {
                    return 0L;
                }
                return (((Number) arrayList.get(2)).longValue() + (((Number) arrayList.get(1)).longValue() * 60) + (((Number) arrayList.get(0)).longValue() * 3600)) * 1000;
            }
            longValue = ((Number) arrayList.get(1)).longValue() + (((Number) arrayList.get(0)).longValue() * 60);
        }
        return longValue * 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0072, code lost:
    
        if (r12 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009e, code lost:
    
        if (r7 == null) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0101 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object resolveCid(com.liuli.music.data.Song r11, s3.InterfaceC1488d r12) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.BilibiliSource.resolveCid(com.liuli.music.data.Song, s3.d):java.lang.Object");
    }

    private static final String resolveUrl$pickStreamUrl(m mVar) {
        String a5;
        C1362b x4 = e4.l.x();
        String s5 = JsonKt.s(mVar, "baseUrl");
        if (s5 != null) {
            x4.add(s5);
        }
        String s6 = JsonKt.s(mVar, "base_url");
        if (s6 != null) {
            x4.add(s6);
        }
        e a6 = JsonKt.a(mVar, "backupUrl");
        if (a6 == null) {
            a6 = JsonKt.a(mVar, "backup_url");
        }
        Object obj = null;
        if (a6 != null) {
            for (m mVar2 : a6.f8700n) {
                C c5 = mVar2 instanceof C ? (C) mVar2 : null;
                if (c5 != null && (a5 = c5.a()) != null) {
                    if (!v.g0(false, a5, "http")) {
                        a5 = null;
                    }
                    if (a5 != null) {
                        x4.add(a5);
                    }
                }
            }
        }
        List j02 = AbstractC1306n.j0(e4.l.q(x4));
        if (j02.isEmpty()) {
            return null;
        }
        Iterator it = j02.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str = (String) next;
            if (!o.l0(str, "mirrorcosov") && !o.l0(str, "mcdn.bilivideo")) {
                obj = next;
                break;
            }
        }
        String str2 = (String) obj;
        return str2 == null ? (String) AbstractC1306n.m0(j02) : str2;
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
        String firstRegex = text.firstRegex(str, "(BV[0-9A-Za-z]{8,14})");
        return firstRegex == null ? text.firstRegex(str2, "\"bvid\"\\s*:\\s*\"(BV[0-9A-Za-z]{8,14})\"") : firstRegex;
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
        return o.l0(str, "bilibili.com") || o.l0(str, "b23.tv");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x017e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0090 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object playlist(java.lang.String r26, s3.InterfaceC1488d r27) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.BilibiliSource.playlist(java.lang.String, s3.d):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0143 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0102 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x00b4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x015a A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0283  */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v6 */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object resolveUrl(com.liuli.music.data.Song r23, com.liuli.music.data.Quality r24, s3.InterfaceC1488d r25) {
        /*
            Method dump skipped, instructions count: 936
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.BilibiliSource.resolveUrl(com.liuli.music.data.Song, com.liuli.music.data.Quality, s3.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00cc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00aa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object search(java.lang.String r28, int r29, int r30, s3.InterfaceC1488d r31) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.BilibiliSource.search(java.lang.String, int, int, s3.d):java.lang.Object");
    }
}
