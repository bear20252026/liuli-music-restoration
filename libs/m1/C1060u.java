package m1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ReplacementSpan;
import java.nio.ByteBuffer;
import n1.C1143a;

/* renamed from: m1.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1060u extends ReplacementSpan {

    /* renamed from: b, reason: collision with root package name */
    public final C1059t f11887b;

    /* renamed from: e, reason: collision with root package name */
    public TextPaint f11890e;

    /* renamed from: a, reason: collision with root package name */
    public final Paint.FontMetricsInt f11886a = new Paint.FontMetricsInt();

    /* renamed from: c, reason: collision with root package name */
    public short f11888c = -1;

    /* renamed from: d, reason: collision with root package name */
    public float f11889d = 1.0f;

    public C1060u(C1059t c1059t) {
        e3.f.o(c1059t, "rasterizer cannot be null");
        this.f11887b = c1059t;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i5, int i6, float f5, int i7, int i8, int i9, Paint paint) {
        Paint paint2 = paint;
        TextPaint textPaint = null;
        if (charSequence instanceof Spanned) {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i5, i6, CharacterStyle.class);
            if (characterStyleArr.length != 0) {
                if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                    TextPaint textPaint2 = this.f11890e;
                    if (textPaint2 == null) {
                        textPaint2 = new TextPaint();
                        this.f11890e = textPaint2;
                    }
                    textPaint = textPaint2;
                    textPaint.set(paint2);
                    for (CharacterStyle characterStyle : characterStyleArr) {
                        characterStyle.updateDrawState(textPaint);
                    }
                }
            }
            if (paint2 instanceof TextPaint) {
                textPaint = (TextPaint) paint2;
            }
        } else if (paint2 instanceof TextPaint) {
            textPaint = (TextPaint) paint2;
        }
        if (textPaint != null && textPaint.bgColor != 0) {
            int color = textPaint.getColor();
            Paint.Style style = textPaint.getStyle();
            textPaint.setColor(textPaint.bgColor);
            textPaint.setStyle(Paint.Style.FILL);
            canvas.drawRect(f5, i7, f5 + this.f11888c, i9, textPaint);
            textPaint.setStyle(style);
            textPaint.setColor(color);
        }
        C1049j.a().getClass();
        float f6 = i8;
        if (textPaint != null) {
            paint2 = textPaint;
        }
        C1059t c1059t = this.f11887b;
        D2.a aVar = c1059t.f11884b;
        Typeface typeface = (Typeface) aVar.f1763r;
        Typeface typeface2 = paint2.getTypeface();
        paint2.setTypeface(typeface);
        canvas.drawText((char[]) aVar.f1761p, c1059t.f11883a * 2, 2, f5, f6, paint2);
        paint2.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i5, int i6, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.f11886a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float abs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        C1059t c1059t = this.f11887b;
        this.f11889d = abs / (c1059t.c().a(14) != 0 ? ((ByteBuffer) r8.f12717q).getShort(r1 + r8.f12714n) : (short) 0);
        C1143a c5 = c1059t.c();
        int a5 = c5.a(14);
        if (a5 != 0) {
            ((ByteBuffer) c5.f12717q).getShort(a5 + c5.f12714n);
        }
        short s5 = (short) ((c1059t.c().a(12) != 0 ? ((ByteBuffer) r5.f12717q).getShort(r7 + r5.f12714n) : (short) 0) * this.f11889d);
        this.f11888c = s5;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s5;
    }
}
