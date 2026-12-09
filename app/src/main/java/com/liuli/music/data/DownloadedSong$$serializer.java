/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.DownloadedSong$$serializer
 */
package com.liuli.music.data;

import C3.l;
import a.AbstractC0474a;
import a4.A;
import a4.L;
import a4.S;
import a4.U;
import a4.b0;
import a4.f0;
import o3.InterfaceC1228c;
import v.AbstractC1557c;

@InterfaceC1228c
/* loaded from: classes.dex */
public /* synthetic */ class DownloadedSong$$serializer implements A {
    public static final int $stable;
    public static final DownloadedSong$$serializer INSTANCE;
    private static final Y3.g descriptor;

    static {
        DownloadedSong$$serializer downloadedSong$$serializer = new DownloadedSong$$serializer();
        INSTANCE = downloadedSong$$serializer;
        $stable = 8;
        U u4 = new U("com.liuli.music.data.DownloadedSong", downloadedSong$$serializer, 8);
        u4.m("song", false);
        u4.m("uri", false);
        u4.m("quality", false);
        u4.m("ext", false);
        u4.m("size", false);
        u4.m("time", false);
        u4.m("lyric", true);
        u4.m("tlyric", true);
        descriptor = u4;
    }

    private DownloadedSong$$serializer() {
    }

    @Override // a4.A
    public final W3.a[] childSerializers() {
        W3.a[] aVarArr;
        aVarArr = DownloadedSong.$childSerializers;
        W3.a aVar = aVarArr[2];
        W3.a A4 = AbstractC0474a.A();
        W3.a A5 = AbstractC0474a.A();
        f0 f0Var = f0.f8120a;
        L l5 = L.f8078a;
        return new W3.a[]{Song$$serializer.INSTANCE, f0Var, aVar, f0Var, l5, l5, A4, A5};
    }

    @Override // W3.a
    public final DownloadedSong deserialize(Z3.c cVar) {
        W3.a[] aVarArr;
        l.f(cVar, "decoder");
        Y3.g gVar = descriptor;
        Z3.a c5 = cVar.c(gVar);
        aVarArr = DownloadedSong.$childSerializers;
        String str = null;
        int i5 = 0;
        Song song = null;
        String str2 = null;
        Quality quality = null;
        String str3 = null;
        long j5 = 0;
        long j6 = 0;
        boolean z4 = true;
        String str4 = null;
        while (z4) {
            int t4 = c5.t(gVar);
            switch (t4) {
                case -1:
                    z4 = false;
                    break;
                case 0:
                    song = (Song) c5.r(gVar, 0, Song$$serializer.INSTANCE, song);
                    i5 |= 1;
                    break;
                case 1:
                    str2 = c5.m(gVar, 1);
                    i5 |= 2;
                    break;
                case 2:
                    quality = (Quality) c5.r(gVar, 2, aVarArr[2], quality);
                    i5 |= 4;
                    break;
                case 3:
                    str3 = c5.m(gVar, 3);
                    i5 |= 8;
                    break;
                case 4:
                    j5 = c5.e(gVar, 4);
                    i5 |= 16;
                    break;
                case AbstractC1557c.f15657f /* 5 */:
                    j6 = c5.e(gVar, 5);
                    i5 |= 32;
                    break;
                case AbstractC1557c.f15655d /* 6 */:
                    f0 f0Var = f0.f8120a;
                    str = (String) c5.n(gVar, 6, str);
                    i5 |= 64;
                    break;
                case 7:
                    f0 f0Var2 = f0.f8120a;
                    str4 = (String) c5.n(gVar, 7, str4);
                    i5 |= 128;
                    break;
                default:
                    throw new W3.g(t4);
            }
        }
        c5.a(gVar);
        return new DownloadedSong(i5, song, str2, quality, str3, j5, j6, str, str4, (b0) null);
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return descriptor;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, DownloadedSong downloadedSong) {
        l.f(dVar, "encoder");
        l.f(downloadedSong, "value");
        Y3.g gVar = descriptor;
        Z3.b c5 = dVar.c(gVar);
        DownloadedSong.write$Self$app_release(downloadedSong, c5, gVar);
        c5.a(gVar);
    }

    @Override // a4.A
    public W3.a[] typeParametersSerializers() {
        return S.f8087b;
    }
}
