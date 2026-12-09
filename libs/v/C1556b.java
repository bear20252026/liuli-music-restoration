package v;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.WeakHashMap;

/* renamed from: v.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1556b implements InterfaceC1560f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15650a;

    public /* synthetic */ C1556b(int i5) {
        this.f15650a = i5;
    }

    public static final C1555a c(int i5, String str) {
        WeakHashMap weakHashMap = Y.f15622v;
        return new C1555a(i5, str);
    }

    public static final W d(int i5, String str) {
        WeakHashMap weakHashMap = Y.f15622v;
        return new W(new C1553E(0, 0, 0, 0), str);
    }

    public static Y e(C0372q c0372q) {
        Y y2;
        View view = (View) c0372q.l(AndroidCompositionLocals_androidKt.f8494f);
        WeakHashMap weakHashMap = Y.f15622v;
        synchronized (weakHashMap) {
            try {
                Object obj = weakHashMap.get(view);
                if (obj == null) {
                    obj = new Y(view);
                    weakHashMap.put(view, obj);
                }
                y2 = (Y) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        boolean i5 = c0372q.i(y2) | c0372q.i(view);
        Object N4 = c0372q.N();
        if (i5 || N4 == C0364m.f5651a) {
            N4 = new q.r(y2, 9, view);
            c0372q.h0(N4);
        }
        C0346d.c(y2, (B3.c) N4, c0372q);
        return y2;
    }

    @Override // v.InterfaceC1560f
    public void b(T0.b bVar, int i5, int[] iArr, T0.k kVar, int[] iArr2) {
        switch (this.f15650a) {
            case 0:
                AbstractC1564j.b(iArr, iArr2, false);
                return;
            case 1:
                AbstractC1564j.c(i5, iArr, iArr2, false);
                return;
            case 2:
                if (kVar == T0.k.f7205n) {
                    AbstractC1564j.c(i5, iArr, iArr2, false);
                    return;
                } else {
                    AbstractC1564j.b(iArr, iArr2, true);
                    return;
                }
            default:
                if (kVar == T0.k.f7205n) {
                    AbstractC1564j.b(iArr, iArr2, false);
                    return;
                } else {
                    AbstractC1564j.c(i5, iArr, iArr2, true);
                    return;
                }
        }
    }

    public String toString() {
        switch (this.f15650a) {
            case 0:
                return "AbsoluteArrangement#Left";
            case 1:
                return "AbsoluteArrangement#Right";
            case 2:
                return "Arrangement#End";
            case 3:
                return "Arrangement#Start";
            default:
                return super.toString();
        }
    }
}
