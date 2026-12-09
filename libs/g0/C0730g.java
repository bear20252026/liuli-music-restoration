package g0;

import android.graphics.Bitmap;

/* renamed from: g0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0730g {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap f9664a;

    public C0730g(Bitmap bitmap) {
        this.f9664a = bitmap;
    }

    public final int a() {
        Bitmap.Config config = this.f9664a.getConfig();
        if (config == Bitmap.Config.ALPHA_8) {
            return 1;
        }
        if (config == Bitmap.Config.RGB_565) {
            return 2;
        }
        if (config != Bitmap.Config.ARGB_4444) {
            if (config == Bitmap.Config.RGBA_F16) {
                return 3;
            }
            if (config == Bitmap.Config.HARDWARE) {
                return 4;
            }
        }
        return 0;
    }
}
