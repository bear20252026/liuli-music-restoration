package A2;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.provider.Settings;
import android.util.Log;

/* loaded from: classes.dex */
public class g0 implements f0 {

    /* renamed from: c, reason: collision with root package name */
    public static final boolean f221c = l0.f242b;

    /* renamed from: a, reason: collision with root package name */
    public Context f222a;

    /* renamed from: b, reason: collision with root package name */
    public final ContentResolver f223b;

    public g0(Context context) {
        this.f222a = context;
        this.f223b = context.getContentResolver();
        this.f222a = context;
    }

    @Override // A2.f0
    public boolean a(j0 j0Var) {
        return this.f222a.checkPermission("android.permission.MEDIA_CONTENT_CONTROL", j0Var.f235b, j0Var.f236c) == 0 || c(j0Var);
    }

    public final boolean b(j0 j0Var, String str) {
        int i5 = j0Var.f235b;
        return i5 < 0 ? this.f222a.getPackageManager().checkPermission(str, j0Var.f234a) == 0 : this.f222a.checkPermission(str, i5, j0Var.f236c) == 0;
    }

    public final boolean c(j0 j0Var) {
        try {
            if (this.f222a.getPackageManager().getApplicationInfo(j0Var.f234a, 0) == null) {
                return false;
            }
            if (!b(j0Var, "android.permission.STATUS_BAR_SERVICE") && !b(j0Var, "android.permission.MEDIA_CONTENT_CONTROL") && j0Var.f236c != 1000) {
                String string = Settings.Secure.getString(this.f223b, "enabled_notification_listeners");
                if (string == null) {
                    return false;
                }
                for (String str : string.split(":")) {
                    ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
                    if (unflattenFromString == null || !unflattenFromString.getPackageName().equals(j0Var.f234a)) {
                    }
                }
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            if (f221c) {
                Log.d("MediaSessionManager", "Package " + j0Var.f234a + " doesn't exist");
            }
            return false;
        }
    }
}
