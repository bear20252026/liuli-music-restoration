package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;
import p3.C1314v;

/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements G2.b {
    @Override // G2.b
    public final List a() {
        return C1314v.f13647n;
    }

    @Override // G2.b
    public final Object b(Context context) {
        C3.l.f(context, "context");
        G2.a c5 = G2.a.c(context);
        C3.l.e(c5, "getInstance(context)");
        if (!c5.f2780b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml".toString());
        }
        if (!AbstractC0522q.f8583a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            C3.l.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new C0521p());
        }
        B b5 = B.f8516v;
        b5.getClass();
        b5.f8521r = new Handler();
        b5.f8522s.t(EnumC0519n.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        C3.l.d(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new A(b5));
        return b5;
    }
}
