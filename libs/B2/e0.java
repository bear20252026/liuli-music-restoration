package B2;

/* loaded from: classes.dex */
public final class e0 implements Z2.h {

    /* renamed from: a, reason: collision with root package name */
    public boolean f579a;

    public /* synthetic */ e0(boolean z4) {
        this.f579a = z4;
    }

    @Override // Z2.h
    public boolean a() {
        return this.f579a;
    }

    @Override // Z2.h
    public boolean b(W2.g gVar) {
        return this.f579a;
    }

    public synchronized void c() {
        while (!this.f579a) {
            wait();
        }
    }

    public synchronized void d() {
        this.f579a = false;
    }

    public synchronized boolean e() {
        if (this.f579a) {
            return false;
        }
        this.f579a = true;
        notifyAll();
        return true;
    }
}
