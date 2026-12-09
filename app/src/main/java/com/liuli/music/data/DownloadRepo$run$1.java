/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.DownloadRepo$run$1
 */
package com.liuli.music.data;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;
import u3.InterfaceC1544e;

@InterfaceC1544e(c = "com.liuli.music.data.DownloadRepo", f = "DownloadRepo.kt", l = {106, 142}, m = "run")
/* loaded from: classes.dex */
public final class DownloadRepo$run$1 extends AbstractC1542c {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DownloadRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadRepo$run$1(DownloadRepo downloadRepo, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.this$0 = downloadRepo;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        Object run;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        run = this.this$0.run(null, this);
        return run;
    }
}
