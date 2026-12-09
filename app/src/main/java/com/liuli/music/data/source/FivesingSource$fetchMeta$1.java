/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.source.FivesingSource$fetchMeta$1
 */
package com.liuli.music.data.source;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;
import u3.InterfaceC1544e;

@InterfaceC1544e(c = "com.liuli.music.data.source.FivesingSource", f = "FivesingSource.kt", l = {105}, m = "fetchMeta")
/* loaded from: classes.dex */
public final class FivesingSource$fetchMeta$1 extends AbstractC1542c {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FivesingSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FivesingSource$fetchMeta$1(FivesingSource fivesingSource, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.this$0 = fivesingSource;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        Object fetchMeta;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        fetchMeta = this.this$0.fetchMeta(null, this);
        return fetchMeta;
    }
}
