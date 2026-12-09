/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.source.SourceManager$search$page0$1$primaryJobs$1$1
 */
package com.liuli.music.data.source;

import B3.e;
import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import com.liuli.music.data.SearchPage;
import e3.d;
import o3.l;
import o3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;
import u3.InterfaceC1544e;

@InterfaceC1544e(c = "com.liuli.music.data.source.SourceManager$search$page0$1$primaryJobs$1$1", f = "SourceManager.kt", l = {135}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class SourceManager$search$page0$1$primaryJobs$1$1 extends AbstractC1548i implements e {
    final /* synthetic */ String $keyword;
    final /* synthetic */ int $page;
    final /* synthetic */ int $primaryEach;
    final /* synthetic */ MusicSource $s;
    int label;

    @InterfaceC1544e(c = "com.liuli.music.data.source.SourceManager$search$page0$1$primaryJobs$1$1$1", f = "SourceManager.kt", l = {135}, m = "invokeSuspend")
    /* renamed from: com.liuli.music.data.source.SourceManager$search$page0$1$primaryJobs$1$1$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass1 extends AbstractC1548i implements e {
        final /* synthetic */ String $keyword;
        final /* synthetic */ int $page;
        final /* synthetic */ int $primaryEach;
        final /* synthetic */ MusicSource $s;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MusicSource musicSource, String str, int i5, int i6, InterfaceC1488d interfaceC1488d) {
            super(2, interfaceC1488d);
            this.$s = musicSource;
            this.$keyword = str;
            this.$page = i5;
            this.$primaryEach = i6;
        }

        @Override // u3.AbstractC1540a
        public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$s, this.$keyword, this.$page, this.$primaryEach, interfaceC1488d);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // B3.e
        public final Object invoke(InterfaceC0417w interfaceC0417w, InterfaceC1488d interfaceC1488d) {
            return ((AnonymousClass1) create(interfaceC0417w, interfaceC1488d)).invokeSuspend(z.f13166a);
        }

        @Override // u3.AbstractC1540a
        public final Object invokeSuspend(Object obj) {
            Object J4;
            t3.a aVar = t3.a.f14864n;
            int i5 = this.label;
            try {
                if (i5 == 0) {
                    d.a0(obj);
                    MusicSource musicSource = this.$s;
                    String str = this.$keyword;
                    int i6 = this.$page;
                    int i7 = this.$primaryEach;
                    this.label = 1;
                    obj = musicSource.search(str, i6, i7, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    d.a0(obj);
                }
                J4 = (SearchPage) obj;
            } catch (Throwable th) {
                J4 = d.J(th);
            }
            if (J4 instanceof l) {
                return null;
            }
            return J4;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SourceManager$search$page0$1$primaryJobs$1$1(MusicSource musicSource, String str, int i5, int i6, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.$s = musicSource;
        this.$keyword = str;
        this.$page = i5;
        this.$primaryEach = i6;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new SourceManager$search$page0$1$primaryJobs$1$1(this.$s, this.$keyword, this.$page, this.$primaryEach, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(InterfaceC0417w interfaceC0417w, InterfaceC1488d interfaceC1488d) {
        return ((SourceManager$search$page0$1$primaryJobs$1$1) create(interfaceC0417w, interfaceC1488d)).invokeSuspend(z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.label;
        if (i5 == 0) {
            d.a0(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$s, this.$keyword, this.$page, this.$primaryEach, null);
            this.label = 1;
            obj = AbstractC0419y.C(6500L, anonymousClass1, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d.a0(obj);
        }
        return obj;
    }
}
