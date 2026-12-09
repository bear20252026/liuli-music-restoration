/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】l3.C0964f
 */
package l3;

import N.C0346d;
import N.C0372q;
import com.liuli.music.data.DownloadTask;
import com.liuli.music.data.LoadStage;
import com.liuli.music.data.Source;
import m3.T1;
import p3.AbstractC1291E;

/* renamed from: l3.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0964f implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11233n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f11234o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f11235p;

    public /* synthetic */ C0964f(int i5, int i6, Object obj) {
        this.f11233n = i6;
        this.f11235p = obj;
        this.f11234o = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        int i5 = this.f11233n;
        C0372q c0372q = (C0372q) obj;
        ((Integer) obj2).intValue();
        switch (i5) {
            case 0:
                AbstractC1291E.f((LoadStage) this.f11235p, c0372q, C0346d.c0(this.f11234o | 1));
                return o3.z.f13166a;
            case 1:
                e3.d.z((Source) this.f11235p, c0372q, C0346d.c0(this.f11234o | 1));
                return o3.z.f13166a;
            case 2:
                e3.f.i((DownloadTask) this.f11235p, c0372q, C0346d.c0(this.f11234o | 1));
                return o3.z.f13166a;
            default:
                AbstractC1291E.c((T1) this.f11235p, c0372q, C0346d.c0(this.f11234o | 1));
                return o3.z.f13166a;
        }
    }
}
