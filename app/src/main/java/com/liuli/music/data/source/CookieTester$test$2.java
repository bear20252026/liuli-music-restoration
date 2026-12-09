/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "Cookie 为空" "先粘贴完整 Cookie 再测试" "未知平台"
 * 【原始类名】com.liuli.music.data.source.CookieTester$test$2
 */
package com.liuli.music.data.source;

import B3.e;
import N3.InterfaceC0417w;
import o3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;
import u3.InterfaceC1544e;

@InterfaceC1544e(c = "com.liuli.music.data.source.CookieTester$test$2", f = "CookieTester.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class CookieTester$test$2 extends AbstractC1548i implements e {
    final /* synthetic */ String $cookie;
    final /* synthetic */ String $platform;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CookieTester$test$2(String str, String str2, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.$cookie = str;
        this.$platform = str2;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new CookieTester$test$2(this.$cookie, this.$platform, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(InterfaceC0417w interfaceC0417w, InterfaceC1488d interfaceC1488d) {
        return ((CookieTester$test$2) create(interfaceC0417w, interfaceC1488d)).invokeSuspend(z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a6  */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.String r0 = "platform="
            t3.a r1 = t3.a.f14864n
            int r1 = r5.label
            if (r1 != 0) goto Lb5
            e3.d.a0(r6)
            java.lang.String r6 = r5.$cookie
            java.lang.CharSequence r6 = K3.o.N0(r6)
            java.lang.String r6 = r6.toString()
            boolean r1 = K3.o.u0(r6)
            r2 = 0
            if (r1 == 0) goto L26
            com.liuli.music.data.source.CookieTestResult r6 = new com.liuli.music.data.source.CookieTestResult
            java.lang.String r0 = "Cookie 为空"
            java.lang.String r1 = "先粘贴完整 Cookie 再测试"
            r6.<init>(r2, r0, r1)
            return r6
        L26:
            java.lang.String r1 = r5.$platform     // Catch: java.lang.Exception -> L50
            int r3 = r1.hashCode()     // Catch: java.lang.Exception -> L50
            r4 = 3616(0xe20, float:5.067E-42)
            if (r3 == r4) goto L72
            r4 = 3303874(0x3269c2, float:4.629714E-39)
            if (r3 == r4) goto L62
            r4 = 102404835(0x61a92e3, float:2.9072096E-35)
            if (r3 == r4) goto L52
            r4 = 1842935563(0x6dd8f70b, float:8.3934273E27)
            if (r3 == r4) goto L40
            goto L7a
        L40:
            java.lang.String r3 = "netease"
            boolean r1 = r1.equals(r3)     // Catch: java.lang.Exception -> L50
            if (r1 != 0) goto L49
            goto L7a
        L49:
            com.liuli.music.data.source.CookieTester r0 = com.liuli.music.data.source.CookieTester.INSTANCE     // Catch: java.lang.Exception -> L50
            com.liuli.music.data.source.CookieTestResult r6 = com.liuli.music.data.source.CookieTester.access$netease(r0, r6)     // Catch: java.lang.Exception -> L50
            goto Lb4
        L50:
            r6 = move-exception
            goto L97
        L52:
            java.lang.String r3 = "kugou"
            boolean r1 = r1.equals(r3)     // Catch: java.lang.Exception -> L50
            if (r1 != 0) goto L5b
            goto L7a
        L5b:
            com.liuli.music.data.source.CookieTester r0 = com.liuli.music.data.source.CookieTester.INSTANCE     // Catch: java.lang.Exception -> L50
            com.liuli.music.data.source.CookieTestResult r6 = com.liuli.music.data.source.CookieTester.access$kugou(r0, r6)     // Catch: java.lang.Exception -> L50
            goto Lb4
        L62:
            java.lang.String r3 = "kuwo"
            boolean r1 = r1.equals(r3)     // Catch: java.lang.Exception -> L50
            if (r1 != 0) goto L6b
            goto L7a
        L6b:
            com.liuli.music.data.source.CookieTester r0 = com.liuli.music.data.source.CookieTester.INSTANCE     // Catch: java.lang.Exception -> L50
            com.liuli.music.data.source.CookieTestResult r6 = com.liuli.music.data.source.CookieTester.access$kuwo(r0, r6)     // Catch: java.lang.Exception -> L50
            goto Lb4
        L72:
            java.lang.String r3 = "qq"
            boolean r1 = r1.equals(r3)     // Catch: java.lang.Exception -> L50
            if (r1 != 0) goto L90
        L7a:
            com.liuli.music.data.source.CookieTestResult r6 = new com.liuli.music.data.source.CookieTestResult     // Catch: java.lang.Exception -> L50
            java.lang.String r1 = "未知平台"
            java.lang.String r3 = r5.$platform     // Catch: java.lang.Exception -> L50
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L50
            r4.<init>(r0)     // Catch: java.lang.Exception -> L50
            r4.append(r3)     // Catch: java.lang.Exception -> L50
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Exception -> L50
            r6.<init>(r2, r1, r0)     // Catch: java.lang.Exception -> L50
            goto Lb4
        L90:
            com.liuli.music.data.source.CookieTester r0 = com.liuli.music.data.source.CookieTester.INSTANCE     // Catch: java.lang.Exception -> L50
            com.liuli.music.data.source.CookieTestResult r6 = com.liuli.music.data.source.CookieTester.access$qq(r0, r6)     // Catch: java.lang.Exception -> L50
            goto Lb4
        L97:
            com.liuli.music.data.source.CookieTestResult r0 = new com.liuli.music.data.source.CookieTestResult
            java.lang.String r1 = r6.getMessage()
            if (r1 == 0) goto La6
            r6 = 80
            java.lang.String r6 = K3.o.M0(r6, r1)
            goto Lae
        La6:
            java.lang.Class r6 = r6.getClass()
            java.lang.String r6 = r6.getSimpleName()
        Lae:
            java.lang.String r1 = "网络失败"
            r0.<init>(r2, r1, r6)
            r6 = r0
        Lb4:
            return r6
        Lb5:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.CookieTester$test$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
