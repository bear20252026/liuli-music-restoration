package K0;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* loaded from: classes.dex */
public final class a extends MetricAffectingSpan {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4302a;

    /* renamed from: b, reason: collision with root package name */
    public final float f4303b;

    public /* synthetic */ a(float f5, int i5) {
        this.f4302a = i5;
        this.f4303b = f5;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.f4302a) {
            case 0:
                textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.f4303b);
                return;
            default:
                textPaint.setTextSkewX(textPaint.getTextSkewX() + this.f4303b);
                return;
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        switch (this.f4302a) {
            case 0:
                textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.f4303b);
                return;
            default:
                textPaint.setTextSkewX(textPaint.getTextSkewX() + this.f4303b);
                return;
        }
    }
}
