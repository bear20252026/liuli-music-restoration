/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.RecommendEngine$buildDaily$simi$1
 */
package com.liuli.music.data;

import N3.InterfaceC0417w;
import com.liuli.music.data.source.NeteaseSource;
import com.liuli.music.data.source.SourceManager;
import java.util.List;
import o3.l;
import o3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;
import u3.InterfaceC1544e;

@InterfaceC1544e(c = "com.liuli.music.data.RecommendEngine$buildDaily$simi$1", f = "RecommendEngine.kt", l = {58}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class RecommendEngine$buildDaily$simi$1 extends AbstractC1548i implements B3.e {
    final /* synthetic */ Song $s;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RecommendEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendEngine$buildDaily$simi$1(RecommendEngine recommendEngine, Song song, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.this$0 = recommendEngine;
        this.$s = song;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        RecommendEngine$buildDaily$simi$1 recommendEngine$buildDaily$simi$1 = new RecommendEngine$buildDaily$simi$1(this.this$0, this.$s, interfaceC1488d);
        recommendEngine$buildDaily$simi$1.L$0 = obj;
        return recommendEngine$buildDaily$simi$1;
    }

    @Override // B3.e
    public final Object invoke(InterfaceC0417w interfaceC0417w, InterfaceC1488d interfaceC1488d) {
        return ((RecommendEngine$buildDaily$simi$1) create(interfaceC0417w, interfaceC1488d)).invokeSuspend(z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        Object J4;
        SourceManager sourceManager;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.label;
        try {
            if (i5 == 0) {
                e3.d.a0(obj);
                RecommendEngine recommendEngine = this.this$0;
                Song song = this.$s;
                sourceManager = recommendEngine.sources;
                NeteaseSource netease = sourceManager.getNetease();
                String id = song.getId();
                this.label = 1;
                obj = netease.simiSongs(id, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                e3.d.a0(obj);
            }
            J4 = (List) obj;
        } catch (Throwable th) {
            J4 = e3.d.J(th);
        }
        if (J4 instanceof l) {
            return null;
        }
        return J4;
    }
}
