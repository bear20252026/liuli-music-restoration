package m1;

import java.util.concurrent.ThreadFactory;

/* renamed from: m1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class ThreadFactoryC1040a implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11832a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f11833b;

    public /* synthetic */ ThreadFactoryC1040a(String str, int i5) {
        this.f11832a = i5;
        this.f11833b = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f11832a) {
            case 0:
                Thread thread = new Thread(runnable, this.f11833b);
                thread.setPriority(10);
                return thread;
            default:
                return new Thread(runnable, this.f11833b);
        }
    }
}
