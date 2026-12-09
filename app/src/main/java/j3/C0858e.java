/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】j3.C0858e
 */
package j3;

import com.liuli.music.data.AppSettings;
import com.liuli.music.data.Song;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: j3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0858e extends AbstractC1548i implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ AppSettings f10410n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Song f10411o;

    /* JADX WARN: Type inference failed for: r0v0, types: [j3.e, u3.i] */
    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        ?? abstractC1548i = new AbstractC1548i(3, (InterfaceC1488d) obj3);
        abstractC1548i.f10410n = (AppSettings) obj;
        abstractC1548i.f10411o = (Song) obj2;
        return abstractC1548i.invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        AppSettings appSettings = this.f10410n;
        return new o3.p(Boolean.valueOf(appSettings.getDesktopLyrics()), Boolean.valueOf(appSettings.getDesktopLyricsLocked()), new o3.j(new Integer(appSettings.getDesktopLyricsColor()), Boolean.valueOf(this.f10411o != null)));
    }
}
