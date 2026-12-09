package K0;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* loaded from: classes.dex */
public final class b extends MetricAffectingSpan {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4304a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f4305b;

    public /* synthetic */ b(int i5, Object obj) {
        this.f4304a = i5;
        this.f4305b = obj;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.f4304a) {
            case 0:
                textPaint.setFontFeatureSettings((String) this.f4305b);
                return;
            default:
                textPaint.setTypeface((Typeface) this.f4305b);
                return;
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        switch (this.f4304a) {
            case 0:
                textPaint.setFontFeatureSettings((String) this.f4305b);
                return;
            default:
                textPaint.setTypeface((Typeface) this.f4305b);
                return;
        }
    }
}
