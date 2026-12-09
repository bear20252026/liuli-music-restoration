/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.CookieAccount$$serializer
 */
package com.liuli.music.data;

import C3.l;
import a4.A;
import a4.L;
import a4.S;
import a4.U;
import a4.b0;
import a4.f0;
import o3.InterfaceC1228c;

@InterfaceC1228c
/* loaded from: classes.dex */
public /* synthetic */ class CookieAccount$$serializer implements A {
    public static final int $stable;
    public static final CookieAccount$$serializer INSTANCE;
    private static final Y3.g descriptor;

    static {
        CookieAccount$$serializer cookieAccount$$serializer = new CookieAccount$$serializer();
        INSTANCE = cookieAccount$$serializer;
        $stable = 8;
        U u4 = new U("com.liuli.music.data.CookieAccount", cookieAccount$$serializer, 5);
        u4.m("id", false);
        u4.m("label", false);
        u4.m("cookie", false);
        u4.m("status", true);
        u4.m("lastTest", true);
        descriptor = u4;
    }

    private CookieAccount$$serializer() {
    }

    @Override // a4.A
    public final W3.a[] childSerializers() {
        f0 f0Var = f0.f8120a;
        return new W3.a[]{f0Var, f0Var, f0Var, f0Var, L.f8078a};
    }

    @Override // W3.a
    public final CookieAccount deserialize(Z3.c cVar) {
        l.f(cVar, "decoder");
        Y3.g gVar = descriptor;
        Z3.a c5 = cVar.c(gVar);
        int i5 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        long j5 = 0;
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
                str3 = c5.m(gVar, 2);
                i5 |= 4;
            } else if (t4 == 3) {
                str4 = c5.m(gVar, 3);
                i5 |= 8;
            } else {
                if (t4 != 4) {
                    throw new W3.g(t4);
                }
                j5 = c5.e(gVar, 4);
                i5 |= 16;
            }
        }
        c5.a(gVar);
        return new CookieAccount(i5, str, str2, str3, str4, j5, (b0) null);
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return descriptor;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, CookieAccount cookieAccount) {
        l.f(dVar, "encoder");
        l.f(cookieAccount, "value");
        Y3.g gVar = descriptor;
        Z3.b c5 = dVar.c(gVar);
        CookieAccount.write$Self$app_release(cookieAccount, c5, gVar);
        c5.a(gVar);
    }

    @Override // a4.A
    public W3.a[] typeParametersSerializers() {
        return S.f8087b;
    }
}
