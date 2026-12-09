package T2;

import A2.C0032v;
import B2.C0045i;
import C3.l;
import E.v;
import I1.A;
import a1.AbstractC0476b;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Context f7217a;

    /* renamed from: b, reason: collision with root package name */
    public double f7218b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f7219c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f7220d;

    public a(Context context) {
        this.f7217a = context;
        Bitmap.Config[] configArr = Z2.e.f8010a;
        double d5 = 0.2d;
        try {
            Object b5 = AbstractC0476b.b(context, ActivityManager.class);
            l.c(b5);
            if (((ActivityManager) b5).isLowRamDevice()) {
                d5 = 0.15d;
            }
        } catch (Exception unused) {
        }
        this.f7218b = d5;
        this.f7219c = true;
        this.f7220d = true;
    }

    public final d a() {
        h c0032v;
        int i5;
        int i6;
        i a5 = this.f7220d ? new A(2) : new C0045i(21);
        if (this.f7219c) {
            double d5 = this.f7218b;
            if (d5 > 0.0d) {
                Context context = this.f7217a;
                Bitmap.Config[] configArr = Z2.e.f8010a;
                try {
                    Object b5 = AbstractC0476b.b(context, ActivityManager.class);
                    l.c(b5);
                    ActivityManager activityManager = (ActivityManager) b5;
                    i6 = (context.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
                } catch (Exception unused) {
                    i6 = 256;
                }
                double d6 = d5 * i6;
                double d7 = 1024;
                i5 = (int) (d6 * d7 * d7);
            } else {
                i5 = 0;
            }
            c0032v = i5 > 0 ? new v(i5, a5) : new C0032v(a5);
        } else {
            c0032v = new C0032v(a5);
        }
        return new d(c0032v, a5);
    }
}
