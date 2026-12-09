/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】5sing 原创音源适配
 * 【原始类名】com.liuli.music.data.source.FivesingSource
 */
package com.liuli.music.data.source;

import C3.l;
import K3.o;
import com.liuli.music.data.Http;
import com.liuli.music.data.Source;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class FivesingSource implements MusicSource {
    public static final int $stable = 8;
    private final Http http;
    private final ConcurrentHashMap<String, Meta> metaCache;
    private final Source source;

    /* loaded from: classes.dex */
    public static final class Meta {
        private final String cover;
        private final String lyric;

        public Meta(String str, String str2) {
            this.cover = str;
            this.lyric = str2;
        }

        public static /* synthetic */ Meta copy$default(Meta meta, String str, String str2, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                str = meta.cover;
            }
            if ((i5 & 2) != 0) {
                str2 = meta.lyric;
            }
            return meta.copy(str, str2);
        }

        public final String component1() {
            return this.cover;
        }

        public final String component2() {
            return this.lyric;
        }

        public final Meta copy(String str, String str2) {
            return new Meta(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Meta)) {
                return false;
            }
            Meta meta = (Meta) obj;
            return l.a(this.cover, meta.cover) && l.a(this.lyric, meta.lyric);
        }

        public final String getCover() {
            return this.cover;
        }

        public final String getLyric() {
            return this.lyric;
        }

        public int hashCode() {
            String str = this.cover;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.lyric;
            return hashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "Meta(cover=" + this.cover + ", lyric=" + this.lyric + ")";
        }
    }

    public FivesingSource(Http http) {
        l.f(http, "http");
        this.http = http;
        this.source = Source.FIVESING;
        this.metaCache = new ConcurrentHashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x009b A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchMeta(com.liuli.music.data.Song r10, s3.InterfaceC1488d r11) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.FivesingSource.fetchMeta(com.liuli.music.data.Song, s3.d):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0049, code lost:
    
        if (r2 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001b, code lost:
    
        if (r0 == null) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final o3.j songParts(com.liuli.music.data.Song r6) {
        /*
            r5 = this;
            java.util.Map r0 = r6.getExtra()
            java.lang.String r1 = "songid"
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r1 = 124(0x7c, float:1.74E-43)
            r2 = 0
            if (r0 == 0) goto L1d
            boolean r3 = K3.o.u0(r0)
            r3 = r3 ^ 1
            if (r3 == 0) goto L1a
            goto L1b
        L1a:
            r0 = r2
        L1b:
            if (r0 != 0) goto L32
        L1d:
            java.lang.String r0 = r6.getId()
            java.lang.String r0 = K3.o.J0(r0, r1)
            boolean r3 = K3.o.u0(r0)
            r3 = r3 ^ 1
            if (r3 == 0) goto L2e
            goto L2f
        L2e:
            r0 = r2
        L2f:
            if (r0 != 0) goto L32
            return r2
        L32:
            java.util.Map r3 = r6.getExtra()
            java.lang.String r4 = "songtype"
            java.lang.Object r3 = r3.get(r4)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L4b
            boolean r4 = K3.o.u0(r3)
            r4 = r4 ^ 1
            if (r4 == 0) goto L49
            r2 = r3
        L49:
            if (r2 != 0) goto L5d
        L4b:
            java.lang.String r6 = r6.getId()
            java.lang.String r2 = "yc"
            java.lang.String r6 = K3.o.G0(r6, r1, r2)
            boolean r1 = K3.o.u0(r6)
            if (r1 == 0) goto L5c
            goto L5d
        L5c:
            r2 = r6
        L5d:
            o3.j r6 = new o3.j
            r6.<init>(r0, r2)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.FivesingSource.songParts(com.liuli.music.data.Song):o3.j");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004a A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object cover(com.liuli.music.data.Song r5, s3.InterfaceC1488d r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.liuli.music.data.source.FivesingSource$cover$1
            if (r0 == 0) goto L13
            r0 = r6
            com.liuli.music.data.source.FivesingSource$cover$1 r0 = (com.liuli.music.data.source.FivesingSource$cover$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.liuli.music.data.source.FivesingSource$cover$1 r0 = new com.liuli.music.data.source.FivesingSource$cover$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            t3.a r1 = t3.a.f14864n
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            e3.d.a0(r6)
            goto L41
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            e3.d.a0(r6)
            java.lang.String r6 = r5.getCoverUrl()
            if (r6 != 0) goto L4b
            r0.label = r3
            java.lang.Object r6 = r4.fetchMeta(r5, r0)
            if (r6 != r1) goto L41
            return r1
        L41:
            com.liuli.music.data.source.FivesingSource$Meta r6 = (com.liuli.music.data.source.FivesingSource.Meta) r6
            if (r6 == 0) goto L4a
            java.lang.String r6 = r6.getCover()
            goto L4b
        L4a:
            r6 = 0
        L4b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.FivesingSource.cover(com.liuli.music.data.Song, s3.d):java.lang.Object");
    }

    @Override // com.liuli.music.data.source.MusicSource
    public String extractPlaylistId(String str, String str2) {
        l.f(str, "url");
        l.f(str2, "html");
        return Text.INSTANCE.firstRegex(str, "/dj/(\\d+)\\.html", "[?&]id=(\\d+)");
    }

    @Override // com.liuli.music.data.source.MusicSource
    public Source getSource() {
        return this.source;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object lyric(com.liuli.music.data.Song r5, s3.InterfaceC1488d r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.liuli.music.data.source.FivesingSource$lyric$1
            if (r0 == 0) goto L13
            r0 = r6
            com.liuli.music.data.source.FivesingSource$lyric$1 r0 = (com.liuli.music.data.source.FivesingSource$lyric$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.liuli.music.data.source.FivesingSource$lyric$1 r0 = new com.liuli.music.data.source.FivesingSource$lyric$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            t3.a r1 = t3.a.f14864n
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            e3.d.a0(r6)
            goto L3b
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            e3.d.a0(r6)
            r0.label = r3
            java.lang.Object r6 = r4.fetchMeta(r5, r0)
            if (r6 != r1) goto L3b
            return r1
        L3b:
            com.liuli.music.data.source.FivesingSource$Meta r6 = (com.liuli.music.data.source.FivesingSource.Meta) r6
            r5 = 0
            if (r6 == 0) goto L59
            java.lang.String r6 = r6.getLyric()
            if (r6 == 0) goto L59
            boolean r0 = K3.o.u0(r6)
            r0 = r0 ^ r3
            if (r0 == 0) goto L4e
            goto L4f
        L4e:
            r6 = r5
        L4f:
            if (r6 != 0) goto L52
            goto L59
        L52:
            com.liuli.music.data.LyricText r0 = new com.liuli.music.data.LyricText
            r1 = 2
            r0.<init>(r6, r5, r1, r5)
            return r0
        L59:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.FivesingSource.lyric(com.liuli.music.data.Song, s3.d):java.lang.Object");
    }

    @Override // com.liuli.music.data.source.MusicSource
    public boolean owns(String str) {
        l.f(str, "url");
        return o.l0(str, "5sing.kugou.com");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x01a8, code lost:
    
        if (r2 == null) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object playlist(java.lang.String r31, s3.InterfaceC1488d r32) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.FivesingSource.playlist(java.lang.String, s3.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0149 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object resolveUrl(com.liuli.music.data.Song r21, com.liuli.music.data.Quality r22, s3.InterfaceC1488d r23) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.FivesingSource.resolveUrl(com.liuli.music.data.Song, com.liuli.music.data.Quality, s3.d):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00b4, code lost:
    
        if (r8 == null) goto L82;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    @Override // com.liuli.music.data.source.MusicSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object search(java.lang.String r29, int r30, int r31, s3.InterfaceC1488d r32) {
        /*
            Method dump skipped, instructions count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.FivesingSource.search(java.lang.String, int, int, s3.d):java.lang.Object");
    }
}
