/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.Timed$$serializer
 */
package com.liuli.music.data;

import C3.l;
import a4.A;
import a4.L;
import a4.U;
import o3.InterfaceC1228c;

@InterfaceC1228c
/* loaded from: classes.dex */
public /* synthetic */ class Timed$$serializer<T> implements A {
    public static final int $stable = 8;
    private final Y3.g descriptor;
    private final /* synthetic */ W3.a typeSerial0;

    private Timed$$serializer() {
        U u4 = new U("com.liuli.music.data.Timed", this, 2);
        u4.m("time", false);
        u4.m("data", false);
        this.descriptor = u4;
    }

    private final /* synthetic */ W3.a getTypeSerial0() {
        return this.typeSerial0;
    }

    @Override // a4.A
    public final W3.a[] childSerializers() {
        return new W3.a[]{L.f8078a, this.typeSerial0};
    }

    @Override // W3.a
    public final Timed<T> deserialize(Z3.c cVar) {
        l.f(cVar, "decoder");
        Y3.g gVar = this.descriptor;
        Z3.a c5 = cVar.c(gVar);
        int i5 = 0;
        Object obj = null;
        long j5 = 0;
        boolean z4 = true;
        while (z4) {
            int t4 = c5.t(gVar);
            if (t4 == -1) {
                z4 = false;
            } else if (t4 == 0) {
                j5 = c5.e(gVar, 0);
                i5 |= 1;
            } else {
                if (t4 != 1) {
                    throw new W3.g(t4);
                }
                obj = c5.r(gVar, 1, this.typeSerial0, obj);
                i5 |= 2;
            }
        }
        c5.a(gVar);
        return new Timed<>(i5, j5, obj, null);
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return this.descriptor;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Timed<T> timed) {
        l.f(dVar, "encoder");
        l.f(timed, "value");
        Y3.g gVar = this.descriptor;
        Z3.b c5 = dVar.c(gVar);
        Timed.write$Self$app_release(timed, c5, gVar, this.typeSerial0);
        c5.a(gVar);
    }

    @Override // a4.A
    public final W3.a[] typeParametersSerializers() {
        return new W3.a[]{this.typeSerial0};
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Timed$$serializer(W3.a aVar) {
        this();
        l.f(aVar, "typeSerial0");
        this.typeSerial0 = aVar;
    }
}
