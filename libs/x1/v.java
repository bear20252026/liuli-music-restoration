package x1;

import android.os.Handler;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class v implements i {

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayList f16714b = new ArrayList(50);

    /* renamed from: a, reason: collision with root package name */
    public final Handler f16715a;

    public v(Handler handler) {
        this.f16715a = handler;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static u b() {
        u obj;
        ArrayList arrayList = f16714b;
        synchronized (arrayList) {
            try {
                obj = arrayList.isEmpty() ? new Object() : (u) arrayList.remove(arrayList.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public final u a(int i5, Object obj) {
        u b5 = b();
        b5.f16713a = this.f16715a.obtainMessage(i5, obj);
        return b5;
    }

    public final boolean c(Runnable runnable) {
        return this.f16715a.post(runnable);
    }

    public final void d(int i5) {
        c.d(i5 != 0);
        this.f16715a.removeMessages(i5);
    }

    public final boolean e(int i5) {
        return this.f16715a.sendEmptyMessage(i5);
    }
}
