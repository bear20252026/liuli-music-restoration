package E0;

import B2.b0;
import E.r;
import F0.m;
import N3.AbstractC0419y;
import N3.i0;
import N3.m0;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import g0.L;
import java.util.function.Consumer;

/* loaded from: classes.dex */
public final class f implements ScrollCaptureCallback {

    /* renamed from: a, reason: collision with root package name */
    public final m f1885a;

    /* renamed from: b, reason: collision with root package name */
    public final T0.i f1886b;

    /* renamed from: c, reason: collision with root package name */
    public final k f1887c;

    /* renamed from: d, reason: collision with root package name */
    public final S3.c f1888d;

    /* renamed from: e, reason: collision with root package name */
    public final i f1889e;

    public f(m mVar, T0.i iVar, S3.c cVar, k kVar) {
        this.f1885a = mVar;
        this.f1886b = iVar;
        this.f1887c = kVar;
        this.f1888d = new S3.c(cVar.f7141n.g(g.f1890n));
        this.f1889e = new i(iVar.f7203d - iVar.f7201b, new e(this, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(E0.f r11, android.view.ScrollCaptureSession r12, T0.i r13, s3.InterfaceC1488d r14) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: E0.f.a(E0.f, android.view.ScrollCaptureSession, T0.i, s3.d):java.lang.Object");
    }

    public final void onScrollCaptureEnd(Runnable runnable) {
        AbstractC0419y.s(this.f1888d, i0.f6075o, null, new a(this, runnable, null), 2);
    }

    public final void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        m0 s5 = AbstractC0419y.s(this.f1888d, null, null, new b(this, scrollCaptureSession, rect, consumer, null), 3);
        s5.B(new b0(6, cancellationSignal));
        cancellationSignal.setOnCancelListener(new r(1, s5));
    }

    public final void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.accept(L.C(this.f1886b));
    }

    public final void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.f1889e.f1896b = 0.0f;
        k kVar = this.f1887c;
        kVar.f1898a.setValue(Boolean.TRUE);
        runnable.run();
    }
}
