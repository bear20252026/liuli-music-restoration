/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】j3.C0860g
 */
package j3;

import N3.InterfaceC0417w;
import N3.m0;
import android.content.Context;
import android.util.TypedValue;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.liuli.music.data.LyricRepo;
import com.liuli.music.data.SettingsRepo;
import java.util.List;
import p3.AbstractC1307o;

/* renamed from: j3.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0860g {

    /* renamed from: l, reason: collision with root package name */
    public static final List f10414l = AbstractC1307o.W(-28744, -8599297, -8396616, -14997, -3888897, -1);

    /* renamed from: a, reason: collision with root package name */
    public final Context f10415a;

    /* renamed from: b, reason: collision with root package name */
    public final x f10416b;

    /* renamed from: c, reason: collision with root package name */
    public final LyricRepo f10417c;

    /* renamed from: d, reason: collision with root package name */
    public final SettingsRepo f10418d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC0417w f10419e;

    /* renamed from: f, reason: collision with root package name */
    public final WindowManager f10420f;

    /* renamed from: g, reason: collision with root package name */
    public FrameLayout f10421g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f10422h;

    /* renamed from: i, reason: collision with root package name */
    public WindowManager.LayoutParams f10423i;

    /* renamed from: j, reason: collision with root package name */
    public m0 f10424j;

    /* renamed from: k, reason: collision with root package name */
    public volatile boolean f10425k;

    public C0860g(Context context, x xVar, LyricRepo lyricRepo, SettingsRepo settingsRepo, S3.c cVar) {
        C3.l.f(context, "context");
        C3.l.f(cVar, "scope");
        this.f10415a = context;
        this.f10416b = xVar;
        this.f10417c = lyricRepo;
        this.f10418d = settingsRepo;
        this.f10419e = cVar;
        this.f10420f = (WindowManager) context.getSystemService(WindowManager.class);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:11|(2:13|(6:15|16|17|18|19|(1:21)))|25|16|17|18|19|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0111, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0112, code lost:
    
        r0 = e3.d.J(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v3, types: [C3.t, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [C3.u, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(final j3.C0860g r22) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j3.C0860g.a(j3.g):void");
    }

    public final void b(boolean z4) {
        WindowManager.LayoutParams layoutParams;
        FrameLayout frameLayout = this.f10421g;
        if (frameLayout == null || (layoutParams = this.f10423i) == null) {
            return;
        }
        int i5 = z4 ? layoutParams.flags | 16 : layoutParams.flags & (-17);
        if (i5 != layoutParams.flags) {
            layoutParams.flags = i5;
            try {
                this.f10420f.updateViewLayout(frameLayout, layoutParams);
            } catch (Throwable th) {
                e3.d.J(th);
            }
        }
    }

    public final float c(float f5) {
        return TypedValue.applyDimension(1, f5, this.f10415a.getResources().getDisplayMetrics());
    }
}
