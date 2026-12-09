package z0;

import android.view.View;
import android.view.translation.ViewTranslationCallback;
import m.C1011p;

/* renamed from: z0.G, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewTranslationCallbackC1794G implements ViewTranslationCallback {

    /* renamed from: a, reason: collision with root package name */
    public static final ViewTranslationCallbackC1794G f17365a = new Object();

    public final boolean onClearTranslation(View view) {
        B3.a aVar;
        C3.l.d(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        b0.c contentCaptureManager$ui_release = ((C1842s) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.f8625t = 1;
        C1011p d5 = contentCaptureManager$ui_release.d();
        Object[] objArr = d5.f11590c;
        long[] jArr = d5.f11588a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i5 = 0;
            while (true) {
                long j5 = jArr[i5];
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                    for (int i7 = 0; i7 < i6; i7++) {
                        if ((255 & j5) < 128) {
                            F0.i iVar = ((J0) objArr[(i5 << 3) + i7]).f17378a.f2163d;
                            if (m4.l.x(iVar, F0.p.f2211w) != null) {
                                Object obj = iVar.f2153n.get(F0.h.f2138l);
                                if (obj == null) {
                                    obj = null;
                                }
                                F0.a aVar2 = (F0.a) obj;
                                if (aVar2 != null && (aVar = (B3.a) aVar2.f2112b) != null) {
                                }
                            }
                        }
                        j5 >>= 8;
                    }
                    if (i6 != 8) {
                        break;
                    }
                }
                if (i5 == length) {
                    break;
                }
                i5++;
            }
        }
        return true;
    }

    public final boolean onHideTranslation(View view) {
        B3.c cVar;
        C3.l.d(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        b0.c contentCaptureManager$ui_release = ((C1842s) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.f8625t = 1;
        C1011p d5 = contentCaptureManager$ui_release.d();
        Object[] objArr = d5.f11590c;
        long[] jArr = d5.f11588a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i5 = 0;
            while (true) {
                long j5 = jArr[i5];
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                    for (int i7 = 0; i7 < i6; i7++) {
                        if ((255 & j5) < 128) {
                            F0.i iVar = ((J0) objArr[(i5 << 3) + i7]).f17378a.f2163d;
                            if (C3.l.a(m4.l.x(iVar, F0.p.f2211w), Boolean.TRUE)) {
                                Object obj = iVar.f2153n.get(F0.h.f2137k);
                                if (obj == null) {
                                    obj = null;
                                }
                                F0.a aVar = (F0.a) obj;
                                if (aVar != null && (cVar = (B3.c) aVar.f2112b) != null) {
                                }
                            }
                        }
                        j5 >>= 8;
                    }
                    if (i6 != 8) {
                        break;
                    }
                }
                if (i5 == length) {
                    break;
                }
                i5++;
            }
        }
        return true;
    }

    public final boolean onShowTranslation(View view) {
        B3.c cVar;
        C3.l.d(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        b0.c contentCaptureManager$ui_release = ((C1842s) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.f8625t = 2;
        C1011p d5 = contentCaptureManager$ui_release.d();
        Object[] objArr = d5.f11590c;
        long[] jArr = d5.f11588a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i5 = 0;
        while (true) {
            long j5 = jArr[i5];
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i6 = 8 - ((~(i5 - length)) >>> 31);
                for (int i7 = 0; i7 < i6; i7++) {
                    if ((255 & j5) < 128) {
                        F0.i iVar = ((J0) objArr[(i5 << 3) + i7]).f17378a.f2163d;
                        if (C3.l.a(m4.l.x(iVar, F0.p.f2211w), Boolean.FALSE)) {
                            Object obj = iVar.f2153n.get(F0.h.f2137k);
                            if (obj == null) {
                                obj = null;
                            }
                            F0.a aVar = (F0.a) obj;
                            if (aVar != null && (cVar = (B3.c) aVar.f2112b) != null) {
                            }
                        }
                    }
                    j5 >>= 8;
                }
                if (i6 != 8) {
                    return true;
                }
            }
            if (i5 == length) {
                return true;
            }
            i5++;
        }
    }
}
