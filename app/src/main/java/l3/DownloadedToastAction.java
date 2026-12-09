/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】「已下载到本地」提示
 * 【判断依据】界面文案 "已下载到本地"
 * 【重命名】l3.C0983z → l3.DownloadedToastAction（语义推断，非原始命名）
 */
package l3;

import N.InterfaceC0341a0;
import com.liuli.music.data.Song;

/* renamed from: l3.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class DownloadedToastAction implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11388n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f11389o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f11390p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f11391q;

    public /* synthetic */ DownloadedToastAction(int i5, Object obj, Object obj2, boolean z4) {
        this.f11388n = i5;
        this.f11389o = z4;
        this.f11390p = obj;
        this.f11391q = obj2;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f11388n) {
            case 0:
                ((InterfaceC0341a0) this.f11391q).setValue(this.f11389o ? "" : (String) this.f11390p);
                return o3.z.f13166a;
            case 1:
                boolean z4 = this.f11389o;
                k3.w0 w0Var = (k3.w0) this.f11390p;
                if (z4) {
                    w0Var.e("已下载到本地");
                } else {
                    w0Var.b(e4.l.G((Song) this.f11391q));
                }
                return o3.z.f13166a;
            default:
                boolean z5 = this.f11389o;
                InterfaceC0341a0 interfaceC0341a0 = (InterfaceC0341a0) this.f11391q;
                InterfaceC0341a0 interfaceC0341a02 = (InterfaceC0341a0) this.f11390p;
                if (z5) {
                    interfaceC0341a0.setValue(Boolean.TRUE);
                    interfaceC0341a02.setValue(Boolean.FALSE);
                } else {
                    interfaceC0341a0.setValue(Boolean.FALSE);
                    interfaceC0341a02.setValue(Boolean.TRUE);
                }
                return o3.z.f13166a;
        }
    }

    public /* synthetic */ DownloadedToastAction(boolean z4, InterfaceC0341a0 interfaceC0341a0, InterfaceC0341a0 interfaceC0341a02) {
        this.f11388n = 2;
        this.f11389o = z4;
        this.f11391q = interfaceC0341a0;
        this.f11390p = interfaceC0341a02;
    }
}
