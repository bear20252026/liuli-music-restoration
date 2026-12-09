/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.h
 */
package com.liuli.music.data;

import C3.l;
import f0.C0699c;
import f0.C0702f;
import g0.C0743u;
import i0.C0814g;
import i0.InterfaceC0811d;
import java.util.Iterator;
import o3.z;
import p3.AbstractC1307o;

/* loaded from: classes.dex */
public final /* synthetic */ class h implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f9021n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f9022o;

    public /* synthetic */ h(long j5, int i5) {
        this.f9021n = i5;
        this.f9022o = j5;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        LibraryData addListen$lambda$23;
        switch (this.f9021n) {
            case 0:
                addListen$lambda$23 = LibraryRepo.addListen$lambda$23(this.f9022o, (LibraryData) obj);
                return addListen$lambda$23;
            default:
                InterfaceC0811d interfaceC0811d = (InterfaceC0811d) obj;
                l.f(interfaceC0811d, "$this$Canvas");
                float B4 = interfaceC0811d.B((float) 3.2d);
                float B5 = interfaceC0811d.B(3);
                Iterator it = AbstractC1307o.W(new C0699c(e3.d.r(B5, B5)), new C0699c(e3.d.r(C0702f.d(interfaceC0811d.d()) - B5, B5)), new C0699c(e3.d.r(B5, C0702f.b(interfaceC0811d.d()) - B5)), new C0699c(e3.d.r(C0702f.d(interfaceC0811d.d()) - B5, C0702f.b(interfaceC0811d.d()) - B5))).iterator();
                while (it.hasNext()) {
                    long j5 = ((C0699c) it.next()).f9515a;
                    interfaceC0811d.R(C0743u.c(0.55f, this.f9022o), B4, (r19 & 4) != 0 ? interfaceC0811d.Y() : j5, 1.0f, (r19 & 16) != 0 ? C0814g.f9978a : null, null, 3);
                    float f5 = 0.55f * B4;
                    interfaceC0811d.I(C0743u.c(0.28f, C0743u.f9682b), e3.d.r(C0699c.d(j5) - f5, C0699c.e(j5) - f5), e3.d.r(C0699c.d(j5) + f5, C0699c.e(j5) + f5), 1.2f, (r22 & 16) != 0 ? 0 : 0, 1.0f, null, 3);
                }
                return z.f13166a;
        }
    }
}
