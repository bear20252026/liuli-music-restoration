/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】j3.AbstractC0851B
 */
package j3;

import android.os.Bundle;
import com.liuli.music.data.JsonKt;
import com.liuli.music.data.Song;
import u1.G;

/* renamed from: j3.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0851B {
    public static final Song a(G g5) {
        String string;
        Object J4;
        Bundle bundle = g5.f14966d.I;
        if (bundle == null || (string = bundle.getString("song")) == null) {
            return null;
        }
        try {
            J4 = (Song) JsonKt.getAppJson().a(string, Song.Companion.serializer());
        } catch (Throwable th) {
            J4 = e3.d.J(th);
        }
        return (Song) (J4 instanceof o3.l ? null : J4);
    }
}
