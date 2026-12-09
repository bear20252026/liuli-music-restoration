package A2;

import android.media.session.MediaSessionManager;
import android.os.Build;
import android.text.TextUtils;

/* loaded from: classes.dex */
public final class k0 {

    /* renamed from: a, reason: collision with root package name */
    public final j0 f239a;

    public k0(int i5, int i6, String str) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    j0 j0Var = new j0(i5, i6, str);
                    AbstractC0030t.m(i5, i6, str);
                    this.f239a = j0Var;
                    return;
                }
                this.f239a = new j0(i5, i6, str);
                return;
            }
            throw new IllegalArgumentException("packageName should be nonempty");
        }
        throw new NullPointerException("package shouldn't be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        return this.f239a.equals(((k0) obj).f239a);
    }

    public final int hashCode() {
        return this.f239a.hashCode();
    }

    public k0(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
        String packageName;
        String packageName2;
        int pid;
        int uid;
        packageName = remoteUserInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                packageName2 = remoteUserInfo.getPackageName();
                pid = remoteUserInfo.getPid();
                uid = remoteUserInfo.getUid();
                this.f239a = new j0(pid, uid, packageName2);
                return;
            }
            throw new IllegalArgumentException("packageName should be nonempty");
        }
        throw new NullPointerException("package shouldn't be null");
    }
}
