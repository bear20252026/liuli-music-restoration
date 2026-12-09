package androidx.compose.ui.platform;

import B3.c;
import B3.e;
import C.C0086m;
import C.H;
import C3.l;
import D0.d;
import F2.f;
import N.AbstractC0371p0;
import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.C0373q0;
import N.C0374r0;
import N.C0389z;
import N.InterfaceC0341a0;
import N.V;
import N.V0;
import W.i;
import W.j;
import W.k;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.F;
import com.liuli.music.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import o3.z;
import q.r;
import q1.AbstractC1359b;
import r.C1370d;
import z0.AbstractC1819g0;
import z0.C1799L;
import z0.C1827k0;
import z0.C1828l;
import z0.C1830m;
import z0.C1842s;
import z0.ComponentCallbacks2C1800M;
import z0.ComponentCallbacks2C1801N;
import z0.W;

/* loaded from: classes.dex */
public final class AndroidCompositionLocals_androidKt {

    /* renamed from: a, reason: collision with root package name */
    public static final C0389z f8489a = new C0389z(C1799L.f17400p, V.f5595s);

    /* renamed from: b, reason: collision with root package name */
    public static final V0 f8490b = new AbstractC0371p0(C1799L.f17401q);

    /* renamed from: c, reason: collision with root package name */
    public static final V0 f8491c = new AbstractC0371p0(C1799L.f17402r);

    /* renamed from: d, reason: collision with root package name */
    public static final V0 f8492d = new AbstractC0371p0(C1799L.f17403s);

    /* renamed from: e, reason: collision with root package name */
    public static final V0 f8493e = new AbstractC0371p0(C1799L.f17404t);

    /* renamed from: f, reason: collision with root package name */
    public static final V0 f8494f = new AbstractC0371p0(C1799L.f17405u);

