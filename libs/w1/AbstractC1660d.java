package w1;

import android.os.Bundle;
import android.text.Spanned;
import x1.y;

/* renamed from: w1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1660d {

    /* renamed from: a, reason: collision with root package name */
    public static final String f16163a;

    /* renamed from: b, reason: collision with root package name */
    public static final String f16164b;

    /* renamed from: c, reason: collision with root package name */
    public static final String f16165c;

    /* renamed from: d, reason: collision with root package name */
    public static final String f16166d;

    /* renamed from: e, reason: collision with root package name */
    public static final String f16167e;

    static {
        int i5 = y.f16720a;
        f16163a = Integer.toString(0, 36);
        f16164b = Integer.toString(1, 36);
        f16165c = Integer.toString(2, 36);
        f16166d = Integer.toString(3, 36);
        f16167e = Integer.toString(4, 36);
    }

    public static Bundle a(Spanned spanned, Object obj, int i5, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f16163a, spanned.getSpanStart(obj));
        bundle2.putInt(f16164b, spanned.getSpanEnd(obj));
        bundle2.putInt(f16165c, spanned.getSpanFlags(obj));
        bundle2.putInt(f16166d, i5);
        if (bundle != null) {
            bundle2.putBundle(f16167e, bundle);
        }
        return bundle2;
    }
}
