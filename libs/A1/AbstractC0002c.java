package A1;

import android.os.SystemClock;
import c3.f0;
import java.util.ArrayList;

/* renamed from: A1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0002c implements InterfaceC0007h {

    /* renamed from: n, reason: collision with root package name */
    public final boolean f44n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f45o = new ArrayList(1);

    /* renamed from: p, reason: collision with root package name */
    public int f46p;

    /* renamed from: q, reason: collision with root package name */
    public o f47q;

    public AbstractC0002c(boolean z4) {
        this.f44n = z4;
    }

    @Override // A1.InterfaceC0007h
    public final void c(J j5) {
        j5.getClass();
        ArrayList arrayList = this.f45o;
        if (arrayList.contains(j5)) {
            return;
        }
        arrayList.add(j5);
        this.f46p++;
    }

    public final void k(int i5) {
        o oVar = this.f47q;
        int i6 = x1.y.f16720a;
        for (int i7 = 0; i7 < this.f46p; i7++) {
            J j5 = (J) this.f45o.get(i7);
            boolean z4 = this.f44n;
            N1.g gVar = (N1.g) j5;
            synchronized (gVar) {
                f0 f0Var = N1.g.f5924n;
                if (z4 && (oVar.f91i & 8) != 8) {
                    gVar.f5938h += i5;
                }
            }
        }
    }

    public final void p() {
        o oVar = this.f47q;
        int i5 = x1.y.f16720a;
        for (int i6 = 0; i6 < this.f46p; i6++) {
            J j5 = (J) this.f45o.get(i6);
            boolean z4 = this.f44n;
            N1.g gVar = (N1.g) j5;
            synchronized (gVar) {
                try {
                    f0 f0Var = N1.g.f5924n;
                    if (z4 && (oVar.f91i & 8) != 8) {
                        x1.c.i(gVar.f5936f > 0);
                        gVar.f5933c.getClass();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        int i7 = (int) (elapsedRealtime - gVar.f5937g);
                        gVar.f5939i += i7;
                        long j6 = gVar.f5940j;
                        long j7 = gVar.f5938h;
                        gVar.f5940j = j6 + j7;
                        if (i7 > 0) {
                            gVar.f5935e.a((((float) j7) * 8000.0f) / i7, (int) Math.sqrt(j7));
                            if (gVar.f5939i < 2000) {
                                if (gVar.f5940j >= 524288) {
                                }
                                gVar.d(i7, gVar.f5938h, gVar.f5941k);
                                gVar.f5937g = elapsedRealtime;
                                gVar.f5938h = 0L;
                            }
                            gVar.f5941k = gVar.f5935e.b();
                            gVar.d(i7, gVar.f5938h, gVar.f5941k);
                            gVar.f5937g = elapsedRealtime;
                            gVar.f5938h = 0L;
                        }
                        gVar.f5936f--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f47q = null;
    }

    public final void q() {
        for (int i5 = 0; i5 < this.f46p; i5++) {
            ((J) this.f45o.get(i5)).getClass();
        }
    }

    public final void r(o oVar) {
        this.f47q = oVar;
        for (int i5 = 0; i5 < this.f46p; i5++) {
            J j5 = (J) this.f45o.get(i5);
            boolean z4 = this.f44n;
            N1.g gVar = (N1.g) j5;
            synchronized (gVar) {
                try {
                    f0 f0Var = N1.g.f5924n;
                    if (z4 && (oVar.f91i & 8) != 8) {
                        if (gVar.f5936f == 0) {
                            gVar.f5933c.getClass();
                            gVar.f5937g = SystemClock.elapsedRealtime();
                        }
                        gVar.f5936f++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
