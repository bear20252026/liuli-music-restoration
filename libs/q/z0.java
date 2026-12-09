package q;

import f0.C0699c;

/* loaded from: classes.dex */
public final class z0 extends x0 {
    @Override // q.x0, q.v0
    public final void a(long j5, long j6, float f5) {
        if (!Float.isNaN(f5)) {
            this.f13925a.setZoom(f5);
        }
        if (e3.d.P(j6)) {
            this.f13925a.show(C0699c.d(j5), C0699c.e(j5), C0699c.d(j6), C0699c.e(j6));
        } else {
            this.f13925a.show(C0699c.d(j5), C0699c.e(j5));
        }
    }
}
