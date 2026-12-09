package m1;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import d.F;

/* renamed from: m1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1042c extends F {
    @Override // d.F
    public final Signature[] x(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }
}
