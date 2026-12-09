package o2;

import I0.o;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import w1.C1658b;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: c, reason: collision with root package name */
    public static final o f13080c = new o(13);

    /* renamed from: a, reason: collision with root package name */
    public final C1658b f13081a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13082b;

    public d(SpannableStringBuilder spannableStringBuilder, Layout.Alignment alignment, float f5, int i5, float f6, int i6, boolean z4, int i7, int i8) {
        boolean z5;
        int i9;
        if (z4) {
            i9 = i7;
            z5 = true;
        } else {
            z5 = false;
            i9 = -16777216;
        }
        this.f13081a = new C1658b(spannableStringBuilder, alignment, null, null, f5, 0, i5, f6, i6, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, z5, i9, Integer.MIN_VALUE, 0.0f);
        this.f13082b = i8;
    }
}
