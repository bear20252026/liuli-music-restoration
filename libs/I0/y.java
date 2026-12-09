package I0;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.DrawFilter;
import android.graphics.Matrix;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Picture;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.RenderNode;
import android.graphics.fonts.Font;
import android.graphics.text.MeasuredText;

/* loaded from: classes.dex */
public final class y extends Canvas {

    /* renamed from: a, reason: collision with root package name */
    public Canvas f3081a;

    @Override // android.graphics.Canvas
    public final boolean clipOutPath(Path path) {
        f fVar = f.f3037a;
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return fVar.a(canvas, path);
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(RectF rectF) {
        f fVar = f.f3037a;
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return fVar.e(canvas, rectF);
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipPath(Path path, Region.Op op) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return canvas.clipPath(path, op);
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(RectF rectF, Region.Op op) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return canvas.clipRect(rectF, op);
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void concat(Matrix matrix) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.concat(matrix);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void disableZ() {
        g gVar = g.f3038a;
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            gVar.a(canvas);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawARGB(int i5, int i6, int i7, int i8) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawARGB(i5, i6, i7, i8);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawArc(RectF rectF, float f5, float f6, boolean z4, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawArc(rectF, f5, f6, z4, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, float f5, float f6, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawBitmap(bitmap, f5, f6, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawBitmapMesh(Bitmap bitmap, int i5, int i6, float[] fArr, int i7, int[] iArr, int i8, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawBitmapMesh(bitmap, i5, i6, fArr, i7, iArr, i8, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawCircle(float f5, float f6, float f7, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawCircle(f5, f6, f7, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int i5) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawColor(i5);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawDoubleRoundRect(RectF rectF, float f5, float f6, RectF rectF2, float f7, float f8, Paint paint) {
        g gVar = g.f3038a;
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            gVar.e(canvas, rectF, f5, f6, rectF2, f7, f8, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawGlyphs(int[] iArr, int i5, float[] fArr, int i6, int i7, Font font, Paint paint) {
        j jVar = j.f3040a;
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            jVar.a(canvas, iArr, i5, fArr, i6, i7, font, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawLine(float f5, float f6, float f7, float f8, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawLine(f5, f6, f7, f8, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawLines(float[] fArr, int i5, int i6, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawLines(fArr, i5, i6, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawOval(RectF rectF, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawOval(rectF, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPaint(Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawPaint(paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPatch(NinePatch ninePatch, Rect rect, Paint paint) {
        j jVar = j.f3040a;
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            jVar.b(canvas, ninePatch, rect, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPath(Path path, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawPath(path, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture picture) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawPicture(picture);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPoint(float f5, float f6, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawPoint(f5, f6, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPoints(float[] fArr, int i5, int i6, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawPoints(fArr, i5, i6, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPosText(char[] cArr, int i5, int i6, float[] fArr, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawPosText(cArr, i5, i6, fArr, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRGB(int i5, int i6, int i7) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawRGB(i5, i6, i7);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRect(RectF rectF, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawRect(rectF, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRenderNode(RenderNode renderNode) {
        g gVar = g.f3038a;
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            gVar.g(canvas, renderNode);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRoundRect(RectF rectF, float f5, float f6, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawRoundRect(rectF, f5, f6, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawText(char[] cArr, int i5, int i6, float f5, float f6, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawText(cArr, i5, i6, f5, f6, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawTextOnPath(char[] cArr, int i5, int i6, Path path, float f5, float f6, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawTextOnPath(cArr, i5, i6, path, f5, f6, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(char[] cArr, int i5, int i6, int i7, int i8, float f5, float f6, boolean z4, Paint paint) {
        e eVar = e.f3036a;
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            eVar.b(canvas, cArr, i5, i6, i7, i8, f5, f6, z4, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawVertices(Canvas.VertexMode vertexMode, int i5, float[] fArr, int i6, float[] fArr2, int i7, int[] iArr, int i8, short[] sArr, int i9, int i10, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawVertices(vertexMode, i5, fArr, i6, fArr2, i7, iArr, i8, sArr, i9, i10, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void enableZ() {
        g gVar = g.f3038a;
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            gVar.i(canvas);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean getClipBounds(Rect rect) {
        Canvas canvas = this.f3081a;
        if (canvas == null) {
            C3.l.j("nativeCanvas");
            throw null;
        }
        boolean clipBounds = canvas.getClipBounds(rect);
        if (clipBounds) {
            rect.set(0, 0, rect.width(), Integer.MAX_VALUE);
        }
        return clipBounds;
    }

    @Override // android.graphics.Canvas
    public final int getDensity() {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return canvas.getDensity();
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final DrawFilter getDrawFilter() {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return canvas.getDrawFilter();
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int getHeight() {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return canvas.getHeight();
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void getMatrix(Matrix matrix) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.getMatrix(matrix);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final int getMaximumBitmapHeight() {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return canvas.getMaximumBitmapHeight();
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int getMaximumBitmapWidth() {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return canvas.getMaximumBitmapWidth();
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int getSaveCount() {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return canvas.getSaveCount();
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int getWidth() {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return canvas.getWidth();
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean isOpaque() {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return canvas.isOpaque();
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(RectF rectF, Canvas.EdgeType edgeType) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return canvas.quickReject(rectF, edgeType);
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void restore() {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.restore();
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void restoreToCount(int i5) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.restoreToCount(i5);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void rotate(float f5) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.rotate(f5);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final int save() {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return canvas.save();
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(RectF rectF, Paint paint, int i5) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return canvas.saveLayer(rectF, paint, i5);
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(RectF rectF, int i5, int i6) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return canvas.saveLayerAlpha(rectF, i5, i6);
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void scale(float f5, float f6) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.scale(f5, f6);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void setBitmap(Bitmap bitmap) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.setBitmap(bitmap);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void setDensity(int i5) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.setDensity(i5);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void setDrawFilter(DrawFilter drawFilter) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.setDrawFilter(drawFilter);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void setMatrix(Matrix matrix) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.setMatrix(matrix);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void skew(float f5, float f6) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.skew(f5, f6);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void translate(float f5, float f6) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.translate(f5, f6);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(Rect rect) {
        f fVar = f.f3037a;
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return fVar.d(canvas, rect);
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipPath(Path path) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return canvas.clipPath(path);
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(Rect rect, Region.Op op) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return canvas.clipRect(rect, op);
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawArc(float f5, float f6, float f7, float f8, float f9, float f10, boolean z4, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawArc(f5, f6, f7, f8, f9, f10, z4, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, Rect rect, RectF rectF, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawBitmap(bitmap, rect, rectF, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawColor(long j5) {
        g gVar = g.f3038a;
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            gVar.c(canvas, j5);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawLines(float[] fArr, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawLines(fArr, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawOval(float f5, float f6, float f7, float f8, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawOval(f5, f6, f7, f8, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPatch(NinePatch ninePatch, RectF rectF, Paint paint) {
        j jVar = j.f3040a;
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            jVar.c(canvas, ninePatch, rectF, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture picture, RectF rectF) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawPicture(picture, rectF);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPoints(float[] fArr, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawPoints(fArr, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPosText(String str, float[] fArr, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawPosText(str, fArr, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRect(Rect rect, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawRect(rect, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRoundRect(float f5, float f6, float f7, float f8, float f9, float f10, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawRoundRect(f5, f6, f7, f8, f9, f10, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawText(String str, float f5, float f6, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawText(str, f5, f6, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawTextOnPath(String str, Path path, float f5, float f6, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawTextOnPath(str, path, f5, f6, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(RectF rectF) {
        i iVar = i.f3039a;
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return iVar.c(canvas, rectF);
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(RectF rectF, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return canvas.saveLayer(rectF, paint);
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(RectF rectF, int i5) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return canvas.saveLayerAlpha(rectF, i5);
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(float f5, float f6, float f7, float f8) {
        f fVar = f.f3037a;
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return fVar.b(canvas, f5, f6, f7, f8);
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(RectF rectF) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return canvas.clipRect(rectF);
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, Rect rect, Rect rect2, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawBitmap(bitmap, rect, rect2, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int i5, PorterDuff.Mode mode) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawColor(i5, mode);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture picture, Rect rect) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawPicture(picture, rect);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRect(float f5, float f6, float f7, float f8, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawRect(f5, f6, f7, f8, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawText(String str, int i5, int i6, float f5, float f6, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawText(str, i5, i6, f5, f6, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(Path path, Canvas.EdgeType edgeType) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return canvas.quickReject(path, edgeType);
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(float f5, float f6, float f7, float f8, Paint paint, int i5) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return canvas.saveLayer(f5, f6, f7, f8, paint, i5);
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(float f5, float f6, float f7, float f8, int i5, int i6) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return canvas.saveLayerAlpha(f5, f6, f7, f8, i5, i6);
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(int i5, int i6, int i7, int i8) {
        f fVar = f.f3037a;
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return fVar.c(canvas, i5, i6, i7, i8);
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(Rect rect) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return canvas.clipRect(rect);
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(int[] iArr, int i5, int i6, float f5, float f6, int i7, int i8, boolean z4, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawBitmap(iArr, i5, i6, f5, f6, i7, i8, z4, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int i5, BlendMode blendMode) {
        g gVar = g.f3038a;
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            gVar.b(canvas, i5, blendMode);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawText(CharSequence charSequence, int i5, int i6, float f5, float f6, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawText(charSequence, i5, i6, f5, f6, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(Path path) {
        i iVar = i.f3039a;
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return iVar.b(canvas, path);
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(float f5, float f6, float f7, float f8, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return canvas.saveLayer(f5, f6, f7, f8, paint);
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(float f5, float f6, float f7, float f8, int i5) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return canvas.saveLayerAlpha(f5, f6, f7, f8, i5);
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(float f5, float f6, float f7, float f8, Region.Op op) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return canvas.clipRect(f5, f6, f7, f8, op);
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(int[] iArr, int i5, int i6, int i7, int i8, int i9, int i10, boolean z4, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawBitmap(iArr, i5, i6, i7, i8, i9, i10, z4, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawColor(long j5, BlendMode blendMode) {
        g gVar = g.f3038a;
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            gVar.d(canvas, j5, blendMode);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawDoubleRoundRect(RectF rectF, float[] fArr, RectF rectF2, float[] fArr2, Paint paint) {
        g gVar = g.f3038a;
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            gVar.f(canvas, rectF, fArr, rectF2, fArr2, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(CharSequence charSequence, int i5, int i6, int i7, int i8, float f5, float f6, boolean z4, Paint paint) {
        e eVar = e.f3036a;
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            eVar.a(canvas, charSequence, i5, i6, i7, i8, f5, f6, z4, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(float f5, float f6, float f7, float f8, Canvas.EdgeType edgeType) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return canvas.quickReject(f5, f6, f7, f8, edgeType);
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(float f5, float f6, float f7, float f8) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return canvas.clipRect(f5, f6, f7, f8);
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, Matrix matrix, Paint paint) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            canvas.drawBitmap(bitmap, matrix, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(float f5, float f6, float f7, float f8) {
        i iVar = i.f3039a;
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return iVar.a(canvas, f5, f6, f7, f8);
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(int i5, int i6, int i7, int i8) {
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            return canvas.clipRect(i5, i6, i7, i8);
        }
        C3.l.j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(MeasuredText measuredText, int i5, int i6, int i7, int i8, float f5, float f6, boolean z4, Paint paint) {
        g gVar = g.f3038a;
        Canvas canvas = this.f3081a;
        if (canvas != null) {
            gVar.h(canvas, measuredText, i5, i6, i7, i8, f5, f6, z4, paint);
        } else {
            C3.l.j("nativeCanvas");
            throw null;
        }
    }
}
