/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.PlaylistInfo$$serializer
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
public /* synthetic */ class PlaylistInfo$$serializer implements A {
    public static final int $stable;
    public static final PlaylistInfo$$serializer INSTANCE;
    private static final Y3.g descriptor;

    static {
        PlaylistInfo$$serializer playlistInfo$$serializer = new PlaylistInfo$$serializer();
        INSTANCE = playlistInfo$$serializer;
        $stable = 8;
        U u4 = new U("com.liuli.music.data.PlaylistInfo", playlistInfo$$serializer, 7);
        u4.m("source", false);
        u4.m("id", false);
        u4.m("name", false);
        u4.m("coverUrl", true);
        u4.m("playCount", true);
        u4.m("desc", true);
        u4.m("updateText", true);
        descriptor = u4;
    }

    private PlaylistInfo$$serializer() {
    }

    @Override // a4.A
    public final W3.a[] childSerializers() {
        W3.a[] aVarArr;
        aVarArr = PlaylistInfo.$childSerializers;
        W3.a aVar = aVarArr[0];
        W3.a A4 = AbstractC0474a.A();
        f0 f0Var = f0.f8120a;
        return new W3.a[]{aVar, f0Var, f0Var, A4, L.f8078a, f0Var, f0Var};
    }

    @Override // W3.a
    public final PlaylistInfo deserialize(Z3.c cVar) {
        W3.a[] aVarArr;
        l.f(cVar, "decoder");
        Y3.g gVar = descriptor;
        Z3.a c5 = cVar.c(gVar);
        aVarArr = PlaylistInfo.$childSerializers;
        int i5 = 0;
        Source source = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        long j5 = 0;
        boolean z4 = true;
        while (z4) {
            int t4 = c5.t(gVar);
            switch (t4) {
                case -1:
                    z4 = false;
                    break;
                case 0:
                    source = (Source) c5.r(gVar, 0, aVarArr[0], source);
                    i5 |= 1;
                    break;
                case 1:
                    str = c5.m(gVar, 1);
                    i5 |= 2;
                    break;
                case 2:
                    str2 = c5.m(gVar, 2);
                    i5 |= 4;
                    break;
                case 3:
                    f0 f0Var = f0.f8120a;
                    str3 = (String) c5.n(gVar, 3, str3);
                    i5 |= 8;
                    break;
                case 4:
                    j5 = c5.e(gVar, 4);
                    i5 |= 16;
                    break;
                case AbstractC1557c.f15657f /* 5 */:
                    str4 = c5.m(gVar, 5);
                    i5 |= 32;
                    break;
                case AbstractC1557c.f15655d /* 6 */:
                    str5 = c5.m(gVar, 6);
                    i5 |= 64;
                    break;
                default:
                    throw new W3.g(t4);
            }
        }
        c5.a(gVar);
        return new PlaylistInfo(i5, source, str, str2, str3, j5, str4, str5, (b0) null);
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return descriptor;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, PlaylistInfo playlistInfo) {
        l.f(dVar, "encoder");
        l.f(playlistInfo, "value");
        Y3.g gVar = descriptor;
        Z3.b c5 = dVar.c(gVar);
        PlaylistInfo.write$Self$app_release(playlistInfo, c5, gVar);
        c5.a(gVar);
    }

    @Override // a4.A
    public W3.a[] typeParametersSerializers() {
        return S.f8087b;
    }
}
