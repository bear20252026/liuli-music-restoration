package E;

import C.C0081j0;
import D1.RunnableC0117b;
import G.P;
import android.os.CancellationSignal;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import z0.O0;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f1819a = new Object();

    public final void a(C0081j0 c0081j0, P p4, HandwritingGesture handwritingGesture, O0 o02, Executor executor, IntConsumer intConsumer, B3.c cVar) {
        int i5 = c0081j0 != null ? t.f1831a.i(c0081j0, handwritingGesture, p4, o02, cVar) : 3;
        if (intConsumer == null) {
            return;
        }
        if (executor != null) {
            executor.execute(new RunnableC0117b(i5, 1, intConsumer));
        } else {
            intConsumer.accept(i5);
        }
    }

    public final boolean b(C0081j0 c0081j0, P p4, PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        if (c0081j0 != null) {
            return t.f1831a.A(c0081j0, previewableHandwritingGesture, p4, cancellationSignal);
        }
        return false;
    }
}
