package z0;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewParent;

/* renamed from: z0.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1809b0 implements InterfaceC1807a0 {

    /* renamed from: a, reason: collision with root package name */
    public final Matrix f17488a = new Matrix();

    /* renamed from: b, reason: collision with root package name */
    public final int[] f17489b = new int[2];

    @Override // z0.InterfaceC1807a0
    public void a(View view, float[] fArr) {
        Matrix matrix = this.f17488a;
        matrix.reset();
        view.transformMatrixToGlobal(matrix);
        ViewParent parent = view.getParent();
        while (parent instanceof View) {
            view = parent;
            parent = view.getParent();
        }
        int[] iArr = this.f17489b;
        view.getLocationOnScreen(iArr);
        int i5 = iArr[0];
        int i6 = iArr[1];
        view.getLocationInWindow(iArr);
        matrix.postTranslate(iArr[0] - i5, iArr[1] - i6);
        g0.L.A(matrix, fArr);
    }
}
