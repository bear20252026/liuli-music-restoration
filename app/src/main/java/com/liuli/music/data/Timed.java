/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.Timed
 */
package com.liuli.music.data;

import C3.l;
import a4.S;
import a4.U;
import a4.b0;

/* JADX INFO: Access modifiers changed from: package-private */
@W3.e
/* loaded from: classes.dex */
public final class Timed<T> {
    private static final Y3.g $cachedDescriptor;
    public static final Companion Companion = new Companion(null);
    private final T data;
    private final long time;

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public final <T> W3.a serializer(W3.a aVar) {
            l.f(aVar, "typeSerial0");
            return new Timed$$serializer(aVar);
        }

        public /* synthetic */ Companion(C3.g gVar) {
            this();
        }
    }

    static {
        U u4 = new U("com.liuli.music.data.Timed", null, 2);
        u4.m("time", false);
        u4.m("data", false);
        $cachedDescriptor = u4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ Timed(int i5, long j5, Object obj, b0 b0Var) {
        if (3 != (i5 & 3)) {
            S.g(i5, 3, $cachedDescriptor);
            throw null;
        }
        this.time = j5;
        this.data = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Timed copy$default(Timed timed, long j5, Object obj, int i5, Object obj2) {
        if ((i5 & 1) != 0) {
            j5 = timed.time;
        }
        if ((i5 & 2) != 0) {
            obj = timed.data;
        }
        return timed.copy(j5, obj);
    }

    public static final /* synthetic */ void write$Self$app_release(Timed timed, Z3.b bVar, Y3.g gVar, W3.a aVar) {
        J2.a aVar2 = (J2.a) bVar;
        aVar2.X(gVar, 0, timed.time);
        aVar2.Y(gVar, 1, aVar, timed.data);
    }

    public final long component1() {
        return this.time;
    }

    public final T component2() {
        return this.data;
    }

    public final Timed<T> copy(long j5, T t4) {
        return new Timed<>(j5, t4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Timed)) {
            return false;
        }
        Timed timed = (Timed) obj;
        return this.time == timed.time && l.a(this.data, timed.data);
    }

    public final T getData() {
        return this.data;
    }

    public final long getTime() {
        return this.time;
    }

    public int hashCode() {
        int hashCode = Long.hashCode(this.time) * 31;
        T t4 = this.data;
        return hashCode + (t4 == null ? 0 : t4.hashCode());
    }

    public String toString() {
        return "Timed(time=" + this.time + ", data=" + this.data + ")";
    }

    public Timed(long j5, T t4) {
        this.time = j5;
        this.data = t4;
    }
}
