package z2;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import j3.C0853D;
import java.util.HashMap;

/* renamed from: z2.u0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1916u0 {

    /* renamed from: b, reason: collision with root package name */
    public static final Object f18258b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f18259c = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final B0 f18260a;

    public C1916u0(Context context, D1.M m2, PendingIntent pendingIntent, c3.f0 f0Var, d.F f5, Bundle bundle, Bundle bundle2, C0853D c0853d) {
        synchronized (f18258b) {
            HashMap hashMap = f18259c;
            if (hashMap.containsKey("")) {
                throw new IllegalStateException("Session ID must be unique. ID=");
            }
            hashMap.put("", this);
        }
        this.f18260a = new B0(this, context, m2, pendingIntent, f0Var, f5, bundle, bundle2, c0853d);
    }

    public final x1.b a() {
        return this.f18260a.f17753m;
    }

    public final B0 b() {
        return this.f18260a;
    }

    public final u1.X c() {
        return this.f18260a.f17759s.f18225a;
    }

    public final PendingIntent d() {
        return this.f18260a.f17760t;
    }

    public final boolean e() {
        return this.f18260a.f17756p;
    }
}
