/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】音源可用性检测
 * 【判断依据】界面文案 "可用"
 * 【原始类名】l3.b0
 */
package l3;

import N3.InterfaceC0417w;
import com.liuli.music.data.CookieAccount;
import com.liuli.music.data.source.CookieTestResult;
import com.liuli.music.data.source.CookieTester;
import i3.ServiceLocator;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class b0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f11201n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ X.v f11202o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f11203p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f11204q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ String f11205r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ CookieAccount f11206s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f11207t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ String f11208u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ B3.c f11209v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(X.v vVar, String str, String str2, String str3, CookieAccount cookieAccount, k3.w0 w0Var, String str4, B3.c cVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f11202o = vVar;
        this.f11203p = str;
        this.f11204q = str2;
        this.f11205r = str3;
        this.f11206s = cookieAccount;
        this.f11207t = w0Var;
        this.f11208u = str4;
        this.f11209v = cVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new b0(this.f11202o, this.f11203p, this.f11204q, this.f11205r, this.f11206s, this.f11207t, this.f11208u, this.f11209v, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((b0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f11201n;
        String str = this.f11204q;
        String str2 = this.f11203p;
        X.v vVar = this.f11202o;
        if (i5 == 0) {
            e3.d.a0(obj);
            vVar.put(str2, Boolean.TRUE);
            CookieTester cookieTester = CookieTester.INSTANCE;
            this.f11201n = 1;
            obj = cookieTester.test(str, this.f11205r, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        CookieTestResult cookieTestResult = (CookieTestResult) obj;
        vVar.put(str2, Boolean.FALSE);
        CookieAccount cookieAccount = this.f11206s;
        if (cookieAccount != null) {
            ServiceLocator.a().setStatus(str, cookieAccount.getId(), cookieTestResult.getOk() ? "可用" : cookieTestResult.getTitle());
        }
        this.f11207t.e(this.f11208u + "：" + cookieTestResult.getTitle() + " — " + cookieTestResult.getDetail());
        this.f11209v.invoke(cookieTestResult);
        return o3.z.f13166a;
    }
}
