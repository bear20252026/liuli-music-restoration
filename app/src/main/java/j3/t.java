/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】j3.t
 */
package j3;

import N3.InterfaceC0417w;
import com.liuli.music.data.Song;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class t extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f10466n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Song f10467o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ x f10468p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f10469q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Song song, x xVar, boolean z4, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f10467o = song;
        this.f10468p = xVar;
        this.f10469q = z4;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new t(this.f10467o, this.f10468p, this.f10469q, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((t) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0030, code lost:
    
        if (r2 == null) goto L15;
     */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j3.t.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
