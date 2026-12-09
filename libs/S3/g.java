package S3;

import N3.A;
import N3.AbstractC0413s;
import N3.C0403h;
import N3.D;
import N3.H;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public final class g extends AbstractC0413s implements D {

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f7149v = AtomicIntegerFieldUpdater.newUpdater(g.class, "runningWorkers$volatile");

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ D f7150p;

    /* renamed from: q, reason: collision with root package name */
    public final AbstractC0413s f7151q;

    /* renamed from: r, reason: collision with root package name */
    public final int f7152r;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* renamed from: s, reason: collision with root package name */
    public final String f7153s;

    /* renamed from: t, reason: collision with root package name */
    public final j f7154t;

    /* renamed from: u, reason: collision with root package name */
    public final Object f7155u;

    /* JADX WARN: Multi-variable type inference failed */
    public g(AbstractC0413s abstractC0413s, int i5, String str) {
        D d5 = abstractC0413s instanceof D ? (D) abstractC0413s : null;
        this.f7150p = d5 == null ? A.f6017a : d5;
        this.f7151q = abstractC0413s;
        this.f7152r = i5;
        this.f7153s = str;
        this.f7154t = new j();
        this.f7155u = new Object();
    }

    @Override // N3.D
    public final H F(long j5, Runnable runnable, InterfaceC1493i interfaceC1493i) {
        return this.f7150p.F(j5, runnable, interfaceC1493i);
    }

    @Override // N3.AbstractC0413s
    public final void S(InterfaceC1493i interfaceC1493i, Runnable runnable) {
        Runnable W4;
        this.f7154t.a(runnable);
        if (f7149v.get(this) >= this.f7152r || !X() || (W4 = W()) == null) {
            return;
        }
        this.f7151q.S(this, new g3.r(3, (Object) this, (Object) W4, false));
    }

    @Override // N3.AbstractC0413s
    public final void T(InterfaceC1493i interfaceC1493i, Runnable runnable) {
        Runnable W4;
        this.f7154t.a(runnable);
        if (f7149v.get(this) >= this.f7152r || !X() || (W4 = W()) == null) {
            return;
        }
        this.f7151q.T(this, new g3.r(3, (Object) this, (Object) W4, false));
    }

    @Override // N3.AbstractC0413s
    public final AbstractC0413s V(int i5, String str) {
        a.c(1);
        return 1 >= this.f7152r ? str != null ? new n(this, str) : this : super.V(1, str);
    }

    public final Runnable W() {
        while (true) {
            Runnable runnable = (Runnable) this.f7154t.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f7155u) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f7149v;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f7154t.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    public final boolean X() {
        synchronized (this.f7155u) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f7149v;
            if (atomicIntegerFieldUpdater.get(this) >= this.f7152r) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // N3.D
    public final void o(long j5, C0403h c0403h) {
        this.f7150p.o(j5, c0403h);
    }

    @Override // N3.AbstractC0413s
    public final String toString() {
        String str = this.f7153s;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f7151q);
        sb.append(".limitedParallelism(");
        return B1.s.j(sb, this.f7152r, ')');
    }
}
