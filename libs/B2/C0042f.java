package B2;

import A2.C0032v;
import D1.RunnableC0116a;
import G.C0185n;
import G.C0187p;
import I1.C0215c;
import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import N3.m0;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import androidx.lifecycle.EnumC0520o;
import e.C0655h;
import e0.AbstractC0661d;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.CancellationException;
import l.C0940d;
import l.C0942f;
import m.AbstractC0990D;
import p3.AbstractC1291E;
import u1.C1528o;
import u1.C1530q;
import v.AbstractC1557c;
import y0.C1761n;
import y0.p0;
import z2.B0;
import z2.C1903n0;
import z2.C1912s0;
import z2.C1914t0;
import z2.C1916u0;
import z2.L0;
import z2.RunnableC1895j0;
import z2.RunnableC1897k0;
import z2.k1;

/* renamed from: B2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0042f implements I1.j, g3.q {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f580n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f581o;

    /* renamed from: p, reason: collision with root package name */
    public Object f582p;

    /* renamed from: q, reason: collision with root package name */
    public Object f583q;

    public C0042f(F2.f fVar) {
        this.f580n = 2;
        this.f582p = fVar;
        this.f583q = new F2.e();
    }

    public static final void a(C0042f c0042f) {
        ((m.x) c0042f.f582p).a();
        int i5 = 0;
        c0042f.f581o = false;
        P.d dVar = (P.d) c0042f.f583q;
        int i6 = dVar.f6367p;
        if (i6 > 0) {
            Object[] objArr = dVar.f6365n;
            do {
                ((B3.a) objArr[i5]).a();
                i5++;
            } while (i5 < i6);
        }
        dVar.g();
    }

    public static final void b(C0042f c0042f) {
        m.x xVar = (m.x) c0042f.f582p;
        Object[] objArr = xVar.f11631b;
        long[] jArr = xVar.f11630a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i5 = 0;
            while (true) {
                long j5 = jArr[i5];
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                    for (int i7 = 0; i7 < i6; i7++) {
                        if ((255 & j5) < 128) {
                            e0.s sVar = (e0.s) objArr[(i5 << 3) + i7];
                            sVar.getClass();
                            e0.r rVar = (e0.r) ((m.x) AbstractC0661d.F(sVar).f582p).e(sVar);
                            if (rVar == null) {
                                e3.d.Z("committing a node that was not updated in the current transaction");
                                throw null;
                            }
                            sVar.f9240C = rVar;
                        }
                        j5 >>= 8;
                    }
                    if (i6 != 8) {
                        break;
                    }
                }
                if (i5 == length) {
                    break;
                } else {
                    i5++;
                }
            }
        }
        xVar.a();
        c0042f.f581o = false;
        ((P.d) c0042f.f583q).g();
    }

    private final void k(Throwable th) {
    }

    public void c(y0.D d5) {
        if (!d5.E()) {
            e3.d.Y("DepthSortedSet.add called on an unattached node");
            throw null;
        }
        if (this.f581o) {
            o3.g gVar = (o3.g) this.f582p;
            Integer num = (Integer) ((Map) gVar.getValue()).get(d5);
            if (num == null) {
                ((Map) gVar.getValue()).put(d5, Integer.valueOf(d5.f16974w));
            } else {
                if (num.intValue() != d5.f16974w) {
                    e3.d.Y("invalid node depth");
                    throw null;
                }
            }
        }
        ((p0) this.f583q).add(d5);
    }

    public void d() {
        ((P3.g) this.f582p).j(new CancellationException("onBack cancelled"), true);
        ((m0) this.f583q).c(null);
    }

    public boolean e(y0.D d5) {
        boolean contains = ((p0) this.f583q).contains(d5);
        if (!this.f581o || contains == ((Map) ((o3.g) this.f582p).getValue()).containsKey(d5)) {
            return contains;
        }
        e3.d.Y("inconsistency in TreeSet");
        throw null;
    }

    @Override // I1.j
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public C0215c w(I1.i iVar) {
        MediaCodec mediaCodec;
        I1.l eVar;
        int i5;
        C0215c c0215c;
        String str = iVar.f3148a.f3154a;
        C0215c c0215c2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
            } catch (Exception e5) {
                e = e5;
            }
        } catch (Exception e6) {
            e = e6;
            mediaCodec = null;
        }
        try {
            if (this.f581o) {
                C1530q c1530q = iVar.f3150c;
                int i6 = x1.y.f16720a;
                if (i6 >= 34 && (i6 >= 35 || u1.M.h(c1530q.f15478n))) {
                    eVar = new C0032v(mediaCodec);
                    i5 = 4;
                    c0215c = new C0215c(mediaCodec, (HandlerThread) ((b3.i) this.f582p).get(), eVar);
                    Trace.endSection();
                    C0215c.c(c0215c, iVar.f3149b, iVar.f3151d, iVar.f3152e, i5);
                    return c0215c;
                }
            }
            Trace.endSection();
            C0215c.c(c0215c, iVar.f3149b, iVar.f3151d, iVar.f3152e, i5);
            return c0215c;
        } catch (Exception e7) {
            e = e7;
            c0215c2 = c0215c;
            if (c0215c2 != null) {
                c0215c2.a();
            } else if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e;
        }
        eVar = new I1.e(mediaCodec, (HandlerThread) ((b3.i) this.f583q).get());
        i5 = 0;
        c0215c = new C0215c(mediaCodec, (HandlerThread) ((b3.i) this.f582p).get(), eVar);
    }

    @Override // g3.q
    public void g(Throwable th) {
        switch (this.f580n) {
            case AbstractC1557c.f15654c /* 9 */:
                if (this.f581o) {
                    return;
                }
                x1.c.x("NotificationProvider", "Failed to load bitmap: " + th.getMessage());
                return;
            case AbstractC1557c.f15656e /* 10 */:
                if (th instanceof UnsupportedOperationException) {
                    x1.c.y("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    x1.c.o("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                B0 b02 = (B0) this.f583q;
                x1.y.z(b02.f17759s);
                if (this.f581o) {
                    b02.p((C1912s0) this.f582p);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // g3.q
    public void h(Object obj) {
        switch (this.f580n) {
            case AbstractC1557c.f15654c /* 9 */:
                Bitmap bitmap = (Bitmap) obj;
                if (this.f581o) {
                    return;
                }
                Z0.e eVar = (Z0.e) this.f582p;
                eVar.h(bitmap);
                I1.A a5 = new I1.A(eVar.b());
                D1.D d5 = (D1.D) this.f583q;
                C1903n0 c1903n0 = (C1903n0) d5.f1334p;
                c1903n0.f18131e.execute(new RunnableC1897k0(d5.f1333o, 0, c1903n0, (C1916u0) d5.f1335q, a5));
                return;
            case AbstractC1557c.f15656e /* 10 */:
                B0 b02 = (B0) this.f583q;
                b02.getClass();
                k1.j(b02.f17759s, (C1914t0) obj);
                x1.y.z(b02.f17759s);
                if (this.f581o) {
                    b02.p((C1912s0) this.f582p);
                    return;
                }
                return;
            default:
                B0 b03 = ((L0) this.f583q).f17852g;
                Handler handler = b03.f17752l;
                boolean z4 = this.f581o;
                C1912s0 c1912s0 = (C1912s0) this.f582p;
                x1.y.I(handler, new D1.A(b03, c1912s0, new RunnableC1895j0(this, (C1914t0) obj, z4, c1912s0)));
                return;
        }
    }

    public void i() {
        this.f581o = true;
    }

    public int j() {
        C0185n c0185n = (C0185n) this.f583q;
        int i5 = c0185n.f2637b;
        int i6 = c0185n.f2638c;
        if (i5 < i6) {
            return 2;
        }
        return i5 > i6 ? 1 : 3;
    }

    public void l() {
        F2.f fVar = (F2.f) this.f582p;
        androidx.lifecycle.J f5 = fVar.f();
        if (f5.j() != EnumC0520o.f8578o) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage".toString());
        }
        f5.a(new F2.b(fVar));
        F2.e eVar = (F2.e) this.f583q;
        eVar.getClass();
        if (!(!eVar.f2487b)) {
            throw new IllegalStateException("SavedStateRegistry was already attached.".toString());
        }
        f5.a(new C0051o(1, eVar));
        eVar.f2487b = true;
        this.f581o = true;
    }

    public void m(Bundle bundle) {
        if (!this.f581o) {
            l();
        }
        androidx.lifecycle.J f5 = ((F2.f) this.f582p).f();
        if (!(!(f5.j().compareTo(EnumC0520o.f8580q) >= 0))) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + f5.j()).toString());
        }
        F2.e eVar = (F2.e) this.f583q;
        if (!eVar.f2487b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).".toString());
        }
        if (!(!eVar.f2489d)) {
            throw new IllegalStateException("SavedStateRegistry was already restored.".toString());
        }
        eVar.f2488c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        eVar.f2489d = true;
    }

    public void n(Bundle bundle) {
        C3.l.f(bundle, "outBundle");
        F2.e eVar = (F2.e) this.f583q;
        eVar.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = eVar.f2488c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        C0942f c0942f = eVar.f2486a;
        c0942f.getClass();
        C0940d c0940d = new C0940d(c0942f);
        c0942f.f11012p.put(c0940d, Boolean.FALSE);
        while (c0940d.hasNext()) {
            Map.Entry entry = (Map.Entry) c0940d.next();
            bundle2.putBundle((String) entry.getKey(), ((F2.d) entry.getValue()).a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    public boolean o(y0.D d5) {
        if (!d5.E()) {
            e3.d.Y("DepthSortedSet.remove called on an unattached node");
            throw null;
        }
        boolean remove = ((p0) this.f583q).remove(d5);
        if (this.f581o) {
            if (!C3.l.a((Integer) ((Map) ((o3.g) this.f582p).getValue()).remove(d5), remove ? Integer.valueOf(d5.f16974w) : null)) {
                e3.d.Y("invalid node depth");
                throw null;
            }
        }
        return remove;
    }

    public void p(boolean z4) {
        RunnableC0116a runnableC0116a = (RunnableC0116a) this.f583q;
        Context context = (Context) this.f582p;
        if (z4 && !this.f581o) {
            context.registerReceiver(runnableC0116a, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            this.f581o = true;
        } else {
            if (z4 || !this.f581o) {
                return;
            }
            context.unregisterReceiver(runnableC0116a);
            this.f581o = false;
        }
    }

    public String toString() {
        switch (this.f580n) {
            case 3:
                StringBuilder sb = new StringBuilder("SingleSelectionLayout(isStartHandle=");
                sb.append(this.f581o);
                sb.append(", crossed=");
                int j5 = j();
                sb.append(j5 != 1 ? j5 != 2 ? j5 != 3 ? "null" : "COLLAPSED" : "NOT_CROSSED" : "CROSSED");
                sb.append(", info=\n\t");
                sb.append((C0185n) this.f583q);
                sb.append(')');
                return sb.toString();
            case 7:
                return ((p0) this.f583q).toString();
            default:
                return super.toString();
        }
    }

    public C0042f(int i5, byte b5) {
        this.f580n = i5;
        switch (i5) {
            case AbstractC1557c.f15655d /* 6 */:
                long[] jArr = AbstractC0990D.f11539a;
                this.f582p = new m.x();
                this.f583q = new P.d(new B3.a[16]);
                return;
            case 7:
                this.f581o = false;
                this.f582p = AbstractC1291E.t(o3.h.f13143o, C1761n.f17182p);
                this.f583q = new TreeSet(new y0.c0(1));
                return;
            default:
                return;
        }
    }

    public C0042f(Context context, Handler handler, D1.J j5) {
        this.f580n = 1;
        this.f582p = context.getApplicationContext();
        this.f583q = new RunnableC0116a(this, handler, j5);
    }

    public C0042f(final int i5) {
        this.f580n = 4;
        final int i6 = 0;
        b3.i iVar = new b3.i() { // from class: I1.b
            @Override // b3.i
            public final Object get() {
                switch (i6) {
                    case 0:
                        return new HandlerThread(C0215c.d(i5, "ExoPlayer:MediaCodecAsyncAdapter:"));
                    default:
                        return new HandlerThread(C0215c.d(i5, "ExoPlayer:MediaCodecQueueingThread:"));
                }
            }
        };
        final int i7 = 1;
        b3.i iVar2 = new b3.i() { // from class: I1.b
            @Override // b3.i
            public final Object get() {
                switch (i7) {
                    case 0:
                        return new HandlerThread(C0215c.d(i5, "ExoPlayer:MediaCodecAsyncAdapter:"));
                    default:
                        return new HandlerThread(C0215c.d(i5, "ExoPlayer:MediaCodecQueueingThread:"));
                }
            }
        };
        this.f582p = iVar;
        this.f583q = iVar2;
        this.f581o = true;
    }

    public C0042f(InterfaceC0417w interfaceC0417w, boolean z4, B3.e eVar, d.t tVar) {
        this.f580n = 5;
        this.f581o = z4;
        this.f582p = q0.c.a(-2, 4, P3.a.f6448n);
        this.f583q = AbstractC0419y.s(interfaceC0417w, null, null, new C0655h(tVar, eVar, this, null), 3);
    }

    public C0042f(Context context) {
        this.f580n = 8;
        this.f582p = context;
        this.f583q = new C1528o(16);
    }

    public C0042f(boolean z4, C0187p c0187p, C0185n c0185n) {
        this.f580n = 3;
        this.f581o = z4;
        this.f582p = c0187p;
        this.f583q = c0185n;
    }

    public C0042f(Z0.e eVar, D1.D d5) {
        this.f580n = 9;
        this.f582p = eVar;
        this.f583q = d5;
    }

    public C0042f(L0 l02, C1912s0 c1912s0, boolean z4) {
        this.f580n = 11;
        this.f583q = l02;
        this.f582p = c1912s0;
        this.f581o = z4;
    }

    public C0042f(B0 b02, C1912s0 c1912s0, boolean z4, u1.T t4) {
        this.f580n = 10;
        this.f583q = b02;
        this.f582p = c1912s0;
        this.f581o = z4;
    }
}
