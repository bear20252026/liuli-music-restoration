/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.HomeRepo$refreshGradually$1
 */
package com.liuli.music.data;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;
import u3.InterfaceC1544e;

@InterfaceC1544e(c = "com.liuli.music.data.HomeRepo", f = "HomeRepo.kt", l = {230, 125, 132, 139, 148, 153, 160, 166, 169}, m = "refreshGradually")
/* loaded from: classes.dex */
public final class HomeRepo$refreshGradually$1 extends AbstractC1542c {
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HomeRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeRepo$refreshGradually$1(HomeRepo homeRepo, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.this$0 = homeRepo;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.refreshGradually(false, this);
    }
}