    public static final void a(C1842s c1842s, e eVar, C0372q c0372q, int i5) {
        LinkedHashMap linkedHashMap;
        boolean z4;
        int i6 = 11;
        c0372q.Z(1396852028);
        int i7 = (i5 & 6) == 0 ? (c0372q.i(c1842s) ? 4 : 2) | i5 : i5;
        if ((i5 & 48) == 0) {
            i7 |= c0372q.i(eVar) ? 32 : 16;
        }
        if ((i7 & 19) == 18 && c0372q.D()) {
            c0372q.S();
        } else {
            Context context = c1842s.getContext();
            Object N4 = c0372q.N();
            Object obj = C0364m.f5651a;
            if (N4 == obj) {
                N4 = C0346d.Q(new Configuration(context.getResources().getConfiguration()), V.f5595s);
                c0372q.h0(N4);
            }
            InterfaceC0341a0 interfaceC0341a0 = (InterfaceC0341a0) N4;
            Object N5 = c0372q.N();
            if (N5 == obj) {
                N5 = new C1370d(i6, interfaceC0341a0);
                c0372q.h0(N5);
            }
            c1842s.setConfigurationChangeObserver((c) N5);
            Object N6 = c0372q.N();
            if (N6 == obj) {
                N6 = new Object();
                c0372q.h0(N6);
            }
            W w4 = (W) N6;
            C1828l viewTreeOwners = c1842s.getViewTreeOwners();
            if (viewTreeOwners == null) {
                throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            }
            Object N7 = c0372q.N();
            f fVar = viewTreeOwners.f17572b;
            if (N7 == obj) {
                Object parent = c1842s.getParent();
                l.d(parent, "null cannot be cast to non-null type android.view.View");
                View view = (View) parent;
                Object tag = view.getTag(R.id.compose_view_saveable_id_tag);
                String str = tag instanceof String ? (String) tag : null;
                if (str == null) {
                    str = String.valueOf(view.getId());
                }
                String str2 = i.class.getSimpleName() + ':' + str;
                F2.e b5 = fVar.b();
                Bundle a5 = b5.a(str2);
                if (a5 != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (String str3 : a5.keySet()) {
                        ArrayList parcelableArrayList = a5.getParcelableArrayList(str3);
                        l.d(parcelableArrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Any?> }");
                        linkedHashMap.put(str3, parcelableArrayList);
                        a5 = a5;
                    }
                } else {
                    linkedHashMap = null;
                }
                C1830m c1830m = C1830m.f17580s;
                V0 v0 = k.f7548a;
                j jVar = new j(linkedHashMap, c1830m);
                try {
                    b5.c(str2, new F(2, jVar));
                    z4 = true;
                } catch (IllegalArgumentException unused) {
                    z4 = false;
                }
                Object c1827k0 = new C1827k0(jVar, new H(z4, b5, str2));
                c0372q.h0(c1827k0);
                N7 = c1827k0;
            }
            Object obj2 = (C1827k0) N7;
            z zVar = z.f13166a;
            boolean i8 = c0372q.i(obj2);
            Object N8 = c0372q.N();
            if (i8 || N8 == obj) {
                N8 = new C1370d(12, obj2);
                c0372q.h0(N8);
            }
            C0346d.c(zVar, (c) N8, c0372q);
            Configuration configuration = (Configuration) interfaceC0341a0.getValue();
            Object N9 = c0372q.N();
            if (N9 == obj) {
                N9 = new D0.c();
                c0372q.h0(N9);
            }
            D0.c cVar = (D0.c) N9;
            Object N10 = c0372q.N();
            Object obj3 = N10;
            if (N10 == obj) {
                Configuration configuration2 = new Configuration();
                if (configuration != null) {
                    configuration2.setTo(configuration);
                }
                c0372q.h0(configuration2);
                obj3 = configuration2;
            }
            Configuration configuration3 = (Configuration) obj3;
            Object N11 = c0372q.N();
            if (N11 == obj) {
                N11 = new ComponentCallbacks2C1800M(configuration3, cVar);
                c0372q.h0(N11);
            }
            ComponentCallbacks2C1800M componentCallbacks2C1800M = (ComponentCallbacks2C1800M) N11;
            boolean i9 = c0372q.i(context);
            Object N12 = c0372q.N();
            if (i9 || N12 == obj) {
                N12 = new r(context, 12, componentCallbacks2C1800M);
                c0372q.h0(N12);
            }
            C0346d.c(cVar, (c) N12, c0372q);
            Object N13 = c0372q.N();
            if (N13 == obj) {
                N13 = new d();
                c0372q.h0(N13);
            }
            d dVar = (d) N13;
            Object N14 = c0372q.N();
            if (N14 == obj) {
                N14 = new ComponentCallbacks2C1801N(dVar);
                c0372q.h0(N14);
            }
            ComponentCallbacks2C1801N componentCallbacks2C1801N = (ComponentCallbacks2C1801N) N14;
            boolean i10 = c0372q.i(context);
            Object N15 = c0372q.N();
            if (i10 || N15 == obj) {
                N15 = new r(context, 13, componentCallbacks2C1801N);
                c0372q.h0(N15);
            }
            C0346d.c(dVar, (c) N15, c0372q);
            AbstractC0371p0 abstractC0371p0 = AbstractC1819g0.f17549t;
            C0346d.b(new C0373q0[]{f8489a.a((Configuration) interfaceC0341a0.getValue()), f8490b.a(context), AbstractC1359b.f13959a.a(viewTreeOwners.f17571a), f8493e.a(fVar), k.f7548a.a(obj2), f8494f.a(c1842s.getView()), f8491c.a(cVar), f8492d.a(dVar), abstractC0371p0.a(Boolean.valueOf(((Boolean) c0372q.l(abstractC0371p0)).booleanValue() | c1842s.getScrollCaptureInProgress$ui_release()))}, V.f.b(1471621628, new C2.z(c1842s, w4, eVar, 4), c0372q), c0372q, 56);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0086m(c1842s, eVar, i5, 11);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    public static final AbstractC0371p0 getLocalLifecycleOwner() {
        return AbstractC1359b.f13959a;
    }
}
