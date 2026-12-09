/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.DownloadRepo$start$1
 */
package com.liuli.music.data;

import N3.InterfaceC0417w;
import java.util.concurrent.ConcurrentHashMap;
import o3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;
import u3.InterfaceC1544e;

@InterfaceC1544e(c = "com.liuli.music.data.DownloadRepo$start$1", f = "DownloadRepo.kt", l = {226, 79}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class DownloadRepo$start$1 extends AbstractC1548i implements B3.e {
    final /* synthetic */ DownloadTask $task;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DownloadRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadRepo$start$1(DownloadRepo downloadRepo, DownloadTask downloadTask, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.this$0 = downloadRepo;
        this.$task = downloadTask;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new DownloadRepo$start$1(this.this$0, this.$task, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(InterfaceC0417w interfaceC0417w, InterfaceC1488d interfaceC1488d) {
        return ((DownloadRepo$start$1) create(interfaceC0417w, interfaceC1488d)).invokeSuspend(z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        DownloadRepo downloadRepo;
        DownloadTask downloadTask;
        Object obj3;
        Throwable th;
        Object run;
        ConcurrentHashMap concurrentHashMap;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.label;
        try {
            if (i5 == 0) {
                e3.d.a0(obj);
                obj2 = this.this$0.semaphore;
                DownloadRepo downloadRepo2 = this.this$0;
                DownloadTask downloadTask2 = this.$task;
                this.L$0 = obj2;
                this.L$1 = downloadRepo2;
                this.L$2 = downloadTask2;
                this.label = 1;
                if (((V3.h) obj2).a(this) == aVar) {
                    return aVar;
                }
                downloadRepo = downloadRepo2;
                downloadTask = downloadTask2;
            } else {
                if (i5 != 1) {
                    if (i5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj3 = (V3.e) this.L$0;
                    try {
                        e3.d.a0(obj);
                        ((V3.h) obj3).c();
                        concurrentHashMap = this.this$0.jobs;
                        concurrentHashMap.remove(this.$task.getId());
                        return z.f13166a;
                    } catch (Throwable th2) {
                        th = th2;
                        ((V3.h) obj3).c();
                        throw th;
                    }
                }
                downloadTask = (DownloadTask) this.L$2;
                downloadRepo = (DownloadRepo) this.L$1;
                V3.e eVar = (V3.e) this.L$0;
                e3.d.a0(obj);
                obj2 = eVar;
            }
            this.L$0 = obj2;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 2;
            run = downloadRepo.run(downloadTask, this);
            if (run == aVar) {
                return aVar;
            }
            obj3 = obj2;
            ((V3.h) obj3).c();
            concurrentHashMap = this.this$0.jobs;
            concurrentHashMap.remove(this.$task.getId());
            return z.f13166a;
        } catch (Throwable th3) {
            obj3 = obj2;
            th = th3;
            ((V3.h) obj3).c();
            throw th;
        }
    }
}
