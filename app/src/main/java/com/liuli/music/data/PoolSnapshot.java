/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.PoolSnapshot
 */
package com.liuli.music.data;

import C3.l;
import a4.C0483c;
import a4.H;
import a4.b0;
import a4.f0;
import java.util.List;
import java.util.Map;
import p3.C1315w;

/* JADX INFO: Access modifiers changed from: package-private */
@W3.e
/* loaded from: classes.dex */
public final class PoolSnapshot {
    private final Map<String, String> active;
    private final Map<String, List<CookieAccount>> pools;
    public static final Companion Companion = new Companion(null);
    private static final W3.a[] $childSerializers = {new H(new C0483c(CookieAccount$$serializer.INSTANCE)), new H(f0.f8120a)};

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public final W3.a serializer() {
            return PoolSnapshot$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C3.g gVar) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PoolSnapshot() {
        this((Map) null, (Map) (0 == true ? 1 : 0), 3, (C3.g) (0 == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PoolSnapshot copy$default(PoolSnapshot poolSnapshot, Map map, Map map2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            map = poolSnapshot.pools;
        }
        if ((i5 & 2) != 0) {
            map2 = poolSnapshot.active;
        }
        return poolSnapshot.copy(map, map2);
    }

    public static final /* synthetic */ void write$Self$app_release(PoolSnapshot poolSnapshot, Z3.b bVar, Y3.g gVar) {
        W3.a[] aVarArr = $childSerializers;
        boolean o5 = bVar.o(gVar);
        C1315w c1315w = C1315w.f13648n;
        if (o5 || !l.a(poolSnapshot.pools, c1315w)) {
            ((J2.a) bVar).Y(gVar, 0, aVarArr[0], poolSnapshot.pools);
        }
        if (!bVar.o(gVar) && l.a(poolSnapshot.active, c1315w)) {
            return;
        }
        ((J2.a) bVar).Y(gVar, 1, aVarArr[1], poolSnapshot.active);
    }

    public final Map<String, List<CookieAccount>> component1() {
        return this.pools;
    }

    public final Map<String, String> component2() {
        return this.active;
    }

    public final PoolSnapshot copy(Map<String, ? extends List<CookieAccount>> map, Map<String, String> map2) {
        l.f(map, "pools");
        l.f(map2, "active");
        return new PoolSnapshot(map, map2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoolSnapshot)) {
            return false;
        }
        PoolSnapshot poolSnapshot = (PoolSnapshot) obj;
        return l.a(this.pools, poolSnapshot.pools) && l.a(this.active, poolSnapshot.active);
    }

    public final Map<String, String> getActive() {
        return this.active;
    }

    public final Map<String, List<CookieAccount>> getPools() {
        return this.pools;
    }

    public int hashCode() {
        return this.active.hashCode() + (this.pools.hashCode() * 31);
    }

    public String toString() {
        return "PoolSnapshot(pools=" + this.pools + ", active=" + this.active + ")";
    }

    public /* synthetic */ PoolSnapshot(int i5, Map map, Map map2, b0 b0Var) {
        int i6 = i5 & 1;
        C1315w c1315w = C1315w.f13648n;
        if (i6 == 0) {
            this.pools = c1315w;
        } else {
            this.pools = map;
        }
        if ((i5 & 2) == 0) {
            this.active = c1315w;
        } else {
            this.active = map2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PoolSnapshot(Map<String, ? extends List<CookieAccount>> map, Map<String, String> map2) {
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
    public /* synthetic */ PoolSnapshot(java.util.Map r2, java.util.Map r3, int r4, C3.g r5) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.PoolSnapshot.<init>(java.util.Map, java.util.Map, int, C3.g):void");
    }
}
