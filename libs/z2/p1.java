package z2;

import android.media.VolumeProvider;
import android.os.Build;
import android.os.Handler;

/* loaded from: classes.dex */
public final class p1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f18206a;

    /* renamed from: b, reason: collision with root package name */
    public final int f18207b;

    /* renamed from: c, reason: collision with root package name */
    public final String f18208c;

    /* renamed from: d, reason: collision with root package name */
    public int f18209d;

    /* renamed from: e, reason: collision with root package name */
    public VolumeProvider f18210e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Handler f18211f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r1 f18212g;

    public p1(r1 r1Var, int i5, int i6, int i7, String str, Handler handler) {
        this.f18212g = r1Var;
        this.f18211f = handler;
        this.f18206a = i5;
        this.f18207b = i6;
        this.f18209d = i7;
        this.f18208c = str;
    }

    public final VolumeProvider a() {
        if (this.f18210e == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                this.f18210e = new A2.t0(this, this.f18206a, this.f18207b, this.f18209d, this.f18208c);
            } else {
                this.f18210e = new A2.u0(this, this.f18206a, this.f18207b, this.f18209d);
            }
        }
        return this.f18210e;
    }
}
