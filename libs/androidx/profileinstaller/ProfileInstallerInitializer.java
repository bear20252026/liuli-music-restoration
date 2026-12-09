package androidx.profileinstaller;

import B2.C0045i;
import D1.A;
import E2.h;
import G2.b;
import android.content.Context;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements b {
    @Override // G2.b
    public final List a() {
        return Collections.emptyList();
    }

    @Override // G2.b
    public final Object b(Context context) {
        h.a(new A(this, 2, context.getApplicationContext()));
        return new C0045i(3);
    }
}
