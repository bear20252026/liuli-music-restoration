package m1;

import java.util.concurrent.ThreadPoolExecutor;

/* renamed from: m1.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1051l extends e4.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e4.l f11855a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f11856b;

    public C1051l(e4.l lVar, ThreadPoolExecutor threadPoolExecutor) {
        this.f11855a = lVar;
        this.f11856b = threadPoolExecutor;
    }

    @Override // e4.l
    public final void H(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f11856b;
        try {
            this.f11855a.H(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // e4.l
    public final void I(D2.a aVar) {
        ThreadPoolExecutor threadPoolExecutor = this.f11856b;
        try {
            this.f11855a.I(aVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
