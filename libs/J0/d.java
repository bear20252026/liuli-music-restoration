package J0;

import android.text.TextPaint;

/* loaded from: classes.dex */
public final class d extends q0.c {

    /* renamed from: w, reason: collision with root package name */
    public final CharSequence f3349w;

    /* renamed from: x, reason: collision with root package name */
    public final TextPaint f3350x;

    public d(CharSequence charSequence, TextPaint textPaint) {
        this.f3349w = charSequence;
        this.f3350x = textPaint;
    }

    @Override // q0.c
    public final int S(int i5) {
        int textRunCursor;
        CharSequence charSequence = this.f3349w;
        textRunCursor = this.f3350x.getTextRunCursor(charSequence, 0, charSequence.length(), false, i5, 0);
        return textRunCursor;
    }

    @Override // q0.c
    public final int T(int i5) {
        int textRunCursor;
        CharSequence charSequence = this.f3349w;
        textRunCursor = this.f3350x.getTextRunCursor(charSequence, 0, charSequence.length(), false, i5, 2);
        return textRunCursor;
    }
}
