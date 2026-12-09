package O3;

import B1.s;
import C3.l;
import N3.AbstractC0413s;
import N3.C0403h;
import N3.C0414t;
import N3.D;
import N3.G;
import N3.H;
import N3.Y;
import N3.j0;
import S3.m;
import S3.n;
import android.os.Handler;
import android.os.Looper;
import g3.r;
import java.util.concurrent.CancellationException;
import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public final class e extends AbstractC0413s implements D {

    /* renamed from: p, reason: collision with root package name */
    public final Handler f6354p;

    /* renamed from: q, reason: collision with root package name */
    public final String f6355q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f6356r;

    /* renamed from: s, reason: collision with root package name */
    public final e f6357s;

    public e(Handler handler, String str, boolean z4) {
        this.f6354p = handler;
        this.f6355q = str;
        this.f6356r = z4;
        this.f6357s = z4 ? this : new e(handler, str, true);
    }

    @Override // N3.D
    public final H F(long j5, final Runnable runnable, InterfaceC1493i interfaceC1493i) {
        if (j5 > 4611686018427387903L) {
            j5 = 4611686018427387903L;
        }
        if (this.f6354p.postDelayed(runnable, j5)) {
            return new H() { // from class: O3.c
                @Override // N3.H
                public final void a() {
                    e.this.f6354p.removeCallbacks(runnable);
                }
            };
        }
        W(interfaceC1493i, runnable);
        return j0.f6078n;
    }

    @Override // N3.AbstractC0413s
    public final void S(InterfaceC1493i interfaceC1493i, Runnable runnable) {
        if (this.f6354p.post(runnable)) {
            return;
        }
        W(interfaceC1493i, runnable);
    }

    @Override // N3.AbstractC0413s
    public final boolean U(InterfaceC1493i interfaceC1493i) {
        return (this.f6356r && l.a(Looper.myLooper(), this.f6354p.getLooper())) ? false : true;
    }

    @Override // N3.AbstractC0413s
    public AbstractC0413s V(int i5, String str) {
        S3.a.c(1);
        return str != null ? new n(this, str) : this;
    }

    public final void W(InterfaceC1493i interfaceC1493i, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        Y y2 = (Y) interfaceC1493i.i(C0414t.f6098o);
        if (y2 != null) {
            y2.c(cancellationException);
        }
        U3.e eVar = G.f6020a;
        U3.d.f7299p.S(interfaceC1493i, runnable);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (eVar.f6354p == this.f6354p && eVar.f6356r == this.f6356r) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f6354p) ^ (this.f6356r ? 1231 : 1237);
    }

    @Override // N3.D
    public final void o(long j5, C0403h c0403h) {
        r rVar = new r(c0403h, 2, this);
        if (j5 > 4611686018427387903L) {
            j5 = 4611686018427387903L;
        }
        if (this.f6354p.postDelayed(rVar, j5)) {
            c0403h.w(new d(this, 0, rVar));
        } else {
            W(c0403h.f6073r, rVar);
        }
    }

    @Override // N3.AbstractC0413s
    public final String toString() {
        e eVar;
        String str;
        U3.e eVar2 = G.f6020a;
        e eVar3 = m.f7169a;
        if (this == eVar3) {
            str = "Dispatchers.Main";
        } else {
            try {
                eVar = eVar3.f6357s;
            } catch (UnsupportedOperationException unused) {
                eVar = null;
            }
            str = this == eVar ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String str2 = this.f6355q;
        if (str2 == null) {
            str2 = this.f6354p.toString();
        }
        return this.f6356r ? s.h(str2, ".immediate") : str2;
    }

    public e(Handler handler) {
        this(handler, null, false);
    }
}
