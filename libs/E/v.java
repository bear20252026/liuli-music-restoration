package E;

import A1.G;
import A1.InterfaceC0006g;
import A1.InterfaceC0007h;
import A2.C0012a;
import A2.C0013b;
import A2.I;
import A2.InterfaceC0017f;
import A2.K;
import A2.L;
import A2.Q;
import A2.d0;
import A2.r0;
import B2.C0045i;
import B2.C0055t;
import B2.e0;
import D1.b0;
import D1.f0;
import D1.g0;
import D1.h0;
import D1.i0;
import D1.k0;
import D1.m0;
import D1.s0;
import G.C0188q;
import G1.C0196a;
import G1.C0198c;
import H0.C0205f;
import K.C1;
import K1.C0316w;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaCodec;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.os.SystemClock;
import android.support.v4.media.MediaDescriptionCompat;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import c1.C0563c;
import c3.AbstractC0582K;
import c3.C0580I;
import f1.AbstractC0703a;
import h1.C0792h;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.text.BreakIterator;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import p3.AbstractC1288B;
import p3.AbstractC1291E;
import p3.AbstractC1306n;
import p3.C1315w;
import q.n0;
import s.U;
import s.Y;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public class v implements InterfaceC0006g, K1.E, G1.m, J0.f, Y, T2.h, W.l {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f1833n;

    /* renamed from: o, reason: collision with root package name */
    public Object f1834o;

    /* renamed from: p, reason: collision with root package name */
    public Object f1835p;

    public /* synthetic */ v(int i5, boolean z4) {
        this.f1833n = i5;
    }

    public static V2.p B(Q2.k kVar, V2.i iVar, T2.b bVar, T2.c cVar) {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(iVar.f7441a.getResources(), cVar.f7223a);
        M2.f fVar = M2.f.f5429n;
        Map map = cVar.f7224b;
        Object obj = map.get("coil#disk_cache_key");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("coil#is_sampled");
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        boolean booleanValue = bool != null ? bool.booleanValue() : false;
        Bitmap.Config[] configArr = Z2.e.f8010a;
        return new V2.p(bitmapDrawable, iVar, fVar, bVar, str, booleanValue, (kVar instanceof Q2.k) && kVar.f6756g);
    }

    public static V2.e p(V2.i iVar, Throwable th) {
        Drawable b5;
        if (th instanceof V2.l) {
            b5 = Z2.d.b(iVar, iVar.f7438K, iVar.f7437J, iVar.f7440M.f7367l);
            if (b5 == null) {
                b5 = Z2.d.b(iVar, iVar.I, iVar.H, iVar.f7440M.f7366k);
            }
        } else {
            b5 = Z2.d.b(iVar, iVar.I, iVar.H, iVar.f7440M.f7366k);
        }
        return new V2.e(b5, iVar, th);
    }

    public T2.b A(V2.i iVar, Object obj, V2.m mVar, K2.c cVar) {
        String str;
        Map linkedHashMap;
        T2.b bVar = iVar.f7445e;
        if (bVar != null) {
            return bVar;
        }
        cVar.getClass();
        List list = ((K2.l) this.f1834o).f4664h.f4629c;
        int size = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                str = null;
                break;
            }
            o3.j jVar = (o3.j) list.get(i5);
            R2.b bVar2 = (R2.b) jVar.f13145n;
            if (((Class) jVar.f13146o).isAssignableFrom(obj.getClass())) {
                C3.l.d(bVar2, "null cannot be cast to non-null type coil.key.Keyer<kotlin.Any>");
                str = bVar2.a(obj, mVar);
                if (str != null) {
                    break;
                }
            }
            i5++;
        }
        if (str == null) {
            return null;
        }
        Map map = iVar.f7433D.f7485n;
        boolean isEmpty = map.isEmpty();
        C1315w c1315w = C1315w.f13648n;
        if (isEmpty) {
            linkedHashMap = c1315w;
        } else {
            linkedHashMap = new LinkedHashMap();
            Iterator it = map.entrySet().iterator();
            if (it.hasNext()) {
                AbstractC0703a.p(((Map.Entry) it.next()).getValue());
                throw null;
            }
        }
        List list2 = iVar.f7452l;
        if (list2.isEmpty() && linkedHashMap.isEmpty()) {
            return new T2.b(str, c1315w);
        }
        LinkedHashMap M4 = AbstractC1288B.M(linkedHashMap);
        if (!list2.isEmpty()) {
            if (list2.size() > 0) {
                AbstractC0703a.p(list2.get(0));
                throw null;
            }
            M4.put("coil#transformation_size", mVar.f7471d.toString());
        }
        return new T2.b(str, M4);
    }

    public void C(Exception exc, boolean z4) {
        this.f1835p = null;
        HashSet hashSet = (HashSet) this.f1834o;
        AbstractC0582K k5 = AbstractC0582K.k(hashSet);
        hashSet.clear();
        C0580I listIterator = k5.listIterator(0);
        while (listIterator.hasNext()) {
            C0198c c0198c = (C0198c) listIterator.next();
            c0198c.getClass();
            c0198c.k(exc, z4 ? 1 : 3);
        }
    }

    @Override // G1.m
    public void D(int i5, K1.A a5) {
        Pair r5 = r(i5, a5);
        if (r5 != null) {
            ((x1.v) ((m0) this.f1835p).f1649i).c(new g0(this, r5, 1));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x002f, code lost:
    
        if (((Z2.h) r19.f1835p).b(r21) != false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public V2.m E(V2.i r20, W2.g r21) {
        /*
            r19 = this;
            r0 = r20
            r4 = r21
            java.util.List r1 = r0.f7452l
            boolean r1 = r1.isEmpty()
            android.graphics.Bitmap$Config r2 = r0.f7447g
            if (r1 != 0) goto L1a
            android.graphics.Bitmap$Config[] r1 = Z2.e.f8010a
            boolean r1 = p3.AbstractC1304l.E(r1, r2)
            if (r1 == 0) goto L17
            goto L1a
        L17:
            r15 = r19
            goto L32
        L1a:
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.HARDWARE
            if (r2 != r1) goto L36
            if (r2 != r1) goto L25
            boolean r1 = r0.f7457q
            if (r1 != 0) goto L25
            goto L17
        L25:
            r15 = r19
            java.lang.Object r1 = r15.f1835p
            Z2.h r1 = (Z2.h) r1
            boolean r1 = r1.b(r4)
            if (r1 == 0) goto L32
            goto L38
        L32:
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888
            r2 = r1
            goto L38
        L36:
            r15 = r19
        L38:
            m4.l r1 = r4.f7673a
            W2.b r3 = W2.b.f7662m
            boolean r1 = C3.l.a(r1, r3)
            if (r1 != 0) goto L4f
            m4.l r1 = r4.f7674b
            boolean r1 = C3.l.a(r1, r3)
            if (r1 == 0) goto L4b
            goto L4f
        L4b:
            W2.f r1 = r0.f7432C
        L4d:
            r5 = r1
            goto L52
        L4f:
            W2.f r1 = W2.f.f7670o
            goto L4d
        L52:
            boolean r1 = r0.f7458r
            if (r1 == 0) goto L65
            java.util.List r1 = r0.f7452l
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L65
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ALPHA_8
            if (r2 == r1) goto L65
            r1 = 1
        L63:
            r7 = r1
            goto L67
        L65:
            r1 = 0
            goto L63
        L67:
            V2.m r16 = new V2.m
            boolean r6 = Z2.d.a(r20)
            V2.b r14 = r0.f7461u
            V2.b r13 = r0.f7462v
            android.content.Context r1 = r0.f7441a
            android.graphics.ColorSpace r3 = r0.f7448h
            boolean r8 = r0.f7459s
            java.lang.String r9 = r0.f7446f
            e4.q r10 = r0.f7454n
            V2.q r11 = r0.f7455o
            V2.o r12 = r0.f7433D
            V2.b r0 = r0.f7460t
            r17 = r0
            r0 = r16
            r4 = r21
            r18 = r13
            r13 = r17
            r15 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return r16
        */
        throw new UnsupportedOperationException("Method not decompiled: E.v.E(V2.i, W2.g):V2.m");
    }

    @Override // K1.E
    public void F(int i5, K1.A a5, K1.r rVar, C0316w c0316w) {
        Pair r5 = r(i5, a5);
        if (r5 != null) {
            ((x1.v) ((m0) this.f1835p).f1649i).c(new f0(this, r5, rVar, c0316w, 1));
        }
    }

    public void G(C0198c c0198c) {
        ((HashSet) this.f1834o).add(c0198c);
        if (((C0198c) this.f1835p) != null) {
            return;
        }
        this.f1835p = c0198c;
        G1.u s5 = c0198c.f2699b.s();
        c0198c.f2722y = s5;
        A2.F f5 = c0198c.f2716s;
        int i5 = x1.y.f16720a;
        s5.getClass();
        f5.getClass();
        f5.obtainMessage(1, new C0196a(K1.r.f4599a.getAndIncrement(), true, SystemClock.elapsedRealtime(), s5)).sendToTarget();
    }

    public void H(Q q5) {
        I i5 = (I) this.f1834o;
        if ((i5.f156a.getFlags() & 4) == 0) {
            throw new UnsupportedOperationException("This session doesn't support queue management operations");
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION", android.support.v4.media.session.b.j(q5, MediaDescriptionCompat.CREATOR));
        i5.f156a.sendCommand("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM", bundle, null);
    }

    @Override // K1.E
    public void I(int i5, K1.A a5, K1.r rVar, C0316w c0316w) {
        Pair r5 = r(i5, a5);
        if (r5 != null) {
            ((x1.v) ((m0) this.f1835p).f1649i).c(new f0(this, r5, rVar, c0316w, 2));
        }
    }

    public void J(N0.y yVar, N0.D d5) {
        H0.I e5 = ((N0.j) this.f1835p).e();
        H0.I i5 = yVar.f5908c;
        boolean z4 = true;
        boolean z5 = !C3.l.a(i5, e5);
        C0205f c0205f = ((N0.y) this.f1834o).f5906a;
        C0205f c0205f2 = yVar.f5906a;
        boolean a5 = C3.l.a(c0205f, c0205f2);
        boolean z6 = false;
        long j5 = yVar.f5907b;
        if (!a5) {
            this.f1835p = new N0.j(c0205f2, j5);
        } else if (H0.I.a(((N0.y) this.f1834o).f5907b, j5)) {
            z4 = false;
        } else {
            ((N0.j) this.f1835p).i(H0.I.e(j5), H0.I.d(j5));
            z6 = true;
            z4 = false;
        }
        if (i5 == null) {
            N0.j jVar = (N0.j) this.f1835p;
            jVar.f5876q = -1;
            jVar.f5877r = -1;
        } else {
            long j6 = i5.f2848a;
            if (!H0.I.b(j6)) {
                ((N0.j) this.f1835p).g(H0.I.e(j6), H0.I.d(j6));
            }
        }
        if (z4 || (!z6 && z5)) {
            N0.j jVar2 = (N0.j) this.f1835p;
            jVar2.f5876q = -1;
            jVar2.f5877r = -1;
            yVar = N0.y.a(yVar, null, 0L, 3);
        }
        N0.y yVar2 = (N0.y) this.f1834o;
        this.f1834o = yVar;
        if (d5 != null) {
            d5.a(yVar2, yVar);
        }
    }

    public void K(int i5, Bundle bundle, Messenger messenger) {
        Message obtain = Message.obtain();
        obtain.what = i5;
        obtain.arg1 = 1;
        if (bundle != null) {
            obtain.setData(bundle);
        }
        obtain.replyTo = messenger;
        ((Messenger) this.f1834o).send(obtain);
    }

    @Override // G1.m
    public void L(int i5, K1.A a5, int i6) {
        Pair r5 = r(i5, a5);
        if (r5 != null) {
            ((x1.v) ((m0) this.f1835p).f1649i).c(new h0(this, r5, i6, 0));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0072 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public V2.m M(V2.m r25) {
        /*
            r24 = this;
            r1 = r24
            r0 = r25
            android.graphics.Bitmap$Config r2 = r0.f7469b
            V2.b r3 = r0.f7482o
            android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.HARDWARE
            r5 = 0
            r6 = 1
            if (r2 != r4) goto L10
            r4 = r6
            goto L11
        L10:
            r4 = r5
        L11:
            if (r4 == 0) goto L23
            java.lang.Object r4 = r1.f1835p
            Z2.h r4 = (Z2.h) r4
            boolean r4 = r4.a()
            if (r4 == 0) goto L1e
            goto L23
        L1e:
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
            r9 = r2
            r5 = r6
            goto L24
        L23:
            r9 = r2
        L24:
            V2.b r2 = r0.f7482o
            boolean r2 = r2.f7354n
            if (r2 == 0) goto L3f
            java.lang.Object r2 = r1.f1834o
            Z2.k r2 = (Z2.k) r2
            monitor-enter(r2)
            r2.a()     // Catch: java.lang.Throwable -> L3c
            boolean r4 = r2.f8032r     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r2)
            if (r4 != 0) goto L3f
            V2.b r3 = V2.b.f7352q
            r22 = r3
            goto L42
        L3c:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3c
            throw r0
        L3f:
            r22 = r3
            r6 = r5
        L42:
            if (r6 == 0) goto L72
            android.content.Context r8 = r0.f7468a
            android.graphics.ColorSpace r10 = r0.f7470c
            W2.g r11 = r0.f7471d
            W2.f r12 = r0.f7472e
            boolean r13 = r0.f7473f
            boolean r14 = r0.f7474g
            boolean r15 = r0.f7475h
            java.lang.String r2 = r0.f7476i
            e4.q r3 = r0.f7477j
            V2.q r4 = r0.f7478k
            V2.o r5 = r0.f7479l
            V2.b r6 = r0.f7480m
            V2.b r0 = r0.f7481n
            V2.m r23 = new V2.m
            r7 = r23
            r16 = r2
            r17 = r3
            r18 = r4
            r19 = r5
            r20 = r6
            r21 = r0
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return r23
        L72:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: E.v.M(V2.m):V2.m");
    }

    @Override // K1.E
    public void N(int i5, K1.A a5, C0316w c0316w) {
        Pair r5 = r(i5, a5);
        if (r5 != null) {
            ((x1.v) ((m0) this.f1835p).f1649i).c(new b0(this, r5, c0316w, 2));
        }
    }

    @Override // G1.m
    public void O(int i5, K1.A a5) {
        Pair r5 = r(i5, a5);
        if (r5 != null) {
            ((x1.v) ((m0) this.f1835p).f1649i).c(new g0(this, r5, 2));
        }
    }

    @Override // G1.m
    public void S(int i5, K1.A a5) {
        Pair r5 = r(i5, a5);
        if (r5 != null) {
            ((x1.v) ((m0) this.f1835p).f1649i).c(new g0(this, r5, 0));
        }
    }

    @Override // K1.E
    public void T(int i5, K1.A a5, K1.r rVar, C0316w c0316w, IOException iOException, boolean z4) {
        Pair r5 = r(i5, a5);
        if (r5 != null) {
            ((x1.v) ((m0) this.f1835p).f1649i).c(new i0(this, r5, rVar, c0316w, iOException, z4, 0));
        }
    }

    @Override // s.Y
    public Object a(U u4, InterfaceC1488d interfaceC1488d) {
        Object b5 = ((L.t) this.f1835p).b(n0.f13844o, new L.s(this, u4, null), interfaceC1488d);
        return b5 == t3.a.f14864n ? b5 : o3.z.f13166a;
    }

    @Override // J0.f
    public int b(int i5) {
        do {
            J0.g gVar = (J0.g) this.f1835p;
            gVar.b(i5);
            i5 = ((BreakIterator) gVar.f3356r).preceding(i5);
            if (i5 == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.f1834o).charAt(i5)));
        return i5;
    }

    @Override // T2.h
    public void c(int i5) {
        int i6;
        if (i5 >= 40) {
            g();
            return;
        }
        if (10 > i5 || i5 >= 20) {
            return;
        }
        T2.f fVar = (T2.f) this.f1835p;
        synchronized (((d.F) fVar.f7236g)) {
            i6 = fVar.f7232c;
        }
        fVar.k(i6 / 2);
    }

    @Override // T2.h
    public T2.c d(T2.b bVar) {
        T2.e eVar = (T2.e) ((T2.f) this.f1835p).c(bVar);
        if (eVar != null) {
            return new T2.c(eVar.f7227a, eVar.f7228b);
        }
        return null;
    }

    @Override // J0.f
    public int e(int i5) {
        do {
            J0.g gVar = (J0.g) this.f1835p;
            gVar.b(i5);
            i5 = ((BreakIterator) gVar.f3356r).following(i5);
            if (i5 == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.f1834o).charAt(i5 - 1)));
        return i5;
    }

    @Override // W.l
    public Object f(W.b bVar, Object obj) {
        return ((B3.e) this.f1834o).invoke(bVar, obj);
    }

    @Override // T2.h
    public void g() {
        ((T2.f) this.f1835p).k(-1);
    }

    @Override // J0.f
    public int h(int i5) {
        CharSequence charSequence;
        do {
            J0.g gVar = (J0.g) this.f1835p;
            gVar.b(i5);
            i5 = ((BreakIterator) gVar.f3356r).following(i5);
            if (i5 != -1) {
                charSequence = (CharSequence) this.f1834o;
                if (i5 == charSequence.length()) {
                }
            }
            return -1;
        } while (Character.isWhitespace(charSequence.charAt(i5)));
        return i5;
    }

    @Override // K1.E
    public void i(int i5, K1.A a5, K1.r rVar, C0316w c0316w) {
        Pair r5 = r(i5, a5);
        if (r5 != null) {
            ((x1.v) ((m0) this.f1835p).f1649i).c(new f0(this, r5, rVar, c0316w, 0));
        }
    }

    @Override // T2.h
    public void j(T2.b bVar, Bitmap bitmap, Map map) {
        int i5;
        Object remove;
        int b02 = J2.a.b0(bitmap);
        T2.f fVar = (T2.f) this.f1835p;
        synchronized (((d.F) fVar.f7236g)) {
            i5 = fVar.f7231b;
        }
        if (b02 <= i5) {
            ((T2.f) this.f1835p).f(bVar, new T2.e(bitmap, map, b02));
            return;
        }
        T2.f fVar2 = (T2.f) this.f1835p;
        fVar2.getClass();
        synchronized (((d.F) fVar2.f7236g)) {
            V2.n nVar = (V2.n) fVar2.f7235f;
            nVar.getClass();
            remove = nVar.f7483a.remove(bVar);
            if (remove != null) {
                fVar2.f7232c -= fVar2.i(bVar, remove);
            }
        }
        if (remove != null) {
            fVar2.a(bVar, remove, null);
        }
        ((T2.i) this.f1834o).l(bVar, bitmap, map, b02);
    }

    @Override // J0.f
    public int k(int i5) {
        do {
            J0.g gVar = (J0.g) this.f1835p;
            gVar.b(i5);
            i5 = ((BreakIterator) gVar.f3356r).preceding(i5);
            if (i5 == -1 || i5 == 0) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.f1834o).charAt(i5 - 1)));
        return i5;
    }

    @Override // A1.InterfaceC0006g
    public InterfaceC0007h l() {
        switch (this.f1833n) {
            case 1:
                return new A1.p((Context) this.f1834o, ((InterfaceC0006g) this.f1835p).l());
            default:
                return new G(((InterfaceC0006g) this.f1834o).l(), (D1.G) this.f1835p);
        }
    }

    public void m(Q q5, int i5) {
        I i6 = (I) this.f1834o;
        if ((i6.f156a.getFlags() & 4) == 0) {
            throw new UnsupportedOperationException("This session doesn't support queue management operations");
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION", android.support.v4.media.session.b.j(q5, MediaDescriptionCompat.CREATOR));
        bundle.putInt("android.support.v4.media.session.command.ARGUMENT_INDEX", i5);
        i6.f156a.sendCommand("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT", bundle, null);
    }

    public N0.y n(List list) {
        N0.i iVar;
        Exception e5;
        N0.i iVar2;
        try {
            int size = list.size();
            int i5 = 0;
            iVar = null;
            while (i5 < size) {
                try {
                    iVar2 = (N0.i) list.get(i5);
                } catch (Exception e6) {
                    e5 = e6;
                }
                try {
                    iVar2.a((N0.j) this.f1835p);
                    i5++;
                    iVar = iVar2;
                } catch (Exception e7) {
                    e5 = e7;
                    iVar = iVar2;
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sb2 = new StringBuilder("Error while applying EditCommand batch to buffer (length=");
                    sb2.append(((J0.g) ((N0.j) this.f1835p).f5878s).e());
                    sb2.append(", composition=");
                    sb2.append(((N0.j) this.f1835p).e());
                    sb2.append(", selection=");
                    N0.j jVar = (N0.j) this.f1835p;
                    sb2.append((Object) H0.I.g(J2.a.w(jVar.f5874o, jVar.f5875p)));
                    sb2.append("):");
                    sb.append(sb2.toString());
                    sb.append('\n');
                    AbstractC1306n.r0(list, sb, new C0055t(iVar, 18, this), 60);
                    String sb3 = sb.toString();
                    C3.l.e(sb3, "StringBuilder().apply(builderAction).toString()");
                    throw new RuntimeException(sb3, e5);
                }
            }
            N0.j jVar2 = (N0.j) this.f1835p;
            jVar2.getClass();
            C0205f c0205f = new C0205f(((J0.g) jVar2.f5878s).toString(), null, 6);
            N0.j jVar3 = (N0.j) this.f1835p;
            long w4 = J2.a.w(jVar3.f5874o, jVar3.f5875p);
            H0.I i6 = H0.I.f(((N0.y) this.f1834o).f5907b) ? null : new H0.I(w4);
            N0.y yVar = new N0.y(c0205f, i6 != null ? i6.f2848a : J2.a.w(H0.I.d(w4), H0.I.e(w4)), ((N0.j) this.f1835p).e());
            this.f1834o = yVar;
            return yVar;
        } catch (Exception e8) {
            iVar = null;
            e5 = e8;
        }
    }

    public void o() {
        this.f1834o = null;
        this.f1835p = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0112, code lost:
    
        if (r1 != false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x011a, code lost:
    
        if (r7 == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00fe, code lost:
    
        if (java.lang.Math.abs(r8 - r2) <= 1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x010a, code lost:
    
        if (java.lang.Math.abs(r3 - r4) <= r6) goto L81;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public T2.c q(V2.i r19, T2.b r20, W2.g r21, W2.f r22) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: E.v.q(V2.i, T2.b, W2.g, W2.f):T2.c");
    }

    public Pair r(int i5, K1.A a5) {
        K1.A a6;
        k0 k0Var = (k0) this.f1834o;
        K1.A a7 = null;
        if (a5 != null) {
            int i6 = 0;
            while (true) {
                if (i6 >= k0Var.f1621c.size()) {
                    a6 = null;
                    break;
                }
                if (((K1.A) k0Var.f1621c.get(i6)).f4335d == a5.f4335d) {
                    Object obj = k0Var.f1620b;
                    int i7 = s0.f1719n;
                    a6 = a5.a(Pair.create(obj, a5.f4332a));
                    break;
                }
                i6++;
            }
            if (a6 == null) {
                return null;
            }
            a7 = a6;
        }
        return Pair.create(Integer.valueOf(i5 + k0Var.f1622d), a7);
    }

    public Q1.o s(Object... objArr) {
        Constructor m2;
        synchronized (((AtomicBoolean) this.f1835p)) {
            if (!((AtomicBoolean) this.f1835p).get()) {
                try {
                    m2 = ((C0188q) this.f1834o).m();
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.f1835p).set(true);
                } catch (Exception e5) {
                    throw new RuntimeException("Error instantiating extension", e5);
                }
            }
            m2 = null;
        }
        if (m2 == null) {
            return null;
        }
        try {
            return (Q1.o) m2.newInstance(objArr);
        } catch (Exception e6) {
            throw new IllegalStateException("Unexpected error creating extractor", e6);
        }
    }

    public InputMethodManager t() {
        return (InputMethodManager) ((o3.g) this.f1835p).getValue();
    }

    public String toString() {
        switch (this.f1833n) {
            case 29:
                return "Bounds{lower=" + ((C0563c) this.f1834o) + " upper=" + ((C0563c) this.f1835p) + "}";
            default:
                return super.toString();
        }
    }

    @Override // G1.m
    public void u(int i5, K1.A a5, Exception exc) {
        Pair r5 = r(i5, a5);
        if (r5 != null) {
            ((x1.v) ((m0) this.f1835p).f1649i).c(new b0(this, r5, exc, 1));
        }
    }

    public K v() {
        MediaController.PlaybackInfo playbackInfo = ((I) this.f1834o).f156a.getPlaybackInfo();
        if (playbackInfo != null) {
            return new K(playbackInfo.getPlaybackType(), new C0013b(new C0012a(playbackInfo.getAudioAttributes())), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume());
        }
        return null;
    }

    @Override // G1.m
    public void w(int i5, K1.A a5) {
        Pair r5 = r(i5, a5);
        if (r5 != null) {
            ((x1.v) ((m0) this.f1835p).f1649i).c(new g0(this, r5, 3));
        }
    }

    public r0 x() {
        I i5 = (I) this.f1834o;
        InterfaceC0017f a5 = i5.f160e.a();
        if (a5 != null) {
            try {
                return a5.e();
            } catch (RemoteException e5) {
                Log.e("MediaControllerCompat", "Dead object in getPlaybackState.", e5);
            }
        }
        PlaybackState playbackState = i5.f156a.getPlaybackState();
        if (playbackState != null) {
            return r0.a(playbackState);
        }
        return null;
    }

    public synchronized Map y() {
        try {
            if (((Map) this.f1835p) == null) {
                this.f1835p = Collections.unmodifiableMap(new HashMap((HashMap) this.f1834o));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (Map) this.f1835p;
    }

    public L z() {
        MediaController.TransportControls transportControls = ((I) this.f1834o).f156a.getTransportControls();
        return Build.VERSION.SDK_INT >= 29 ? new L(transportControls) : new L(transportControls);
    }

    public /* synthetic */ v(Object obj, int i5, Object obj2) {
        this.f1833n = i5;
        this.f1834o = obj;
        this.f1835p = obj2;
    }

    public v(K2.l lVar, Z2.k kVar) {
        Object obj;
        this.f1833n = 24;
        this.f1834o = kVar;
        int i5 = Build.VERSION.SDK_INT;
        if (Z2.a.f8003a) {
            obj = new e0(false);
        } else if (i5 != 26 && i5 != 27) {
            obj = new e0(true);
        } else {
            obj = new Object();
        }
        this.f1835p = obj;
    }

    public v(int i5, T2.i iVar) {
        this.f1833n = 23;
        this.f1834o = iVar;
        this.f1835p = new T2.f(i5, this);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [h1.h, h1.j] */
    public v(View view) {
        this.f1833n = 0;
        this.f1834o = view;
        this.f1835p = AbstractC1291E.t(o3.h.f13143o, new A.b(7, this));
        if (Build.VERSION.SDK_INT >= 30) {
            new C0792h(0, view).f9928p = view;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public v(Context context, int i5) {
        this(context, new A1.q(0));
        this.f1833n = i5;
        switch (i5) {
            case 12:
                this.f1834o = context;
                return;
            default:
                return;
        }
    }

    public v(int i5) {
        this.f1833n = i5;
        switch (i5) {
            case 13:
                this.f1834o = new HashSet();
                return;
            case 14:
                this.f1834o = new LinkedHashMap();
                this.f1835p = new LinkedHashMap();
                return;
            case 17:
                this.f1834o = new C0045i(17);
                this.f1835p = new L0.b();
                return;
            case 26:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.f1834o = byteArrayOutputStream;
                this.f1835p = new DataOutputStream(byteArrayOutputStream);
                return;
            default:
                this.f1834o = new HashMap();
                return;
        }
    }

    public v(Context context, A1.q qVar) {
        this.f1833n = 1;
        this.f1834o = context.getApplicationContext();
        this.f1835p = qVar;
    }

    public v(MediaCodec.CryptoInfo cryptoInfo) {
        this.f1833n = 8;
        this.f1834o = cryptoInfo;
        this.f1835p = new MediaCodec.CryptoInfo.Pattern(0, 0);
    }

    public v(Context context, d0 d0Var) {
        this.f1833n = 6;
        if (d0Var != null) {
            this.f1835p = Collections.synchronizedSet(new HashSet());
            if (Build.VERSION.SDK_INT >= 29) {
                this.f1834o = new I(context, d0Var);
                return;
            } else {
                this.f1834o = new I(context, d0Var);
                return;
            }
        }
        throw new IllegalArgumentException("sessionToken must not be null");
    }

    public v(L.t tVar) {
        this.f1833n = 16;
        this.f1835p = tVar;
        this.f1834o = new C1(1, tVar);
    }

    public v(m0 m0Var, k0 k0Var) {
        this.f1833n = 10;
        this.f1835p = m0Var;
        this.f1834o = k0Var;
    }

    public v(C0188q c0188q) {
        this.f1833n = 19;
        this.f1834o = c0188q;
        this.f1835p = new AtomicBoolean(false);
    }

    public v(Bundle bundle) {
        this.f1833n = 5;
        this.f1834o = "androidx.media3.session.MediaLibraryService";
        this.f1835p = bundle;
    }

    public v(IBinder iBinder, Bundle bundle) {
        this.f1833n = 4;
        this.f1834o = new Messenger(iBinder);
        this.f1835p = bundle;
    }
}
