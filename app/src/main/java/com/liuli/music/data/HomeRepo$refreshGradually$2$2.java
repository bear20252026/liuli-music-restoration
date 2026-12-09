/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.HomeRepo$refreshGradually$2$2
 */
package com.liuli.music.data;

import Q3.T;
import Q3.z;
import com.liuli.music.data.source.NeteaseSource;
import com.liuli.music.data.source.SourceManager;
import f1.AbstractC0703a;
import java.util.List;
import java.util.Map;
import p3.AbstractC1288B;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;
import u3.InterfaceC1544e;

@InterfaceC1544e(c = "com.liuli.music.data.HomeRepo$refreshGradually$2$2", f = "HomeRepo.kt", l = {140}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class HomeRepo$refreshGradually$2$2 extends AbstractC1548i implements B3.c {
    final /* synthetic */ String $cat;
    int label;
    final /* synthetic */ HomeRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeRepo$refreshGradually$2$2(HomeRepo homeRepo, String str, InterfaceC1488d interfaceC1488d) {
        super(1, interfaceC1488d);
        this.this$0 = homeRepo;
        this.$cat = str;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(InterfaceC1488d interfaceC1488d) {
        return new HomeRepo$refreshGradually$2$2(this.this$0, this.$cat, interfaceC1488d);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        SourceManager sourceManager;
        z zVar;
        z zVar2;
        W3.a aVar;
        t3.a aVar2 = t3.a.f14864n;
        int i5 = this.label;
        if (i5 == 0) {
            e3.d.a0(obj);
            sourceManager = this.this$0.sources;
            NeteaseSource netease = sourceManager.getNetease();
            String str = this.$cat;
            this.label = 1;
            obj = netease.topPlaylists(str, 0, 12, this);
            if (obj == aVar2) {
                return aVar2;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        List list = (List) ((o3.j) obj).f13145n;
        if (!list.isEmpty()) {
            zVar = this.this$0._catPlaylists;
            zVar2 = this.this$0._catPlaylists;
            Map I = AbstractC1288B.I((Map) ((T) zVar2).getValue(), new o3.j(this.$cat, list));
            T t4 = (T) zVar;
            t4.getClass();
            t4.m(null, I);
            HomeRepo homeRepo = this.this$0;
            String h5 = AbstractC0703a.h("cat_", this.$cat);
            aVar = this.this$0.plSer;
            homeRepo.write(h5, aVar, list);
        }
        return o3.z.f13166a;
    }

    @Override // B3.c
    public final Object invoke(InterfaceC1488d interfaceC1488d) {
        return ((HomeRepo$refreshGradually$2$2) create(interfaceC1488d)).invokeSuspend(o3.z.f13166a);
    }
}
