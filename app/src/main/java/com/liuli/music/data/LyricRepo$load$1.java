/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.LyricRepo$load$1
 */
package com.liuli.music.data;

import N3.InterfaceC0417w;
import o3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;
import u3.InterfaceC1544e;

@InterfaceC1544e(c = "com.liuli.music.data.LyricRepo$load$1", f = "Lyrics.kt", l = {103}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class LyricRepo$load$1 extends AbstractC1548i implements B3.e {
    final /* synthetic */ Song $song;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LyricRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LyricRepo$load$1(LyricRepo lyricRepo, Song song, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.this$0 = lyricRepo;
        this.$song = song;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        LyricRepo$load$1 lyricRepo$load$1 = new LyricRepo$load$1(this.this$0, this.$song, interfaceC1488d);
        lyricRepo$load$1.L$0 = obj;
        return lyricRepo$load$1;
    }

    @Override // B3.e
    public final Object invoke(InterfaceC0417w interfaceC0417w, InterfaceC1488d interfaceC1488d) {
        return ((LyricRepo$load$1) create(interfaceC0417w, interfaceC1488d)).invokeSuspend(z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r6.label
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L18
            if (r1 != r2) goto L10
            e3.d.a0(r7)     // Catch: java.lang.Throwable -> Le
            goto L58
        Le:
            r7 = move-exception
            goto L5b
        L10:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L18:
            e3.d.a0(r7)
            java.lang.Object r7 = r6.L$0
            N3.w r7 = (N3.InterfaceC0417w) r7
            com.liuli.music.data.LyricRepo r7 = r6.this$0
            com.liuli.music.data.LibraryRepo r7 = com.liuli.music.data.LyricRepo.access$getLibrary$p(r7)
            com.liuli.music.data.Song r1 = r6.$song
            java.lang.String r1 = r1.getKey()
            com.liuli.music.data.DownloadedSong r7 = r7.download(r1)
            if (r7 == 0) goto L36
            java.lang.String r1 = r7.getLyric()
            goto L37
        L36:
            r1 = r3
        L37:
            if (r1 == 0) goto L47
            com.liuli.music.data.LyricText r0 = new com.liuli.music.data.LyricText
            java.lang.String r1 = r7.getLyric()
            java.lang.String r7 = r7.getTlyric()
            r0.<init>(r1, r7)
            goto L67
        L47:
            com.liuli.music.data.LyricRepo r7 = r6.this$0
            com.liuli.music.data.Song r1 = r6.$song
            com.liuli.music.data.source.SourceManager r7 = com.liuli.music.data.LyricRepo.access$getSources$p(r7)     // Catch: java.lang.Throwable -> Le
            r6.label = r2     // Catch: java.lang.Throwable -> Le
            java.lang.Object r7 = r7.lyric(r1, r6)     // Catch: java.lang.Throwable -> Le
            if (r7 != r0) goto L58
            return r0
        L58:
            com.liuli.music.data.LyricText r7 = (com.liuli.music.data.LyricText) r7     // Catch: java.lang.Throwable -> Le
            goto L5f
        L5b:
            o3.l r7 = e3.d.J(r7)
        L5f:
            boolean r0 = r7 instanceof o3.l
            if (r0 == 0) goto L64
            r7 = r3
        L64:
            r0 = r7
            com.liuli.music.data.LyricText r0 = (com.liuli.music.data.LyricText) r0
        L67:
            com.liuli.music.data.LrcParser r7 = com.liuli.music.data.LrcParser.INSTANCE
            if (r0 == 0) goto L70
            java.lang.String r1 = r0.getLrc()
            goto L71
        L70:
            r1 = r3
        L71:
            if (r0 == 0) goto L78
            java.lang.String r0 = r0.getTlrc()
            goto L79
        L78:
            r0 = r3
        L79:
            o3.j r7 = r7.parse(r1, r0)
            java.lang.Object r0 = r7.f13145n
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r7 = r7.f13146o
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            com.liuli.music.data.LyricRepo r1 = r6.this$0
            Q3.z r1 = com.liuli.music.data.LyricRepo.access$get_state$p(r1)
            com.liuli.music.data.LyricState r2 = new com.liuli.music.data.LyricState
            com.liuli.music.data.Song r4 = r6.$song
            java.lang.String r4 = r4.getKey()
            r5 = 0
            r2.<init>(r4, r0, r5, r7)
            Q3.T r1 = (Q3.T) r1
            r1.getClass()
            r1.m(r3, r2)
            o3.z r7 = o3.z.f13166a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.LyricRepo$load$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
