/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】k3.o0
 */
package k3;

import com.liuli.music.data.Song;

/* loaded from: classes.dex */
public final class o0 implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final Song f10910a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10911b;

    public o0(Song song, String str) {
        this.f10910a = song;
        this.f10911b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return C3.l.a(this.f10910a, o0Var.f10910a) && C3.l.a(this.f10911b, o0Var.f10911b);
    }

    public final int hashCode() {
        int hashCode = this.f10910a.hashCode() * 31;
        String str = this.f10911b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "SongMenu(song=" + this.f10910a + ", playlistId=" + this.f10911b + ")";
    }
}
