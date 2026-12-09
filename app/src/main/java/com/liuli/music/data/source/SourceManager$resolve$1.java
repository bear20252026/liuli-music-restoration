/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.source.SourceManager$resolve$1
 */
package com.liuli.music.data.source;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;
import u3.InterfaceC1544e;

@InterfaceC1544e(c = "com.liuli.music.data.source.SourceManager", f = "SourceManager.kt", l = {205, 208, 210, 214, 216}, m = "resolve")
/* loaded from: classes.dex */
public final class SourceManager$resolve$1 extends AbstractC1542c {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SourceManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SourceManager$resolve$1(SourceManager sourceManager, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.this$0 = sourceManager;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.resolve(null, null, this);
    }
}
