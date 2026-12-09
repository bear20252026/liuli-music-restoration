package I0;

import C.C0093p0;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import java.text.Bidi;

/* loaded from: classes.dex */
public abstract class u {

    /* renamed from: a, reason: collision with root package name */
    public static final q f3057a = new Object();

    public static final Rect a(TextPaint textPaint, CharSequence charSequence, int i5, int i6) {
        int i7 = i5;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            if (spanned.nextSpanTransition(i7 - 1, i6, MetricAffectingSpan.class) != i6) {
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                TextPaint textPaint2 = new TextPaint();
                while (i7 < i6) {
                    int nextSpanTransition = spanned.nextSpanTransition(i7, i6, MetricAffectingSpan.class);
                    MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spanned.getSpans(i7, nextSpanTransition, MetricAffectingSpan.class);
                    textPaint2.set(textPaint);
                    for (MetricAffectingSpan metricAffectingSpan : metricAffectingSpanArr) {
                        if (spanned.getSpanStart(metricAffectingSpan) != spanned.getSpanEnd(metricAffectingSpan)) {
                            metricAffectingSpan.updateMeasureState(textPaint2);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 29) {
                        p.a(textPaint2, charSequence, i7, nextSpanTransition, rect2);
                    } else {
                        textPaint2.getTextBounds(charSequence.toString(), i7, nextSpanTransition, rect2);
                    }
                    rect.right = rect2.width() + rect.right;
                    rect.top = Math.min(rect.top, rect2.top);
                    rect.bottom = Math.max(rect.bottom, rect2.bottom);
                    i7 = nextSpanTransition;
                }
                return rect;
            }
        }
        Rect rect3 = new Rect();
        if (Build.VERSION.SDK_INT >= 29) {
            p.a(textPaint, charSequence, i7, i6, rect3);
        } else {
            textPaint.getTextBounds(charSequence.toString(), i7, i6, rect3);
        }
        return rect3;
    }

    public static final float b(int i5, int i6, float[] fArr) {
        return fArr[((i5 - i6) * 2) + 1];
    }

    public static final int c(Layout layout, int i5, boolean z4) {
        if (i5 <= 0) {
            return 0;
        }
        if (i5 >= layout.getText().length()) {
            return layout.getLineCount() - 1;
        }
        int lineForOffset = layout.getLineForOffset(i5);
        int lineStart = layout.getLineStart(lineForOffset);
        return (lineStart == i5 || layout.getLineEnd(lineForOffset) == i5) ? lineStart == i5 ? z4 ? lineForOffset - 1 : lineForOffset : z4 ? lineForOffset : lineForOffset + 1 : lineForOffset;
    }

