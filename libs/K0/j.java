package K0;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* loaded from: classes.dex */
public final class j extends CharacterStyle {

    /* renamed from: a, reason: collision with root package name */
    public final int f4326a;

    /* renamed from: b, reason: collision with root package name */
    public final float f4327b;

    /* renamed from: c, reason: collision with root package name */
    public final float f4328c;

    /* renamed from: d, reason: collision with root package name */
    public final float f4329d;

    public j(int i5, float f5, float f6, float f7) {
        this.f4326a = i5;
        this.f4327b = f5;
        this.f4328c = f6;
        this.f4329d = f7;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setShadowLayer(this.f4329d, this.f4327b, this.f4328c, this.f4326a);
    }
}
