/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.Song$$serializer
 */
package com.liuli.music.data;

import C3.l;
import a.AbstractC0474a;
import a4.A;
import a4.C0486f;
import a4.L;
import a4.S;
import a4.U;
import a4.b0;
import a4.f0;
import java.util.Map;
import o3.InterfaceC1228c;
import v.AbstractC1557c;

@InterfaceC1228c
/* loaded from: classes.dex */
public /* synthetic */ class Song$$serializer implements A {
    public static final int $stable;
    public static final Song$$serializer INSTANCE;
    private static final Y3.g descriptor;

    static {
        Song$$serializer song$$serializer = new Song$$serializer();
        INSTANCE = song$$serializer;
        $stable = 8;
        U u4 = new U("com.liuli.music.data.Song", song$$serializer, 10);
        u4.m("source", false);
        u4.m("id", false);
        u4.m("title", false);
        u4.m("artist", false);
        u4.m("album", true);
        u4.m("durationMs", true);
        u4.m("coverUrl", true);
        u4.m("extra", true);
        u4.m("origin", true);
        u4.m("vip", true);
        descriptor = u4;
    }

    private Song$$serializer() {
    }

    @Override // a4.A
    public final W3.a[] childSerializers() {
        W3.a[] aVarArr;
        aVarArr = Song.$childSerializers;
        W3.a aVar = aVarArr[0];
        W3.a A4 = AbstractC0474a.A();
        W3.a aVar2 = aVarArr[7];
        W3.a aVar3 = aVarArr[8];
        f0 f0Var = f0.f8120a;
        return new W3.a[]{aVar, f0Var, f0Var, f0Var, f0Var, L.f8078a, A4, aVar2, aVar3, C0486f.f8118a};
    }

    @Override // W3.a
    public final Song deserialize(Z3.c cVar) {
        W3.a[] aVarArr;
        int i5 = 2;
        l.f(cVar, "decoder");
        Y3.g gVar = descriptor;
        Z3.a c5 = cVar.c(gVar);
        aVarArr = Song.$childSerializers;
        String str = null;
        Source source = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        long j5 = 0;
        boolean z4 = true;
        int i6 = 0;
        boolean z5 = false;
        Map map = null;
        OriginTag originTag = null;
        while (z4) {
            int t4 = c5.t(gVar);
            switch (t4) {
                case -1:
                    z4 = false;
                    break;
                case 0:
                    source = (Source) c5.r(gVar, 0, aVarArr[0], source);
                    i6 |= 1;
                    i5 = 2;
                    break;
                case 1:
                    str2 = c5.m(gVar, 1);
                    i6 |= i5;
                    break;
                case 2:
                    str3 = c5.m(gVar, i5);
                    i6 |= 4;
                    break;
                case 3:
                    str4 = c5.m(gVar, 3);
                    i6 |= 8;
                    break;
                case 4:
                    str5 = c5.m(gVar, 4);
                    i6 |= 16;
                    break;
                case AbstractC1557c.f15657f /* 5 */:
                    j5 = c5.e(gVar, 5);
                    i6 |= 32;
                    break;
                case AbstractC1557c.f15655d /* 6 */:
                    f0 f0Var = f0.f8120a;
                    str = (String) c5.n(gVar, 6, str);
                    i6 |= 64;
                    break;
                case 7:
                    map = (Map) c5.r(gVar, 7, aVarArr[7], map);
                    i6 |= 128;
                    break;
                case 8:
                    originTag = (OriginTag) c5.r(gVar, 8, aVarArr[8], originTag);
                    i6 |= 256;
                    break;
                case AbstractC1557c.f15654c /* 9 */:
                    z5 = c5.z(gVar, 9);
                    i6 |= 512;
                    break;
                default:
                    throw new W3.g(t4);
            }
        }
        c5.a(gVar);
        return new Song(i6, source, str2, str3, str4, str5, j5, str, map, originTag, z5, (b0) null);
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return descriptor;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Song song) {
        l.f(dVar, "encoder");
        l.f(song, "value");
        Y3.g gVar = descriptor;
        Z3.b c5 = dVar.c(gVar);
        Song.write$Self$app_release(song, c5, gVar);
        c5.a(gVar);
    }

    @Override // a4.A
    public W3.a[] typeParametersSerializers() {
        return S.f8087b;
    }
}
