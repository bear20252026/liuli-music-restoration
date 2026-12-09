/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】「喜欢」按钮及其状态切换
 * 【判断依据】界面文案 "喜欢"
 * 【重命名】k3.C0896G → k3.LikeAction（语义推断，非原始命名）
 */
package k3;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import com.liuli.music.data.AppSettings;
import com.liuli.music.ui.LockScreenActivity;
import i3.ServiceLocator;
import java.util.List;
import n3.AppTheme;
import n3.C1159d;

/* renamed from: k3.G, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class LikeAction implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f10726n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f10727o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f10728p;

    public /* synthetic */ LikeAction(LockScreenActivity lockScreenActivity, boolean z4, int i5) {
        this.f10726n = i5;
        this.f10727o = lockScreenActivity;
        this.f10728p = z4;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        int i5 = 0;
        o3.z zVar = o3.z.f13166a;
        Object obj3 = this.f10727o;
        boolean z4 = this.f10728p;
        switch (this.f10726n) {
            case 0:
                C0372q c0372q = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
                    c0372q.S();
                } else {
                    List list = LockScreenActivity.f9048J;
                    LockScreenActivity lockScreenActivity = (LockScreenActivity) obj3;
                    int j5 = lockScreenActivity.I.j();
                    c0372q.X(-387771958);
                    boolean i6 = c0372q.i(lockScreenActivity);
                    Object N4 = c0372q.N();
                    if (i6 || N4 == C0364m.f5651a) {
                        N4 = new L2.j(5, lockScreenActivity);
                        c0372q.h0(N4);
                    }
                    c0372q.q(false);
                    e4.l.d(j5, z4, (B3.a) N4, c0372q, 0);
                }
                return zVar;
            case 1:
                C0372q c0372q2 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    InterfaceC0341a0 w4 = C0346d.w(ServiceLocator.i().getState(), c0372q2);
                    AppTheme.a(((AppSettings) w4.getValue()).getThemeMode(), ((AppSettings) w4.getValue()).getAccentIndex(), ((AppSettings) w4.getValue()).getUi(), V.f.b(-583225341, new LikeAction((LockScreenActivity) obj3, z4, i5), c0372q2), c0372q2, 3072);
                }
                return zVar;
            default:
                C0372q c0372q3 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q3.D()) {
                    c0372q3.S();
                } else {
                    C1159d c1159d = (C1159d) obj3;
                    K.L.a(z4 ? m4.d.E() : android.support.v4.media.session.b.u(), "喜欢", null, z4 ? c1159d.f12769b : c1159d.f12772e, c0372q3, 48, 4);
                }
                return zVar;
        }
    }

    public LikeAction(boolean z4, C1159d c1159d) {
        this.f10726n = 2;
        this.f10728p = z4;
        this.f10727o = c1159d;
    }
}
