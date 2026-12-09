/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.RecommendEngine$buildDaily$page$3
 */
package com.liuli.music.data;

import N3.InterfaceC0417w;
import com.liuli.music.data.source.MusicSource;
import o3.l;
import o3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;
import u3.InterfaceC1544e;

@InterfaceC1544e(c = "com.liuli.music.data.RecommendEngine$buildDaily$page$3", f = "RecommendEngine.kt", l = {108}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class RecommendEngine$buildDaily$page$3 extends AbstractC1548i implements B3.e {
    final /* synthetic */ MusicSource $src;
    final /* synthetic */ String $term;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendEngine$buildDaily$page$3(MusicSource musicSource, String str, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.$src = musicSource;
        this.$term = str;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        RecommendEngine$buildDaily$page$3 recommendEngine$buildDaily$page$3 = new RecommendEngine$buildDaily$page$3(this.$src, this.$term, interfaceC1488d);
        recommendEngine$buildDaily$page$3.L$0 = obj;
        return recommendEngine$buildDaily$page$3;
    }

    @Override // B3.e
    public final Object invoke(InterfaceC0417w interfaceC0417w, InterfaceC1488d interfaceC1488d) {
        return ((RecommendEngine$buildDaily$page$3) create(interfaceC0417w, interfaceC1488d)).invokeSuspend(z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        Object J4;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.label;
        try {
            if (i5 == 0) {
                e3.d.a0(obj);
                MusicSource musicSource = this.$src;
                String str = this.$term;
                this.label = 1;
                obj = musicSource.search(str, 1, 15, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                e3.d.a0(obj);
            }
            J4 = (SearchPage) obj;
        } catch (Throwable th) {
            J4 = e3.d.J(th);
        }
        if (J4 instanceof l) {
            return null;
        }
        return J4;
    }
}
