package g3;

import android.os.Trace;
import e1.AbstractC0674e;
import m1.C1049j;

/* loaded from: classes.dex */
public final class v implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f9784n;

    public /* synthetic */ v(int i5) {
        this.f9784n = i5;
    }

    private final void a() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9784n) {
            case 0:
                return;
            default:
                try {
                    int i5 = AbstractC0674e.f9244a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (C1049j.c()) {
                        C1049j.a().d();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i6 = AbstractC0674e.f9244a;
                    Trace.endSection();
                    throw th;
                }
        }
    }
}
