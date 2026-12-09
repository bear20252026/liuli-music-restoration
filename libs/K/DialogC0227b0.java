package K;

import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.liuli.music.R;
import h1.C0792h;
import java.util.UUID;
import p.C1242c;

/* renamed from: K.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class DialogC0227b0 extends d.m {

    /* renamed from: q, reason: collision with root package name */
    public B3.a f3868q;

    /* renamed from: r, reason: collision with root package name */
    public C0288w0 f3869r;

    /* renamed from: s, reason: collision with root package name */
    public final View f3870s;

    /* renamed from: t, reason: collision with root package name */
    public final Y f3871t;

    /* JADX WARN: Type inference failed for: r2v13, types: [h1.h, h1.j] */
    public DialogC0227b0(B3.a aVar, C0288w0 c0288w0, View view, T0.k kVar, T0.b bVar, UUID uuid, C1242c c1242c, S3.c cVar, boolean z4) {
        super(new ContextThemeWrapper(view.getContext(), R.style.EdgeToEdgeFloatingDialogWindowTheme));
        this.f3868q = aVar;
        this.f3869r = c0288w0;
        this.f3870s = view;
        float f5 = 8;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window".toString());
        }
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        e3.d.V(window, false);
        Y y2 = new Y(getContext(), this.f3869r.f4222a, this.f3868q, c1242c, cVar);
        y2.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        y2.setClipChildren(false);
        y2.setElevation(bVar.B(f5));
        y2.setOutlineProvider(new Z(0));
        this.f3871t = y2;
        setContentView(y2);
        androidx.lifecycle.J.o(y2, androidx.lifecycle.J.h(view));
        androidx.lifecycle.J.p(y2, androidx.lifecycle.J.i(view));
        E3.a.i0(y2, E3.a.P(view));
        g(this.f3868q, this.f3869r, kVar);
        View decorView = window.getDecorView();
        if (Build.VERSION.SDK_INT >= 30) {
            new C0792h(0, decorView).f9928p = decorView;
        }
        e3.f w4 = Build.VERSION.SDK_INT >= 30 ? new h1.W(window) : new h1.V(window);
        boolean z5 = !z4;
        w4.B(z5);
        w4.A(z5);
        q0.c.l(this.f9120p, this, new C0224a0(this, 0));
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }

    public final void g(B3.a aVar, C0288w0 c0288w0, T0.k kVar) {
        this.f3868q = aVar;
        this.f3869r = c0288w0;
        c0288w0.getClass();
        ViewGroup.LayoutParams layoutParams = this.f3870s.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        int i5 = 0;
        boolean z4 = (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
        Window window = getWindow();
        C3.l.c(window);
        window.setFlags(z4 ? 8192 : -8193, 8192);
        int ordinal = kVar.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                throw new RuntimeException();
            }
            i5 = 1;
        }
        this.f3871t.setLayoutDirection(i5);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setLayout(-1, -1);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setSoftInputMode(Build.VERSION.SDK_INT >= 30 ? 48 : 16);
        }
    }

    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (onTouchEvent) {
            this.f3868q.a();
        }
        return onTouchEvent;
    }
}
