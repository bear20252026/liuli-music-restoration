package b1;

import android.graphics.Matrix;
import android.view.View;
import g0.E;
import g0.L;
import java.util.ArrayList;
import z0.AbstractC1798K;
import z0.InterfaceC1807a0;

/* renamed from: b1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0537e implements InterfaceC1807a0 {

    /* renamed from: a, reason: collision with root package name */
    public final float[] f8643a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f8644b;

    public C0537e(ArrayList arrayList, ArrayList arrayList2) {
        int size = arrayList.size();
        this.f8644b = new int[size];
        this.f8643a = new float[size];
        for (int i5 = 0; i5 < size; i5++) {
            this.f8644b[i5] = ((Integer) arrayList.get(i5)).intValue();
            this.f8643a[i5] = ((Float) arrayList2.get(i5)).floatValue();
        }
    }

    @Override // z0.InterfaceC1807a0
    public void a(View view, float[] fArr) {
        E.d(fArr);
        b(view, fArr);
    }

    public void b(View view, float[] fArr) {
        Object parent = view.getParent();
        boolean z4 = parent instanceof View;
        float[] fArr2 = this.f8643a;
        if (z4) {
            b((View) parent, fArr);
            E.d(fArr2);
            E.h(-view.getScrollX(), -view.getScrollY(), 0.0f, fArr2);
            AbstractC1798K.v(fArr, fArr2);
            float left = view.getLeft();
            float top = view.getTop();
            E.d(fArr2);
            E.h(left, top, 0.0f, fArr2);
            AbstractC1798K.v(fArr, fArr2);
        } else {
            int[] iArr = this.f8644b;
            view.getLocationInWindow(iArr);
            E.d(fArr2);
            E.h(-view.getScrollX(), -view.getScrollY(), 0.0f, fArr2);
            AbstractC1798K.v(fArr, fArr2);
            float f5 = iArr[0];
            float f6 = iArr[1];
            E.d(fArr2);
            E.h(f5, f6, 0.0f, fArr2);
            AbstractC1798K.v(fArr, fArr2);
        }
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        L.A(matrix, fArr2);
        AbstractC1798K.v(fArr, fArr2);
    }

    public C0537e(int i5, int i6) {
        this.f8644b = new int[]{i5, i6};
        this.f8643a = new float[]{0.0f, 1.0f};
    }

    public C0537e(int i5, int i6, int i7) {
        this.f8644b = new int[]{i5, i6, i7};
        this.f8643a = new float[]{0.0f, 0.5f, 1.0f};
    }

    public C0537e(float[] fArr) {
        this.f8643a = fArr;
        this.f8644b = new int[2];
    }
}
