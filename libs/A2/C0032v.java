package A2;

import B2.C0045i;
import C.AbstractC0096r0;
import C.C0081j0;
import C.InterfaceC0063a0;
import F1.C0167v;
import F1.RunnableC0163q;
import G.C0188q;
import N.C0346d;
import N.C0357i0;
import N.U0;
import android.graphics.Bitmap;
import android.media.MediaCodec;
import android.media.Rating;
import android.media.browse.MediaBrowser;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.service.media.MediaBrowserService;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.Surface;
import androidx.profileinstaller.ProfileInstallReceiver;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import m.AbstractC0990D;
import m.C0987A;
import m1.C1049j;
import m1.RunnableC1047h;
import q0.C1357a;
import v.AbstractC1557c;

/* renamed from: A2.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0032v implements InterfaceC0063a0, E2.d, H1.c, I1.l, L1.d, O1.y, T2.h {

    /* renamed from: n, reason: collision with root package name */
    public Object f311n;

    public /* synthetic */ C0032v(Object obj) {
        this.f311n = obj;
    }

    public void A(CharSequence charSequence, String str) {
        Integer num = (Integer) S.f176p.get(str);
        if (num != null && num.intValue() != 1) {
            throw new IllegalArgumentException(B1.s.i("The ", str, " key cannot be used to put a CharSequence"));
        }
        ((Bundle) this.f311n).putCharSequence(str, charSequence);
    }

    public boolean B(Object obj, Object obj2) {
        m.x xVar = (m.x) this.f311n;
        Object e5 = xVar.e(obj);
        if (e5 == null) {
            return false;
        }
        if (!(e5 instanceof C0987A)) {
            if (!e5.equals(obj2)) {
                return false;
            }
            xVar.g(obj);
            return true;
        }
        C0987A c0987a = (C0987A) e5;
        boolean j5 = c0987a.j(obj2);
        if (j5 && c0987a.g()) {
            xVar.g(obj);
        }
        return j5;
    }

    public void C(Object obj) {
        boolean z4;
        m.x xVar = (m.x) this.f311n;
        long[] jArr = xVar.f11630a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i5 = 0;
        while (true) {
            long j5 = jArr[i5];
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i6 = 8 - ((~(i5 - length)) >>> 31);
                for (int i7 = 0; i7 < i6; i7++) {
                    if ((255 & j5) < 128) {
                        int i8 = (i5 << 3) + i7;
                        Object obj2 = xVar.f11631b[i8];
                        Object obj3 = xVar.f11632c[i8];
                        if (obj3 instanceof C0987A) {
                            C3.l.d(obj3, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScope$lambda$3>");
                            C0987A c0987a = (C0987A) obj3;
                            c0987a.j(obj);
                            z4 = c0987a.g();
                        } else {
                            z4 = obj3 == obj;
                        }
                        if (z4) {
                            xVar.h(i8);
                        }
                    }
                    j5 >>= 8;
                }
                if (i6 != 8) {
                    return;
                }
            }
            if (i5 == length) {
                return;
            } else {
                i5++;
            }
        }
    }

    public void D(int i5, Bundle bundle) {
        Message obtain = Message.obtain();
        obtain.what = i5;
        obtain.arg1 = 2;
        if (bundle != null) {
            obtain.setData(bundle);
        }
        ((Messenger) this.f311n).send(obtain);
    }

    public void E(Object obj) {
        boolean z4 = obj instanceof List;
        ArrayList arrayList = null;
        MediaBrowserService.Result result = (MediaBrowserService.Result) this.f311n;
        if (!z4) {
            if (!(obj instanceof Parcel)) {
                result.sendResult(null);
                return;
            }
            Parcel parcel = (Parcel) obj;
            parcel.setDataPosition(0);
            result.sendResult(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
            parcel.recycle();
            return;
        }
        List<Parcel> list = (List) obj;
        if (list != null) {
            arrayList = new ArrayList(list.size());
            for (Parcel parcel2 : list) {
                parcel2.setDataPosition(0);
                arrayList.add((MediaBrowser.MediaItem) MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel2));
                parcel2.recycle();
            }
        }
        result.sendResult(arrayList);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0073, code lost:
    
        if (r2 >= 26) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0078, code lost:
    
        if (r2 >= 34) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int F(u1.C1530q r7) {
        /*
            r6 = this;
            r0 = 4
            r1 = 1
            java.lang.String r2 = r7.f15478n
            r3 = 0
            if (r2 == 0) goto L84
            boolean r2 = u1.M.f(r2)
            if (r2 != 0) goto Lf
            goto L84
        Lf:
            int r2 = x1.y.f16720a
            java.lang.String r7 = r7.f15478n
            r7.getClass()
            int r2 = x1.y.f16720a
            r4 = -1
            int r5 = r7.hashCode()
            switch(r5) {
                case -1487656890: goto L63;
                case -1487464693: goto L58;
                case -1487464690: goto L4d;
                case -1487394660: goto L42;
                case -1487018032: goto L37;
                case -879272239: goto L2c;
                case -879258763: goto L21;
                default: goto L20;
            }
        L20:
            goto L6d
        L21:
            java.lang.String r5 = "image/png"
            boolean r7 = r7.equals(r5)
            if (r7 != 0) goto L2a
            goto L6d
        L2a:
            r4 = 6
            goto L6d
        L2c:
            java.lang.String r5 = "image/bmp"
            boolean r7 = r7.equals(r5)
            if (r7 != 0) goto L35
            goto L6d
        L35:
            r4 = 5
            goto L6d
        L37:
            java.lang.String r5 = "image/webp"
            boolean r7 = r7.equals(r5)
            if (r7 != 0) goto L40
            goto L6d
        L40:
            r4 = r0
            goto L6d
        L42:
            java.lang.String r5 = "image/jpeg"
            boolean r7 = r7.equals(r5)
            if (r7 != 0) goto L4b
            goto L6d
        L4b:
            r4 = 3
            goto L6d
        L4d:
            java.lang.String r5 = "image/heif"
            boolean r7 = r7.equals(r5)
            if (r7 != 0) goto L56
            goto L6d
        L56:
            r4 = 2
            goto L6d
        L58:
            java.lang.String r5 = "image/heic"
            boolean r7 = r7.equals(r5)
            if (r7 != 0) goto L61
            goto L6d
        L61:
            r4 = r1
            goto L6d
        L63:
            java.lang.String r5 = "image/avif"
            boolean r7 = r7.equals(r5)
            if (r7 != 0) goto L6c
            goto L6d
        L6c:
            r4 = r3
        L6d:
            switch(r4) {
                case 0: goto L76;
                case 1: goto L71;
                case 2: goto L71;
                case 3: goto L7a;
                case 4: goto L7a;
                case 5: goto L7a;
                case 6: goto L7a;
                default: goto L70;
            }
        L70:
            goto L7f
        L71:
            r7 = 26
            if (r2 < r7) goto L7f
            goto L7a
        L76:
            r7 = 34
            if (r2 < r7) goto L7f
        L7a:
            int r7 = D1.AbstractC0120e.b(r0, r3, r3, r3)
            goto L83
        L7f:
            int r7 = D1.AbstractC0120e.b(r1, r3, r3, r3)
        L83:
            return r7
        L84:
            int r7 = D1.AbstractC0120e.b(r3, r3, r3, r3)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: A2.C0032v.F(u1.q):int");
    }

    public void G(N0.y yVar, long j5, boolean z4, C0188q c0188q) {
        ((G.P) this.f311n).r(H0.I.b(G.P.c((G.P) this.f311n, yVar, j5, z4, false, c0188q, false)) ? C.W.f826p : C.W.f825o);
    }

    @Override // I1.l
    public void a() {
    }

    @Override // I1.l
    public void b(int i5, int i6, int i7, long j5) {
        ((MediaCodec) this.f311n).queueInputBuffer(i5, 0, i6, j5, i7);
    }

    @Override // T2.h
    public void c(int i5) {
    }

    @Override // T2.h
    public T2.c d(T2.b bVar) {
        return null;
    }

    @Override // I1.l
    public void e(Bundle bundle) {
        ((MediaCodec) this.f311n).setParameters(bundle);
    }

    @Override // I1.l
    public void f(int i5, C1.c cVar, long j5, int i6) {
        ((MediaCodec) this.f311n).queueSecureInputBuffer(i5, 0, cVar.f1138i, j5, i6);
    }

    @Override // I1.l
    public void flush() {
    }

    @Override // T2.h
    public void g() {
    }

    @Override // E2.d
    public void h(int i5, Serializable serializable) {
        String str;
        switch (i5) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case AbstractC1557c.f15657f /* 5 */:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case AbstractC1557c.f15655d /* 6 */:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case AbstractC1557c.f15654c /* 9 */:
            default:
                str = "";
                break;
            case AbstractC1557c.f15656e /* 10 */:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i5 == 6 || i5 == 7 || i5 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.f311n).setResultCode(i5);
    }

    @Override // O1.y
    public void i() {
        O1.l lVar = (O1.l) this.f311n;
        x1.c.j(lVar.f6250f1);
        Surface surface = lVar.f6250f1;
        C0167v c0167v = lVar.f6240U0;
        Handler handler = c0167v.f2475a;
        if (handler != null) {
            handler.post(new O1.w(c0167v, surface, SystemClock.elapsedRealtime()));
        }
        lVar.f6253i1 = true;
    }

    @Override // T2.h
    public void j(T2.b bVar, Bitmap bitmap, Map map) {
        ((T2.i) this.f311n).l(bVar, bitmap, map, J2.a.b0(bitmap));
    }

    @Override // C.InterfaceC0063a0
    public int k(KeyEvent keyEvent) {
        int i5 = 0;
        if (keyEvent.isShiftPressed() && keyEvent.isCtrlPressed()) {
            long o5 = e3.d.o(keyEvent.getKeyCode());
            if (C1357a.a(o5, AbstractC0096r0.f999i)) {
                i5 = 35;
            } else if (C1357a.a(o5, AbstractC0096r0.f1000j)) {
                i5 = 36;
            } else if (C1357a.a(o5, AbstractC0096r0.f1001k)) {
                i5 = 38;
            } else if (C1357a.a(o5, AbstractC0096r0.f1002l)) {
                i5 = 37;
            }
        } else if (keyEvent.isCtrlPressed()) {
            long o6 = e3.d.o(keyEvent.getKeyCode());
            if (C1357a.a(o6, AbstractC0096r0.f999i)) {
                i5 = 4;
            } else if (C1357a.a(o6, AbstractC0096r0.f1000j)) {
                i5 = 3;
            } else if (C1357a.a(o6, AbstractC0096r0.f1001k)) {
                i5 = 6;
            } else if (C1357a.a(o6, AbstractC0096r0.f1002l)) {
                i5 = 5;
            } else if (C1357a.a(o6, AbstractC0096r0.f993c)) {
                i5 = 20;
            } else if (C1357a.a(o6, AbstractC0096r0.f1010t)) {
                i5 = 23;
            } else if (C1357a.a(o6, AbstractC0096r0.f1009s)) {
                i5 = 22;
            } else if (C1357a.a(o6, AbstractC0096r0.f998h)) {
                i5 = 43;
            }
        } else if (keyEvent.isShiftPressed()) {
            long o7 = e3.d.o(keyEvent.getKeyCode());
            if (C1357a.a(o7, AbstractC0096r0.f1005o)) {
                i5 = 41;
            } else if (C1357a.a(o7, AbstractC0096r0.f1006p)) {
                i5 = 42;
            }
        } else if (keyEvent.isAltPressed()) {
            long o8 = e3.d.o(keyEvent.getKeyCode());
            if (C1357a.a(o8, AbstractC0096r0.f1009s)) {
                i5 = 24;
            } else if (C1357a.a(o8, AbstractC0096r0.f1010t)) {
                i5 = 25;
            }
        }
        return i5 == 0 ? ((InterfaceC0063a0) this.f311n).k(keyEvent) : i5;
    }

    public void l(Object obj, Object obj2) {
        m.x xVar = (m.x) this.f311n;
        int d5 = xVar.d(obj);
        boolean z4 = d5 < 0;
        Object obj3 = z4 ? null : xVar.f11632c[d5];
        if (obj3 != null) {
            if (obj3 instanceof C0987A) {
                ((C0987A) obj3).a(obj2);
            } else if (obj3 != obj2) {
                C0987A c0987a = new C0987A();
                c0987a.a(obj3);
                c0987a.a(obj2);
                obj2 = c0987a;
            }
            obj2 = obj3;
        }
        if (!z4) {
            xVar.f11632c[d5] = obj2;
            return;
        }
        int i5 = ~d5;
        xVar.f11631b[i5] = obj;
        xVar.f11632c[i5] = obj2;
    }

    @Override // O1.y
    public void m() {
        ((O1.l) this.f311n).L0(0, 1);
    }

    public N2.i n() {
        N2.d g5;
        G1.A a5 = (G1.A) this.f311n;
        N2.g gVar = (N2.g) a5.f2693d;
        synchronized (gVar) {
            a5.b(true);
            g5 = gVar.g(((N2.c) a5.f2691b).f5981a);
        }
        if (g5 != null) {
            return new N2.i(g5);
        }
        return null;
    }

    public androidx.lifecycle.O o(C3.f fVar) {
        String D4 = e3.g.D(fVar);
        if (D4 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels".toString());
        }
        return ((B2.C) this.f311n).Q(fVar, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(D4));
    }

    public Object p(Y3.g gVar, c4.n nVar) {
        C3.l.f(gVar, "descriptor");
        Map map = (Map) ((ConcurrentHashMap) this.f311n).get(gVar);
        Object obj = map != null ? map.get(nVar) : null;
        if (obj == null) {
            return null;
        }
        return obj;
    }

    public U0 q() {
        C1049j a5 = C1049j.a();
        if (a5.b() == 1) {
            return new P0.l(true);
        }
        C0357i0 Q4 = C0346d.Q(Boolean.FALSE, N.V.f5595s);
        P0.h hVar = new P0.h(Q4, this);
        a5.f11844a.writeLock().lock();
        try {
            if (a5.f11846c != 1 && a5.f11846c != 2) {
                a5.f11845b.add(hVar);
                a5.f11844a.writeLock().unlock();
                return Q4;
            }
            a5.f11847d.post(new RunnableC1047h(Arrays.asList(hVar), a5.f11846c, null));
            a5.f11844a.writeLock().unlock();
            return Q4;
        } catch (Throwable th) {
            a5.f11844a.writeLock().unlock();
            throw th;
        }
    }

    public void r(Exception exc) {
        x1.c.o("MediaCodecAudioRenderer", "Audio sink error", exc);
        C0167v c0167v = ((F1.Y) this.f311n).f2381T0;
        Handler handler = c0167v.f2475a;
        if (handler != null) {
            handler.post(new RunnableC0163q(c0167v, exc, 1));
        }
    }

    public boolean s(long j5, C0188q c0188q) {
        C0081j0 c0081j0;
        G.P p4 = (G.P) this.f311n;
        if (!p4.j() || p4.l().f5906a.f2873a.length() == 0 || (c0081j0 = p4.f2557d) == null || c0081j0.d() == null) {
            return false;
        }
        G(p4.l(), j5, false, c0188q);
        return true;
    }

    @Override // I1.l
    public void shutdown() {
    }

    @Override // I1.l
    public void start() {
    }

    public void t() {
    }

    public boolean u(long j5, C0188q c0188q) {
        C0081j0 c0081j0;
        G.P p4 = (G.P) this.f311n;
        if (!p4.j() || p4.l().f5906a.f2873a.length() == 0 || (c0081j0 = p4.f2557d) == null || c0081j0.d() == null) {
            return false;
        }
        e0.o oVar = p4.f2563j;
        if (oVar != null) {
            oVar.b();
        }
        p4.f2566m = j5;
        p4.f2571r = -1;
        p4.h(true);
        G(p4.l(), p4.f2566m, true, c0188q);
        return true;
    }

    public void v(String str, Bitmap bitmap) {
        Integer num = (Integer) S.f176p.get(str);
        if (num != null && num.intValue() != 2) {
            throw new IllegalArgumentException(B1.s.i("The ", str, " key cannot be used to put a Bitmap"));
        }
        ((Bundle) this.f311n).putParcelable(str, bitmap);
    }

    public void w(long j5, String str) {
        Integer num = (Integer) S.f176p.get(str);
        if (num != null && num.intValue() != 0) {
            throw new IllegalArgumentException(B1.s.i("The ", str, " key cannot be used to put a long"));
        }
        ((Bundle) this.f311n).putLong(str, j5);
    }

    @Override // E2.d
    public void x() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    public void y(String str, s0 s0Var) {
        Object obj;
        Integer num = (Integer) S.f176p.get(str);
        if (num != null && num.intValue() != 3) {
            throw new IllegalArgumentException(B1.s.i("The ", str, " key cannot be used to put a Rating"));
        }
        if (s0Var.f307p == null) {
            boolean e5 = s0Var.e();
            int i5 = s0Var.f305n;
            if (e5) {
                boolean z4 = false;
                float f5 = s0Var.f306o;
                switch (i5) {
                    case 1:
                        if (i5 == 1) {
                            z4 = f5 == 1.0f;
                        }
                        s0Var.f307p = Rating.newHeartRating(z4);
                        break;
                    case 2:
                        if (i5 == 2) {
                            z4 = f5 == 1.0f;
                        }
                        s0Var.f307p = Rating.newThumbRating(z4);
                        break;
                    case 3:
                    case 4:
                    case AbstractC1557c.f15657f /* 5 */:
                        s0Var.f307p = Rating.newStarRating(i5, s0Var.d());
                        break;
                    case AbstractC1557c.f15655d /* 6 */:
                        if (i5 != 6 || !s0Var.e()) {
                            f5 = -1.0f;
                        }
                        s0Var.f307p = Rating.newPercentageRating(f5);
                        break;
                    default:
                        obj = null;
                        break;
                }
                ((Bundle) this.f311n).putParcelable(str, (Parcelable) obj);
            }
            s0Var.f307p = Rating.newUnratedRating(i5);
        }
        obj = s0Var.f307p;
        ((Bundle) this.f311n).putParcelable(str, (Parcelable) obj);
    }

    public void z(String str, String str2) {
        Integer num = (Integer) S.f176p.get(str);
        if (num != null && num.intValue() != 1) {
            throw new IllegalArgumentException(B1.s.i("The ", str, " key cannot be used to put a String"));
        }
        ((Bundle) this.f311n).putCharSequence(str, str2);
    }

    public C0032v(androidx.lifecycle.U u4, androidx.lifecycle.Q q5, r1.b bVar) {
        C3.l.f(u4, "store");
        C3.l.f(bVar, "defaultCreationExtras");
        this.f311n = new B2.C(u4, q5, bVar);
    }

    public C0032v(int i5) {
        C0045i c0045i;
        switch (i5) {
            case AbstractC1557c.f15656e /* 10 */:
                this.f311n = new C0188q(7);
                return;
            case 12:
                this.f311n = new d.F(17);
                return;
            case 13:
                if (Build.VERSION.SDK_INT >= 28) {
                    c0045i = new C0045i(12);
                } else {
                    c0045i = new C0045i(13);
                }
                this.f311n = c0045i;
                return;
            case 19:
                this.f311n = new SparseArray(10);
                return;
            case 20:
                this.f311n = AbstractC0990D.d();
                return;
            case 28:
                this.f311n = new ConcurrentHashMap(16);
                return;
            case 29:
                TimeUnit timeUnit = TimeUnit.MINUTES;
                C3.l.f(timeUnit, "timeUnit");
                this.f311n = new i4.k(h4.d.f9960i, timeUnit);
                return;
            default:
                this.f311n = new Bundle();
                return;
        }
    }
}
