/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.PlatformAccounts
 */
package com.liuli.music.data;

import C3.l;
import K3.o;
import K3.v;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p3.AbstractC1306n;
import p3.C1314v;
import q3.C1362b;

/* loaded from: classes.dex */
public final class PlatformAccounts {
    public static final int $stable = 8;
    private final Map<String, String> active;
    private final Map<String, List<CookieAccount>> pools;

    /* loaded from: classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Source.values().length];
            try {
                iArr[Source.NETEASE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Source.QQ.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Source.KUGOU.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Source.KUWO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Source.BILIBILI.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlatformAccounts() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlatformAccounts copy$default(PlatformAccounts platformAccounts, Map map, Map map2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            map = platformAccounts.pools;
        }
        if ((i5 & 2) != 0) {
            map2 = platformAccounts.active;
        }
        return platformAccounts.copy(map, map2);
    }

    public final int accountCount() {
        Iterator<T> it = this.pools.values().iterator();
        int i5 = 0;
        while (it.hasNext()) {
            i5 += ((List) it.next()).size();
        }
        return i5;
    }

    public final String activeCookie(String str) {
        Object obj;
        String cookie;
        l.f(str, "platform");
        Iterator<T> it = pool(str).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (l.a(((CookieAccount) obj).getId(), activeId(str))) {
                break;
            }
        }
        CookieAccount cookieAccount = (CookieAccount) obj;
        return (cookieAccount == null || (cookie = cookieAccount.getCookie()) == null) ? "" : cookie;
    }

    public final String activeId(String str) {
        Object obj;
        String id;
        l.f(str, "platform");
        Iterator<T> it = pool(str).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (l.a(((CookieAccount) obj).getId(), this.active.get(str))) {
                break;
            }
        }
        CookieAccount cookieAccount = (CookieAccount) obj;
        if (cookieAccount != null && (id = cookieAccount.getId()) != null) {
            return id;
        }
        CookieAccount cookieAccount2 = (CookieAccount) AbstractC1306n.n0(pool(str));
        return cookieAccount2 != null ? cookieAccount2.getId() : "";
    }

    public final Map<String, List<CookieAccount>> component1() {
        return this.pools;
    }

    public final Map<String, String> component2() {
        return this.active;
    }

    public final String cookieFor(String str) {
        l.f(str, "host");
        String activeCookie = (v.Y(false, str, "163.com") || v.Y(false, str, "163cn.tv")) ? activeCookie("netease") : o.l0(str, "qq.com") ? activeCookie("qq") : o.l0(str, "kugou.com") ? activeCookie("kugou") : o.l0(str, "kuwo.cn") ? activeCookie("kuwo") : o.l0(str, "bilibili.com") ? activeCookie("bilibili") : null;
        if (activeCookie == null || !(!o.u0(activeCookie))) {
            return null;
        }
        return activeCookie;
    }

    public final PlatformAccounts copy(Map<String, ? extends List<CookieAccount>> map, Map<String, String> map2) {
        l.f(map, "pools");
        l.f(map2, "active");
        return new PlatformAccounts(map, map2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlatformAccounts)) {
            return false;
        }
        PlatformAccounts platformAccounts = (PlatformAccounts) obj;
        return l.a(this.pools, platformAccounts.pools) && l.a(this.active, platformAccounts.active);
    }

    public final Map<String, String> getActive() {
        return this.active;
    }

    public final String getKugou() {
        return activeCookie("kugou");
    }

    public final String getKuwo() {
        return activeCookie("kuwo");
    }

    public final String getNetease() {
        return activeCookie("netease");
    }

    public final Map<String, List<CookieAccount>> getPools() {
        return this.pools;
    }

    public final String getQq() {
        return activeCookie("qq");
    }

    public int hashCode() {
        return this.active.hashCode() + (this.pools.hashCode() * 31);
    }

    public final boolean isLogged(Source source) {
        l.f(source, "source");
        int i5 = WhenMappings.$EnumSwitchMapping$0[source.ordinal()];
        if (i5 != 1) {
            if (i5 != 2) {
                if (i5 != 3) {
                    if (i5 != 4) {
                        if (i5 != 5 || o.u0(activeCookie("bilibili"))) {
                            return false;
                        }
                    } else if (o.u0(activeCookie("kuwo"))) {
                        return false;
                    }
                } else if (o.u0(activeCookie("kugou"))) {
                    return false;
                }
            } else if (o.u0(activeCookie("qq"))) {
                return false;
            }
        } else if (o.u0(activeCookie("netease"))) {
            return false;
        }
        return true;
    }

    public final int loggedPlatforms() {
        return loggedSources().size();
    }

    public final List<Source> loggedSources() {
        C1362b x4 = e4.l.x();
        if (!o.u0(activeCookie("netease"))) {
            x4.add(Source.NETEASE);
        }
        if (!o.u0(activeCookie("qq"))) {
            x4.add(Source.QQ);
        }
        if (!o.u0(activeCookie("kugou"))) {
            x4.add(Source.KUGOU);
        }
        if (!o.u0(activeCookie("kuwo"))) {
            x4.add(Source.KUWO);
        }
        if (!o.u0(activeCookie("bilibili"))) {
            x4.add(Source.BILIBILI);
        }
        return e4.l.q(x4);
    }

    public final List<CookieAccount> pool(String str) {
        l.f(str, "platform");
        List<CookieAccount> list = this.pools.get(str);
        return list == null ? C1314v.f13647n : list;
    }

    public String toString() {
        return "PlatformAccounts(pools=" + this.pools + ", active=" + this.active + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlatformAccounts(Map<String, ? extends List<CookieAccount>> map, Map<String, String> map2) {
        l.f(map, "pools");
        l.f(map2, "active");
        this.pools = map;
        this.active = map2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ PlatformAccounts(java.util.Map r2, java.util.Map r3, int r4, C3.g r5) {
        /*
            r1 = this;
            r5 = r4 & 1
            p3.w r0 = p3.C1315w.f13648n
            if (r5 == 0) goto L7
            r2 = r0
        L7:
            r4 = r4 & 2
            if (r4 == 0) goto Lc
            r3 = r0
        Lc:
            r1.<init>(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.PlatformAccounts.<init>(java.util.Map, java.util.Map, int, C3.g):void");
    }
}
