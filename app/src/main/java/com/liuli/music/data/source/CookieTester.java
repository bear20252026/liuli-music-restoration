/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】Cookie 可用性测试
 * 【判断依据】界面文案 "晴天" "通道可用 · 含 " "搜索接口带 Cookie 返回正常（status="
 * 【原始类名】com.liuli.music.data.source.CookieTester
 */
package com.liuli.music.data.source;

import B1.s;
import C3.l;
import L2.CookieProvider;
import N3.AbstractC0419y;
import N3.G;
import b4.e;
import b4.m;
import b4.y;
import com.liuli.music.data.AccountRepo;
import com.liuli.music.data.JsonKt;
import e3.d;
import e3.g;
import e4.PlaylistImportScreen;
import e4.C0690b;
import e4.D;
import e4.n;
import e4.v;
import e4.w;
import e4.x;
import e4.z;
import f1.AbstractC0703a;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import o3.j;
import p3.AbstractC1288B;
import p3.AbstractC1306n;
import p3.AbstractC1307o;
import p3.C1315w;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class CookieTester {
    public static final int $stable;
    public static final CookieTester INSTANCE = new CookieTester();
    private static final x client;

    static {
        w wVar = new w();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        l.f(timeUnit, "unit");
        wVar.f9466r = f4.b.b(10L, timeUnit);
        wVar.f9467s = f4.b.b(20L, timeUnit);
        wVar.f9456h = true;
        wVar.f9457i = true;
        wVar.f9454f = true;
        client = new x(wVar);
        $stable = 8;
    }

    private CookieTester() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CookieTestResult kugou(String str) {
        Object obj;
        Iterator it = AbstractC1307o.W("kg_mid", "KugooID", "kugou_token", "token", "userid").iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (AccountRepo.Companion.cookieValue(str, (String) obj) != null) {
                break;
            }
        }
        String str2 = (String) obj;
        m parseJson = JsonKt.parseJson(request$default(this, s.i("http://mobilecdn.kugou.com/api/v3/search/song?format=json&keyword=", URLEncoder.encode("晴天", "UTF-8"), "&page=1&pagesize=2&showtype=1"), str, null, null, null, 28, null));
        Integer i5 = JsonKt.i(parseJson, "status");
        Integer i6 = JsonKt.i(parseJson, "errcode");
        boolean z4 = ((i5 != null && i5.intValue() == 1) || (i6 != null && i6.intValue() == 0)) && JsonKt.o(parseJson, "data") != null;
        if (z4 && str2 != null) {
            return new CookieTestResult(true, "通道可用 · 含 ".concat(str2), "搜索接口带 Cookie 返回正常（status=" + i5 + "）；酷狗无公开用户信息接口，VIP 歌曲请点播放确认");
        }
        if (z4) {
            return new CookieTestResult(false, "缺少关键字段", "搜索通道正常但 Cookie 里未找到 kg_mid / KugooID / kugou_token，可能是游客态；请复制登录后的完整 Cookie");
        }
        return new CookieTestResult(false, "通道异常", "搜索接口返回 status=" + i5 + " errcode=" + i6 + "，网络或被拦截");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CookieTestResult kuwo(String str) {
        Object obj;
        Iterator it = AbstractC1307o.W("kwmid", "kwtoken", "Hm_token", "token", "userid").iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (AccountRepo.Companion.cookieValue(str, (String) obj) != null) {
                break;
            }
        }
        String str2 = (String) obj;
        m parseJson = JsonKt.parseJson(request$default(this, s.i("http://search.kuwo.cn/r.s?client=kt&all=", URLEncoder.encode("晴天", "UTF-8"), "&pn=0&rn=2"), str, null, null, null, 28, null));
        String s5 = JsonKt.s(parseJson, "TOTAL");
        if (s5 == null) {
            s5 = JsonKt.s(parseJson, "HIT");
        }
        e a5 = JsonKt.a(parseJson, "abslist");
        boolean z4 = !(s5 == null || s5.equals("0")) || (a5 != null && (a5.isEmpty() ^ true));
        return (!z4 || str2 == null) ? z4 ? new CookieTestResult(false, "缺少关键字段", "搜索通道正常但 Cookie 里未找到 kwmid / kwtoken / Hm_token，可能是游客态；请复制登录后的完整 Cookie") : new CookieTestResult(false, "通道异常", s.i("搜索接口未返回有效结果（TOTAL=", s5, "），网络或被拦截")) : new CookieTestResult(true, "通道可用 · 含 ".concat(str2), s.i("搜索接口带 Cookie 返回 ", s5, " 条结果；酷我无公开用户信息接口，VIP 歌曲请点播放确认"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CookieTestResult netease(String str) {
        String s5;
        String str2;
        Integer i5;
        Integer i6;
        String neteaseCsrf = AccountRepo.Companion.neteaseCsrf(str);
        y yVar = new y();
        J2.a.p0(yVar, "csrf_token", neteaseCsrf);
        LinkedHashMap linkedHashMap = yVar.f8752a;
        l.f(linkedHashMap, "content");
        m parseJson = JsonKt.parseJson(request$default(this, "https://music.163.com/weapi/w/nuser/account/get", str, AbstractC1288B.H(new j("Referer", "https://music.163.com/"), new j("Origin", "https://music.163.com")), Weapi.INSTANCE.encrypt(AbstractC1306n.s0(linkedHashMap.entrySet(), ",", "{", "}", new CookieProvider(6), 24)), null, 16, null));
        Integer i7 = JsonKt.i(parseJson, "code");
        b4.x o5 = JsonKt.o(parseJson, "profile");
        b4.x o6 = JsonKt.o(parseJson, "account");
        int i8 = 0;
        if (o5 == null && o6 == null) {
            return new CookieTestResult(false, "未登录 / Cookie 已失效", "接口返回 account=null、profile=null（code=" + i7 + "），请重新登录网页版复制 Cookie");
        }
        Integer num = null;
        if (o5 == null || (s5 = JsonKt.s(o5, "nickname")) == null) {
            s5 = o6 != null ? JsonKt.s(o6, "userName") : null;
            if (s5 == null) {
                s5 = "已登录";
            }
        }
        if (o5 != null && (i6 = JsonKt.i(o5, "vipType")) != null) {
            i8 = i6.intValue();
        }
        String str3 = i8 > 0 ? " · 黑胶VIP" : " · 非会员";
        if (o6 != null && (i5 = JsonKt.i(o6, "id")) != null) {
            num = i5;
        } else if (o5 != null) {
            num = JsonKt.i(o5, "userId");
        }
        String concat = "可用 · ".concat(s5);
        if (num == null || (str2 = AbstractC0703a.g(" · uid=", num.intValue())) == null) {
            str2 = "";
        }
        return new CookieTestResult(true, concat, s.i("登录态有效", str3, str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CookieTestResult qq(String str) {
        b4.x o5;
        b4.x o6;
        String s5;
        String qqUin = AccountRepo.Companion.qqUin(str);
        if (qqUin == null) {
            qqUin = "0";
        }
        b4.x o7 = JsonKt.o(JsonKt.parseJson(request$default(this, "https://u.y.qq.com/cgi-bin/musicu.fcg", str, AbstractC1288B.H(new j("Referer", "https://y.qq.com/"), new j("Origin", "https://y.qq.com")), null, s.i("{\"comm\":{\"ct\":19,\"cv\":1859,\"uin\":\"", qqUin, "\"},\"req\":{\"module\":\"music.UserInfo.Server\",\"method\":\"GetLoginUserInfo\",\"param\":{}}}"), 8, null)), "req");
        String str2 = null;
        Integer i5 = o7 != null ? JsonKt.i(o7, "code") : null;
        if (i5 == null || i5.intValue() != 0) {
            return new CookieTestResult(false, "未登录 / Cookie 已失效", "GetLoginUserInfo 返回 code=" + i5 + "（uin=" + qqUin + "），请重新登录 QQ音乐网页版复制 Cookie");
        }
        if (o7 != null && (o6 = JsonKt.o(o7, "data")) != null && (s5 = JsonKt.s(o6, "nick")) != null) {
            str2 = s5;
        } else if (o7 != null && (o5 = JsonKt.o(o7, "data")) != null) {
            str2 = JsonKt.s(o5, "nickname");
        }
        if (str2 == null) {
            str2 = "QQ 账号";
        }
        return new CookieTestResult(true, "可用 · ".concat(str2), s.i("登录态有效 · uin=", qqUin, "；VIP 歌曲请点播放确认"));
    }

    private final String request(String str, String str2, Map<String, String> map, Map<String, String> map2, String str3) {
        PlaylistImportScreen abstractC0691c;
        z zVar = new z();
        zVar.e(str);
        zVar.c("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36");
        zVar.c("Cookie", str2);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            zVar.c(entry.getKey(), entry.getValue());
        }
        if (map2 != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                String key = entry2.getKey();
                String value = entry2.getValue();
                l.f(key, "name");
                l.f(value, "value");
                arrayList.add(C0690b.b(key, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, null, 91));
                arrayList2.add(C0690b.b(value, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, null, 91));
            }
            abstractC0691c = new n(arrayList, arrayList2);
        } else if (str3 != null) {
            Pattern pattern = v.f9445c;
            abstractC0691c = g.y(str3, d.M("application/json; charset=utf-8"));
        } else {
            abstractC0691c = null;
        }
        if (abstractC0691c != null) {
            zVar.d("POST", abstractC0691c);
        }
        D f5 = client.a(zVar.a()).f();
        try {
            if (f5.f()) {
                M2.n nVar = f5.f9324t;
                String j5 = nVar != null ? nVar.j() : "";
                e4.l.s(f5, null);
                return j5;
            }
            throw new IllegalStateException("HTTP " + f5.f9321q);
        } finally {
        }
    }

    public static /* synthetic */ String request$default(CookieTester cookieTester, String str, String str2, Map map, Map map2, String str3, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            map = C1315w.f13648n;
        }
        return cookieTester.request(str, str2, map, (i5 & 8) != 0 ? null : map2, (i5 & 16) != 0 ? null : str3);
    }

    public final Object test(String str, String str2, InterfaceC1488d interfaceC1488d) {
        U3.e eVar = G.f6020a;
        return AbstractC0419y.B(U3.d.f7299p, new CookieTester$test$2(str2, str, null), interfaceC1488d);
    }
}
