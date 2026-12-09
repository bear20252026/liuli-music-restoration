package A2;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: d, reason: collision with root package name */
    public static int f214d;

    /* renamed from: a, reason: collision with root package name */
    public final X f215a;

    /* renamed from: b, reason: collision with root package name */
    public final E.v f216b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f217c = new ArrayList();

    public e0(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        if (context == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("tag must not be null or empty");
        }
        if (componentName == null) {
            int i5 = D.f147a;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setPackage(context.getPackageName());
            List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (queryBroadcastReceivers.size() == 1) {
                ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
            } else {
                if (queryBroadcastReceivers.size() > 1) {
                    Log.w("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
                }
                componentName = null;
            }
            if (componentName == null) {
                Log.w("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
            }
        }
        if (componentName != null && pendingIntent == null) {
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent2.setComponent(componentName);
            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29) {
            this.f215a = new X(context, str, bundle);
        } else if (i6 >= 28) {
            this.f215a = new X(context, str, bundle);
        } else {
            this.f215a = new X(context, str, bundle);
        }
        Looper myLooper = Looper.myLooper();
        this.f215a.f(new V(), new Handler(myLooper == null ? Looper.getMainLooper() : myLooper));
        this.f215a.f188a.setMediaButtonReceiver(pendingIntent);
        this.f216b = new E.v(context, this.f215a.f190c);
        if (f214d == 0) {
            f214d = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
        }
    }

    public static void a(Bundle bundle) {
        if (bundle != null) {
            ClassLoader classLoader = e0.class.getClassLoader();
            classLoader.getClass();
            bundle.setClassLoader(classLoader);
        }
    }

    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.AbstractCollection, java.util.List] */
    public final void b(r0 r0Var) {
        X x4 = this.f215a;
        x4.f194g = r0Var;
        synchronized (x4.f191d) {
            for (int beginBroadcast = x4.f193f.beginBroadcast() - 1; beginBroadcast >= 0; beginBroadcast--) {
                try {
                    ((InterfaceC0015d) x4.f193f.getBroadcastItem(beginBroadcast)).N(r0Var);
                } catch (RemoteException unused) {
                }
            }
            x4.f193f.finishBroadcast();
        }
        MediaSession mediaSession = x4.f188a;
        if (r0Var.f303y == null) {
            PlaybackState.Builder d5 = n0.d();
            n0.x(d5, r0Var.f292n, r0Var.f293o, r0Var.f295q, r0Var.f299u);
            n0.u(d5, r0Var.f294p);
            n0.s(d5, r0Var.f296r);
            n0.v(d5, r0Var.f298t);
            for (q0 q0Var : r0Var.f300v) {
                PlaybackState.CustomAction customAction = q0Var.f288r;
                if (customAction == null) {
                    PlaybackState.CustomAction.Builder e5 = n0.e(q0Var.f284n, q0Var.f285o, q0Var.f286p);
                    n0.w(e5, q0Var.f287q);
                    customAction = n0.b(e5);
                }
                if (customAction != null) {
                    n0.a(d5, customAction);
                }
            }
            n0.t(d5, r0Var.f301w);
            o0.b(d5, r0Var.f302x);
            r0Var.f303y = n0.c(d5);
        }
        mediaSession.setPlaybackState(r0Var.f303y);
    }
}
