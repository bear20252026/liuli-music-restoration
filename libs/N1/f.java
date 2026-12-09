package N1;

import android.os.SystemClock;

/* loaded from: classes.dex */
public final /* synthetic */ class f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f5923a;

    public final void a(int i5) {
        g gVar = this.f5923a;
        synchronized (gVar) {
            int i6 = gVar.f5943m;
            if (i6 == 0 || gVar.f5934d) {
                if (i6 == i5) {
                    return;
                }
                gVar.f5943m = i5;
                if (i5 != 1 && i5 != 0 && i5 != 8) {
                    gVar.f5941k = gVar.c(i5);
                    gVar.f5933c.getClass();
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    gVar.d(gVar.f5936f > 0 ? (int) (elapsedRealtime - gVar.f5937g) : 0, gVar.f5938h, gVar.f5941k);
                    gVar.f5937g = elapsedRealtime;
                    gVar.f5938h = 0L;
                    gVar.f5940j = 0L;
                    gVar.f5939i = 0L;
                    p pVar = gVar.f5935e;
                    pVar.f5966b.clear();
                    pVar.f5968d = -1;
                    pVar.f5969e = 0;
                    pVar.f5970f = 0;
                }
            }
        }
    }
}
