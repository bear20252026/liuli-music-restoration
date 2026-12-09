/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.LibraryRepo$scheduleSave$1
 */
package com.liuli.music.data;

import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import Q3.T;
import b4.AbstractC0551c;
import java.io.File;
import o3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;
import u3.InterfaceC1544e;

@InterfaceC1544e(c = "com.liuli.music.data.LibraryRepo$scheduleSave$1", f = "LibraryRepo.kt", l = {79}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class LibraryRepo$scheduleSave$1 extends AbstractC1548i implements B3.e {
    int label;
    final /* synthetic */ LibraryRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LibraryRepo$scheduleSave$1(LibraryRepo libraryRepo, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.this$0 = libraryRepo;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new LibraryRepo$scheduleSave$1(this.this$0, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(InterfaceC0417w interfaceC0417w, InterfaceC1488d interfaceC1488d) {
        return ((LibraryRepo$scheduleSave$1) create(interfaceC0417w, interfaceC1488d)).invokeSuspend(z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        Q3.z zVar;
        File file;
        File file2;
        File file3;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.label;
        if (i5 == 0) {
            e3.d.a0(obj);
            this.label = 1;
            if (AbstractC0419y.g(600L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        AbstractC0551c appJson = JsonKt.getAppJson();
        W3.a serializer = LibraryData.Companion.serializer();
        zVar = this.this$0._data;
        String b5 = appJson.b(serializer, ((T) zVar).getValue());
        file = this.this$0.file;
        File file4 = new File(file.getParentFile(), "library.json.tmp");
        z3.h.F(file4, b5);
        file2 = this.this$0.file;
        boolean renameTo = file4.renameTo(file2);
        LibraryRepo libraryRepo = this.this$0;
        if (!renameTo) {
            file3 = libraryRepo.file;
            z3.h.F(file3, b5);
        }
        return z.f13166a;
    }
}
