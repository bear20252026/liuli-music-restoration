package g0;

import android.graphics.RenderEffect;

/* loaded from: classes.dex */
public abstract class M {

    /* renamed from: a, reason: collision with root package name */
    public RenderEffect f9603a;

    public final RenderEffect a() {
        RenderEffect renderEffect = this.f9603a;
        if (renderEffect != null) {
            return renderEffect;
        }
        C0738o c0738o = (C0738o) this;
        RenderEffect a5 = N.f9604a.a(null, c0738o.f9676b, c0738o.f9677c, c0738o.f9678d);
        this.f9603a = a5;
        return a5;
    }
}
