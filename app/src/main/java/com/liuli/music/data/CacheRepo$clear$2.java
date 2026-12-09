/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.CacheRepo$clear$2
 */
package com.liuli.music.data;

import B1.u;
import C3.l;
import N3.InterfaceC0417w;
import android.content.Context;
import j3.C0854a;
import java.util.HashMap;
import java.util.HashSet;
import o3.z;
import p3.AbstractC1306n;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;
import u3.InterfaceC1544e;

@InterfaceC1544e(c = "com.liuli.music.data.CacheRepo$clear$2", f = "CacheRepo.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class CacheRepo$clear$2 extends AbstractC1548i implements B3.e {
    final /* synthetic */ boolean $audio;
    final /* synthetic */ boolean $data;
    final /* synthetic */ boolean $images;
    final /* synthetic */ String $keepKey;
    int label;
    final /* synthetic */ CacheRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CacheRepo$clear$2(boolean z4, CacheRepo cacheRepo, String str, boolean z5, boolean z6, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.$audio = z4;
        this.this$0 = cacheRepo;
        this.$keepKey = str;
        this.$images = z5;
        this.$data = z6;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new CacheRepo$clear$2(this.$audio, this.this$0, this.$keepKey, this.$images, this.$data, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(InterfaceC0417w interfaceC0417w, InterfaceC1488d interfaceC1488d) {
        return ((CacheRepo$clear$2) create(interfaceC0417w, interfaceC1488d)).invokeSuspend(z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        HomeRepo homeRepo;
        Context context;
        Context context2;
        C0854a c0854a;
        HashSet hashSet;
        t3.a aVar = t3.a.f14864n;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        e3.d.a0(obj);
        if (this.$audio) {
            c0854a = this.this$0.audioCache;
            String str = this.$keepKey;
            u uVar = c0854a.f10396b;
            synchronized (uVar) {
                hashSet = new HashSet(((HashMap) uVar.f422c.f340a).keySet());
            }
            for (String str2 : AbstractC1306n.F0(hashSet)) {
                if (!l.a(str2, str)) {
                    try {
                        c0854a.f10396b.k(str2);
                    } catch (Throwable th) {
                        e3.d.J(th);
                    }
                }
            }
        }
        if (this.$images) {
            context = this.this$0.context;
            N2.j jVar = (N2.j) K2.a.a(context).f4660d.getValue();
            if (jVar != null) {
                jVar.a();
            }
            context2 = this.this$0.context;
            T2.d dVar = (T2.d) K2.a.a(context2).f4659c.getValue();
            if (dVar != null) {
                dVar.f7225a.g();
                dVar.f7226b.g();
            }
        }
        if (this.$data) {
            homeRepo = this.this$0.home;
            homeRepo.clearDiskCache();
        }
        return z.f13166a;
    }
}
