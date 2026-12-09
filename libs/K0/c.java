package K0;

import C3.l;
import I0.A;
import I0.y;
import a.AbstractC0474a;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;

/* loaded from: classes.dex */
public final class c implements LeadingMarginSpan {
    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i5, int i6, int i7, int i8, int i9, CharSequence charSequence, int i10, int i11, boolean z4, Layout layout) {
        int lineForOffset;
        if (layout == null || paint == null || (lineForOffset = layout.getLineForOffset(i10)) != layout.getLineCount() - 1) {
            return;
        }
        y yVar = A.f3032a;
        if (layout.getEllipsisCount(lineForOffset) > 0) {
            float x4 = AbstractC0474a.x(layout, lineForOffset, paint) + AbstractC0474a.w(layout, lineForOffset, paint);
            if (x4 == 0.0f) {
                return;
            }
            l.c(canvas);
            canvas.translate(x4, 0.0f);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z4) {
        return 0;
    }
}
