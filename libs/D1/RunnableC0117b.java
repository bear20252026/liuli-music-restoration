package D1;

import f1.AbstractC0703a;
import java.util.function.IntConsumer;
import u1.C1518e;

/* renamed from: D1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0117b implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f1504n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f1505o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f1506p;

    public /* synthetic */ RunnableC0117b(int i5, int i6, Object obj) {
        this.f1504n = i6;
        this.f1506p = obj;
        this.f1505o = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1504n) {
            case 0:
                C0119d c0119d = ((C0118c) this.f1506p).f1512b;
                c0119d.getClass();
                int i5 = this.f1505o;
                if (i5 == -3 || i5 == -2) {
                    if (i5 != -2) {
                        C1518e c1518e = c0119d.f1531d;
                        if (!(c1518e != null && c1518e.f15180a == 1)) {
                            c0119d.c(4);
                            return;
                        }
                    }
                    J j5 = c0119d.f1530c;
                    if (j5 != null) {
                        M m2 = j5.f1342a;
                        m2.u1(0, 1, m2.D());
                    }
                    c0119d.c(3);
                    return;
                }
                if (i5 == -1) {
                    J j6 = c0119d.f1530c;
                    if (j6 != null) {
                        M m5 = j6.f1342a;
                        m5.u1(-1, 2, m5.D());
                    }
                    c0119d.a();
                    c0119d.c(1);
                    return;
                }
                if (i5 != 1) {
                    AbstractC0703a.q("Unknown focus change type: ", i5, "AudioFocusManager");
                    return;
                }
                c0119d.c(2);
                J j7 = c0119d.f1530c;
                if (j7 != null) {
                    M m6 = j7.f1342a;
                    m6.u1(1, 1, m6.D());
                    return;
                }
                return;
            case 1:
                ((IntConsumer) this.f1506p).accept(this.f1505o);
                return;
            default:
                ((z2.V) this.f1506p).f17921j.remove(Integer.valueOf(this.f1505o));
                return;
        }
    }
}
