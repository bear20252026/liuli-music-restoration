/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】l3.C0955A
 */
package l3;

import N.InterfaceC0341a0;
import N3.InterfaceC0417w;
import com.liuli.music.data.CookieAccount;
import e4.PlaylistImportScreen;

/* renamed from: l3.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0955A implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11072n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f11073o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f11074p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f11075q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f11076r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0417w f11077s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f11078t;

    public /* synthetic */ C0955A(S3.c cVar, InterfaceC0341a0 interfaceC0341a0, InterfaceC0341a0 interfaceC0341a02, InterfaceC0341a0 interfaceC0341a03, InterfaceC0341a0 interfaceC0341a04, InterfaceC0341a0 interfaceC0341a05) {
        this.f11072n = 2;
        this.f11077s = cVar;
        this.f11073o = interfaceC0341a0;
        this.f11074p = interfaceC0341a02;
        this.f11078t = interfaceC0341a03;
        this.f11075q = interfaceC0341a04;
        this.f11076r = interfaceC0341a05;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f11072n) {
            case 0:
                CookieAccount cookieAccount = (CookieAccount) this.f11078t;
                w0.c((k3.w0) this.f11075q, (X.v) this.f11076r, this.f11077s, (String) this.f11073o, (String) this.f11074p, cookieAccount.getCookie(), cookieAccount, new C0962d(14));
                return o3.z.f13166a;
            case 1:
                w0.c((k3.w0) this.f11075q, (X.v) this.f11076r, this.f11077s, (String) this.f11073o, (String) this.f11074p, (String) this.f11078t, null, new C0962d(14));
                return o3.z.f13166a;
            default:
                PlaylistImportScreen.l((S3.c) this.f11077s, (InterfaceC0341a0) this.f11073o, (InterfaceC0341a0) this.f11074p, (InterfaceC0341a0) this.f11078t, (InterfaceC0341a0) this.f11075q, (InterfaceC0341a0) this.f11076r);
                return o3.z.f13166a;
        }
    }

    public /* synthetic */ C0955A(String str, String str2, Object obj, k3.w0 w0Var, X.v vVar, InterfaceC0417w interfaceC0417w, int i5) {
        this.f11072n = i5;
        this.f11073o = str;
        this.f11074p = str2;
        this.f11078t = obj;
        this.f11075q = w0Var;
        this.f11076r = vVar;
        this.f11077s = interfaceC0417w;
    }
}
