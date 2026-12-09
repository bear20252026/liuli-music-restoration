package z0;

import android.os.SystemClock;
import android.view.MotionEvent;

/* renamed from: z0.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1838q extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f17615o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1842s f17616p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1838q(C1842s c1842s, int i5) {
        super(0);
        this.f17615o = i5;
        this.f17616p = c1842s;
    }

    @Override // B3.a
    public final Object a() {
        int actionMasked;
        C1828l c1828l;
        switch (this.f17615o) {
            case 0:
                C1842s c1842s = this.f17616p;
                MotionEvent motionEvent = c1842s.f17697z0;
                if (motionEvent != null && ((actionMasked = motionEvent.getActionMasked()) == 7 || actionMasked == 9)) {
                    c1842s.A0 = SystemClock.uptimeMillis();
                    c1842s.post(c1842s.f17635D0);
                }
                return o3.z.f13166a;
            default:
                c1828l = this.f17616p.get_viewTreeOwners();
                return c1828l;
        }
    }
}
