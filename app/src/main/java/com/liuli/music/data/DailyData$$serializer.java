/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.DailyData$$serializer
 */
package com.liuli.music.data;

import C3.l;
import a4.A;
import a4.S;
import a4.U;
import a4.f0;
import java.util.List;
import o3.InterfaceC1228c;

@InterfaceC1228c
/* loaded from: classes.dex */
public /* synthetic */ class DailyData$$serializer implements A {
    public static final int $stable;
    public static final DailyData$$serializer INSTANCE;
    private static final Y3.g descriptor;

    static {
        DailyData$$serializer dailyData$$serializer = new DailyData$$serializer();
        INSTANCE = dailyData$$serializer;
        $stable = 8;
        U u4 = new U("com.liuli.music.data.DailyData", dailyData$$serializer, 3);
        u4.m("date", false);
        u4.m("songs", false);
        u4.m("basedOn", false);
        descriptor = u4;
    }

    private DailyData$$serializer() {
    }

    @Override // a4.A
    public final W3.a[] childSerializers() {
        W3.a[] aVarArr;
        aVarArr = DailyData.$childSerializers;
        W3.a aVar = aVarArr[1];
        f0 f0Var = f0.f8120a;
        return new W3.a[]{f0Var, aVar, f0Var};
    }

    @Override // W3.a
    public final DailyData deserialize(Z3.c cVar) {
        W3.a[] aVarArr;
        l.f(cVar, "decoder");
        Y3.g gVar = descriptor;
        Z3.a c5 = cVar.c(gVar);
        aVarArr = DailyData.$childSerializers;
        int i5 = 0;
        String str = null;
        List list = null;
        String str2 = null;
        boolean z4 = true;
        while (z4) {
            int t4 = c5.t(gVar);
            if (t4 == -1) {
                z4 = false;
            } else if (t4 == 0) {
                str = c5.m(gVar, 0);
                i5 |= 1;
            } else if (t4 == 1) {
                list = (List) c5.r(gVar, 1, aVarArr[1], list);
                i5 |= 2;
            } else {
                if (t4 != 2) {
                    throw new W3.g(t4);
                }
                str2 = c5.m(gVar, 2);
                i5 |= 4;
            }
        }
        c5.a(gVar);
        return new DailyData(i5, str, list, str2, null);
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return descriptor;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, DailyData dailyData) {
        l.f(dVar, "encoder");
        l.f(dailyData, "value");
        Y3.g gVar = descriptor;
        Z3.b c5 = dVar.c(gVar);
        DailyData.write$Self$app_release(dailyData, c5, gVar);
        c5.a(gVar);
    }

    @Override // a4.A
    public W3.a[] typeParametersSerializers() {
        return S.f8087b;
    }
}
