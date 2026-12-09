/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.CacheRepo$autoClean$2
 */
package com.liuli.music.data;

import C3.l;
import K3.v;
import N3.InterfaceC0417w;
import android.content.Context;
import j3.C0854a;
import java.io.File;
import java.io.FileFilter;
import o3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;
import u3.InterfaceC1544e;

@InterfaceC1544e(c = "com.liuli.music.data.CacheRepo$autoClean$2", f = "CacheRepo.kt", l = {51}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class CacheRepo$autoClean$2 extends AbstractC1548i implements B3.e {
    long J$0;
    int label;
    final /* synthetic */ CacheRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CacheRepo$autoClean$2(CacheRepo cacheRepo, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.this$0 = cacheRepo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$0(File file) {
        String name = file.getName();
        l.e(name, "getName(...)");
        return v.Y(false, name, ".tmp");
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new CacheRepo$autoClean$2(this.this$0, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(InterfaceC0417w interfaceC0417w, InterfaceC1488d interfaceC1488d) {
        return ((CacheRepo$autoClean$2) create(interfaceC0417w, interfaceC1488d)).invokeSuspend(z.f13166a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.FileFilter, java.lang.Object] */
    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        SettingsRepo settingsRepo;
        long j5;
        Context context;
        Context context2;
        C0854a c0854a;
        C0854a c0854a2;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.label;
        if (i5 == 0) {
            e3.d.a0(obj);
            settingsRepo = this.this$0.settings;
            long cacheLimitMb = settingsRepo.getValue().getCacheLimitMb() * CacheRepo.MB;
            CacheRepo cacheRepo = this.this$0;
            this.J$0 = cacheLimitMb;
            this.label = 1;
            obj = cacheRepo.sizes(this);
            if (obj == aVar) {
                return aVar;
            }
            j5 = cacheLimitMb;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j5 = this.J$0;
            e3.d.a0(obj);
        }
        if (((CacheSizes) obj).getTotal() > j5) {
            context2 = this.this$0.context;
            N2.j jVar = (N2.j) K2.a.a(context2).f4660d.getValue();
            if (jVar != null) {
                jVar.a();
            }
            c0854a = this.this$0.audioCache;
            long j6 = 10;
            c0854a.a((6 * j5) / j6);
            c0854a2 = this.this$0.audioCache;
            c0854a2.a((j5 * 8) / j6);
        }
        context = this.this$0.context;
        File[] listFiles = context.getCacheDir().listFiles((FileFilter) new Object());
        if (listFiles == null) {
            return null;
        }
        for (File file : listFiles) {
            file.delete();
        }
        return z.f13166a;
    }
}
