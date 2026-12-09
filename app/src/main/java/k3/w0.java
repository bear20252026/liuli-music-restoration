/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】下载动作：加入下载队列/已下载提示
 * 【判断依据】界面文案 "已经下载过啦" "已加入下载：" " 首（"
 * 【原始类名】k3.w0
 */
package k3;

import L2.CookieProvider;
import N.C0346d;
import N.C0357i0;
import com.liuli.music.data.AppSettings;
import i3.ServiceLocator;
import java.util.List;

/* loaded from: classes.dex */
public final class w0 {

    /* renamed from: a, reason: collision with root package name */
    public final B2.M f10948a;

    /* renamed from: b, reason: collision with root package name */
    public final C0357i0 f10949b;

    /* renamed from: c, reason: collision with root package name */
    public final C0357i0 f10950c;

    /* renamed from: d, reason: collision with root package name */
    public long f10951d;

    /* renamed from: e, reason: collision with root package name */
    public final C0357i0 f10952e;

    public w0(B2.M m2) {
        C3.l.f(m2, "nav");
        this.f10948a = m2;
        N.V v4 = N.V.f5595s;
        this.f10949b = C0346d.Q(null, v4);
        this.f10950c = C0346d.Q(Boolean.FALSE, v4);
        this.f10952e = C0346d.Q(null, v4);
    }

    public final void a(long j5) {
        C0357i0 c0357i0 = this.f10952e;
        v0 v0Var = (v0) c0357i0.getValue();
        if (v0Var == null || v0Var.f10943a != j5) {
            return;
        }
        c0357i0.setValue(null);
    }

    public final void b(List list) {
        String str;
        C3.l.f(list, "songs");
        if (list.isEmpty()) {
            return;
        }
        AppSettings value = ServiceLocator.i().getValue();
        if (value.getAskQualityOnDownload()) {
            d(new h0(list));
            return;
        }
        int enqueue = ServiceLocator.c().enqueue(list, value.getDownloadQuality());
        if (enqueue == 0) {
            str = "已经下载过啦";
        } else {
            str = "已加入下载：" + enqueue + " 首（" + value.getDownloadQuality().getLabel() + "）";
        }
        e(str);
    }

    public final void c(String str) {
        C3.l.f(str, "route");
        this.f10950c.setValue(Boolean.FALSE);
        this.f10948a.l(str, new CookieProvider(29));
    }

    public final void d(t0 t0Var) {
        this.f10949b.setValue(t0Var);
    }

    public final void e(String str) {
        C3.l.f(str, "msg");
        if (K3.o.u0(str)) {
            return;
        }
        long j5 = this.f10951d + 1;
        this.f10951d = j5;
        this.f10952e.setValue(new v0(j5, str));
    }
}
