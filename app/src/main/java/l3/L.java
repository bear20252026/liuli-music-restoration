/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】l3.L
 */
package l3;

import com.liuli.music.data.Song;

/* loaded from: classes.dex */
public final /* synthetic */ class L implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11128n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f11129o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Song f11130p;

    public /* synthetic */ L(k3.w0 w0Var, Song song, int i5) {
        this.f11128n = i5;
        this.f11129o = w0Var;
        this.f11130p = song;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f11128n) {
            case 0:
                k3.g0 g0Var = new k3.g0(e4.l.G(this.f11130p));
                k3.w0 w0Var = this.f11129o;
                w0Var.getClass();
                w0Var.d(g0Var);
                return o3.z.f13166a;
            case 1:
                this.f11129o.b(e4.l.G(this.f11130p));
                return o3.z.f13166a;
            default:
                k3.g0 g0Var2 = new k3.g0(e4.l.G(this.f11130p));
                k3.w0 w0Var2 = this.f11129o;
                w0Var2.getClass();
                w0Var2.d(g0Var2);
                return o3.z.f13166a;
        }
    }
}
