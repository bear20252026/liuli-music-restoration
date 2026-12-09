package q;

import android.widget.Magnifier;
import f0.C0699c;

/* loaded from: classes.dex */
public class x0 implements v0 {

    /* renamed from: a, reason: collision with root package name */
    public final Magnifier f13925a;

    public x0(Magnifier magnifier) {
        this.f13925a = magnifier;
    }

    @Override // q.v0
    public void a(long j5, long j6, float f5) {
        this.f13925a.show(C0699c.d(j5), C0699c.e(j5));
    }

    public final void b() {
        this.f13925a.dismiss();
    }

    public final long c() {
        return q0.c.d(this.f13925a.getWidth(), this.f13925a.getHeight());
    }

    public final void d() {
        this.f13925a.update();
    }
}
