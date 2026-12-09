package N;

import android.os.Looper;
import p3.AbstractC1291E;

/* renamed from: N.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0342b {

    /* renamed from: a, reason: collision with root package name */
    public static final long f5603a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f5604b = 0;

    static {
        long j5;
        AbstractC1291E.u(C0340a.f5600p);
        try {
            j5 = Looper.getMainLooper().getThread().getId();
        } catch (Exception unused) {
            j5 = -1;
        }
        f5603a = j5;
    }
}
