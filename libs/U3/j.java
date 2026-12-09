package U3;

import B1.s;
import N3.AbstractC0419y;

/* loaded from: classes.dex */
public final class j extends i {

    /* renamed from: p, reason: collision with root package name */
    public final Runnable f7306p;

    public j(Runnable runnable, long j5, boolean z4) {
        super(j5, z4);
        this.f7306p = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7306p.run();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f7306p;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(AbstractC0419y.k(runnable));
        sb.append(", ");
        sb.append(this.f7304n);
        sb.append(", ");
        return s.k(sb, this.f7305o ? "Blocking" : "Non-blocking", ']');
    }
}
