/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.source.MiguSource$playlist$1
 */
package com.liuli.music.data.source;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;
import u3.InterfaceC1544e;

@InterfaceC1544e(c = "com.liuli.music.data.source.MiguSource", f = "MiguSource.kt", l = {169, 176}, m = "playlist")
/* loaded from: classes.dex */
public final class MiguSource$playlist$1 extends AbstractC1542c {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MiguSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiguSource$playlist$1(MiguSource miguSource, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.this$0 = miguSource;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.playlist(null, this);
    }
}
