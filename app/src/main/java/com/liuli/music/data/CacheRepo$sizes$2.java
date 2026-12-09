/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.CacheRepo$sizes$2
 */
package com.liuli.music.data;

import B1.u;
import N3.InterfaceC0417w;
import j3.C0854a;
import java.io.File;
import o3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;
import u3.InterfaceC1544e;

@InterfaceC1544e(c = "com.liuli.music.data.CacheRepo$sizes$2", f = "CacheRepo.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class CacheRepo$sizes$2 extends AbstractC1548i implements B3.e {
    int label;
    final /* synthetic */ CacheRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CacheRepo$sizes$2(CacheRepo cacheRepo, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.this$0 = cacheRepo;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new CacheRepo$sizes$2(this.this$0, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(InterfaceC0417w interfaceC0417w, InterfaceC1488d interfaceC1488d) {
        return ((CacheRepo$sizes$2) create(interfaceC0417w, interfaceC1488d)).invokeSuspend(z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        C0854a c0854a;
        long j5;
        File imageDir;
        long dirSize;
        HomeRepo homeRepo;
        t3.a aVar = t3.a.f14864n;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        e3.d.a0(obj);
        c0854a = this.this$0.audioCache;
        u uVar = c0854a.f10396b;
        synchronized (uVar) {
            j5 = uVar.f428i;
        }
        CacheRepo cacheRepo = this.this$0;
        imageDir = cacheRepo.getImageDir();
        dirSize = cacheRepo.dirSize(imageDir);
        homeRepo = this.this$0.home;
        return new CacheSizes(j5, dirSize, homeRepo.diskCacheSize());
    }
}
