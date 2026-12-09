package z0;

import N.AbstractC0375s;
import N3.AbstractC0419y;
import Q3.AbstractC0448i;
import Q3.C0446g;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import com.liuli.music.R;
import e1.AbstractC0672c;
import java.util.LinkedHashMap;
import p3.AbstractC1291E;

/* loaded from: classes.dex */
public abstract class g1 {

    /* renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f17550a = new LinkedHashMap();

    public static final Q3.Q a(Context context) {
        Q3.Q q5;
        LinkedHashMap linkedHashMap = f17550a;
        synchronized (linkedHashMap) {
            try {
                Object obj = linkedHashMap.get(context);
                if (obj == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    P3.g a5 = q0.c.a(-1, 6, null);
                    C0446g c0446g = new C0446g(new e1(contentResolver, uriFor, new f1(a5, AbstractC1291E.l(Looper.getMainLooper())), a5, context, null));
                    N3.n0 b5 = AbstractC0419y.b();
                    U3.e eVar = N3.G.f6020a;
                    obj = AbstractC0448i.k(c0446g, new S3.c(AbstractC0672c.x(b5, S3.m.f7169a)), new Q3.P(0L, Long.MAX_VALUE), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    linkedHashMap.put(context, obj);
                }
                q5 = (Q3.Q) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        return q5;
    }

    public static final AbstractC0375s b(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof AbstractC0375s) {
            return (AbstractC0375s) tag;
        }
        return null;
    }
}
