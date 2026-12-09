package z2;

import A2.InterfaceC0015d;
import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Handler;
import android.os.RemoteException;
import android.text.TextUtils;
import c3.AbstractC0586O;
import e4.AbstractC0691c;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import u1.C1518e;
import u1.C1524k;

/* loaded from: classes.dex */
public final class J0 implements g3.q, InterfaceC1910r0 {

    /* renamed from: n, reason: collision with root package name */
    public u1.J f17840n;

    /* renamed from: o, reason: collision with root package name */
    public String f17841o;

    /* renamed from: p, reason: collision with root package name */
    public Uri f17842p;

    /* renamed from: q, reason: collision with root package name */
    public long f17843q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f17844r;

    public J0(L0 l02) {
        this.f17844r = l02;
        this.f17840n = u1.J.f15004J;
        this.f17841o = "";
        this.f17843q = -9223372036854775807L;
    }

    public void A(u1.g0 g0Var) {
        L0 l02 = (L0) this.f17844r;
        r1 r1Var = l02.f17852g.f17759s;
        if (!(r1Var.f18229e.a(17) && r1Var.z().a(17)) || g0Var.q()) {
            L0.F(l02.f17856k, null);
            return;
        }
        AbstractC0586O abstractC0586O = AbstractC1913t.f18238a;
        ArrayList arrayList = new ArrayList();
        u1.f0 f0Var = new u1.f0();
        for (int i5 = 0; i5 < g0Var.p(); i5++) {
            arrayList.add(g0Var.n(i5, f0Var, 0L).f15208c);
        }
        ArrayList arrayList2 = new ArrayList();
        F1.H h5 = new F1.H(this, new AtomicInteger(0), arrayList, arrayList2, g0Var, 2);
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            byte[] bArr = ((u1.G) arrayList.get(i6)).f14966d.f15056k;
            if (bArr == null) {
                arrayList2.add(null);
                h5.run();
            } else {
                B0 b02 = l02.f17852g;
                g3.w g5 = b02.f17753m.g(bArr);
                arrayList2.add(g5);
                Handler handler = b02.f17752l;
                Objects.requireNonNull(handler);
                g5.a(h5, new F1.S(handler, 0));
            }
        }
    }

    @Override // z2.InterfaceC1910r0
    public void b() {
    }

    @Override // z2.InterfaceC1910r0
    public void f(int i5, y1 y1Var, boolean z4, boolean z5, int i6) {
        L0 l02 = (L0) this.f17844r;
        l02.M(l02.f17852g.f17759s);
    }

    @Override // g3.q
    public void g(Throwable th) {
        if (this != ((L0) ((J0) this.f17844r).f17844r).f17861p) {
            return;
        }
        x1.c.x("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    @Override // g3.q
    public void h(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        J0 j02 = (J0) this.f17844r;
        L0 l02 = (L0) j02.f17844r;
        if (this != l02.f17861p) {
            return;
        }
        L0.D(l02.f17856k, AbstractC1913t.l(this.f17840n, this.f17841o, this.f17842p, this.f17843q, bitmap));
        B0 b02 = ((L0) j02.f17844r).f17852g;
        x1.y.I(b02.f17755o, new RunnableC1918v0(b02, 1));
    }

    @Override // z2.InterfaceC1910r0
    public void i(int i5, u1.T t4) {
        L0 l02 = (L0) this.f17844r;
        r1 r1Var = l02.f17852g.f17759s;
        L0.E(l02, r1Var);
        l02.M(r1Var);
    }

    public void j(C1518e c1518e) {
        L0 l02 = (L0) this.f17844r;
        if (l02.f17852g.f17759s.a0().f15266a == 0) {
            int w4 = AbstractC1913t.w(c1518e);
            A2.X x4 = l02.f17856k.f215a;
            x4.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(w4);
            x4.f188a.setPlaybackToLocal(builder.build());
        }
    }

    public void k() {
        int i5;
        p1 p1Var;
        L0 l02 = (L0) this.f17844r;
        r1 r1Var = l02.f17852g.f17759s;
        if (r1Var.a0().f15266a == 0) {
            p1Var = null;
        } else {
            u1.T z4 = r1Var.z();
            if (z4.f15099a.a(26, 34)) {
                i5 = z4.f15099a.a(25, 33) ? 2 : 1;
            } else {
                i5 = 0;
            }
            Handler handler = new Handler(r1Var.f18225a.O0());
            int o5 = r1Var.M0(23) ? r1Var.o() : 0;
            C1524k a02 = r1Var.a0();
            p1Var = new p1(r1Var, i5, a02.f15268c, o5, a02.f15269d, handler);
        }
        l02.f17859n = p1Var;
        A2.e0 e0Var = l02.f17856k;
        if (p1Var != null) {
            A2.X x4 = e0Var.f215a;
            x4.getClass();
            x4.f188a.setPlaybackToRemote(p1Var.a());
        } else {
            int w4 = AbstractC1913t.w(r1Var.M0(21) ? r1Var.W() : C1518e.f15174g);
            A2.X x5 = e0Var.f215a;
            x5.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(w4);
            x5.f188a.setPlaybackToLocal(builder.build());
        }
    }

    public void l(int i5, boolean z4) {
        p1 p1Var = ((L0) this.f17844r).f17859n;
        if (p1Var != null) {
            if (z4) {
                i5 = 0;
            }
            p1Var.f18209d = i5;
            A2.v0.a(p1Var.a(), i5);
        }
    }

    public void m() {
        L0 l02 = (L0) this.f17844r;
        l02.M(l02.f17852g.f17759s);
    }

    public void n(u1.G g5) {
        z();
        L0 l02 = (L0) this.f17844r;
        if (g5 == null) {
            l02.f17856k.f215a.f188a.setRatingType(0);
        } else {
            A2.e0 e0Var = l02.f17856k;
            e0Var.f215a.f188a.setRatingType(AbstractC1913t.x(g5.f14966d.f15054i));
        }
        l02.M(l02.f17852g.f17759s);
    }

    public void o() {
        L0 l02 = (L0) this.f17844r;
        l02.M(l02.f17852g.f17759s);
    }

    public void p() {
        L0 l02 = (L0) this.f17844r;
        l02.M(l02.f17852g.f17759s);
    }

    public void q() {
        L0 l02 = (L0) this.f17844r;
        l02.M(l02.f17852g.f17759s);
    }

    public void r() {
        L0 l02 = (L0) this.f17844r;
        l02.M(l02.f17852g.f17759s);
    }

    public void s(int i5, r1 r1Var) {
        y(r1Var.a1());
        u(r1Var.M0(18) ? r1Var.N() : u1.J.f15004J);
        r1Var.b1();
        z();
        x(r1Var.t0());
        w(r1Var.i());
        r1Var.a0();
        k();
        L0.E((L0) this.f17844r, r1Var);
        n(r1Var.Z0());
    }

    public void t() {
        L0 l02 = (L0) this.f17844r;
        l02.M(l02.f17852g.f17759s);
    }

    public void u(u1.J j5) {
        L0 l02 = (L0) this.f17844r;
        CharSequence queueTitle = ((A2.I) l02.f17856k.f216b.f1834o).f156a.getQueueTitle();
        CharSequence charSequence = j5.f15046a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        r1 r1Var = l02.f17852g.f17759s;
        if (!r1Var.f18229e.a(17) || !r1Var.z().a(17)) {
            charSequence = null;
        }
        l02.f17856k.f215a.f188a.setQueueTitle(charSequence);
    }

    public void v() {
        L0 l02 = (L0) this.f17844r;
        l02.M(l02.f17852g.f17759s);
    }

    public void w(int i5) {
        A2.e0 e0Var = ((L0) this.f17844r).f17856k;
        int n5 = AbstractC1913t.n(i5);
        A2.X x4 = e0Var.f215a;
        if (x4.f197j != n5) {
            x4.f197j = n5;
            synchronized (x4.f191d) {
                for (int beginBroadcast = x4.f193f.beginBroadcast() - 1; beginBroadcast >= 0; beginBroadcast--) {
                    try {
                        ((InterfaceC0015d) x4.f193f.getBroadcastItem(beginBroadcast)).a(n5);
                    } catch (RemoteException unused) {
                    }
                }
                x4.f193f.finishBroadcast();
            }
        }
    }

    public void x(boolean z4) {
        A2.e0 e0Var = ((L0) this.f17844r).f17856k;
        AbstractC0586O abstractC0586O = AbstractC1913t.f18238a;
        A2.X x4 = e0Var.f215a;
        if (x4.f198k != z4) {
            x4.f198k = z4 ? 1 : 0;
            synchronized (x4.f191d) {
                for (int beginBroadcast = x4.f193f.beginBroadcast() - 1; beginBroadcast >= 0; beginBroadcast--) {
                    try {
                        ((InterfaceC0015d) x4.f193f.getBroadcastItem(beginBroadcast)).e0(z4 ? 1 : 0);
                    } catch (RemoteException unused) {
                    }
                }
                x4.f193f.finishBroadcast();
            }
        }
    }

    public void y(u1.g0 g0Var) {
        A(g0Var);
        z();
    }

    public void z() {
        Bitmap bitmap;
        u1.B b5;
        L0 l02 = (L0) this.f17844r;
        r1 r1Var = l02.f17852g.f17759s;
        u1.G Z02 = r1Var.Z0();
        u1.J b12 = r1Var.b1();
        long j5 = -9223372036854775807L;
        if ((!r1Var.M0(16) || !r1Var.Q0()) && r1Var.M0(16)) {
            j5 = r1Var.o0();
        }
        long j6 = j5;
        String str = Z02 != null ? Z02.f14963a : "";
        Uri uri = (Z02 == null || (b5 = Z02.f14964b) == null) ? null : b5.f14919a;
        if (Objects.equals(this.f17840n, b12) && Objects.equals(this.f17841o, str) && Objects.equals(this.f17842p, uri) && this.f17843q == j6) {
            return;
        }
        this.f17841o = str;
        this.f17842p = uri;
        this.f17840n = b12;
        this.f17843q = j6;
        B0 b02 = l02.f17852g;
        g3.w b6 = b02.f17753m.b(b12);
        if (b6 != null) {
            l02.f17861p = null;
            if (b6.isDone()) {
                try {
                    bitmap = (Bitmap) AbstractC0691c.u(b6);
                } catch (CancellationException | ExecutionException e5) {
                    x1.c.x("MediaSessionLegacyStub", "Failed to load bitmap: " + e5.getMessage());
                }
                L0.D(l02.f17856k, AbstractC1913t.l(b12, str, uri, j6, bitmap));
            }
            J0 j02 = new J0(this, b12, str, uri, j6);
            l02.f17861p = j02;
            Handler handler = b02.f17752l;
            Objects.requireNonNull(handler);
            b6.a(new g3.r(b6, 0, j02), new F1.S(handler, 0));
        }
        bitmap = null;
        L0.D(l02.f17856k, AbstractC1913t.l(b12, str, uri, j6, bitmap));
    }

    public J0(J0 j02, u1.J j5, String str, Uri uri, long j6) {
        this.f17844r = j02;
        this.f17840n = j5;
        this.f17841o = str;
        this.f17842p = uri;
        this.f17843q = j6;
    }
}
