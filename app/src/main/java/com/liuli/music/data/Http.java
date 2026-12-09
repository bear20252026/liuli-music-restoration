/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】OkHttp 封装：统一 UA、Cookie 注入、挂起式请求
 * 【原始类名】com.liuli.music.data.Http
 */
package com.liuli.music.data;

import C3.l;
import M2.n;
import N3.C0403h;
import N3.InterfaceC0401f;
import e4.A;
import e4.D;
import e4.InterfaceC0694f;
import e4.InterfaceC0695g;
import e4.q;
import e4.t;
import e4.u;
import e4.w;
import e4.x;
import e4.z;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import p3.C1315w;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class Http {
    public static final int $stable = 8;
    private final x client;
    private B3.c cookieProvider;

    public Http() {
        w wVar = new w();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        l.f(timeUnit, "unit");
        wVar.f9466r = f4.b.b(8L, timeUnit);
        wVar.f9467s = f4.b.b(15L, timeUnit);
        wVar.f9456h = true;
        wVar.f9457i = true;
        wVar.f9454f = true;
        wVar.f9451c.add(new u() { // from class: com.liuli.music.data.Http$special$$inlined$-addInterceptor$1
            @Override // e4.u
            public final D intercept(t tVar) {
                B3.c cookieProvider;
                String str;
                l.f(tVar, "chain");
                j4.f fVar = (j4.f) tVar;
                A a5 = fVar.f10532e;
                z b5 = a5.b();
                q qVar = a5.f9296c;
                if (qVar.a("User-Agent") == null) {
                    b5.c("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36");
                }
                if (qVar.a("Cookie") == null && (cookieProvider = Http.this.getCookieProvider()) != null && (str = (String) cookieProvider.invoke(a5.f9294a.f9439d)) != null) {
                    b5.c("Cookie", str);
                }
                return fVar.b(b5.a());
            }
        });
        this.client = new x(wVar);
    }

    public final Object executeAsync(A a5, final boolean z4, InterfaceC1488d interfaceC1488d) {
        final C0403h c0403h = new C0403h(1, e4.l.F(interfaceC1488d));
        c0403h.t();
        final i4.h a6 = getClient().a(a5);
        c0403h.w(new B3.c() { // from class: com.liuli.music.data.Http$executeAsync$2$1
            @Override // B3.c
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return o3.z.f13166a;
            }

            public final void invoke(Throwable th) {
                try {
                    ((i4.h) a6).d();
                } catch (Throwable th2) {
                    e3.d.J(th2);
                }
            }
        });
        a6.e(new InterfaceC0695g() { // from class: com.liuli.music.data.Http$executeAsync$2$2
            @Override // e4.InterfaceC0695g
            public void onFailure(InterfaceC0694f interfaceC0694f, IOException iOException) {
                l.f(interfaceC0694f, "call");
                l.f(iOException, "e");
                if (InterfaceC0401f.this.b()) {
                    InterfaceC0401f.this.resumeWith(e3.d.J(iOException));
                }
            }

            @Override // e4.InterfaceC0695g
            public void onResponse(InterfaceC0694f interfaceC0694f, D d5) {
                l.f(interfaceC0694f, "call");
                l.f(d5, "response");
                try {
                    boolean z5 = z4;
                    InterfaceC0401f interfaceC0401f = InterfaceC0401f.this;
                    if (z5) {
                        try {
                            if (!d5.f()) {
                                if (interfaceC0401f.b()) {
                                    interfaceC0401f.resumeWith(e3.d.J(new IOException("HTTP " + d5.f9321q)));
                                }
                                e4.l.s(d5, null);
                                return;
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                e4.l.s(d5, th);
                                throw th2;
                            }
                        }
                    }
                    String str = d5.f9318n.f9294a.f9443h;
                    n nVar = d5.f9324t;
                    String j5 = nVar != null ? nVar.j() : "";
                    if (interfaceC0401f.b()) {
                        interfaceC0401f.resumeWith(new o3.j(str, j5));
                    }
                    e4.l.s(d5, null);
                } catch (Throwable th3) {
                    if (InterfaceC0401f.this.b()) {
                        InterfaceC0401f.this.resumeWith(e3.d.J(th3));
                    }
                }
            }
        });
        Object s5 = c0403h.s();
        t3.a aVar = t3.a.f14864n;
        return s5;
    }

    public static /* synthetic */ Object executeAsync$default(Http http, A a5, boolean z4, InterfaceC1488d interfaceC1488d, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            z4 = true;
        }
        return http.executeAsync(a5, z4, interfaceC1488d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object get$default(Http http, String str, Map map, InterfaceC1488d interfaceC1488d, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            map = C1315w.f13648n;
        }
        return http.get(str, map, interfaceC1488d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object getJson$default(Http http, String str, Map map, InterfaceC1488d interfaceC1488d, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            map = C1315w.f13648n;
        }
        return http.getJson(str, map, interfaceC1488d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object postForm$default(Http http, String str, Map map, Map map2, InterfaceC1488d interfaceC1488d, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            map2 = C1315w.f13648n;
        }
        return http.postForm(str, map, map2, interfaceC1488d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object postJson$default(Http http, String str, String str2, Map map, InterfaceC1488d interfaceC1488d, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            map = C1315w.f13648n;
        }
        return http.postJson(str, str2, map, interfaceC1488d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object resolvePage$default(Http http, String str, Map map, InterfaceC1488d interfaceC1488d, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            map = C1315w.f13648n;
        }
        return http.resolvePage(str, map, interfaceC1488d);
    }

    private final z withHeaders(z zVar, Map<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            zVar.c(entry.getKey(), entry.getValue());
        }
        return zVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object get(java.lang.String r8, java.util.Map<java.lang.String, java.lang.String> r9, s3.InterfaceC1488d r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.liuli.music.data.Http$get$1
            if (r0 == 0) goto L14
            r0 = r10
            com.liuli.music.data.Http$get$1 r0 = (com.liuli.music.data.Http$get$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            com.liuli.music.data.Http$get$1 r0 = new com.liuli.music.data.Http$get$1
            r0.<init>(r7, r10)
            goto L12
        L1a:
            java.lang.Object r10 = r4.result
            t3.a r0 = t3.a.f14864n
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            e3.d.a0(r10)
            goto L52
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            e3.d.a0(r10)
            e4.z r10 = new e4.z
            r10.<init>()
            r10.e(r8)
            e4.z r8 = r7.withHeaders(r10, r9)
            e4.A r8 = r8.a()
            r4.label = r2
            r5 = 2
            r6 = 0
            r3 = 0
            r1 = r7
            r2 = r8
            java.lang.Object r10 = executeAsync$default(r1, r2, r3, r4, r5, r6)
            if (r10 != r0) goto L52
            return r0
        L52:
            o3.j r10 = (o3.j) r10
            java.lang.Object r8 = r10.f13146o
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.Http.get(java.lang.String, java.util.Map, s3.d):java.lang.Object");
    }

    public final x getClient() {
        return this.client;
    }

    public final B3.c getCookieProvider() {
        return this.cookieProvider;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getJson(java.lang.String r5, java.util.Map<java.lang.String, java.lang.String> r6, s3.InterfaceC1488d r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.liuli.music.data.Http$getJson$1
            if (r0 == 0) goto L13
            r0 = r7
            com.liuli.music.data.Http$getJson$1 r0 = (com.liuli.music.data.Http$getJson$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.liuli.music.data.Http$getJson$1 r0 = new com.liuli.music.data.Http$getJson$1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.result
            t3.a r1 = t3.a.f14864n
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            e3.d.a0(r7)
            goto L3b
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            e3.d.a0(r7)
            r0.label = r3
            java.lang.Object r7 = r4.get(r5, r6, r0)
            if (r7 != r1) goto L3b
            return r1
        L3b:
            java.lang.String r7 = (java.lang.String) r7
            b4.m r5 = com.liuli.music.data.JsonKt.parseJson(r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.Http.getJson(java.lang.String, java.util.Map, s3.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object postForm(java.lang.String r21, java.util.Map<java.lang.String, java.lang.String> r22, java.util.Map<java.lang.String, java.lang.String> r23, s3.InterfaceC1488d r24) {
        /*
            r20 = this;
            r6 = r20
            r0 = r24
            boolean r1 = r0 instanceof com.liuli.music.data.Http$postForm$1
            if (r1 == 0) goto L18
            r1 = r0
            com.liuli.music.data.Http$postForm$1 r1 = (com.liuli.music.data.Http$postForm$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L18
            int r2 = r2 - r3
            r1.label = r2
        L16:
            r3 = r1
            goto L1e
        L18:
            com.liuli.music.data.Http$postForm$1 r1 = new com.liuli.music.data.Http$postForm$1
            r1.<init>(r6, r0)
            goto L16
        L1e:
            java.lang.Object r0 = r3.result
            t3.a r7 = t3.a.f14864n
            int r1 = r3.label
            r2 = 1
            if (r1 == 0) goto L36
            if (r1 != r2) goto L2e
            e3.d.a0(r0)
            goto Lc4
        L2e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L36:
            e3.d.a0(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Set r4 = r22.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L4b:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L98
            java.lang.Object r5 = r4.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r8 = r5.getKey()
            r9 = r8
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r5 = r5.getValue()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r8 = "name"
            C3.l.f(r9, r8)
            java.lang.String r8 = "value"
            C3.l.f(r5, r8)
            r18 = 91
            r10 = 0
            r11 = 0
            java.lang.String r12 = " \"':;<=>@[]^`{}|/\\?#&!$(),~"
            r13 = 0
            r14 = 0
            r15 = 1
            r16 = 0
            r8 = 0
            r17 = r8
            java.lang.String r9 = e4.C0690b.b(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r0.add(r9)
            r15 = 0
            r19 = 91
            r12 = 0
            java.lang.String r13 = " \"':;<=>@[]^`{}|/\\?#&!$(),~"
            r16 = 1
            r17 = 0
            r10 = r5
            r18 = r8
            java.lang.String r5 = e4.C0690b.b(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r1.add(r5)
            goto L4b
        L98:
            e4.n r4 = new e4.n
            r4.<init>(r0, r1)
            e4.z r0 = new e4.z
            r0.<init>()
            r1 = r21
            r0.e(r1)
            java.lang.String r1 = "POST"
            r0.d(r1, r4)
            r1 = r23
            e4.z r0 = r6.withHeaders(r0, r1)
            e4.A r1 = r0.a()
            r3.label = r2
            r4 = 2
            r5 = 0
            r2 = 0
            r0 = r20
            java.lang.Object r0 = executeAsync$default(r0, r1, r2, r3, r4, r5)
            if (r0 != r7) goto Lc4
            return r7
        Lc4:
            o3.j r0 = (o3.j) r0
            java.lang.Object r0 = r0.f13146o
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.Http.postForm(java.lang.String, java.util.Map, java.util.Map, s3.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object postJson(java.lang.String r8, java.lang.String r9, java.util.Map<java.lang.String, java.lang.String> r10, s3.InterfaceC1488d r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.liuli.music.data.Http$postJson$1
            if (r0 == 0) goto L14
            r0 = r11
            com.liuli.music.data.Http$postJson$1 r0 = (com.liuli.music.data.Http$postJson$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            com.liuli.music.data.Http$postJson$1 r0 = new com.liuli.music.data.Http$postJson$1
            r0.<init>(r7, r11)
            goto L12
        L1a:
            java.lang.Object r11 = r4.result
            t3.a r0 = t3.a.f14864n
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            e3.d.a0(r11)
            goto L63
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            e3.d.a0(r11)
            java.util.regex.Pattern r11 = e4.v.f9445c
            java.lang.String r11 = "application/json; charset=utf-8"
            e4.v r11 = e3.d.M(r11)
            e4.B r9 = e3.g.y(r9, r11)
            e4.z r11 = new e4.z
            r11.<init>()
            r11.e(r8)
            java.lang.String r8 = "POST"
            r11.d(r8, r9)
            e4.z r8 = r7.withHeaders(r11, r10)
            e4.A r8 = r8.a()
            r4.label = r2
            r5 = 2
            r6 = 0
            r3 = 0
            r1 = r7
            r2 = r8
            java.lang.Object r11 = executeAsync$default(r1, r2, r3, r4, r5, r6)
            if (r11 != r0) goto L63
            return r0
        L63:
            o3.j r11 = (o3.j) r11
            java.lang.Object r8 = r11.f13146o
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.Http.postJson(java.lang.String, java.lang.String, java.util.Map, s3.d):java.lang.Object");
    }

    public final Object resolvePage(String str, Map<String, String> map, InterfaceC1488d interfaceC1488d) {
        z zVar = new z();
        zVar.e(str);
        zVar.c("User-Agent", HttpKt.UA_MOBILE);
        return executeAsync(withHeaders(zVar, map).a(), false, interfaceC1488d);
    }

    public final void setCookieProvider(B3.c cVar) {
        this.cookieProvider = cVar;
    }
}
