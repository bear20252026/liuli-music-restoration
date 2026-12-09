/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.Banner$$serializer
 */
package com.liuli.music.data;

import C3.l;
import a4.A;
import a4.F;
import a4.S;
import a4.U;
import a4.f0;
import o3.InterfaceC1228c;

@InterfaceC1228c
/* loaded from: classes.dex */
public /* synthetic */ class Banner$$serializer implements A {
    public static final int $stable;
    public static final Banner$$serializer INSTANCE;
    private static final Y3.g descriptor;

    static {
        Banner$$serializer banner$$serializer = new Banner$$serializer();
        INSTANCE = banner$$serializer;
        $stable = 8;
        U u4 = new U("com.liuli.music.data.Banner", banner$$serializer, 4);
        u4.m("imageUrl", false);
        u4.m("title", false);
        u4.m("targetType", false);
        u4.m("targetId", false);
        descriptor = u4;
    }

    private Banner$$serializer() {
    }

    @Override // a4.A
    public final W3.a[] childSerializers() {
        f0 f0Var = f0.f8120a;
        return new W3.a[]{f0Var, f0Var, F.f8066a, f0Var};
    }

    @Override // W3.a
    public final Banner deserialize(Z3.c cVar) {
        l.f(cVar, "decoder");
        Y3.g gVar = descriptor;
        Z3.a c5 = cVar.c(gVar);
        int i5 = 0;
        int i6 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        boolean z4 = true;
        while (z4) {
            int t4 = c5.t(gVar);
            if (t4 == -1) {
                z4 = false;
            } else if (t4 == 0) {
                str = c5.m(gVar, 0);
                i5 |= 1;
            } else if (t4 == 1) {
                str2 = c5.m(gVar, 1);
                i5 |= 2;
            } else if (t4 == 2) {
                i6 = c5.q(gVar, 2);
                i5 |= 4;
            } else {
                if (t4 != 3) {
                    throw new W3.g(t4);
                }
                str3 = c5.m(gVar, 3);
                i5 |= 8;
            }
        }
        c5.a(gVar);
        return new Banner(i5, str, str2, i6, str3, null);
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return descriptor;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Banner banner) {
        l.f(dVar, "encoder");
        l.f(banner, "value");
        Y3.g gVar = descriptor;
        Z3.b c5 = dVar.c(gVar);
        Banner.write$Self$app_release(banner, c5, gVar);
        c5.a(gVar);
    }

    @Override // a4.A
    public W3.a[] typeParametersSerializers() {
        return S.f8087b;
    }
}
