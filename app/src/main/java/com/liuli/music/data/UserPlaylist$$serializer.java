/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.UserPlaylist$$serializer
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
import java.util.List;
import o3.InterfaceC1228c;
import v.AbstractC1557c;

@InterfaceC1228c
/* loaded from: classes.dex */
public /* synthetic */ class UserPlaylist$$serializer implements A {
    public static final int $stable;
    public static final UserPlaylist$$serializer INSTANCE;
    private static final Y3.g descriptor;

    static {
        UserPlaylist$$serializer userPlaylist$$serializer = new UserPlaylist$$serializer();
        INSTANCE = userPlaylist$$serializer;
        $stable = 8;
        U u4 = new U("com.liuli.music.data.UserPlaylist", userPlaylist$$serializer, 7);
        u4.m("id", false);
        u4.m("name", false);
        u4.m("desc", true);
        u4.m("coverUrl", true);
        u4.m("songs", true);
        u4.m("createdAt", true);
        u4.m("importedFrom", true);
        descriptor = u4;
    }

    private UserPlaylist$$serializer() {
    }

    @Override // a4.A
    public final W3.a[] childSerializers() {
        W3.a[] aVarArr;
        aVarArr = UserPlaylist.$childSerializers;
        W3.a A4 = AbstractC0474a.A();
        W3.a aVar = aVarArr[4];
        f0 f0Var = f0.f8120a;
        return new W3.a[]{f0Var, f0Var, f0Var, A4, aVar, L.f8078a, f0Var};
    }

    @Override // W3.a
    public final UserPlaylist deserialize(Z3.c cVar) {
        W3.a[] aVarArr;
        l.f(cVar, "decoder");
        Y3.g gVar = descriptor;
        Z3.a c5 = cVar.c(gVar);
        aVarArr = UserPlaylist.$childSerializers;
        List list = null;
        int i5 = 0;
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
                    str = c5.m(gVar, 0);
                    i5 |= 1;
                    break;
                case 1:
                    str2 = c5.m(gVar, 1);
                    i5 |= 2;
                    break;
                case 2:
                    str3 = c5.m(gVar, 2);
                    i5 |= 4;
                    break;
                case 3:
                    f0 f0Var = f0.f8120a;
                    str4 = (String) c5.n(gVar, 3, str4);
                    i5 |= 8;
                    break;
                case 4:
                    list = (List) c5.r(gVar, 4, aVarArr[4], list);
                    i5 |= 16;
                    break;
                case AbstractC1557c.f15657f /* 5 */:
                    j5 = c5.e(gVar, 5);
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
        return new UserPlaylist(i5, str, str2, str3, str4, list, j5, str5, (b0) null);
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return descriptor;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, UserPlaylist userPlaylist) {
        l.f(dVar, "encoder");
        l.f(userPlaylist, "value");
        Y3.g gVar = descriptor;
        Z3.b c5 = dVar.c(gVar);
        UserPlaylist.write$Self$app_release(userPlaylist, c5, gVar);
        c5.a(gVar);
    }

    @Override // a4.A
    public W3.a[] typeParametersSerializers() {
        return S.f8087b;
    }
}