    public static final int d(z zVar, Layout layout, H0.p pVar, int i5, RectF rectF, J0.f fVar, C0093p0 c0093p0, boolean z4) {
        m[] mVarArr;
        int i6;
        m[] mVarArr2;
        int i7;
        int i8;
        int e5;
        int i9;
        int b5;
        Bidi createLineBidi;
        boolean z5;
        float a5;
        float a6;
        int lineTop = layout.getLineTop(i5);
        int lineBottom = layout.getLineBottom(i5);
        int lineStart = layout.getLineStart(i5);
        int lineEnd = layout.getLineEnd(i5);
        if (lineStart == lineEnd) {
            return -1;
        }
        int i10 = (lineEnd - lineStart) * 2;
        float[] fArr = new float[i10];
        Layout layout2 = zVar.f3087f;
        int lineStart2 = layout2.getLineStart(i5);
        int f5 = zVar.f(i5);
        if (i10 < (f5 - lineStart2) * 2) {
            throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2".toString());
        }
        E0.i iVar = new E0.i(zVar);
        boolean z6 = false;
        boolean z7 = layout2.getParagraphDirection(i5) == 1;
        int i11 = 0;
        while (lineStart2 < f5) {
            boolean isRtlCharAt = layout2.isRtlCharAt(lineStart2);
            if (z7 && !isRtlCharAt) {
                a5 = iVar.a(lineStart2, z6, z6, true);
                a6 = iVar.a(lineStart2 + 1, true, true, true);
                z5 = z7;
            } else if (z7 && isRtlCharAt) {
                z5 = z7;
                a6 = iVar.a(lineStart2, false, false, false);
                a5 = iVar.a(lineStart2 + 1, true, true, false);
            } else {
                z5 = z7;
                if (isRtlCharAt) {
                    float a7 = iVar.a(lineStart2, false, false, true);
                    a5 = iVar.a(lineStart2 + 1, true, true, true);
                    a6 = a7;
                } else {
                    a5 = iVar.a(lineStart2, false, false, false);
                    a6 = iVar.a(lineStart2 + 1, true, true, false);
                }
            }
            fArr[i11] = a5;
            fArr[i11 + 1] = a6;
            i11 += 2;
            lineStart2++;
            z7 = z5;
            z6 = false;
        }
        Layout layout3 = (Layout) pVar.f2907o;
        int lineStart3 = layout3.getLineStart(i5);
        int lineEnd2 = layout3.getLineEnd(i5);
        int j5 = pVar.j(lineStart3, false);
        int k5 = pVar.k(j5);
        int i12 = lineStart3 - k5;
        int i13 = lineEnd2 - k5;
        Bidi f6 = pVar.f(j5);
        if (f6 == null || (createLineBidi = f6.createLineBidi(i12, i13)) == null) {
            mVarArr = new m[]{new m(lineStart3, lineEnd2, layout3.isRtlCharAt(lineStart3))};
        } else {
            int runCount = createLineBidi.getRunCount();
            mVarArr = new m[runCount];
            int i14 = 0;
            while (i14 < runCount) {
                int i15 = runCount;
                mVarArr[i14] = new m(createLineBidi.getRunStart(i14) + lineStart3, createLineBidi.getRunLimit(i14) + lineStart3, createLineBidi.getRunLevel(i14) % 2 == 1);
                i14++;
                runCount = i15;
            }
        }
        H3.b bVar = z4 ? new H3.b(0, mVarArr.length - 1, 1) : new H3.b(mVarArr.length - 1, 0, -1);
        int i16 = bVar.f3024n;
        int i17 = bVar.f3025o;
        int i18 = bVar.f3026p;
        if ((i18 <= 0 || i16 > i17) && (i18 >= 0 || i17 > i16)) {
            return -1;
        }
        while (true) {
            m mVar = mVarArr[i16];
            boolean z8 = mVar.f3048c;
            int i19 = mVar.f3046a;
            int i20 = mVar.f3047b;
            float f7 = z8 ? fArr[((i20 - 1) - lineStart) * 2] : fArr[(i19 - lineStart) * 2];
            float b6 = z8 ? b(i19, lineStart, fArr) : b(i20 - 1, lineStart, fArr);
            boolean z9 = mVar.f3048c;
            if (z4) {
                float f8 = rectF.left;
                if (b6 >= f8) {
                    mVarArr2 = mVarArr;
                    float f9 = rectF.right;
                    if (f7 <= f9) {
                        if ((z9 || f8 > f7) && (!z9 || f9 < b6)) {
                            int i21 = i19;
                            i9 = i20;
                            while (true) {
                                i6 = i18;
                                if (i9 - i21 <= 1) {
                                    break;
                                }
                                int i22 = (i9 + i21) / 2;
                                float f10 = fArr[(i22 - lineStart) * 2];
                                if ((z9 || f10 <= rectF.left) && (!z9 || f10 >= rectF.right)) {
                                    i21 = i22;
                                } else {
                                    i9 = i22;
                                }
                                i18 = i6;
                            }
                            if (!z9) {
                                i9 = i21;
                            }
                        } else {
                            i6 = i18;
                            i9 = i19;
                        }
                        int e6 = fVar.e(i9);
                        if (e6 != -1 && (b5 = fVar.b(e6)) < i20) {
                            if (b5 >= i19) {
                                i19 = b5;
                            }
                            if (e6 > i20) {
                                e6 = i20;
                            }
                            RectF rectF2 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                            int i23 = e6;
                            while (true) {
                                rectF2.left = z9 ? fArr[((i23 - 1) - lineStart) * 2] : fArr[(i19 - lineStart) * 2];
                                rectF2.right = z9 ? b(i19, lineStart, fArr) : b(i23 - 1, lineStart, fArr);
                                if (!((Boolean) c0093p0.invoke(rectF2, rectF)).booleanValue()) {
                                    i19 = fVar.h(i19);
                                    if (i19 == -1 || i19 >= i20) {
                                        break;
                                    }
                                    i23 = fVar.e(i19);
                                    if (i23 > i20) {
                                        i23 = i20;
                                    }
                                } else {
                                    break;
                                }
                            }
                        }
                    } else {
                        i6 = i18;
                    }
                } else {
                    i6 = i18;
                    mVarArr2 = mVarArr;
                }
                i19 = -1;
            } else {
                i6 = i18;
                mVarArr2 = mVarArr;
                float f11 = rectF.left;
                if (b6 >= f11) {
                    float f12 = rectF.right;
                    if (f7 <= f12) {
                        if ((z9 || f12 < b6) && (!z9 || f11 > f7)) {
                            int i24 = i19;
                            int i25 = i20;
                            while (i25 - i24 > 1) {
                                int i26 = (i25 + i24) / 2;
                                float f13 = fArr[(i26 - lineStart) * 2];
                                int i27 = i25;
                                if ((z9 || f13 <= rectF.right) && (!z9 || f13 >= rectF.left)) {
                                    i25 = i27;
                                    i24 = i26;
                                } else {
                                    i25 = i26;
                                }
                            }
                            i8 = z9 ? i25 : i24;
                        } else {
                            i8 = i20 - 1;
                        }
                        int b7 = fVar.b(i8 + 1);
                        if (b7 != -1 && (e5 = fVar.e(b7)) > i19) {
                            if (b7 < i19) {
                                b7 = i19;
                            }
                            if (e5 <= i20) {
                                i20 = e5;
                            }
                            RectF rectF3 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                            int i28 = b7;
                            while (true) {
                                rectF3.left = z9 ? fArr[((i20 - 1) - lineStart) * 2] : fArr[(i28 - lineStart) * 2];
                                rectF3.right = z9 ? b(i28, lineStart, fArr) : b(i20 - 1, lineStart, fArr);
                                if (!((Boolean) c0093p0.invoke(rectF3, rectF)).booleanValue()) {
                                    i20 = fVar.k(i20);
                                    if (i20 == -1 || i20 <= i19) {
                                        break;
                                    }
                                    i28 = fVar.b(i20);
                                    if (i28 < i19) {
                                        i28 = i19;
                                    }
                                } else {
                                    i7 = i20;
                                    break;
                                }
                            }
                        }
                    }
                }
                i7 = -1;
                i19 = i7;
            }
            if (i19 >= 0) {
                return i19;
            }
            if (i16 == i17) {
                return -1;
            }
            i16 += i6;
            mVarArr = mVarArr2;
            i18 = i6;
        }
    }

    public static final boolean e(Spanned spanned, Class cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }
}
