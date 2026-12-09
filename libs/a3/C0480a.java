package a3;

import C3.l;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import e4.AbstractC0691c;
import f0.C0702f;
import o3.g;

/* renamed from: a3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0480a implements Drawable.Callback {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ b f8054n;

    public C0480a(b bVar) {
        this.f8054n = bVar;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        l.f(drawable, "d");
        b bVar = this.f8054n;
        bVar.f8056s.setValue(Integer.valueOf(((Number) bVar.f8056s.getValue()).intValue() + 1));
        g gVar = d.f8060a;
        Drawable drawable2 = bVar.f8055r;
        bVar.f8057t.setValue(new C0702f((drawable2.getIntrinsicWidth() < 0 || drawable2.getIntrinsicHeight() < 0) ? 9205357640488583168L : AbstractC0691c.i(drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight())));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j5) {
        l.f(drawable, "d");
        l.f(runnable, "what");
        ((Handler) d.f8060a.getValue()).postAtTime(runnable, j5);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        l.f(drawable, "d");
        l.f(runnable, "what");
        ((Handler) d.f8060a.getValue()).removeCallbacks(runnable);
    }
}
