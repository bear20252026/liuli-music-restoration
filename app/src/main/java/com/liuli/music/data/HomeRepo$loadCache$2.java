/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.HomeRepo$loadCache$2
 */
package com.liuli.music.data;

import N3.InterfaceC0417w;
import Q3.T;
import f1.AbstractC0703a;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import o3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;
import u3.InterfaceC1544e;

@InterfaceC1544e(c = "com.liuli.music.data.HomeRepo$loadCache$2", f = "HomeRepo.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class HomeRepo$loadCache$2 extends AbstractC1548i implements B3.e {
    int label;
    final /* synthetic */ HomeRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeRepo$loadCache$2(HomeRepo homeRepo, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.this$0 = homeRepo;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new HomeRepo$loadCache$2(this.this$0, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(InterfaceC0417w interfaceC0417w, InterfaceC1488d interfaceC1488d) {
        return ((HomeRepo$loadCache$2) create(interfaceC0417w, interfaceC1488d)).invokeSuspend(z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        Q3.z zVar;
        W3.a aVar;
        Timed read;
        W3.a aVar2;
        Timed read2;
        Q3.z zVar2;
        W3.a aVar3;
        Timed read3;
        W3.a aVar4;
        Timed read4;
        Q3.z zVar3;
        Q3.z zVar4;
        Q3.z zVar5;
        Q3.z zVar6;
        Q3.z zVar7;
        W3.a aVar5;
        Timed read5;
        Q3.z zVar8;
        Q3.z zVar9;
        t3.a aVar6 = t3.a.f14864n;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        e3.d.a0(obj);
        zVar = this.this$0._stage;
        ((T) zVar).l(LoadStage.CACHE);
        HomeRepo homeRepo = this.this$0;
        aVar = homeRepo.bannerSer;
        read = homeRepo.read("banners", aVar);
        if (read != null) {
            zVar9 = this.this$0._banners;
            ((T) zVar9).l(read.getData());
        }
        HomeRepo homeRepo2 = this.this$0;
        aVar2 = homeRepo2.plSer;
        read2 = homeRepo2.read("toplists", aVar2);
        if (read2 != null) {
            zVar8 = this.this$0._toplists;
            ((T) zVar8).l(read2.getData());
        }
        HashMap hashMap = new HashMap();
        List<String> homeCats = Catalog.INSTANCE.getHomeCats();
        HomeRepo homeRepo3 = this.this$0;
        for (String str : homeCats) {
            String h5 = AbstractC0703a.h("cat_", str);
            aVar5 = homeRepo3.plSer;
            read5 = homeRepo3.read(h5, aVar5);
            if (read5 != null) {
                hashMap.put(str, read5.getData());
            }
        }
        zVar2 = this.this$0._catPlaylists;
        T t4 = (T) zVar2;
        t4.getClass();
        t4.m(null, hashMap);
        HomeRepo homeRepo4 = this.this$0;
        aVar3 = homeRepo4.dailySer;
        read3 = homeRepo4.read("daily", aVar3);
        if (read3 != null) {
            zVar7 = this.this$0._daily;
            ((T) zVar7).l(read3.getData());
        }
        HomeRepo homeRepo5 = this.this$0;
        aVar4 = homeRepo5.strSer;
        read4 = homeRepo5.read("hot", aVar4);
        if (read4 != null) {
            zVar6 = this.this$0._hot;
            ((T) zVar6).l(read4.getData());
        }
        HomeRepo homeRepo6 = this.this$0;
        zVar3 = homeRepo6._banners;
        boolean z4 = true;
        if (!(!((Collection) ((T) zVar3).getValue()).isEmpty()) && !(!hashMap.isEmpty())) {
            zVar5 = this.this$0._toplists;
            if (!(!((Collection) ((T) zVar5).getValue()).isEmpty())) {
                z4 = false;
            }
        }
        homeRepo6.hadCache = z4;
        if (this.this$0.getHadCache()) {
            zVar4 = this.this$0._ready;
            Boolean bool = Boolean.TRUE;
            T t5 = (T) zVar4;
            t5.getClass();
            t5.m(null, bool);
        }
        return z.f13166a;
    }
}
