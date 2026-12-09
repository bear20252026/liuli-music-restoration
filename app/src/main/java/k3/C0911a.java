/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】k3.C0911a
 */
package k3;

import N.C0346d;
import N.C0372q;
import N.InterfaceC0341a0;
import com.liuli.music.data.LoadStage;
import com.liuli.music.data.Song;
import com.liuli.music.data.UserPlaylist;
import e1.AvatarComponents;
import java.util.List;
import m3.NowPlayingScreen;
import p3.AbstractC1291E;
import v.AbstractC1557c;

/* renamed from: k3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0911a implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f10835n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f10836o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f10837p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f10838q;

    public /* synthetic */ C0911a(Object obj, Object obj2, int i5, int i6) {
        this.f10835n = i6;
        this.f10837p = obj;
        this.f10838q = obj2;
        this.f10836o = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        C0372q c0372q = (C0372q) obj;
        Integer num = (Integer) obj2;
        switch (this.f10835n) {
            case 0:
                num.intValue();
                MainScreen.a((InterfaceC0341a0) this.f10837p, (InterfaceC0341a0) this.f10838q, c0372q, C0346d.c0(this.f10836o | 1));
                return o3.z.f13166a;
            case 1:
                num.intValue();
                MainScreen.b((String) this.f10837p, (B3.c) this.f10838q, c0372q, C0346d.c0(this.f10836o | 1));
                return o3.z.f13166a;
            case 2:
                num.getClass();
                AbstractC1291E.a((LoadStage) this.f10837p, (Z.o) this.f10838q, c0372q, C0346d.c0(this.f10836o | 1));
                return o3.z.f13166a;
            case 3:
                num.getClass();
                e3.d.h((String) this.f10837p, (Z.o) this.f10838q, c0372q, C0346d.c0(this.f10836o | 1));
                return o3.z.f13166a;
            case 4:
                num.intValue();
                e3.g.j((List) this.f10837p, (B3.c) this.f10838q, c0372q, C0346d.c0(this.f10836o | 1));
                return o3.z.f13166a;
            case AbstractC1557c.f15657f /* 5 */:
                num.intValue();
                NowPlayingScreen.f((Song) this.f10837p, (B3.a) this.f10838q, c0372q, C0346d.c0(this.f10836o | 1));
                return o3.z.f13166a;
            default:
                num.intValue();
                AvatarComponents.e((UserPlaylist) this.f10837p, (B3.a) this.f10838q, c0372q, C0346d.c0(this.f10836o | 1));
                return o3.z.f13166a;
        }
    }
}
