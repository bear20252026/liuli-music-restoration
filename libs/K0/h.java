package K0;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* loaded from: classes.dex */
public final class h implements LineHeightSpan {

    /* renamed from: a, reason: collision with root package name */
    public final float f4310a;

    /* renamed from: c, reason: collision with root package name */
    public final int f4312c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f4313d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f4314e;

    /* renamed from: f, reason: collision with root package name */
    public final float f4315f;

    /* renamed from: k, reason: collision with root package name */
    public int f4320k;

    /* renamed from: l, reason: collision with root package name */
    public int f4321l;

    /* renamed from: b, reason: collision with root package name */
    public final int f4311b = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f4316g = Integer.MIN_VALUE;

    /* renamed from: h, reason: collision with root package name */
    public int f4317h = Integer.MIN_VALUE;

    /* renamed from: i, reason: collision with root package name */
    public int f4318i = Integer.MIN_VALUE;

    /* renamed from: j, reason: collision with root package name */
    public int f4319j = Integer.MIN_VALUE;

    public h(float f5, int i5, boolean z4, boolean z5, float f6) {
        this.f4310a = f5;
        this.f4312c = i5;
        this.f4313d = z4;
        this.f4314e = z5;
        this.f4315f = f6;
        if ((0.0f > f6 || f6 > 1.0f) && f6 != -1.0f) {
            throw new IllegalStateException("topRatio should be in [0..1] range or -1".toString());
        }
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i5, int i6, int i7, int i8, Paint.FontMetricsInt fontMetricsInt) {
        int i9 = fontMetricsInt.descent;
        int i10 = fontMetricsInt.ascent;
        if (i9 - i10 <= 0) {
            return;
        }
        boolean z4 = i5 == this.f4311b;
        boolean z5 = i6 == this.f4312c;
        boolean z6 = this.f4314e;
        boolean z7 = this.f4313d;
        if (z4 && z5 && z7 && z6) {
            return;
        }
        if (this.f4316g == Integer.MIN_VALUE) {
            int i11 = i9 - i10;
            int ceil = (int) Math.ceil(this.f4310a);
            int i12 = ceil - i11;
            float f5 = this.f4315f;
            if (f5 == -1.0f) {
                f5 = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
            }
            int ceil2 = (int) (i12 <= 0 ? Math.ceil(i12 * f5) : Math.ceil((1.0f - f5) * i12));
            int i13 = fontMetricsInt.descent;
            int i14 = ceil2 + i13;
            this.f4318i = i14;
            int i15 = i14 - ceil;
            this.f4317h = i15;
            if (z7) {
                i15 = fontMetricsInt.ascent;
            }
            this.f4316g = i15;
            if (z6) {
                i14 = i13;
            }
            this.f4319j = i14;
            this.f4320k = fontMetricsInt.ascent - i15;
            this.f4321l = i14 - i13;
        }
        fontMetricsInt.ascent = z4 ? this.f4316g : this.f4317h;
        fontMetricsInt.descent = z5 ? this.f4319j : this.f4318i;
    }
}
