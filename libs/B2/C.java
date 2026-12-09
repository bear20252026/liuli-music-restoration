package B2;

import A1.InterfaceC0007h;
import A2.C0019h;
import G.C0188q;
import I1.C0213a;
import N.AbstractC0342b;
import N.U0;
import Q1.C0439k;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.os.SystemClock;
import android.text.TextPaint;
import android.util.Log;
import android.util.SparseArray;
import android.view.Surface;
import android.view.View;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import c1.AbstractC0564d;
import c1.AbstractC0565e;
import c3.AbstractC0576E;
import c3.AbstractC0582K;
import c3.AbstractC0584M;
import c3.AbstractC0586O;
import c3.AbstractC0614r;
import c3.C0580I;
import c3.f0;
import c3.u0;
import com.liuli.music.R;
import d1.AbstractC0640a;
import h1.C0792h;
import i0.C0809b;
import j0.C0839b;
import j3.C0853D;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import m.AbstractC0990D;
import m.AbstractC1006k;
import m.C1007l;
import m1.C1043d;
import m1.C1055p;
import m1.C1058s;
import m1.C1059t;
import m1.InterfaceC1046g;
import m1.InterfaceC1053n;
import n.AbstractC1140a;
import n1.C1143a;
import n2.InterfaceC1149d;
import p3.AbstractC1291E;
import p3.C1305m;
import s.C1415b;
import s0.C1472g;
import u1.AbstractC1521h;
import u1.C1529p;
import u1.C1530q;
import u1.C1537y;
import v.AbstractC1557c;
import v1.C1581b;
import v2.C1584c;
import w0.InterfaceC1650t;
import w1.C1658b;
import w2.C1668G;
import w2.InterfaceC1662A;
import z2.C1879c0;
import z2.C1916u0;

/* loaded from: classes.dex */
public final class C implements I1.k, U2.e, Q1.q, InterfaceC1149d, InterfaceC1662A {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f449n;

    /* renamed from: o, reason: collision with root package name */
    public Object f450o;

    /* renamed from: p, reason: collision with root package name */
    public Object f451p;

    /* renamed from: q, reason: collision with root package name */
    public Object f452q;

    public /* synthetic */ C(Object obj, Object obj2, Object obj3, int i5) {
        this.f449n = i5;
        this.f450o = obj;
        this.f451p = obj2;
        this.f452q = obj3;
    }

