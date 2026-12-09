package O1;

import D1.C0128m;
import F1.C0167v;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;

/* loaded from: classes.dex */
public final class k implements Handler.Callback {

    /* renamed from: n, reason: collision with root package name */
    public final Handler f6233n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ l f6234o;

    public k(l lVar, I1.k kVar) {
        this.f6234o = lVar;
        Handler l5 = x1.y.l(this);
        this.f6233n = l5;
        kVar.p(this, l5);
    }

    public final void a(long j5) {
        Surface surface;
        l lVar = this.f6234o;
        if (this != lVar.f6267w1 || lVar.f3207Y == null) {
            return;
        }
        if (j5 == Long.MAX_VALUE) {
            lVar.f3189L0 = true;
            return;
        }
        try {
            lVar.y0(j5);
            lVar.E0(lVar.f6262r1);
            lVar.f3193N0.f1558e++;
            p pVar = lVar.f6242X0;
            boolean z4 = pVar.f6285e != 3;
            pVar.f6285e = 3;
            pVar.f6292l.getClass();
            pVar.f6287g = x1.y.F(SystemClock.elapsedRealtime());
            if (z4 && (surface = lVar.f6250f1) != null) {
                C0167v c0167v = lVar.f6240U0;
                Handler handler = c0167v.f2475a;
                if (handler != null) {
                    handler.post(new w(c0167v, surface, SystemClock.elapsedRealtime()));
                }
                lVar.f6253i1 = true;
            }
            lVar.g0(j5);
        } catch (C0128m e5) {
            lVar.f3191M0 = e5;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i5 = message.arg1;
        int i6 = message.arg2;
        int i7 = x1.y.f16720a;
        a(((i5 & 4294967295L) << 32) | (4294967295L & i6));
        return true;
    }
}
