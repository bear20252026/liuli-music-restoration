package K0;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* loaded from: classes.dex */
public final class k extends CharacterStyle {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f4330a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f4331b;

    public k(boolean z4, boolean z5) {
        this.f4330a = z4;
        this.f4331b = z5;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(this.f4330a);
        textPaint.setStrikeThruText(this.f4331b);
    }
}
