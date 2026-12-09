package F1;

import G1.C0198c;
import H0.C0205f;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Trace;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.C0526v;
import androidx.lifecycle.EnumC0519n;
import c1.AbstractC0566f;
import e1.AbstractC0674e;
import f1.C0705c;
import h1.C0792h;
import java.nio.MappedByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import m.C1011p;
import m1.C1056q;
import p3.AbstractC1291E;
import p3.AbstractC1306n;
import v.AbstractC1557c;
import z0.C1791D;
import z0.C1842s;
import z0.I0;
import z0.J0;
import z2.C1925z;
import z2.O0;

/* loaded from: classes.dex */
public final /* synthetic */ class I implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f2277n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f2278o;

    public /* synthetic */ I(int i5, Object obj) {
        this.f2277n = i5;
        this.f2278o = obj;
    }

    private final void a() {
        C1056q c1056q = (C1056q) this.f2278o;
        synchronized (c1056q.f11871q) {
            try {
                if (c1056q.f11875u == null) {
                    return;
                }
                try {
                    C0705c d5 = c1056q.d();
                    int i5 = d5.f9535e;
                    if (i5 == 2) {
                        synchronized (c1056q.f11871q) {
                        }
                    }
                    if (i5 != 0) {
                        throw new RuntimeException("fetchFonts result is not OK. (" + i5 + ")");
                    }
                    try {
                        int i6 = AbstractC0674e.f9244a;
                        Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                        d.F f5 = c1056q.f11870p;
                        Context context = c1056q.f11868n;
                        f5.getClass();
                        Typeface w4 = AbstractC0566f.f8772a.w(context, new C0705c[]{d5});
                        MappedByteBuffer F4 = m4.l.F(c1056q.f11868n, d5.f9531a);
                        if (F4 == null || w4 == null) {
                            throw new RuntimeException("Unable to open file.");
                        }
                        try {
                            Trace.beginSection("EmojiCompat.MetadataRepo.create");
                            D2.a aVar = new D2.a(w4, AbstractC1291E.y(F4));
                            Trace.endSection();
                            Trace.endSection();
                            synchronized (c1056q.f11871q) {
                                try {
                                    e4.l lVar = c1056q.f11875u;
                                    if (lVar != null) {
                                        lVar.I(aVar);
                                    }
                                } finally {
                                }
                            }
                            c1056q.b();
                        } finally {
                            int i7 = AbstractC0674e.f9244a;
                            Trace.endSection();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } catch (Throwable th2) {
                    synchronized (c1056q.f11871q) {
                        try {
                            e4.l lVar2 = c1056q.f11875u;
                            if (lVar2 != null) {
                                lVar2.H(th2);
                            }
                            c1056q.b();
                        } finally {
                        }
                    }
                }
            } finally {
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Boolean bool;
        long[] jArr;
        long[] jArr2;
        C1011p c1011p;
        int[] iArr;
        long[] jArr3;
        C1011p c1011p2;
        int[] iArr2;
        long[] jArr4;
        int i5;
        long[] jArr5;
        C0205f c0205f;
        switch (this.f2277n) {
            case 0:
                V v4 = (V) this.f2278o;
                if (v4.f2362k0 >= 300000) {
                    ((Y) v4.f2371s.f311n).f2390d1 = true;
                    v4.f2362k0 = 0L;
                    return;
                }
                return;
            case 1:
                G1.f fVar = (G1.f) this.f2278o;
                if (fVar.f2726p) {
                    return;
                }
                G1.i iVar = fVar.f2725o;
                if (iVar != null) {
                    iVar.c(fVar.f2724n);
                }
                fVar.f2727q.f2740n.remove(fVar);
                fVar.f2726p = true;
                return;
            case 2:
                ((C0198c) this.f2278o).c(null);
                return;
            case 3:
                I1.f fVar2 = (I1.f) this.f2278o;
                synchronized (fVar2.f3129a) {
                    try {
                        if (fVar2.f3141m) {
                            return;
                        }
                        long j5 = fVar2.f3140l - 1;
                        fVar2.f3140l = j5;
                        if (j5 > 0) {
                            return;
                        }
                        if (j5 >= 0) {
                            fVar2.a();
                            return;
                        }
                        IllegalStateException illegalStateException = new IllegalStateException();
                        synchronized (fVar2.f3129a) {
                            fVar2.f3142n = illegalStateException;
                        }
                        return;
                    } finally {
                    }
                }
            case 4:
                J.t.setRippleState$lambda$2((J.t) this.f2278o);
                return;
            case AbstractC1557c.f15657f /* 5 */:
                N0.B b5 = (N0.B) this.f2278o;
                Boolean bool2 = null;
                b5.f5834n = null;
                P.d dVar = b5.f5833m;
                int i6 = dVar.f6367p;
                if (i6 > 0) {
                    Object[] objArr = dVar.f6365n;
                    bool = null;
                    int i7 = 0;
                    do {
                        N0.A a5 = (N0.A) objArr[i7];
                        int ordinal = a5.ordinal();
                        if (ordinal != 0) {
                            if (ordinal != 1) {
                                if ((ordinal == 2 || ordinal == 3) && !C3.l.a(bool2, Boolean.FALSE)) {
                                    bool = Boolean.valueOf(a5 == N0.A.f5818p);
                                }
                                i7++;
                            } else {
                                bool2 = Boolean.FALSE;
                            }
                        } else {
                            bool2 = Boolean.TRUE;
                        }
                        bool = bool2;
                        i7++;
                    } while (i7 < i6);
                } else {
                    bool = null;
                }
                dVar.g();
                boolean a6 = C3.l.a(bool2, Boolean.TRUE);
                B2.C c5 = b5.f5822b;
                if (a6) {
                    ((InputMethodManager) ((o3.g) c5.f451p).getValue()).restartInput((View) c5.f450o);
                }
                if (bool != null) {
                    if (bool.booleanValue()) {
                        ((C0792h) ((C0792h) c5.f452q).f9926o).w();
                    } else {
                        ((C0792h) ((C0792h) c5.f452q).f9926o).p();
                    }
                }
                if (C3.l.a(bool2, Boolean.FALSE)) {
                    ((InputMethodManager) ((o3.g) c5.f451p).getValue()).restartInput((View) c5.f450o);
                    return;
                }
                return;
            case AbstractC1557c.f15655d /* 6 */:
                O1.e eVar = (O1.e) this.f2278o;
                int i8 = eVar.f6215k - 1;
                eVar.f6215k = i8;
                if (i8 > 0) {
                    return;
                }
                if (i8 < 0) {
                    throw new IllegalStateException(String.valueOf(eVar.f6215k));
                }
                eVar.f6207c.a();
                return;
            case 7:
                androidx.lifecycle.B b6 = (androidx.lifecycle.B) this.f2278o;
                C3.l.f(b6, "this$0");
                int i9 = b6.f8518o;
                C0526v c0526v = b6.f8522s;
                if (i9 == 0) {
                    b6.f8519p = true;
                    c0526v.t(EnumC0519n.ON_PAUSE);
                }
                if (b6.f8517n == 0 && b6.f8519p) {
                    c0526v.t(EnumC0519n.ON_STOP);
                    b6.f8520q = true;
                    return;
                }
                return;
            case 8:
                b0.c cVar = (b0.c) this.f2278o;
                if (cVar.e()) {
                    C1842s c1842s = cVar.f8619n;
                    c1842s.u(true);
                    cVar.l(c1842s.getSemanticsOwner().a(), cVar.f8616B);
                    cVar.j(c1842s.getSemanticsOwner().a(), cVar.f8616B);
                    C1011p d5 = cVar.d();
                    int[] iArr3 = d5.f11589b;
                    long[] jArr6 = d5.f11588a;
                    int length = jArr6.length - 2;
                    C1011p c1011p3 = cVar.f8615A;
                    int i10 = 8;
                    long j6 = -9187201950435737472L;
                    if (length >= 0) {
                        int i11 = 0;
                        while (true) {
                            long j7 = jArr6[i11];
                            if ((((~j7) << 7) & j7 & j6) != j6) {
                                int i12 = 8 - ((~(i11 - length)) >>> 31);
                                int i13 = 0;
                                while (i13 < i12) {
                                    if ((j7 & 255) < 128) {
                                        int i14 = iArr3[(i11 << 3) + i13];
                                        I0 i02 = (I0) c1011p3.f(i14);
                                        J0 j02 = (J0) d5.f(i14);
                                        F0.m mVar = j02 != null ? j02.f17378a : null;
                                        if (mVar == null) {
                                            e3.d.Z("no value for specified key");
                                            throw null;
                                        }
                                        int i15 = mVar.f2166g;
                                        F0.i iVar2 = mVar.f2163d;
                                        if (i02 == null) {
                                            Iterator it = iVar2.iterator();
                                            while (it.hasNext()) {
                                                C1011p c1011p4 = d5;
                                                Object key = ((Map.Entry) it.next()).getKey();
                                                int[] iArr4 = iArr3;
                                                F0.t tVar = F0.p.f2209u;
                                                if (C3.l.a(key, tVar)) {
                                                    Object obj = iVar2.f2153n.get(tVar);
                                                    if (obj == null) {
                                                        obj = null;
                                                    }
                                                    List list = (List) obj;
                                                    cVar.k(i15, String.valueOf(list != null ? (C0205f) AbstractC1306n.n0(list) : null));
                                                }
                                                iArr3 = iArr4;
                                                d5 = c1011p4;
                                            }
                                            c1011p2 = d5;
                                            iArr2 = iArr3;
                                        } else {
                                            c1011p2 = d5;
                                            iArr2 = iArr3;
                                            Iterator it2 = iVar2.iterator();
                                            while (it2.hasNext()) {
                                                F0.t tVar2 = (F0.t) ((Map.Entry) it2.next()).getKey();
                                                Iterator it3 = it2;
                                                F0.t tVar3 = F0.p.f2209u;
                                                if (C3.l.a(tVar2, tVar3)) {
                                                    List list2 = (List) m4.l.x(i02.f17375a, tVar3);
                                                    if (list2 != null) {
                                                        c0205f = (C0205f) AbstractC1306n.n0(list2);
                                                        jArr5 = jArr6;
                                                    } else {
                                                        jArr5 = jArr6;
                                                        c0205f = null;
                                                    }
                                                    Object obj2 = iVar2.f2153n.get(tVar3);
                                                    if (obj2 == null) {
                                                        obj2 = null;
                                                    }
                                                    List list3 = (List) obj2;
                                                    C0205f c0205f2 = list3 != null ? (C0205f) AbstractC1306n.n0(list3) : null;
                                                    if (!C3.l.a(c0205f, c0205f2)) {
                                                        cVar.k(i15, String.valueOf(c0205f2));
                                                    }
                                                    it2 = it3;
                                                    jArr6 = jArr5;
                                                } else {
                                                    it2 = it3;
                                                }
                                            }
                                        }
                                        jArr4 = jArr6;
                                        i5 = 8;
                                    } else {
                                        c1011p2 = d5;
                                        iArr2 = iArr3;
                                        jArr4 = jArr6;
                                        i5 = i10;
                                    }
                                    j7 >>= i5;
                                    i13++;
                                    i10 = i5;
                                    iArr3 = iArr2;
                                    d5 = c1011p2;
                                    jArr6 = jArr4;
                                }
                                c1011p = d5;
                                iArr = iArr3;
                                jArr3 = jArr6;
                                if (i12 != i10) {
                                }
                            } else {
                                c1011p = d5;
                                iArr = iArr3;
                                jArr3 = jArr6;
                            }
                            if (i11 != length) {
                                i11++;
                                iArr3 = iArr;
                                d5 = c1011p;
                                jArr6 = jArr3;
                                i10 = 8;
                                j6 = -9187201950435737472L;
                            }
                        }
                    }
                    c1011p3.a();
                    C1011p d6 = cVar.d();
                    int[] iArr5 = d6.f11589b;
                    Object[] objArr2 = d6.f11590c;
                    long[] jArr7 = d6.f11588a;
                    int length2 = jArr7.length - 2;
                    if (length2 >= 0) {
                        int i16 = 0;
                        while (true) {
                            long j8 = jArr7[i16];
                            if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i17 = 8 - ((~(i16 - length2)) >>> 31);
                                int i18 = 0;
                                while (i18 < i17) {
                                    if ((j8 & 255) < 128) {
                                        int i19 = (i16 << 3) + i18;
                                        jArr2 = jArr7;
                                        c1011p3.i(iArr5[i19], new I0(((J0) objArr2[i19]).f17378a, cVar.d()));
                                    } else {
                                        jArr2 = jArr7;
                                    }
                                    j8 >>= 8;
                                    i18++;
                                    jArr7 = jArr2;
                                }
                                jArr = jArr7;
                                if (i17 != 8) {
                                }
                            } else {
                                jArr = jArr7;
                            }
                            if (i16 != length2) {
                                i16++;
                                jArr7 = jArr;
                            }
                        }
                    }
                    cVar.f8616B = new I0(c1842s.getSemanticsOwner().a(), cVar.d());
                    cVar.f8617C = false;
                    return;
                }
                return;
            case AbstractC1557c.f15654c /* 9 */:
                d.i iVar3 = (d.i) this.f2278o;
                C3.l.f(iVar3, "this$0");
                Runnable runnable = iVar3.f9085o;
                if (runnable != null) {
                    runnable.run();
                    iVar3.f9085o = null;
                    return;
                }
                return;
            case AbstractC1557c.f15656e /* 10 */:
                d.l lVar = (d.l) this.f2278o;
                C3.l.f(lVar, "this$0");
                try {
                    d.l.g(lVar);
                    return;
                } catch (IllegalStateException e5) {
                    if (!C3.l.a(e5.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e5;
                    }
                    return;
                } catch (NullPointerException e6) {
                    if (!C3.l.a(e6.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e6;
                    }
                    return;
                }
            case 11:
                d.m.c((d.m) this.f2278o);
                return;
            case 12:
                View view = (View) this.f2278o;
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                return;
            case 13:
                a();
                return;
            case 14:
                C1842s c1842s2 = (C1842s) this.f2278o;
                c1842s2.f17639F0 = false;
                MotionEvent motionEvent = c1842s2.f17697z0;
                C3.l.c(motionEvent);
                if (motionEvent.getActionMasked() != 10) {
                    throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.".toString());
                }
                c1842s2.H(motionEvent);
                return;
            case 15:
                C1791D c1791d = (C1791D) this.f2278o;
                Trace.beginSection("measureAndLayout");
                try {
                    c1791d.f17325d.u(true);
                    Trace.endSection();
                    Trace.beginSection("checkForSemanticsChanges");
                    try {
                        c1791d.f();
                        Trace.endSection();
                        c1791d.f17321J = false;
                        return;
                    } finally {
                    }
                } finally {
                }
            case 16:
                ((C1925z) this.f2278o).R0();
                return;
            case 17:
                z2.V v5 = (z2.V) this.f2278o;
                z2.U u4 = v5.f17923l;
                if (u4 != null) {
                    v5.f17915d.unbindService(u4);
                    v5.f17923l = null;
                }
                v5.f17914c.f18039c.clear();
                return;
            case 18:
                synchronized (((O0) this.f2278o).f17878n) {
                }
                return;
            default:
                ((y0.T) this.f2278o).c();
                return;
        }
    }
}
