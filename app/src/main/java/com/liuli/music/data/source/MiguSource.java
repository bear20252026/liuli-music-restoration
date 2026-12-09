/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】咪咕音源适配
 * 【原始类名】com.liuli.music.data.source.MiguSource
 */
package com.liuli.music.data.source;

import C3.g;
import C3.l;
import K3.o;
import K3.v;
import com.liuli.music.data.Http;
import com.liuli.music.data.Song;
import com.liuli.music.data.Source;
import com.liuli.music.data.source.MusicSource;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class MiguSource implements MusicSource {

    @Deprecated
    public static final String ANDROID_UA = "Android_migu/7.41.13 okhttp/3.12.13";

    @Deprecated
    public static final String CHANNEL = "0146832";

    @Deprecated
    public static final String MOBILE_UA = "Mozilla/5.0 (iPhone; CPU iPhone OS 15_0 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/15.0 Mobile/15E148 Safari/604.1";

    @Deprecated
    public static final String VERSION = "7.41.13";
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

    public MiguSource(Http http) {
        l.f(http, "http");
        this.http = http;
        this.source = Source.MIGU;
    }

    private final String normalizeDownloadUrl(String str) {
        String obj = str != null ? o.N0(str).toString() : null;
        if (obj == null) {
            obj = "";
        }
        if (obj.length() == 0) {
            return null;
        }
        return v.g0(false, obj, "//") ? "https:".concat(obj) : v.g0(false, obj, "ftp://218.200.160.122:21/") ? "https://freetyst.nf.migu.cn/".concat(o.B0(obj, "ftp://218.200.160.122:21/")) : obj;
    }

    private final String normalizeImage(String str) {
        String obj = str != null ? o.N0(str).toString() : null;
        if (obj == null) {
            obj = "";
        }
        if (obj.length() == 0) {
            return null;
        }
        return (v.g0(false, obj, "https://") || v.g0(false, obj, "http://")) ? obj : v.g0(false, obj, "//") ? "https:".concat(obj) : v.g0(false, obj, "/") ? "https://d.musicapp.migu.cn".concat(obj) : obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0110, code lost:
    
        if (r10 != null) goto L71;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.liuli.music.data.Song parseItem(b4.m r20) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.MiguSource.parseItem(b4.m):com.liuli.music.data.Song");
    }

    @Override // com.liuli.music.data.source.MusicSource
    public Object cover(Song song, InterfaceC1488d interfaceC1488d) {
        return MusicSource.DefaultImpls.cover(this, song, interfaceC1488d);
    }

    @Override // com.liuli.music.data.source.MusicSource
    public String extractPlaylistId(String str, String str2) {
        l.f(str, "url");
        l.f(str2, "html");
        return Text.INSTANCE.firstRegex(str, "playlistId=(\\d+)", "playlist/(\\d+)", "[?&]id=(\\d+)");
    }

    @Override // com.liuli.music.data.source.MusicSource
    public Source getSource() {
        return this.source;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(6:5|6|7|(1:(1:(6:11|12|13|(1:15)|16|(3:18|(1:20)|(2:22|23)(1:25))(1:26))(2:28|29))(1:30))(5:46|(2:48|(1:50))|56|52|(1:54)(1:55))|31|(1:44)(3:35|(1:37)|(8:39|40|(1:42)|12|13|(0)|16|(0)(0))(1:43))))|59|6|7|(0)(0)|31|(2:33|44)(1:45)) */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x005b, code lost:
    
        if (r11 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x002e, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e1, code lost:
    
        r11 = e3.d.J(r10);
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object lyric(com.liuli.music.data.Song r10, s3.InterfaceC1488d r11) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.MiguSource.lyric(com.liuli.music.data.Song, s3.d):java.lang.Object");
    }

    @Override // com.liuli.music.data.source.MusicSource
    public boolean owns(String str) {
        l.f(str, "url");
        return o.l0(str, "migu.cn");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0100 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object playlist(java.lang.String r14, s3.InterfaceC1488d r15) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.MiguSource.playlist(java.lang.String, s3.d):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:79|(1:81)|82|(1:84)|85|86|87|88|89|90|(1:92)(11:93|13|14|15|16|(0)|19|(12:21|23|27|(0)(0)|(0)|32|(0)|46|(0)(0)|58|59|60)|76|77|(1:101)(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x009c, code lost:
    
        if (r0 == null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x00c0, code lost:
    
        if (r2 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x02d2, code lost:
    
        r0 = "flac";
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0313, code lost:
    
        if (r11.equals(r19) == false) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x031f, code lost:
    
        r7 = com.liuli.music.data.Quality.STANDARD;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x031c, code lost:
    
        if (r11.equals(r18) == false) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x022e, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x022f, code lost:
    
        r29 = r4;
        r4 = r2;
        r2 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0235, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0340 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:93:0x021d -> B:13:0x0222). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:97:0x0238 -> B:15:0x0224). Please report as a decompilation issue!!! */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object resolveUrl(com.liuli.music.data.Song r31, com.liuli.music.data.Quality r32, s3.InterfaceC1488d r33) {
        /*
            Method dump skipped, instructions count: 834
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.MiguSource.resolveUrl(com.liuli.music.data.Song, com.liuli.music.data.Quality, s3.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object search(java.lang.String r8, int r9, int r10, s3.InterfaceC1488d r11) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.MiguSource.search(java.lang.String, int, int, s3.d):java.lang.Object");
    }
}
