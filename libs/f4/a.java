package f4;

import C3.l;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f9554a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f9555b;

    public /* synthetic */ a(String str, boolean z4) {
        this.f9554a = str;
        this.f9555b = z4;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String str = this.f9554a;
        l.f(str, "$name");
        Thread thread = new Thread(runnable, str);
        thread.setDaemon(this.f9555b);
        return thread;
    }
}