    public static G1.g C(C1537y c1537y) {
        A1.q qVar = new A1.q(0);
        qVar.f108r = null;
        Uri uri = c1537y.f15542b;
        G1.A a5 = new G1.A(uri == null ? null : uri.toString(), c1537y.f15546f, qVar);
        AbstractC0584M abstractC0584M = c1537y.f15543c;
        AbstractC0586O abstractC0586O = abstractC0584M.f8810n;
        if (abstractC0586O == null) {
            abstractC0586O = abstractC0584M.b();
            abstractC0584M.f8810n = abstractC0586O;
        }
        u0 it = abstractC0586O.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            synchronized (((HashMap) a5.f2693d)) {
                ((HashMap) a5.f2693d).put(str, str2);
            }
        }
        HashMap hashMap = new HashMap();
        UUID uuid = AbstractC1521h.f15228a;
        C0045i c0045i = new C0045i(15);
        UUID uuid2 = c1537y.f15541a;
        uuid2.getClass();
        boolean z4 = c1537y.f15544d;
        boolean z5 = c1537y.f15545e;
        int[] P4 = e4.l.P(c1537y.f15547g);
        int length = P4.length;
        for (int i5 = 0; i5 < length; i5++) {
            int i6 = P4[i5];
            x1.c.d(i6 == 2 || i6 == 1);
        }
        G1.g gVar = new G1.g(uuid2, a5, hashMap, z4, (int[]) P4.clone(), z5, c0045i, 300000L);
        byte[] bArr = c1537y.f15548h;
        byte[] copyOf = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        x1.c.i(gVar.f2739m.isEmpty());
        gVar.f2748v = 0;
        gVar.f2749w = copyOf;
        return gVar;
    }

    public static final void x(C c5, Network network, boolean z4) {
        boolean z5;
        Network[] allNetworks = ((ConnectivityManager) c5.f450o).getAllNetworks();
        int length = allNetworks.length;
        boolean z6 = false;
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                break;
            }
            Network network2 = allNetworks[i5];
            if (C3.l.a(network2, network)) {
                z5 = z4;
            } else {
                NetworkCapabilities networkCapabilities = ((ConnectivityManager) c5.f450o).getNetworkCapabilities(network2);
                z5 = networkCapabilities != null && networkCapabilities.hasCapability(12);
            }
            if (z5) {
                z6 = true;
                break;
            }
            i5++;
        }
        Z2.k kVar = (Z2.k) c5.f451p;
        synchronized (kVar) {
            try {
                if (((K2.l) kVar.f8028n.get()) != null) {
                    kVar.f8032r = z6;
                } else {
                    kVar.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public RemoteViews A(int i5) {
        boolean z4;
        int i6;
        ((Z0.e) this.f450o).f7961a.getResources();
        RemoteViews remoteViews = new RemoteViews(((Z0.e) this.f450o).f7961a.getPackageName(), i5);
        ((Z0.e) this.f450o).getClass();
        if (((Z0.e) this.f450o).f7968h != null) {
            remoteViews.setViewVisibility(R.id.icon, 0);
            remoteViews.setImageViewBitmap(R.id.icon, B(((Z0.e) this.f450o).f7968h, 0, 0));
        }
        CharSequence charSequence = ((Z0.e) this.f450o).f7965e;
        if (charSequence != null) {
            remoteViews.setTextViewText(R.id.title, charSequence);
        }
        CharSequence charSequence2 = ((Z0.e) this.f450o).f7966f;
        if (charSequence2 != null) {
            remoteViews.setTextViewText(R.id.text, charSequence2);
            z4 = true;
        } else {
            z4 = false;
        }
        ((Z0.e) this.f450o).getClass();
        ((Z0.e) this.f450o).getClass();
        remoteViews.setViewVisibility(R.id.info, 8);
        ((Z0.e) this.f450o).getClass();
        Z0.e eVar = (Z0.e) this.f450o;
        if ((eVar.f7969i ? eVar.f7978r.when : 0L) != 0) {
            if (eVar.f7970j) {
                remoteViews.setViewVisibility(R.id.chronometer, 0);
                Z0.e eVar2 = (Z0.e) this.f450o;
                remoteViews.setLong(R.id.chronometer, "setBase", (SystemClock.elapsedRealtime() - System.currentTimeMillis()) + (eVar2.f7969i ? eVar2.f7978r.when : 0L));
                remoteViews.setBoolean(R.id.chronometer, "setStarted", true);
                ((Z0.e) this.f450o).getClass();
            } else {
                remoteViews.setViewVisibility(R.id.time, 0);
                Z0.e eVar3 = (Z0.e) this.f450o;
                remoteViews.setLong(R.id.time, "setTime", eVar3.f7969i ? eVar3.f7978r.when : 0L);
            }
            i6 = 0;
        } else {
            i6 = 8;
        }
        remoteViews.setViewVisibility(R.id.right_side, i6);
        remoteViews.setViewVisibility(R.id.line3, z4 ? 0 : 8);
        return remoteViews;
    }

    public Bitmap B(IconCompat iconCompat, int i5, int i6) {
        Object obj;
        Resources resources;
        Context context = ((Z0.e) this.f450o).f7961a;
        if (iconCompat.f8506a == 2 && (obj = iconCompat.f8507b) != null) {
            String str = (String) obj;
            if (str.contains(":")) {
                String str2 = str.split(":", -1)[1];
                String str3 = str2.split("/", -1)[0];
                String str4 = str2.split("/", -1)[1];
                String str5 = str.split(":", -1)[0];
                if ("0_resource_name_obfuscated".equals(str4)) {
                    Log.i("IconCompat", "Found obfuscated resource, not trying to update resource id for it");
                } else {
                    String d5 = iconCompat.d();
                    if ("android".equals(d5)) {
                        resources = Resources.getSystem();
                    } else {
                        PackageManager packageManager = context.getPackageManager();
                        try {
                            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(d5, 8192);
                            if (applicationInfo != null) {
                                resources = packageManager.getResourcesForApplication(applicationInfo);
                            }
                        } catch (PackageManager.NameNotFoundException e5) {
                            Log.e("IconCompat", "Unable to find pkg=" + d5 + " for icon", e5);
                        }
                        resources = null;
                    }
                    int identifier = resources.getIdentifier(str4, str3, str5);
                    if (iconCompat.f8510e != identifier) {
                        Log.i("IconCompat", "Id has changed for " + d5 + " " + str);
                        iconCompat.f8510e = identifier;
                    }
                }
            }
        }
        Drawable b5 = AbstractC0640a.b(AbstractC0640a.c(iconCompat, context), context);
        int intrinsicWidth = i6 == 0 ? b5.getIntrinsicWidth() : i6;
        if (i6 == 0) {
            i6 = b5.getIntrinsicHeight();
        }
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, i6, Bitmap.Config.ARGB_8888);
        b5.setBounds(0, 0, intrinsicWidth, i6);
        if (i5 != 0) {
            b5.mutate().setColorFilter(new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
        }
        b5.draw(new Canvas(createBitmap));
        return createBitmap;
    }

    public boolean D(C0853D c0853d, boolean z4) {
        boolean z5;
        boolean z6;
        C1415b c1415b = (C1415b) this.f451p;
        if (!c1415b.a((C1007l) c0853d.f10393n, (InterfaceC1650t) this.f450o, c0853d, z4)) {
            return false;
        }
        P.d dVar = c1415b.f14401a;
        int i5 = dVar.f6367p;
        if (i5 > 0) {
            Object[] objArr = dVar.f6365n;
            int i6 = 0;
            z5 = false;
            do {
                z5 = ((C1472g) objArr[i6]).h(c0853d, z4) || z5;
                i6++;
            } while (i6 < i5);
        } else {
            z5 = false;
        }
        int i7 = dVar.f6367p;
        if (i7 > 0) {
            Object[] objArr2 = dVar.f6365n;
            int i8 = 0;
            z6 = false;
            do {
                z6 = ((C1472g) objArr2[i8]).g(c0853d) || z6;
                i8++;
            } while (i8 < i7);
        } else {
            z6 = false;
        }
        c1415b.c(c0853d);
        return z6 || z5;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object E(long r8, long r10, s3.InterfaceC1488d r12) {
        /*
            r7 = this;
            boolean r0 = r12 instanceof r0.C1379b
            if (r0 == 0) goto L14
            r0 = r12
            r0.b r0 = (r0.C1379b) r0
            int r1 = r0.f14046p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f14046p = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            r0.b r0 = new r0.b
            r0.<init>(r7, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.f14044n
            t3.a r0 = t3.a.f14864n
            int r1 = r6.f14046p
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            e3.d.a0(r12)
            goto L53
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            e3.d.a0(r12)
            java.lang.Object r12 = r7.f450o
            r0.f r12 = (r0.f) r12
            r1 = 0
            if (r12 == 0) goto L46
            boolean r3 = r12.f7945z
            if (r3 == 0) goto L46
            y0.o0 r12 = y0.AbstractC1753f.k(r12)
            r1 = r12
            r0.f r1 = (r0.f) r1
        L46:
            if (r1 == 0) goto L58
            r6.f14046p = r2
            r2 = r8
            r4 = r10
            java.lang.Object r12 = r1.k(r2, r4, r6)
            if (r12 != r0) goto L53
            return r0
        L53:
            T0.o r12 = (T0.o) r12
            long r8 = r12.f7213a
            goto L5a
        L58:
            r8 = 0
        L5a:
            T0.o r10 = new T0.o
            r10.<init>(r8)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C.E(long, long, s3.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object F(long r6, s3.InterfaceC1488d r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof r0.c
            if (r0 == 0) goto L13
            r0 = r8
            r0.c r0 = (r0.c) r0
            int r1 = r0.f14049p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14049p = r1
            goto L18
        L13:
            r0.c r0 = new r0.c
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f14047n
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f14049p
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            e3.d.a0(r8)
            goto L4f
        L27:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2f:
            e3.d.a0(r8)
            java.lang.Object r8 = r5.f450o
            r0.f r8 = (r0.f) r8
            r2 = 0
            if (r8 == 0) goto L44
            boolean r4 = r8.f7945z
            if (r4 == 0) goto L44
            y0.o0 r8 = y0.AbstractC1753f.k(r8)
            r2 = r8
            r0.f r2 = (r0.f) r2
        L44:
            if (r2 == 0) goto L54
            r0.f14049p = r3
            java.lang.Object r8 = r2.g0(r6, r0)
            if (r8 != r1) goto L4f
            return r1
        L4f:
            T0.o r8 = (T0.o) r8
            long r6 = r8.f7213a
            goto L56
        L54:
            r6 = 0
        L56:
            T0.o r8 = new T0.o
            r8.<init>(r6)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C.F(long, s3.d):java.lang.Object");
    }

    public RemoteViews G(Z0.d dVar) {
        boolean z4 = dVar.f7960g == null;
        RemoteViews remoteViews = new RemoteViews(((Z0.e) this.f450o).f7961a.getPackageName(), R.layout.media3_notification_media_action);
        IconCompat a5 = dVar.a();
        if (a5 != null) {
            remoteViews.setImageViewResource(R.id.action0, a5.c());
        }
        if (!z4) {
            remoteViews.setOnClickPendingIntent(R.id.action0, dVar.f7960g);
        }
        remoteViews.setContentDescription(R.id.action0, dVar.f7959f);
        return remoteViews;
    }

    public Object H() {
        long id = Thread.currentThread().getId();
        if (id == AbstractC0342b.f5603a) {
            return this.f452q;
        }
        V.e eVar = (V.e) ((AtomicReference) this.f450o).get();
        int a5 = eVar.a(id);
        if (a5 >= 0) {
            return eVar.f7329c[a5];
        }
        return null;
    }

    public g0.r I() {
        return ((C0809b) this.f452q).f9973n.f9971c;
    }

    public O0.b J() {
        LocaleList localeList = LocaleList.getDefault();
        synchronized (((C0045i) this.f452q)) {
            try {
                O0.b bVar = (O0.b) this.f451p;
                if (bVar != null && localeList == ((LocaleList) this.f450o)) {
                    return bVar;
                }
                int size = localeList.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i5 = 0; i5 < size; i5++) {
                    arrayList.add(new O0.a(localeList.get(i5)));
                }
                O0.b bVar2 = new O0.b(arrayList);
                this.f450o = localeList;
                this.f451p = bVar2;
                return bVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // Q1.q
    public void K(Q1.C c5) {
        ((Q1.q) this.f450o).K(c5);
    }

    public long L() {
        C0439k c0439k = (C0439k) this.f452q;
        if (c0439k != null) {
            return c0439k.f6622q;
        }
        return -1L;
    }

    public T0.b M() {
        return ((C0809b) this.f452q).f9973n.f9969a;
    }

    public C0839b N() {
        return (C0839b) this.f451p;
    }

    public T0.k O() {
        return ((C0809b) this.f452q).f9973n.f9970b;
    }

    public long P() {
        return ((C0809b) this.f452q).f9973n.f9972d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public androidx.lifecycle.O Q(C3.f fVar, String str) {
        androidx.lifecycle.O a5;
        C3.l.f(str, "key");
        androidx.lifecycle.U u4 = (androidx.lifecycle.U) this.f450o;
        u4.getClass();
        LinkedHashMap linkedHashMap = u4.f8559a;
        androidx.lifecycle.O o5 = (androidx.lifecycle.O) linkedHashMap.get(str);
        boolean c5 = fVar.c(o5);
        androidx.lifecycle.Q q5 = (androidx.lifecycle.Q) this.f451p;
        if (c5) {
            if (q5 instanceof androidx.lifecycle.T) {
                C3.l.c(o5);
                ((androidx.lifecycle.T) q5).d(o5);
            }
            C3.l.d(o5, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
            return o5;
        }
        r1.d dVar = new r1.d((r1.b) this.f452q);
        dVar.f14065a.put(t1.d.f14801a, str);
        C3.l.f(q5, "factory");
        try {
            try {
                a5 = q5.c(fVar, dVar);
            } catch (AbstractMethodError unused) {
                a5 = q5.b(m4.l.u(fVar), dVar);
            }
        } catch (AbstractMethodError unused2) {
            a5 = q5.a(m4.l.u(fVar));
        }
        C3.l.f(a5, "viewModel");
        androidx.lifecycle.O o6 = (androidx.lifecycle.O) linkedHashMap.put(str, a5);
        if (o6 != null) {
            o6.b();
        }
        return a5;
    }

    public boolean R(CharSequence charSequence, int i5, int i6, C1059t c1059t) {
        if ((c1059t.f11885c & 3) == 0) {
            InterfaceC1046g interfaceC1046g = (InterfaceC1046g) this.f452q;
            C1143a c5 = c1059t.c();
            int a5 = c5.a(8);
            if (a5 != 0) {
                ((ByteBuffer) c5.f12717q).getShort(a5 + c5.f12714n);
            }
            C1043d c1043d = (C1043d) interfaceC1046g;
            c1043d.getClass();
            ThreadLocal threadLocal = C1043d.f11834b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i5 < i6) {
                sb.append(charSequence.charAt(i5));
                i5++;
            }
            TextPaint textPaint = c1043d.f11835a;
            String sb2 = sb.toString();
            int i7 = AbstractC0565e.f8771a;
            boolean a6 = AbstractC0564d.a(textPaint, sb2);
            int i8 = c1059t.f11885c & 4;
            c1059t.f11885c = a6 ? i8 | 2 : i8 | 1;
        }
        return (c1059t.f11885c & 3) == 2;
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [c3.H, c3.E] */
    public void S(InterfaceC0007h interfaceC0007h, Uri uri, Map map, long j5, long j6, Q1.q qVar) {
        boolean z4;
        boolean z5 = true;
        C0439k c0439k = new C0439k(interfaceC0007h, j5, j6);
        this.f452q = c0439k;
        if (((Q1.o) this.f451p) != null) {
            return;
        }
        Q1.o[] j7 = ((Q1.r) this.f450o).j(uri, map);
        int length = j7.length;
        C0580I c0580i = AbstractC0582K.f8806o;
        AbstractC0614r.e(length, "expectedSize");
        ?? abstractC0576E = new AbstractC0576E(length);
        if (j7.length == 1) {
            this.f451p = j7[0];
        } else {
            int length2 = j7.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length2) {
                    break;
                }
                Q1.o oVar = j7[i5];
                try {
                } catch (EOFException unused) {
                    z4 = ((Q1.o) this.f451p) != null || c0439k.f6622q == j5;
                } catch (Throwable th) {
                    if (((Q1.o) this.f451p) == null && c0439k.f6622q != j5) {
                        z5 = false;
                    }
                    x1.c.i(z5);
                    c0439k.f6624s = 0;
                    throw th;
                }
                if (oVar.e(c0439k)) {
                    this.f451p = oVar;
                    c0439k.f6624s = 0;
                    break;
                } else {
                    abstractC0576E.d(oVar.f());
                    z4 = ((Q1.o) this.f451p) != null || c0439k.f6622q == j5;
                    x1.c.i(z4);
                    c0439k.f6624s = 0;
                    i5++;
                }
            }
            if (((Q1.o) this.f451p) == null) {
                StringBuilder sb = new StringBuilder("None of the available extractors (");
                Q1.n nVar = new Q1.n(", ");
                Iterator it = AbstractC0614r.x(new C0188q(8), AbstractC0582K.l(j7)).iterator();
                StringBuilder sb2 = new StringBuilder();
                nVar.c(sb2, it);
                sb.append(sb2.toString());
                sb.append(") could read the stream.");
                String sb3 = sb.toString();
                uri.getClass();
                f0 h5 = abstractC0576E.h();
                u1.N n5 = new u1.N(sb3, null, false, 1);
                AbstractC0582K.k(h5);
                throw n5;
            }
        }
        ((Q1.o) this.f451p).m(qVar);
    }

    public boolean T() {
        C c5;
        return ((U0) this.f450o).getValue() != this.f452q || ((c5 = (C) this.f451p) != null && c5.T());
    }

    public Object U(CharSequence charSequence, int i5, int i6, int i7, boolean z4, InterfaceC1053n interfaceC1053n) {
        char c5;
        C1058s c1058s = null;
        C1055p c1055p = new C1055p((C1058s) ((D2.a) this.f451p).f1762q, false, null);
        int codePointAt = Character.codePointAt(charSequence, i5);
        int i8 = 0;
        boolean z5 = true;
        int i9 = i5;
        int i10 = i9;
        while (i9 < i6 && i8 < i7 && z5) {
            SparseArray sparseArray = ((C1058s) c1055p.f11865f).f11880a;
            C1058s c1058s2 = sparseArray == null ? c1058s : (C1058s) sparseArray.get(codePointAt);
            if (c1055p.f11861b == 2) {
                if (c1058s2 != null) {
                    c1055p.f11865f = c1058s2;
                    c1055p.f11863d++;
                } else {
                    if (codePointAt == 65038) {
                        c1055p.c();
                    } else if (codePointAt != 65039) {
                        C1058s c1058s3 = (C1058s) c1055p.f11865f;
                        if (c1058s3.f11881b != null) {
                            if (c1055p.f11863d != 1) {
                                c1055p.f11866g = c1058s3;
                                c1055p.c();
                            } else if (c1055p.d()) {
                                c1055p.f11866g = (C1058s) c1055p.f11865f;
                                c1055p.c();
                            } else {
                                c1055p.c();
                            }
                            c5 = 3;
                        } else {
                            c1055p.c();
                        }
                    }
                    c5 = 1;
                }
                c5 = 2;
            } else if (c1058s2 == null) {
                c1055p.c();
                c5 = 1;
            } else {
                c1055p.f11861b = 2;
                c1055p.f11865f = c1058s2;
                c1055p.f11863d = 1;
                c5 = 2;
            }
            c1055p.f11862c = codePointAt;
            if (c5 != 1) {
                if (c5 == 2) {
                    int charCount = Character.charCount(codePointAt) + i9;
                    if (charCount < i6) {
                        codePointAt = Character.codePointAt(charSequence, charCount);
                    }
                    i9 = charCount;
                } else if (c5 == 3) {
                    if (z4 || !R(charSequence, i10, i9, ((C1058s) c1055p.f11866g).f11881b)) {
                        z5 = interfaceC1053n.i(charSequence, i10, i9, ((C1058s) c1055p.f11866g).f11881b);
                        i8++;
                    }
                }
                c1058s = null;
            } else {
                i9 = Character.charCount(Character.codePointAt(charSequence, i10)) + i10;
                if (i9 < i6) {
                    codePointAt = Character.codePointAt(charSequence, i9);
                }
            }
            i10 = i9;
            c1058s = null;
        }
        if (c1055p.f11861b == 2 && ((C1058s) c1055p.f11865f).f11881b != null && ((c1055p.f11863d > 1 || c1055p.d()) && i8 < i7 && z5 && (z4 || !R(charSequence, i10, i9, ((C1058s) c1055p.f11865f).f11881b)))) {
            interfaceC1053n.i(charSequence, i10, i9, ((C1058s) c1055p.f11865f).f11881b);
        }
        return interfaceC1053n.e();
    }

    public void V(Object obj) {
        boolean z4;
        long id = Thread.currentThread().getId();
        if (id == AbstractC0342b.f5603a) {
            this.f452q = obj;
            return;
        }
        synchronized (this.f451p) {
            V.e eVar = (V.e) ((AtomicReference) this.f450o).get();
            int a5 = eVar.a(id);
            if (a5 < 0) {
                z4 = false;
            } else {
                eVar.f7329c[a5] = obj;
                z4 = true;
            }
            if (z4) {
                return;
            }
            ((AtomicReference) this.f450o).set(eVar.b(id, obj));
        }
    }

    public void W(g0.r rVar) {
        ((C0809b) this.f452q).f9973n.f9971c = rVar;
    }

    public void X(T0.b bVar) {
        ((C0809b) this.f452q).f9973n.f9969a = bVar;
    }

    public void Y(C0839b c0839b) {
        this.f451p = c0839b;
    }

    public void Z(T0.k kVar) {
        ((C0809b) this.f452q).f9973n.f9970b = kVar;
    }

    @Override // I1.k
    public void a() {
        MediaCodec mediaCodec = (MediaCodec) this.f450o;
        this.f451p = null;
        this.f452q = null;
        try {
            int i5 = x1.y.f16720a;
            if (i5 >= 30 && i5 < 33) {
                mediaCodec.stop();
            }
        } finally {
            mediaCodec.release();
        }
    }

    public void a0(int... iArr) {
        this.f452q = iArr;
    }

    @Override // I1.k
    public void b(int i5, int i6, int i7, long j5) {
        ((MediaCodec) this.f450o).queueInputBuffer(i5, 0, i6, j5, i7);
    }

    public void b0(long j5) {
        ((C0809b) this.f452q).f9973n.f9972d = j5;
    }

    @Override // w2.InterfaceC1662A
    public void c(x1.r rVar) {
        long d5;
        long j5;
        x1.c.j((x1.w) this.f451p);
        int i5 = x1.y.f16720a;
        x1.w wVar = (x1.w) this.f451p;
        synchronized (wVar) {
            try {
                long j6 = wVar.f16718c;
                d5 = j6 != -9223372036854775807L ? j6 + wVar.f16717b : wVar.d();
            } finally {
            }
        }
        x1.w wVar2 = (x1.w) this.f451p;
        synchronized (wVar2) {
            j5 = wVar2.f16717b;
        }
        if (d5 == -9223372036854775807L || j5 == -9223372036854775807L) {
            return;
        }
        C1530q c1530q = (C1530q) this.f450o;
        if (j5 != c1530q.f15483s) {
            C1529p a5 = c1530q.a();
            a5.f15411r = j5;
            C1530q c1530q2 = new C1530q(a5);
            this.f450o = c1530q2;
            ((Q1.I) this.f452q).d(c1530q2);
        }
        int a6 = rVar.a();
        ((Q1.I) this.f452q).c(rVar, a6, 0);
        ((Q1.I) this.f452q).b(d5, 1, a6, 0, null);
    }

    public void c0() {
        W.j jVar = (W.j) this.f450o;
        LinkedHashMap linkedHashMap = jVar.f7547c;
        String str = (String) this.f451p;
        List list = (List) linkedHashMap.remove(str);
        if (list != null) {
            list.remove((B3.a) this.f452q);
        }
        if (list == null || !(!list.isEmpty())) {
            return;
        }
        jVar.f7547c.put(str, list);
    }

    @Override // w2.InterfaceC1662A
    public void d(x1.w wVar, Q1.q qVar, C1668G c1668g) {
        this.f451p = wVar;
        c1668g.a();
        c1668g.b();
        Q1.I z4 = qVar.z(c1668g.f16219d, 5);
        this.f452q = z4;
        z4.d((C1530q) this.f450o);
    }

    @Override // I1.k
    public void e(Bundle bundle) {
        ((MediaCodec) this.f450o).setParameters(bundle);
    }

    @Override // I1.k
    public void f(int i5, C1.c cVar, long j5, int i6) {
        ((MediaCodec) this.f450o).queueSecureInputBuffer(i5, 0, cVar.f1138i, j5, i6);
    }

    @Override // I1.k
    public void flush() {
        ((MediaCodec) this.f450o).flush();
    }

    @Override // I1.k
    public int g(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            MediaCodec mediaCodec = (MediaCodec) this.f450o;
            dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
            if (dequeueOutputBuffer == -3 && x1.y.f16720a < 21) {
                this.f452q = mediaCodec.getOutputBuffers();
            }
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // n2.InterfaceC1149d
    public int h(long j5) {
        long[] jArr = (long[]) this.f452q;
        int b5 = x1.y.b(jArr, j5, false);
        if (b5 < jArr.length) {
            return b5;
        }
        return -1;
    }

    @Override // I1.k
    public void i(long j5, int i5) {
        ((MediaCodec) this.f450o).releaseOutputBuffer(i5, j5);
    }

    @Override // I1.k
    public void j(int i5, boolean z4) {
        ((MediaCodec) this.f450o).releaseOutputBuffer(i5, z4);
    }

    @Override // Q1.q
    public void k() {
        ((Q1.q) this.f450o).k();
    }

    @Override // I1.k
    public void l(int i5) {
        ((MediaCodec) this.f450o).setVideoScalingMode(i5);
    }

    @Override // n2.InterfaceC1149d
    public long m(int i5) {
        x1.c.d(i5 >= 0);
        long[] jArr = (long[]) this.f452q;
        x1.c.d(i5 < jArr.length);
        return jArr[i5];
    }

    @Override // U2.e
    public boolean n() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f450o;
        for (Network network : connectivityManager.getAllNetworks()) {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            if (networkCapabilities != null && networkCapabilities.hasCapability(12)) {
                return true;
            }
        }
        return false;
    }

    @Override // I1.k
    public MediaFormat o() {
        return ((MediaCodec) this.f450o).getOutputFormat();
    }

    @Override // I1.k
    public void p(O1.k kVar, Handler handler) {
        ((MediaCodec) this.f450o).setOnFrameRenderedListener(new C0213a(this, kVar, 1), handler);
    }

    @Override // I1.k
    public ByteBuffer q(int i5) {
        return x1.y.f16720a >= 21 ? ((MediaCodec) this.f450o).getInputBuffer(i5) : ((ByteBuffer[]) this.f451p)[i5];
    }

    @Override // I1.k
    public void r(Surface surface) {
        ((MediaCodec) this.f450o).setOutputSurface(surface);
    }

    @Override // I1.k
    public ByteBuffer s(int i5) {
        return x1.y.f16720a >= 21 ? ((MediaCodec) this.f450o).getOutputBuffer(i5) : ((ByteBuffer[]) this.f452q)[i5];
    }

    @Override // U2.e
    public void shutdown() {
        ((ConnectivityManager) this.f450o).unregisterNetworkCallback((U2.f) this.f452q);
    }

    @Override // n2.InterfaceC1149d
    public List t(long j5) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i5 = 0;
        while (true) {
            List list = (List) this.f450o;
            if (i5 >= list.size()) {
                break;
            }
            int i6 = i5 * 2;
            long[] jArr = (long[]) this.f451p;
            if (jArr[i6] <= j5 && j5 < jArr[i6 + 1]) {
                C1584c c1584c = (C1584c) list.get(i5);
                C1658b c1658b = c1584c.f15798a;
                if (c1658b.f16145e == -3.4028235E38f) {
                    arrayList2.add(c1584c);
                } else {
                    arrayList.add(c1658b);
                }
            }
            i5++;
        }
        Collections.sort(arrayList2, new I0.o(15));
        for (int i7 = 0; i7 < arrayList2.size(); i7++) {
            C1658b c1658b2 = ((C1584c) arrayList2.get(i7)).f15798a;
            arrayList.add(new C1658b(c1658b2.f16141a, c1658b2.f16142b, c1658b2.f16143c, c1658b2.f16144d, (-1) - i7, 1, c1658b2.f16147g, c1658b2.f16148h, c1658b2.f16149i, c1658b2.f16154n, c1658b2.f16155o, c1658b2.f16150j, c1658b2.f16151k, c1658b2.f16152l, c1658b2.f16153m, c1658b2.f16156p, c1658b2.f16157q));
        }
        return arrayList;
    }

    public String toString() {
        switch (this.f449n) {
            case 0:
                StringBuilder sb = new StringBuilder("NavDeepLinkRequest{");
                Uri uri = (Uri) this.f450o;
                if (uri != null) {
                    sb.append(" uri=");
                    sb.append(String.valueOf(uri));
                }
                String str = (String) this.f451p;
                if (str != null) {
                    sb.append(" action=");
                    sb.append(str);
                }
                String str2 = (String) this.f452q;
                if (str2 != null) {
                    sb.append(" mimetype=");
                    sb.append(str2);
                }
                sb.append(" }");
                String sb2 = sb.toString();
                C3.l.e(sb2, "sb.toString()");
                return sb2;
            case 12:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.f451p);
                sb3.append('{');
                E.v vVar = (E.v) ((E.v) this.f450o).f1835p;
                String str3 = "";
                while (vVar != null) {
                    Object obj = vVar.f1834o;
                    sb3.append(str3);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb3.append(obj);
                    } else {
                        String deepToString = Arrays.deepToString(new Object[]{obj});
                        sb3.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                    }
                    vVar = (E.v) vVar.f1835p;
                    str3 = ", ";
                }
                sb3.append('}');
                return sb3.toString();
            default:
                return super.toString();
        }
    }

    @Override // I1.k
    public int u() {
        return ((MediaCodec) this.f450o).dequeueInputBuffer(0L);
    }

    @Override // n2.InterfaceC1149d
    public int w() {
        return ((long[]) this.f452q).length;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009b  */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void y(long r21, java.util.List r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C.y(long, java.util.List, boolean):void");
    }

    @Override // Q1.q
    public Q1.I z(int i5, int i6) {
        Q1.q qVar = (Q1.q) this.f450o;
        if (i6 != 3) {
            return qVar.z(i5, i6);
        }
        SparseArray sparseArray = (SparseArray) this.f452q;
        n2.o oVar = (n2.o) sparseArray.get(i5);
        if (oVar != null) {
            return oVar;
        }
        n2.o oVar2 = new n2.o(qVar.z(i5, i6), (n2.k) this.f451p);
        sparseArray.put(i5, oVar2);
        return oVar2;
    }

    public C(androidx.lifecycle.U u4, androidx.lifecycle.Q q5, r1.b bVar) {
        this.f449n = 17;
        C3.l.f(u4, "store");
        C3.l.f(bVar, "extras");
        this.f450o = u4;
        this.f451p = q5;
        this.f452q = bVar;
    }

    public C(ArrayList arrayList) {
        this.f449n = 21;
        this.f450o = Collections.unmodifiableList(new ArrayList(arrayList));
        this.f451p = new long[arrayList.size() * 2];
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            C1584c c1584c = (C1584c) arrayList.get(i5);
            int i6 = i5 * 2;
            long[] jArr = (long[]) this.f451p;
            jArr[i6] = c1584c.f15799b;
            jArr[i6 + 1] = c1584c.f15800c;
        }
        long[] jArr2 = (long[]) this.f451p;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f452q = copyOf;
        Arrays.sort(copyOf);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [m.r, java.lang.Object] */
    public C(InterfaceC1650t interfaceC1650t) {
        this.f449n = 18;
        this.f450o = interfaceC1650t;
        this.f451p = new C1415b(1);
        ?? obj = new Object();
        obj.f11599a = AbstractC0990D.f11539a;
        obj.f11600b = AbstractC1006k.f11572a;
        obj.f11601c = AbstractC1140a.f12706c;
        obj.d(AbstractC0990D.g(10));
        this.f452q = obj;
    }

    public C(int i5) {
        this.f449n = i5;
        switch (i5) {
            case AbstractC1557c.f15657f /* 5 */:
                this.f450o = new AtomicReference(V.f.f7330a);
                this.f451p = new Object();
                return;
            case 7:
                this.f452q = new C0045i(17);
                return;
            case AbstractC1557c.f15654c /* 9 */:
                this.f450o = new WeakHashMap();
                this.f451p = new WeakHashMap();
                this.f452q = new WeakHashMap();
                return;
            case 16:
                this.f451p = new C1305m(4, this);
                return;
            case 20:
                return;
            default:
                this.f450o = new Object();
                return;
        }
    }

    public C(Q1.q qVar, n2.k kVar) {
        this.f449n = 15;
        this.f450o = qVar;
        this.f451p = kVar;
        this.f452q = new SparseArray();
    }

    public C(Intent intent) {
        this.f449n = 0;
        Uri data = intent.getData();
        String action = intent.getAction();
        String type = intent.getType();
        this.f450o = data;
        this.f451p = action;
        this.f452q = type;
    }

    public C(Q1.r rVar) {
        this.f449n = 4;
        this.f450o = rVar;
    }

    public C(View view) {
        this.f449n = 6;
        this.f450o = view;
        this.f451p = AbstractC1291E.t(o3.h.f13143o, new A.b(19, this));
        this.f452q = new C0792h(view);
    }

    public C(C0809b c0809b) {
        this.f449n = 13;
        this.f452q = c0809b;
        this.f450o = new C0792h(3, this);
    }

    public C(ConnectivityManager connectivityManager, Z2.k kVar) {
        this.f449n = 10;
        this.f450o = connectivityManager;
        this.f451p = kVar;
        U2.f fVar = new U2.f(this);
        this.f452q = fVar;
        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), fVar);
    }

    public C(byte[] bArr, g3.w wVar) {
        this.f449n = 24;
        this.f451p = bArr;
        this.f450o = null;
        this.f452q = wVar;
    }

    public C(MediaCodec mediaCodec) {
        this.f449n = 3;
        this.f450o = mediaCodec;
        if (x1.y.f16720a < 21) {
            this.f451p = mediaCodec.getInputBuffers();
            this.f452q = mediaCodec.getOutputBuffers();
        }
    }

    public C(Uri uri, g3.w wVar) {
        this.f449n = 24;
        this.f451p = null;
        this.f450o = uri;
        this.f452q = wVar;
    }

    public C(D2.a aVar, d.F f5, InterfaceC1046g interfaceC1046g, Set set) {
        this.f449n = 14;
        this.f450o = f5;
        this.f451p = aVar;
        this.f452q = interfaceC1046g;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            U(str, 0, str.length(), 1, true, new Q1.n(str, 3));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [v1.g, java.lang.Object] */
    public C(v1.d[] dVarArr) {
        this.f449n = 1;
        F1.a0 a0Var = new F1.a0();
        ?? obj = new Object();
        obj.f15763c = 1.0f;
        obj.f15764d = 1.0f;
        C1581b c1581b = C1581b.f15727e;
        obj.f15765e = c1581b;
        obj.f15766f = c1581b;
        obj.f15767g = c1581b;
        obj.f15768h = c1581b;
        ByteBuffer byteBuffer = v1.d.f15732a;
        obj.f15771k = byteBuffer;
        obj.f15772l = byteBuffer.asShortBuffer();
        obj.f15773m = byteBuffer;
        obj.f15762b = -1;
        v1.d[] dVarArr2 = new v1.d[dVarArr.length + 2];
        this.f450o = dVarArr2;
        System.arraycopy(dVarArr, 0, dVarArr2, 0, dVarArr.length);
        this.f451p = a0Var;
        this.f452q = obj;
        dVarArr2[dVarArr.length] = a0Var;
        dVarArr2[dVarArr.length + 1] = obj;
    }

    public C(String str, int i5) {
        this.f449n = i5;
        switch (i5) {
            case 22:
                C1529p c1529p = new C1529p();
                c1529p.f15406m = u1.M.i(str);
                this.f450o = new C1530q(c1529p);
                return;
            default:
                E.v vVar = new E.v(27, false);
                this.f450o = vVar;
                this.f452q = vVar;
                this.f451p = str;
                return;
        }
    }

    public C(M0.s sVar, C c5) {
        this.f449n = 8;
        this.f450o = sVar;
        this.f451p = c5;
        this.f452q = sVar.f5280n;
    }

    public C(C1879c0 c1879c0) {
        this.f449n = 25;
        this.f452q = c1879c0;
        this.f450o = new C0019h(this);
    }

    public C(C1916u0 c1916u0) {
        this.f449n = 26;
        this.f451p = c1916u0;
    }
}
