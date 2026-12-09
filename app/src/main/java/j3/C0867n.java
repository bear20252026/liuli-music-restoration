/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】j3.C0867n
 */
package j3;

import com.liuli.music.player.PlaybackService;
import u1.V;
import u1.X;
import z2.C1916u0;

/* renamed from: j3.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0867n implements V {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ PlaybackService f10454n;

    public C0867n(PlaybackService playbackService) {
        this.f10454n = playbackService;
    }

    @Override // u1.V
    public final void A(int i5) {
        X c5;
        boolean z4 = false;
        boolean z5 = i5 == 2 || i5 == 3;
        PlaybackService playbackService = this.f10454n;
        C1916u0 c1916u0 = playbackService.f9043u;
        if (c1916u0 != null && (c5 = c1916u0.c()) != null && c5.D() && z5) {
            z4 = true;
        }
        playbackService.i(z4);
    }

    @Override // u1.V
    public final void W(boolean z4) {
        int i5 = PlaybackService.f9042z;
        this.f10454n.i(z4);
    }
}
