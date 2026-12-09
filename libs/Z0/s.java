package Z0;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: d, reason: collision with root package name */
    public static String f7996d;

    /* renamed from: g, reason: collision with root package name */
    public static r f7999g;

    /* renamed from: a, reason: collision with root package name */
    public final Context f8000a;

    /* renamed from: b, reason: collision with root package name */
    public final NotificationManager f8001b;

    /* renamed from: c, reason: collision with root package name */
    public static final Object f7995c = new Object();

    /* renamed from: e, reason: collision with root package name */
    public static HashSet f7997e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public static final Object f7998f = new Object();

    public s(Context context) {
        this.f8000a = context;
        this.f8001b = (NotificationManager) context.getSystemService("notification");
    }
}
