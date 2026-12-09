/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】l3.T
 */
package l3;

import N.C0346d;
import N.C0372q;
import com.liuli.music.data.ThemeMode;
import com.liuli.music.data.UiLayout;
import n3.AppTheme;

/* loaded from: classes.dex */
public final /* synthetic */ class T implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11147n = 1;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f11148o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.e f11149p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f11150q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f11151r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f11152s;

    public /* synthetic */ T(ThemeMode themeMode, int i5, UiLayout uiLayout, V.a aVar, int i6) {
        this.f11151r = themeMode;
        this.f11148o = i5;
        this.f11152s = uiLayout;
        this.f11149p = aVar;
        this.f11150q = i6;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f11147n) {
            case 0:
                ((Integer) obj2).intValue();
                w0.q((String) this.f11151r, (String) this.f11152s, this.f11149p, (C0372q) obj, C0346d.c0(this.f11148o | 1), this.f11150q);
                return o3.z.f13166a;
            default:
                ((Integer) obj2).getClass();
                int c02 = C0346d.c0(this.f11150q | 1);
                V.a aVar = (V.a) this.f11149p;
                AppTheme.a((ThemeMode) this.f11151r, this.f11148o, (UiLayout) this.f11152s, aVar, (C0372q) obj, c02);
                return o3.z.f13166a;
        }
    }

    public /* synthetic */ T(String str, String str2, B3.e eVar, int i5, int i6) {
        this.f11151r = str;
        this.f11152s = str2;
        this.f11149p = eVar;
        this.f11148o = i5;
        this.f11150q = i6;
    }
}
