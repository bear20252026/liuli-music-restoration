package z2;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import java.util.List;

/* loaded from: classes.dex */
public final class B1 {

    /* renamed from: b, reason: collision with root package name */
    public static final String f17767b;

    /* renamed from: c, reason: collision with root package name */
    public static final String f17768c;

    /* renamed from: a, reason: collision with root package name */
    public final A1 f17769a;

    static {
        u1.H.a("media3.session");
        int i5 = x1.y.f16720a;
        f17767b = Integer.toString(0, 36);
        f17768c = Integer.toString(1, 36);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public B1(android.content.Context r12, android.content.ComponentName r13) {
        /*
            r11 = this;
            r11.<init>()
            java.lang.String r0 = "context must not be null"
            x1.c.g(r12, r0)
            android.content.pm.PackageManager r12 = r12.getPackageManager()
            java.lang.String r0 = r13.getPackageName()
            r1 = 0
            android.content.pm.ApplicationInfo r0 = r12.getApplicationInfo(r0, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L19
            int r0 = r0.uid     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L19
        L17:
            r2 = r0
            goto L1b
        L19:
            r0 = -1
            goto L17
        L1b:
            java.lang.String r0 = "androidx.media3.session.MediaLibraryService"
            boolean r0 = a(r12, r0, r13)
            r1 = 101(0x65, float:1.42E-43)
            if (r0 == 0) goto L28
            r12 = 2
        L26:
            r3 = r12
            goto L3b
        L28:
            java.lang.String r0 = "androidx.media3.session.MediaSessionService"
            boolean r0 = a(r12, r0, r13)
            if (r0 == 0) goto L32
            r12 = 1
            goto L26
        L32:
            java.lang.String r0 = "android.media.browse.MediaBrowserService"
            boolean r12 = a(r12, r0, r13)
            if (r12 == 0) goto L5c
            r3 = r1
        L3b:
            if (r3 == r1) goto L54
            z2.C1 r12 = new z2.C1
            java.lang.String r6 = r13.getPackageName()
            java.lang.String r7 = r13.getClassName()
            android.os.Bundle r10 = android.os.Bundle.EMPTY
            r5 = 0
            r9 = 0
            r4 = 0
            r1 = r12
            r8 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.f17769a = r12
            goto L5b
        L54:
            z2.D1 r12 = new z2.D1
            r12.<init>(r13, r2)
            r11.f17769a = r12
        L5b:
            return
        L5c:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Failed to resolve SessionToken for "
            r0.<init>(r1)
            r0.append(r13)
            java.lang.String r13 = ". Manifest doesn't declare one of either MediaSessionService, MediaLibraryService, MediaBrowserService or MediaBrowserServiceCompat. Use service's full name."
            r0.append(r13)
            java.lang.String r13 = r0.toString()
            r12.<init>(r13)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: z2.B1.<init>(android.content.Context, android.content.ComponentName):void");
    }

    public static boolean a(PackageManager packageManager, String str, ComponentName componentName) {
        ServiceInfo serviceInfo;
        Intent intent = new Intent(str);
        intent.setPackage(componentName.getPackageName());
        List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 128);
        if (queryIntentServices != null) {
            for (int i5 = 0; i5 < queryIntentServices.size(); i5++) {
                ResolveInfo resolveInfo = queryIntentServices.get(i5);
                if (resolveInfo != null && (serviceInfo = resolveInfo.serviceInfo) != null && TextUtils.equals(serviceInfo.name, componentName.getClassName())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        A1 a12 = this.f17769a;
        boolean z4 = a12 instanceof C1;
        String str = f17767b;
        if (z4) {
            bundle.putInt(str, 0);
        } else {
            bundle.putInt(str, 1);
        }
        bundle.putBundle(f17768c, a12.h());
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof B1) {
            return this.f17769a.equals(((B1) obj).f17769a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f17769a.hashCode();
    }

    public final String toString() {
        return this.f17769a.toString();
    }

    public B1(int i5, int i6, int i7, String str, InterfaceC1906p interfaceC1906p, Bundle bundle) {
        str.getClass();
        IBinder asBinder = interfaceC1906p.asBinder();
        bundle.getClass();
        this.f17769a = new C1(i5, 0, i6, i7, str, "", null, asBinder, bundle);
    }
}
