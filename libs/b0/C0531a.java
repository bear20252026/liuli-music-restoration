package b0;

import D1.A;
import F0.m;
import F0.p;
import F1.AbstractC0147a;
import H0.C0205f;
import android.os.Build;
import android.os.Looper;
import android.util.LongSparseArray;
import android.view.translation.TranslationRequestValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import java.util.List;
import java.util.function.Consumer;
import m4.l;
import z0.J0;

/* renamed from: b0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0531a {

    /* renamed from: a, reason: collision with root package name */
    public static final C0531a f8609a = new Object();

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0017, code lost:
    
        r0 = r0.getValue("android:text");
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
    
        r0 = r0.getText();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(b0.c r6, android.util.LongSparseArray r7) {
        /*
            r0 = 0
        L1:
            int r1 = r7.size()
            if (r0 >= r1) goto L59
            int r1 = r0 + 1
            long r2 = r7.keyAt(r0)
            java.lang.Object r0 = r7.get(r2)
            android.view.translation.ViewTranslationResponse r0 = F1.AbstractC0147a.n(r0)
            if (r0 == 0) goto L57
            android.view.translation.TranslationResponseValue r0 = F1.AbstractC0147a.k(r0)
            if (r0 == 0) goto L57
            java.lang.CharSequence r0 = F1.AbstractC0147a.o(r0)
            if (r0 == 0) goto L57
            m.p r4 = r6.d()
            int r2 = (int) r2
            java.lang.Object r2 = r4.f(r2)
            z0.J0 r2 = (z0.J0) r2
            if (r2 == 0) goto L57
            F0.m r2 = r2.f17378a
            if (r2 == 0) goto L57
            F0.t r3 = F0.h.f2136j
            F0.i r2 = r2.f2163d
            java.lang.Object r2 = m4.l.x(r2, r3)
            F0.a r2 = (F0.a) r2
            if (r2 == 0) goto L57
            o3.e r2 = r2.f2112b
            B3.c r2 = (B3.c) r2
            if (r2 == 0) goto L57
            H0.f r3 = new H0.f
            java.lang.String r0 = r0.toString()
            r4 = 6
            r5 = 0
            r3.<init>(r0, r5, r4)
            java.lang.Object r0 = r2.invoke(r3)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
        L57:
            r0 = r1
            goto L1
        L59:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b0.C0531a.a(b0.c, android.util.LongSparseArray):void");
    }

    public final void b(c cVar, long[] jArr, int[] iArr, Consumer<ViewTranslationRequest> consumer) {
        m mVar;
        String r5;
        TranslationRequestValue forText;
        ViewTranslationRequest build;
        for (long j5 : jArr) {
            J0 j02 = (J0) cVar.d().f((int) j5);
            if (j02 != null && (mVar = j02.f17378a) != null) {
                AbstractC0147a.q();
                ViewTranslationRequest.Builder l5 = AbstractC0147a.l(cVar.f8619n.getAutofillId(), mVar.f2166g);
                List list = (List) l.x(mVar.f2163d, p.f2209u);
                if (list != null && (r5 = q0.c.r("\n", list)) != null) {
                    forText = TranslationRequestValue.forText(new C0205f(r5, null, 6));
                    l5.setValue("android:text", forText);
                    build = l5.build();
                    consumer.accept(build);
                }
            }
        }
    }

    public final void c(c cVar, LongSparseArray<ViewTranslationResponse> longSparseArray) {
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (C3.l.a(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            a(cVar, longSparseArray);
        } else {
            cVar.f8619n.post(new A(cVar, 10, longSparseArray));
        }
    }
}
