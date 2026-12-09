/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.Z1
 */
package m3;

import android.content.Context;
import android.content.Intent;
import com.liuli.music.player.PlaybackService;
import com.liuli.music.ui.LockScreenActivity;
import java.util.List;
import p3.AbstractC1291E;

/* loaded from: classes.dex */
public final /* synthetic */ class Z1 implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12263n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Context f12264o;

    public /* synthetic */ Z1(Context context, int i5) {
        this.f12263n = i5;
        this.f12264o = context;
    }

    @Override // B3.a
    public final Object a() {
        o3.z zVar = o3.z.f13166a;
        Context context = this.f12264o;
        switch (this.f12263n) {
            case 0:
                int i5 = PlaybackService.f9042z;
                AbstractC1291E.w(context);
                return zVar;
            default:
                List list = LockScreenActivity.f9048J;
                C3.l.f(context, "ctx");
                Intent intent = new Intent(context, (Class<?>) LockScreenActivity.class);
                intent.putExtra("preview", true);
                intent.addFlags(268435456);
                context.startActivity(intent);
                return zVar;
        }
    }
}
