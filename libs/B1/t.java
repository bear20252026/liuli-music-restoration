package B1;

import android.os.ConditionVariable;

/* loaded from: classes.dex */
public final class t extends Thread {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ ConditionVariable f417n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ u f418o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar, ConditionVariable conditionVariable) {
        super("ExoPlayer:SimpleCacheInit");
        this.f418o = uVar;
        this.f417n = conditionVariable;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        synchronized (this.f418o) {
            this.f417n.open();
            u.a(this.f418o);
            this.f418o.f421b.getClass();
        }
    }
}
