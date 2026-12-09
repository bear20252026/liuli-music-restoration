/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】平台账号池：Cookie 账号管理、默认账号、可用性状态
 * 【判断依据】界面文案 "默认账号" "未测试" "账号 "
 * 【原始类名】com.liuli.music.data.AccountRepo
 */
package com.liuli.music.data;

import C3.l;
import K3.o;
import K3.v;
import L2.D;
import Q3.AbstractC0448i;
import Q3.B;
import Q3.Q;
import Q3.T;
import Q3.z;
import android.content.Context;
import android.content.SharedPreferences;
import b4.AbstractC0551c;
import f1.AbstractC0703a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p3.AbstractC1288B;
import p3.AbstractC1306n;
import p3.AbstractC1307o;
import p3.AbstractC1308p;
import p3.C1315w;

/* loaded from: classes.dex */
public final class AccountRepo {
    private final z _state;
    private final SharedPreferences prefs;
    private final Q state;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public final String cookieValue(String str, String str2) {
            Object obj;
            l.f(str, "cookie");
            l.f(str2, "key");
            List E02 = o.E0(str, new char[]{';'});
            ArrayList arrayList = new ArrayList(AbstractC1308p.c0(E02, 10));
            Iterator it = E02.iterator();
            while (it.hasNext()) {
                arrayList.add(o.N0((String) it.next()).toString());
            }
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (v.g0(false, (String) obj, str2.concat("="))) {
                    break;
                }
            }
            String str3 = (String) obj;
            if (str3 == null) {
                return null;
            }
            String G02 = o.G0(str3, '=', str3);
            if (!o.u0(G02)) {
                return G02;
            }
            return null;
        }

        public final String neteaseCsrf(String str) {
            l.f(str, "cookie");
            String cookieValue = cookieValue(str, "__csrf");
            return cookieValue == null ? "" : cookieValue;
        }

        public final String qqUin(String str) {
            l.f(str, "cookie");
            String cookieValue = cookieValue(str, "uin");
            if (cookieValue == null) {
                cookieValue = cookieValue(str, "p_uin");
            }
            if (cookieValue == null) {
                return null;
            }
            String B02 = o.B0(cookieValue, "o");
            if (!o.u0(B02)) {
                return B02;
            }
            return null;
        }

        public /* synthetic */ Companion(C3.g gVar) {
            this();
        }
    }

    public AccountRepo(Context context) {
        l.f(context, "context");
        this.prefs = context.getSharedPreferences("accounts", 0);
        T b5 = AbstractC0448i.b(load());
        this._state = b5;
        this.state = new B(b5);
    }

    public static final PlatformAccounts activate$lambda$7(String str, String str2, PlatformAccounts platformAccounts) {
        l.f(platformAccounts, "s");
        return PlatformAccounts.copy$default(platformAccounts, null, AbstractC1288B.I(platformAccounts.getActive(), new o3.j(str, str2)), 1, null);
    }

    public static /* synthetic */ CookieAccount add$default(AccountRepo accountRepo, String str, String str2, String str3, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            str3 = null;
        }
        return accountRepo.add(str, str2, str3);
    }

    public static final PlatformAccounts add$lambda$4(String str, CookieAccount cookieAccount, PlatformAccounts platformAccounts) {
        l.f(platformAccounts, "s");
        return platformAccounts.copy(AbstractC1288B.I(platformAccounts.getPools(), new o3.j(str, AbstractC1306n.y0(platformAccounts.pool(str), cookieAccount))), o.u0(platformAccounts.activeId(str)) ? AbstractC1288B.I(platformAccounts.getActive(), new o3.j(str, cookieAccount.getId())) : platformAccounts.getActive());
    }

    public static final PlatformAccounts clear$lambda$14(String str, PlatformAccounts platformAccounts) {
        l.f(platformAccounts, "s");
        Map<String, List<CookieAccount>> pools = platformAccounts.getPools();
        l.f(pools, "<this>");
        Map<String, ? extends List<CookieAccount>> M4 = AbstractC1288B.M(pools);
        M4.remove(str);
        int size = M4.size();
        Map<String, ? extends List<CookieAccount>> map = C1315w.f13648n;
        if (size == 0) {
            M4 = map;
        } else if (size == 1) {
            M4 = AbstractC1288B.N(M4);
        }
        Map<String, String> active = platformAccounts.getActive();
        l.f(active, "<this>");
        LinkedHashMap M5 = AbstractC1288B.M(active);
        M5.remove(str);
        int size2 = M5.size();
        if (size2 != 0) {
            map = size2 != 1 ? M5 : AbstractC1288B.N(M5);
        }
        return platformAccounts.copy(M4, map);
    }

    private final PlatformAccounts load() {
        Object J4;
        String string = this.prefs.getString("pools_v2", null);
        if (string != null && !o.u0(string)) {
            try {
                AbstractC0551c appJson = JsonKt.getAppJson();
                appJson.getClass();
                J4 = (PoolSnapshot) appJson.a(string, PoolSnapshot.Companion.serializer());
            } catch (Throwable th) {
                J4 = e3.d.J(th);
            }
            PoolSnapshot poolSnapshot = (PoolSnapshot) (J4 instanceof o3.l ? null : J4);
            if (poolSnapshot != null) {
                return new PlatformAccounts(poolSnapshot.getPools(), poolSnapshot.getActive());
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (String str : AbstractC1307o.W("netease", "qq", "kugou", "kuwo")) {
            String string2 = this.prefs.getString(str, "");
            String str2 = string2 == null ? "" : string2;
            if (!o.u0(str2)) {
                CookieAccount cookieAccount = new CookieAccount(AbstractC0703a.h("legacy_", str), "默认账号", str2, (String) null, 0L, 24, (C3.g) null);
                linkedHashMap.put(str, e4.l.G(cookieAccount));
                linkedHashMap2.put(str, cookieAccount.getId());
            }
        }
        PlatformAccounts platformAccounts = new PlatformAccounts(linkedHashMap, linkedHashMap2);
        save(platformAccounts);
        return platformAccounts;
    }

    private final void mutate(B3.c cVar) {
        PlatformAccounts platformAccounts = (PlatformAccounts) cVar.invoke(((T) this._state).getValue());
        save(platformAccounts);
        ((T) this._state).l(platformAccounts);
    }

    public static final PlatformAccounts remove$lambda$6(String str, String str2, PlatformAccounts platformAccounts) {
        String str3;
        CookieAccount cookieAccount;
        l.f(platformAccounts, "s");
        List<CookieAccount> pool = platformAccounts.pool(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : pool) {
            if (!l.a(((CookieAccount) obj).getId(), str2)) {
                arrayList.add(obj);
            }
        }
        String str4 = "";
        if (!l.a(platformAccounts.getActive().get(str), str2) ? (str3 = platformAccounts.getActive().get(str)) != null : (cookieAccount = (CookieAccount) AbstractC1306n.n0(arrayList)) != null && (str3 = cookieAccount.getId()) != null) {
            str4 = str3;
        }
        return platformAccounts.copy(AbstractC1288B.I(platformAccounts.getPools(), new o3.j(str, arrayList)), AbstractC1288B.I(platformAccounts.getActive(), new o3.j(str, str4)));
    }

    public static final PlatformAccounts rename$lambda$9(String str, String str2, String str3, PlatformAccounts platformAccounts) {
        l.f(platformAccounts, "s");
        Map<String, List<CookieAccount>> pools = platformAccounts.getPools();
        List<CookieAccount> pool = platformAccounts.pool(str);
        ArrayList arrayList = new ArrayList(AbstractC1308p.c0(pool, 10));
        for (CookieAccount cookieAccount : pool) {
            if (l.a(cookieAccount.getId(), str2)) {
                cookieAccount = CookieAccount.copy$default(cookieAccount, null, str3, null, null, 0L, 29, null);
            }
            arrayList.add(cookieAccount);
        }
        return PlatformAccounts.copy$default(platformAccounts, AbstractC1288B.I(pools, new o3.j(str, arrayList)), null, 2, null);
    }

    private final void save(PlatformAccounts platformAccounts) {
        SharedPreferences.Editor edit = this.prefs.edit();
        AbstractC0551c appJson = JsonKt.getAppJson();
        PoolSnapshot poolSnapshot = new PoolSnapshot(platformAccounts.getPools(), platformAccounts.getActive());
        appJson.getClass();
        edit.putString("pools_v2", appJson.b(PoolSnapshot.Companion.serializer(), poolSnapshot)).apply();
    }

    public static final PlatformAccounts set$lambda$13(String str, String str2, String str3, PlatformAccounts platformAccounts) {
        l.f(platformAccounts, "s");
        Map<String, List<CookieAccount>> pools = platformAccounts.getPools();
        List<CookieAccount> pool = platformAccounts.pool(str);
        ArrayList arrayList = new ArrayList(AbstractC1308p.c0(pool, 10));
        for (CookieAccount cookieAccount : pool) {
            if (l.a(cookieAccount.getId(), str2)) {
                cookieAccount = CookieAccount.copy$default(cookieAccount, null, null, str3, "未测试", 0L, 19, null);
            }
            arrayList.add(cookieAccount);
        }
        return PlatformAccounts.copy$default(platformAccounts, AbstractC1288B.I(pools, new o3.j(str, arrayList)), null, 2, null);
    }

    public static final PlatformAccounts setStatus$lambda$11(String str, String str2, String str3, PlatformAccounts platformAccounts) {
        l.f(platformAccounts, "s");
        Map<String, List<CookieAccount>> pools = platformAccounts.getPools();
        List<CookieAccount> pool = platformAccounts.pool(str);
        ArrayList arrayList = new ArrayList(AbstractC1308p.c0(pool, 10));
        for (CookieAccount cookieAccount : pool) {
            if (l.a(cookieAccount.getId(), str2)) {
                cookieAccount = CookieAccount.copy$default(cookieAccount, null, null, null, str3, System.currentTimeMillis(), 7, null);
            }
            arrayList.add(cookieAccount);
        }
        return PlatformAccounts.copy$default(platformAccounts, AbstractC1288B.I(pools, new o3.j(str, arrayList)), null, 2, null);
    }

    public final void activate(String str, String str2) {
        l.f(str, "platform");
        l.f(str2, "id");
        mutate(new a(str, 1, str2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0028, code lost:
    
        if (r15 == null) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.liuli.music.data.CookieAccount add(java.lang.String r13, java.lang.String r14, java.lang.String r15) {
        /*
            r12 = this;
            java.lang.String r0 = "platform"
            C3.l.f(r13, r0)
            java.lang.String r0 = "cookie"
            C3.l.f(r14, r0)
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "acc_"
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r4 = r1.toString()
            if (r15 == 0) goto L2d
            boolean r0 = K3.o.u0(r15)
            r0 = r0 ^ 1
            if (r0 == 0) goto L27
            goto L28
        L27:
            r15 = 0
        L28:
            if (r15 != 0) goto L2b
            goto L2d
        L2b:
            r5 = r15
            goto L3e
        L2d:
            java.util.List r15 = r12.pool(r13)
            int r15 = r15.size()
            int r15 = r15 + 1
            java.lang.String r0 = "账号 "
            java.lang.String r15 = f1.AbstractC0703a.g(r0, r15)
            goto L2b
        L3e:
            java.lang.CharSequence r14 = K3.o.N0(r14)
            java.lang.String r6 = r14.toString()
            com.liuli.music.data.CookieAccount r14 = new com.liuli.music.data.CookieAccount
            r7 = 0
            r8 = 0
            r10 = 24
            r11 = 0
            r3 = r14
            r3.<init>(r4, r5, r6, r7, r8, r10, r11)
            O3.d r15 = new O3.d
            r0 = 2
            r15.<init>(r13, r0, r14)
            r12.mutate(r15)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.AccountRepo.add(java.lang.String, java.lang.String, java.lang.String):com.liuli.music.data.CookieAccount");
    }

    public final void clear(String str) {
        l.f(str, "platform");
        mutate(new D(str, 1));
    }

    public final Q getState() {
        return this.state;
    }

    public final PlatformAccounts getValue() {
        return (PlatformAccounts) ((T) this._state).getValue();
    }

    public final List<CookieAccount> pool(String str) {
        l.f(str, "platform");
        return ((PlatformAccounts) ((T) this._state).getValue()).pool(str);
    }

    public final void remove(String str, String str2) {
        l.f(str, "platform");
        l.f(str2, "id");
        mutate(new a(str, 0, str2));
    }

    public final void rename(String str, String str2, String str3) {
        l.f(str, "platform");
        l.f(str2, "id");
        l.f(str3, "label");
        mutate(new b(str, 0, str2, str3));
    }

    public final void set(String str, String str2) {
        l.f(str, "platform");
        l.f(str2, "cookie");
        String obj = o.N0(str2).toString();
        if (o.u0(obj)) {
            clear(str);
            return;
        }
        String activeId = ((PlatformAccounts) ((T) this._state).getValue()).activeId(str);
        if (o.u0(activeId)) {
            add$default(this, str, obj, null, 4, null);
        } else {
            mutate(new b(str, 2, activeId, obj));
        }
    }

    public final void setStatus(String str, String str2, String str3) {
        l.f(str, "platform");
        l.f(str2, "id");
        l.f(str3, "status");
        mutate(new b(str, 1, str2, str3));
    }
}
