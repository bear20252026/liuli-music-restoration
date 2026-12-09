package I0;

import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f3058a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3059b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3060c;

    /* renamed from: d, reason: collision with root package name */
    public final TextPaint f3061d;

    /* renamed from: e, reason: collision with root package name */
    public final int f3062e;

    /* renamed from: f, reason: collision with root package name */
    public final TextDirectionHeuristic f3063f;

    /* renamed from: g, reason: collision with root package name */
    public final Layout.Alignment f3064g;

    /* renamed from: h, reason: collision with root package name */
    public final int f3065h;

    /* renamed from: i, reason: collision with root package name */
    public final TextUtils.TruncateAt f3066i;

    /* renamed from: j, reason: collision with root package name */
    public final int f3067j;

    /* renamed from: k, reason: collision with root package name */
    public final float f3068k;

    /* renamed from: l, reason: collision with root package name */
    public final float f3069l;

    /* renamed from: m, reason: collision with root package name */
    public final int f3070m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f3071n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f3072o;

    /* renamed from: p, reason: collision with root package name */
    public final int f3073p;

    /* renamed from: q, reason: collision with root package name */
    public final int f3074q;

    /* renamed from: r, reason: collision with root package name */
    public final int f3075r;

    /* renamed from: s, reason: collision with root package name */
    public final int f3076s;

    /* renamed from: t, reason: collision with root package name */
    public final int[] f3077t;

    /* renamed from: u, reason: collision with root package name */
    public final int[] f3078u;

    public w(CharSequence charSequence, int i5, int i6, TextPaint textPaint, int i7, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i8, TextUtils.TruncateAt truncateAt, int i9, float f5, float f6, int i10, boolean z4, boolean z5, int i11, int i12, int i13, int i14, int[] iArr, int[] iArr2) {
        this.f3058a = charSequence;
        this.f3059b = i5;
        this.f3060c = i6;
        this.f3061d = textPaint;
        this.f3062e = i7;
        this.f3063f = textDirectionHeuristic;
        this.f3064g = alignment;
        this.f3065h = i8;
        this.f3066i = truncateAt;
        this.f3067j = i9;
        this.f3068k = f5;
        this.f3069l = f6;
        this.f3070m = i10;
        this.f3071n = z4;
        this.f3072o = z5;
        this.f3073p = i11;
        this.f3074q = i12;
        this.f3075r = i13;
        this.f3076s = i14;
        this.f3077t = iArr;
        this.f3078u = iArr2;
        if (i5 < 0 || i5 > i6) {
            throw new IllegalArgumentException("invalid start value".toString());
        }
        int length = charSequence.length();
        if (i6 < 0 || i6 > length) {
            throw new IllegalArgumentException("invalid end value".toString());
        }
        if (i8 < 0) {
            throw new IllegalArgumentException("invalid maxLines value".toString());
        }
        if (i7 < 0) {
            throw new IllegalArgumentException("invalid width value".toString());
        }
        if (i9 < 0) {
            throw new IllegalArgumentException("invalid ellipsizedWidth value".toString());
        }
        if (f5 < 0.0f) {
            throw new IllegalArgumentException("invalid lineSpacingMultiplier value".toString());
        }
    }
}
