package F3;

import android.os.Looper;
import android.view.Choreographer;
import e1.AbstractC0672c;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Random;
import p3.AbstractC1291E;
import z0.V;

/* loaded from: classes.dex */
public final class b extends ThreadLocal {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2495a;

    public /* synthetic */ b(int i5) {
        this.f2495a = i5;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f2495a) {
            case 0:
                return new Random();
            case 1:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                simpleDateFormat.setLenient(false);
                simpleDateFormat.setTimeZone(f4.b.f9560e);
                return simpleDateFormat;
            default:
                Choreographer choreographer = Choreographer.getInstance();
                Looper myLooper = Looper.myLooper();
                if (myLooper == null) {
                    throw new IllegalStateException("no Looper on this thread".toString());
                }
                V v4 = new V(choreographer, AbstractC1291E.l(myLooper));
                return AbstractC0672c.x(v4, v4.f17464y);
        }
    }
}
