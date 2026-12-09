package z0;

import H0.C0205f;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.liuli.music.R;
import f0.C0699c;
import f0.C0700d;
import f1.AbstractC0703a;
import h1.AbstractC0786b;
import i1.C0822g;
import j3.C0853D;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import m.AbstractC1003h;
import m.AbstractC1004i;
import m.AbstractC1005j;
import m.C0994H;
import m.C1001f;
import m.C1009n;
import m.C1010o;
import m.C1011p;
import p3.AbstractC1304l;
import p3.AbstractC1306n;
import p3.AbstractC1307o;
import p3.C1314v;

/* renamed from: z0.D */
/* loaded from: classes.dex */
public final class C1791D extends AbstractC0786b {

    /* renamed from: N */
    public static final C1010o f17313N;

    /* renamed from: A */
    public C1011p f17314A;

    /* renamed from: B */
    public final m.q f17315B;

    /* renamed from: C */
    public final C1009n f17316C;

    /* renamed from: D */
    public final C1009n f17317D;

    /* renamed from: E */
    public final String f17318E;

    /* renamed from: F */
    public final String f17319F;

    /* renamed from: G */
    public final B2.C f17320G;
    public final C1011p H;
    public I0 I;

    /* renamed from: J */
    public boolean f17321J;

    /* renamed from: K */
    public final F1.I f17322K;

    /* renamed from: L */
    public final ArrayList f17323L;

    /* renamed from: M */
    public final C1789B f17324M;

    /* renamed from: d */
    public final C1842s f17325d;

    /* renamed from: e */
    public int f17326e = Integer.MIN_VALUE;

    /* renamed from: f */
    public final C1789B f17327f = new C1789B(this, 0);

    /* renamed from: g */
    public final AccessibilityManager f17328g;

    /* renamed from: h */
    public long f17329h;

    /* renamed from: i */
    public final AccessibilityManagerAccessibilityStateChangeListenerC1844t f17330i;

    /* renamed from: j */
    public final AccessibilityManagerTouchExplorationStateChangeListenerC1846u f17331j;

    /* renamed from: k */
    public List f17332k;

    /* renamed from: l */
    public final Handler f17333l;

    /* renamed from: m */
    public final C0853D f17334m;

    /* renamed from: n */
    public int f17335n;

    /* renamed from: o */
    public C0822g f17336o;

    /* renamed from: p */
    public boolean f17337p;

    /* renamed from: q */
    public final C1011p f17338q;

    /* renamed from: r */
    public final C1011p f17339r;

    /* renamed from: s */
    public final C0994H f17340s;

    /* renamed from: t */
    public final C0994H f17341t;

    /* renamed from: u */
    public int f17342u;

    /* renamed from: v */
    public Integer f17343v;

    /* renamed from: w */
    public final C1001f f17344w;

    /* renamed from: x */
    public final P3.g f17345x;

    /* renamed from: y */
    public boolean f17346y;

    /* renamed from: z */
    public C1856z f17347z;

    static {
        int[] iArr = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        int i5 = AbstractC1003h.f11569a;
        C1010o c1010o = new C1010o(32);
        int i6 = c1010o.f11587b;
        if (i6 < 0) {
            StringBuilder j5 = AbstractC0703a.j("Index ", i6, " must be in 0..");
            j5.append(c1010o.f11587b);
            throw new IndexOutOfBoundsException(j5.toString());
        }
        int i7 = i6 + 32;
        c1010o.b(i7);
        int[] iArr2 = c1010o.f11586a;
        int i8 = c1010o.f11587b;
        if (i6 != i8) {
            AbstractC1304l.H(i7, i6, i8, iArr2, iArr2);
        }
        AbstractC1304l.K(i6, 0, 12, iArr, iArr2);
        c1010o.f11587b += 32;
        f17313N = c1010o;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [z0.t] */
    /* JADX WARN: Type inference failed for: r2v5, types: [z0.u] */
    public C1791D(C1842s c1842s) {
        this.f17325d = c1842s;
        Object systemService = c1842s.getContext().getSystemService("accessibility");
        C3.l.d(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        this.f17328g = accessibilityManager;
        this.f17329h = 100L;
        this.f17330i = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: z0.t
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z4) {
                C1791D c1791d = C1791D.this;
                c1791d.f17332k = z4 ? c1791d.f17328g.getEnabledAccessibilityServiceList(-1) : C1314v.f13647n;
            }
        };
        this.f17331j = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: z0.u
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z4) {
                C1791D c1791d = C1791D.this;
                c1791d.f17332k = c1791d.f17328g.getEnabledAccessibilityServiceList(-1);
            }
        };
        this.f17332k = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        this.f17333l = new Handler(Looper.getMainLooper());
        this.f17334m = new C0853D(this);
        this.f17335n = Integer.MIN_VALUE;
        this.f17338q = new C1011p();
        this.f17339r = new C1011p();
        this.f17340s = new C0994H(0);
        this.f17341t = new C0994H(0);
        this.f17342u = -1;
        this.f17344w = new C1001f(0);
        this.f17345x = q0.c.a(1, 6, null);
        this.f17346y = true;
        C1011p c1011p = AbstractC1004i.f11570a;
        C3.l.d(c1011p, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f17314A = c1011p;
        this.f17315B = new m.q();
        this.f17316C = new C1009n();
        this.f17317D = new C1009n();
        this.f17318E = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.f17319F = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.f17320G = new B2.C(9);
        this.H = new C1011p();
        F0.m a5 = c1842s.getSemanticsOwner().a();
        C3.l.d(c1011p, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.I = new I0(a5, c1011p);
        c1842s.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC1848v(0, this));
        this.f17322K = new F1.I(15, this);
        this.f17323L = new ArrayList();
        this.f17324M = new C1789B(this, 1);
    }

    public static /* synthetic */ void A(C1791D c1791d, int i5, int i6, Integer num, int i7) {
        if ((i7 & 4) != 0) {
            num = null;
        }
        c1791d.z(i5, i6, num, null);
    }

    public static CharSequence I(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i5 = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i5 = 99999;
                }
                CharSequence subSequence = charSequence.subSequence(0, i5);
                C3.l.d(subSequence, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
                return subSequence;
            }
        }
        return charSequence;
    }

    public static boolean m(F0.m mVar) {
        G0.a aVar = (G0.a) m4.l.x(mVar.f2163d, F0.p.f2183B);
        F0.t tVar = F0.p.f2207s;
        F0.i iVar = mVar.f2163d;
        F0.f fVar = (F0.f) m4.l.x(iVar, tVar);
        boolean z4 = aVar != null;
        Object obj = iVar.f2153n.get(F0.p.f2182A);
        if (obj == null) {
            obj = null;
        }
        if (((Boolean) obj) != null) {
            return fVar != null ? F0.f.a(fVar.f2122a, 4) : false ? z4 : true;
        }
        return z4;
    }

    public static C0205f o(F0.m mVar) {
        C0205f c0205f = (C0205f) m4.l.x(mVar.f2163d, F0.p.f2212x);
        List list = (List) m4.l.x(mVar.f2163d, F0.p.f2209u);
        return c0205f == null ? list != null ? (C0205f) AbstractC1306n.n0(list) : null : c0205f;
    }

    public static String p(F0.m mVar) {
        C0205f c0205f;
        if (mVar == null) {
            return null;
        }
        F0.t tVar = F0.p.f2189a;
        F0.i iVar = mVar.f2163d;
        if (iVar.f2153n.containsKey(tVar)) {
            return q0.c.r(",", (List) iVar.d(tVar));
        }
        F0.t tVar2 = F0.p.f2212x;
        LinkedHashMap linkedHashMap = iVar.f2153n;
        if (linkedHashMap.containsKey(tVar2)) {
            C0205f c0205f2 = (C0205f) m4.l.x(iVar, tVar2);
            if (c0205f2 != null) {
                return c0205f2.f2873a;
            }
            return null;
        }
        Object obj = linkedHashMap.get(F0.p.f2209u);
        if (obj == null) {
            obj = null;
        }
        List list = (List) obj;
        if (list == null || (c0205f = (C0205f) AbstractC1306n.n0(list)) == null) {
            return null;
        }
        return c0205f.f2873a;
    }

    public static final boolean t(F0.g gVar, float f5) {
        B3.a aVar = gVar.f2123a;
        return (f5 < 0.0f && ((Number) aVar.a()).floatValue() > 0.0f) || (f5 > 0.0f && ((Number) aVar.a()).floatValue() < ((Number) gVar.f2124b.a()).floatValue());
    }

    public static final boolean u(F0.g gVar) {
        B3.a aVar = gVar.f2123a;
        float floatValue = ((Number) aVar.a()).floatValue();
        boolean z4 = gVar.f2125c;
        return (floatValue > 0.0f && !z4) || (((Number) aVar.a()).floatValue() < ((Number) gVar.f2124b.a()).floatValue() && z4);
    }

    public static final boolean v(F0.g gVar) {
        B3.a aVar = gVar.f2123a;
        float floatValue = ((Number) aVar.a()).floatValue();
        float floatValue2 = ((Number) gVar.f2124b.a()).floatValue();
        boolean z4 = gVar.f2125c;
        return (floatValue < floatValue2 && !z4) || (((Number) aVar.a()).floatValue() > 0.0f && z4);
    }

    public final void B(int i5, int i6, String str) {
        AccessibilityEvent g5 = g(w(i5), 32);
        g5.setContentChangeTypes(i6);
        if (str != null) {
            g5.getText().add(str);
        }
        y(g5);
    }

    public final void C(int i5) {
        C1856z c1856z = this.f17347z;
        if (c1856z != null) {
            F0.m mVar = c1856z.f17726a;
            if (i5 != mVar.f2166g) {
                return;
            }
            if (SystemClock.uptimeMillis() - c1856z.f17731f <= 1000) {
                AccessibilityEvent g5 = g(w(mVar.f2166g), 131072);
                g5.setFromIndex(c1856z.f17729d);
                g5.setToIndex(c1856z.f17730e);
                g5.setAction(c1856z.f17727b);
                g5.setMovementGranularity(c1856z.f17728c);
                g5.getText().add(p(mVar));
                y(g5);
            }
        }
        this.f17347z = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x058e, code lost:
    
        if (r3 == null) goto L508;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0591, code lost:
    
        if (r1 != false) goto L491;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0589, code lost:
    
        if (r3 != null) goto L508;
     */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D(m.C1011p r40) {
        /*
            Method dump skipped, instructions count: 1585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.C1791D.D(m.p):void");
    }

    public final void E(y0.D d5, m.q qVar) {
        F0.i o5;
        if (d5.E() && !this.f17325d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(d5)) {
            y0.D d6 = null;
            if (!d5.I.f(8)) {
                d5 = d5.s();
                while (true) {
                    if (d5 == null) {
                        d5 = null;
                        break;
                    } else if (d5.I.f(8)) {
                        break;
                    } else {
                        d5 = d5.s();
                    }
                }
            }
            if (d5 == null || (o5 = d5.o()) == null) {
                return;
            }
            if (!o5.f2154o) {
                y0.D s5 = d5.s();
                while (true) {
                    if (s5 == null) {
                        break;
                    }
                    F0.i o6 = s5.o();
                    boolean z4 = false;
                    if (o6 != null && o6.f2154o) {
                        z4 = true;
                    }
                    if (z4) {
                        d6 = s5;
                        break;
                    }
                    s5 = s5.s();
                }
                if (d6 != null) {
                    d5 = d6;
                }
            }
            int i5 = d5.f16966o;
            if (qVar.a(i5)) {
                A(this, w(i5), 2048, 1, 8);
            }
        }
    }

    public final void F(y0.D d5) {
        if (d5.E() && !this.f17325d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(d5)) {
            int i5 = d5.f16966o;
            F0.g gVar = (F0.g) this.f17338q.f(i5);
            F0.g gVar2 = (F0.g) this.f17339r.f(i5);
            if (gVar == null && gVar2 == null) {
                return;
            }
            AccessibilityEvent g5 = g(i5, 4096);
            if (gVar != null) {
                g5.setScrollX((int) ((Number) gVar.f2123a.a()).floatValue());
                g5.setMaxScrollX((int) ((Number) gVar.f2124b.a()).floatValue());
            }
            if (gVar2 != null) {
                g5.setScrollY((int) ((Number) gVar2.f2123a.a()).floatValue());
                g5.setMaxScrollY((int) ((Number) gVar2.f2124b.a()).floatValue());
            }
            y(g5);
        }
    }

    public final boolean G(F0.m mVar, int i5, int i6, boolean z4) {
        String p4;
        F0.i iVar = mVar.f2163d;
        F0.t tVar = F0.h.f2134h;
        if (iVar.f2153n.containsKey(tVar) && AbstractC1798K.j(mVar)) {
            B3.f fVar = (B3.f) ((F0.a) mVar.f2163d.d(tVar)).f2112b;
            if (fVar != null) {
                return ((Boolean) fVar.c(Integer.valueOf(i5), Integer.valueOf(i6), Boolean.valueOf(z4))).booleanValue();
            }
            return false;
        }
        if ((i5 == i6 && i6 == this.f17342u) || (p4 = p(mVar)) == null) {
            return false;
        }
        if (i5 < 0 || i5 != i6 || i6 > p4.length()) {
            i5 = -1;
        }
        this.f17342u = i5;
        boolean z5 = p4.length() > 0;
        int i7 = mVar.f2166g;
        y(h(w(i7), z5 ? Integer.valueOf(this.f17342u) : null, z5 ? Integer.valueOf(this.f17342u) : null, z5 ? Integer.valueOf(p4.length()) : null, p4));
        C(i7);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00ce A[LOOP:1: B:8:0x002f->B:26:0x00ce, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d1 A[EDGE_INSN: B:27:0x00d1->B:34:0x00d1 BREAK  A[LOOP:1: B:8:0x002f->B:26:0x00ce], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList H(boolean r18, java.util.ArrayList r19) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.C1791D.H(boolean, java.util.ArrayList):java.util.ArrayList");
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0143, code lost:
    
        r28 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0151, code lost:
    
        if (((r0 & ((~r0) << 6)) & (-9187201950435737472L)) == 0) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0153, code lost:
    
        r24 = -1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void J() {
        /*
            Method dump skipped, instructions count: 597
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.C1791D.J():void");
    }

    @Override // h1.AbstractC0786b
    public final C0853D a(View view) {
        return this.f17334m;
    }

    public final void b(int i5, C0822g c0822g, String str, Bundle bundle) {
        F0.m mVar;
        AccessibilityNodeInfo accessibilityNodeInfo;
        RectF rectF;
        J0 j02 = (J0) l().f(i5);
        if (j02 == null || (mVar = j02.f17378a) == null) {
            return;
        }
        String p4 = p(mVar);
        boolean a5 = C3.l.a(str, this.f17318E);
        AccessibilityNodeInfo accessibilityNodeInfo2 = c0822g.f9997a;
        if (a5) {
            C1009n c1009n = this.f17316C;
            int c5 = c1009n.c(i5);
            int i6 = c5 >= 0 ? c1009n.f11582c[c5] : -1;
            if (i6 != -1) {
                accessibilityNodeInfo2.getExtras().putInt(str, i6);
                return;
            }
            return;
        }
        if (C3.l.a(str, this.f17319F)) {
            C1009n c1009n2 = this.f17317D;
            int c6 = c1009n2.c(i5);
            int i7 = c6 >= 0 ? c1009n2.f11582c[c6] : -1;
            if (i7 != -1) {
                accessibilityNodeInfo2.getExtras().putInt(str, i7);
                return;
            }
            return;
        }
        F0.t tVar = F0.h.f2127a;
        F0.i iVar = mVar.f2163d;
        if (!iVar.f2153n.containsKey(tVar) || bundle == null || !C3.l.a(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            F0.t tVar2 = F0.p.f2208t;
            LinkedHashMap linkedHashMap = iVar.f2153n;
            if (!linkedHashMap.containsKey(tVar2) || bundle == null || !C3.l.a(str, "androidx.compose.ui.semantics.testTag")) {
                if (C3.l.a(str, "androidx.compose.ui.semantics.id")) {
                    accessibilityNodeInfo2.getExtras().putInt(str, mVar.f2166g);
                    return;
                }
                return;
            } else {
                Object obj = linkedHashMap.get(tVar2);
                String str2 = (String) (obj != null ? obj : null);
                if (str2 != null) {
                    accessibilityNodeInfo2.getExtras().putCharSequence(str, str2);
                    return;
                }
                return;
            }
        }
        int i8 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
        int i9 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
        if (i9 > 0 && i8 >= 0) {
            if (i8 < (p4 != null ? p4.length() : Integer.MAX_VALUE)) {
                H0.G p5 = AbstractC1798K.p(iVar);
                if (p5 == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                int i10 = 0;
                while (i10 < i9) {
                    int i11 = i8 + i10;
                    if (i11 >= p5.f2836a.f2826a.f2873a.length()) {
                        arrayList.add(null);
                        accessibilityNodeInfo = accessibilityNodeInfo2;
                    } else {
                        C0700d b5 = p5.b(i11);
                        y0.Y c7 = mVar.c();
                        long j5 = 0;
                        if (c7 != null) {
                            if (!c7.X0().f7945z) {
                                c7 = null;
                            }
                            if (c7 != null) {
                                j5 = c7.Z(0L);
                            }
                        }
                        C0700d i12 = b5.i(j5);
                        C0700d e5 = mVar.e();
                        C0700d e6 = i12.g(e5) ? i12.e(e5) : null;
                        if (e6 != null) {
                            long r5 = e3.d.r(e6.f9517a, e6.f9518b);
                            C1842s c1842s = this.f17325d;
                            long t4 = c1842s.t(r5);
                            accessibilityNodeInfo = accessibilityNodeInfo2;
                            long t5 = c1842s.t(e3.d.r(e6.f9519c, e6.f9520d));
                            rectF = new RectF(C0699c.d(t4), C0699c.e(t4), C0699c.d(t5), C0699c.e(t5));
                        } else {
                            accessibilityNodeInfo = accessibilityNodeInfo2;
                            rectF = null;
                        }
                        arrayList.add(rectF);
                    }
                    i10++;
                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                }
                accessibilityNodeInfo2.getExtras().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                return;
            }
        }
        Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
    }

    public final Rect c(J0 j02) {
        Rect rect = j02.f17379b;
        long r5 = e3.d.r(rect.left, rect.top);
        C1842s c1842s = this.f17325d;
        long t4 = c1842s.t(r5);
        long t5 = c1842s.t(e3.d.r(rect.right, rect.bottom));
        return new Rect((int) Math.floor(C0699c.d(t4)), (int) Math.floor(C0699c.e(t4)), (int) Math.ceil(C0699c.d(t5)), (int) Math.ceil(C0699c.e(t5)));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0067 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0074 A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:12:0x002c, B:14:0x0059, B:19:0x006c, B:21:0x0074, B:24:0x007f, B:26:0x0084, B:28:0x0093, B:30:0x009a, B:31:0x00a3, B:40:0x0042), top: B:7:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x007d -> B:13:0x00c1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00be -> B:13:0x00c1). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(s3.InterfaceC1488d r12) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.C1791D.d(s3.d):java.lang.Object");
    }

    public final boolean e(int i5, long j5, boolean z4) {
        F0.t tVar;
        long[] jArr;
        Object[] objArr;
        long[] jArr2;
        Object[] objArr2;
        int i6;
        F0.g gVar;
        int i7 = 0;
        if (!C3.l.a(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return false;
        }
        C1011p l5 = l();
        if (!C0699c.b(j5, 9205357640488583168L) && C0699c.f(j5)) {
            if (z4) {
                tVar = F0.p.f2204p;
            } else {
                if (z4) {
                    throw new RuntimeException();
                }
                tVar = F0.p.f2203o;
            }
            Object[] objArr3 = l5.f11590c;
            long[] jArr3 = l5.f11588a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i8 = 0;
                boolean z5 = false;
                while (true) {
                    long j6 = jArr3[i8];
                    if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i9 = 8;
                        int i10 = 8 - ((~(i8 - length)) >>> 31);
                        int i11 = i7;
                        while (i11 < i10) {
                            if ((j6 & 255) < 128) {
                                J0 j02 = (J0) objArr3[(i8 << 3) + i11];
                                Rect rect = j02.f17379b;
                                jArr2 = jArr3;
                                objArr2 = objArr3;
                                if ((C0699c.d(j5) >= ((float) rect.left) && C0699c.d(j5) < ((float) rect.right) && C0699c.e(j5) >= ((float) rect.top) && C0699c.e(j5) < ((float) rect.bottom)) && (gVar = (F0.g) m4.l.x(j02.f17378a.f2163d, tVar)) != null) {
                                    boolean z6 = gVar.f2125c;
                                    int i12 = z6 ? -i5 : i5;
                                    if (i5 == 0 && z6) {
                                        i12 = -1;
                                    }
                                    B3.a aVar = gVar.f2123a;
                                    if (i12 >= 0 ? ((Number) aVar.a()).floatValue() < ((Number) gVar.f2124b.a()).floatValue() : ((Number) aVar.a()).floatValue() > 0.0f) {
                                        z5 = true;
                                    }
                                }
                                i6 = 8;
                            } else {
                                jArr2 = jArr3;
                                objArr2 = objArr3;
                                i6 = i9;
                            }
                            j6 >>= i6;
                            i11++;
                            i9 = i6;
                            jArr3 = jArr2;
                            objArr3 = objArr2;
                        }
                        jArr = jArr3;
                        objArr = objArr3;
                        if (i10 != i9) {
                            break;
                        }
                    } else {
                        jArr = jArr3;
                        objArr = objArr3;
                    }
                    if (i8 == length) {
                        break;
                    }
                    i8++;
                    jArr3 = jArr;
                    objArr3 = objArr;
                    i7 = 0;
                }
                return z5;
            }
        }
        return false;
    }

    public final void f() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (q()) {
                x(this.f17325d.getSemanticsOwner().a(), this.I);
            }
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                D(l());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    J();
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    public final AccessibilityEvent g(int i5, int i6) {
        J0 j02;
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i6);
        obtain.setEnabled(true);
        obtain.setClassName("android.view.View");
        C1842s c1842s = this.f17325d;
        obtain.setPackageName(c1842s.getContext().getPackageName());
        obtain.setSource(c1842s, i5);
        if (q() && (j02 = (J0) l().f(i5)) != null) {
            obtain.setPassword(j02.f17378a.f2163d.f2153n.containsKey(F0.p.f2184C));
        }
        return obtain;
    }

    public final AccessibilityEvent h(int i5, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent g5 = g(i5, 8192);
        if (num != null) {
            g5.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            g5.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            g5.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            g5.getText().add(charSequence);
        }
        return g5;
    }

    public final void i(F0.m mVar, ArrayList arrayList, C1011p c1011p) {
        boolean k5 = AbstractC1798K.k(mVar);
        Object obj = mVar.f2163d.f2153n.get(F0.p.f2200l);
        if (obj == null) {
            obj = Boolean.FALSE;
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        int i5 = mVar.f2166g;
        if ((booleanValue || r(mVar)) && l().c(i5)) {
            arrayList.add(mVar);
        }
        if (booleanValue) {
            c1011p.i(i5, H(k5, AbstractC1306n.G0(F0.m.h(mVar, false, 7))));
            return;
        }
        List h5 = F0.m.h(mVar, false, 7);
        int size = h5.size();
        for (int i6 = 0; i6 < size; i6++) {
            i((F0.m) h5.get(i6), arrayList, c1011p);
        }
    }

    public final int j(F0.m mVar) {
        F0.i iVar = mVar.f2163d;
        if (!iVar.f2153n.containsKey(F0.p.f2189a)) {
            F0.t tVar = F0.p.f2213y;
            F0.i iVar2 = mVar.f2163d;
            if (iVar2.f2153n.containsKey(tVar)) {
                return (int) (4294967295L & ((H0.I) iVar2.d(tVar)).f2848a);
            }
        }
        return this.f17342u;
    }

    public final int k(F0.m mVar) {
        F0.i iVar = mVar.f2163d;
        if (!iVar.f2153n.containsKey(F0.p.f2189a)) {
            F0.t tVar = F0.p.f2213y;
            F0.i iVar2 = mVar.f2163d;
            if (iVar2.f2153n.containsKey(tVar)) {
                return (int) (((H0.I) iVar2.d(tVar)).f2848a >> 32);
            }
        }
        return this.f17342u;
    }

    public final C1011p l() {
        if (this.f17346y) {
            this.f17346y = false;
            this.f17314A = AbstractC1798K.n(this.f17325d.getSemanticsOwner());
            if (q()) {
                C1009n c1009n = this.f17316C;
                c1009n.a();
                C1009n c1009n2 = this.f17317D;
                c1009n2.a();
                J0 j02 = (J0) l().f(-1);
                F0.m mVar = j02 != null ? j02.f17378a : null;
                C3.l.c(mVar);
                ArrayList H = H(AbstractC1798K.k(mVar), AbstractC1307o.Y(mVar));
                int V4 = AbstractC1307o.V(H);
                int i5 = 1;
                if (1 <= V4) {
                    while (true) {
                        int i6 = ((F0.m) H.get(i5 - 1)).f2166g;
                        int i7 = ((F0.m) H.get(i5)).f2166g;
                        c1009n.f(i6, i7);
                        c1009n2.f(i7, i6);
                        if (i5 == V4) {
                            break;
                        }
                        i5++;
                    }
                }
            }
        }
        return this.f17314A;
    }

    public final String n(F0.m mVar) {
        Object x4 = m4.l.x(mVar.f2163d, F0.p.f2190b);
        F0.t tVar = F0.p.f2183B;
        F0.i iVar = mVar.f2163d;
        G0.a aVar = (G0.a) m4.l.x(iVar, tVar);
        F0.t tVar2 = F0.p.f2207s;
        LinkedHashMap linkedHashMap = iVar.f2153n;
        Object obj = linkedHashMap.get(tVar2);
        Object obj2 = null;
        if (obj == null) {
            obj = null;
        }
        F0.f fVar = (F0.f) obj;
        C1842s c1842s = this.f17325d;
        if (aVar != null) {
            int ordinal = aVar.ordinal();
            if (ordinal == 0) {
                if ((fVar == null ? false : F0.f.a(fVar.f2122a, 2)) && x4 == null) {
                    x4 = c1842s.getContext().getResources().getString(R.string.state_on);
                }
            } else if (ordinal == 1) {
                if ((fVar == null ? false : F0.f.a(fVar.f2122a, 2)) && x4 == null) {
                    x4 = c1842s.getContext().getResources().getString(R.string.state_off);
                }
            } else if (ordinal == 2 && x4 == null) {
                x4 = c1842s.getContext().getResources().getString(R.string.indeterminate);
            }
        }
        Object obj3 = linkedHashMap.get(F0.p.f2182A);
        if (obj3 == null) {
            obj3 = null;
        }
        Boolean bool = (Boolean) obj3;
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            if (!(fVar == null ? false : F0.f.a(fVar.f2122a, 4)) && x4 == null) {
                x4 = booleanValue ? c1842s.getContext().getResources().getString(R.string.selected) : c1842s.getContext().getResources().getString(R.string.not_selected);
            }
        }
        Object obj4 = linkedHashMap.get(F0.p.f2191c);
        if (obj4 == null) {
            obj4 = null;
        }
        F0.e eVar = (F0.e) obj4;
        if (eVar != null) {
            if (eVar != F0.e.f2118d) {
                if (x4 == null) {
                    H3.a aVar2 = eVar.f2120b;
                    float f5 = aVar2.f3023b;
                    float f6 = aVar2.f3022a;
                    float f7 = ((f5 - f6) > 0.0f ? 1 : ((f5 - f6) == 0.0f ? 0 : -1)) == 0 ? 0.0f : (eVar.f2119a - f6) / (aVar2.f3023b - f6);
                    if (f7 < 0.0f) {
                        f7 = 0.0f;
                    }
                    if (f7 > 1.0f) {
                        f7 = 1.0f;
                    }
                    if (!(f7 == 0.0f)) {
                        r7 = (f7 == 1.0f ? 1 : 0) != 0 ? 100 : m4.d.q(Math.round(f7 * 100), 1, 99);
                    }
                    x4 = c1842s.getContext().getResources().getString(R.string.template_percent, Integer.valueOf(r7));
                }
            } else if (x4 == null) {
                x4 = c1842s.getContext().getResources().getString(R.string.in_progress);
            }
        }
        F0.t tVar3 = F0.p.f2212x;
        if (linkedHashMap.containsKey(tVar3)) {
            F0.i i5 = new F0.m(mVar.f2160a, true, mVar.f2162c, iVar).i();
            Collection collection = (Collection) m4.l.x(i5, F0.p.f2189a);
            if (collection == null || collection.isEmpty()) {
                F0.t tVar4 = F0.p.f2209u;
                LinkedHashMap linkedHashMap2 = i5.f2153n;
                Object obj5 = linkedHashMap2.get(tVar4);
                if (obj5 == null) {
                    obj5 = null;
                }
                Collection collection2 = (Collection) obj5;
                if (collection2 == null || collection2.isEmpty()) {
                    Object obj6 = linkedHashMap2.get(tVar3);
                    if (obj6 == null) {
                        obj6 = null;
                    }
                    CharSequence charSequence = (CharSequence) obj6;
                    if (charSequence == null || charSequence.length() == 0) {
                        obj2 = c1842s.getContext().getResources().getString(R.string.state_empty);
                    }
                }
            }
            x4 = obj2;
        }
        return (String) x4;
    }

    public final boolean q() {
        return this.f17328g.isEnabled() && (this.f17332k.isEmpty() ^ true);
    }

    public final boolean r(F0.m mVar) {
        List list = (List) m4.l.x(mVar.f2163d, F0.p.f2189a);
        boolean z4 = ((list != null ? (String) AbstractC1306n.n0(list) : null) == null && o(mVar) == null && n(mVar) == null && !m(mVar)) ? false : true;
        if (mVar.f2163d.f2154o) {
            return true;
        }
        return mVar.n() && z4;
    }

    public final void s(y0.D d5) {
        if (this.f17344w.add(d5)) {
            this.f17345x.p(o3.z.f13166a);
        }
    }

    public final int w(int i5) {
        if (i5 == this.f17325d.getSemanticsOwner().a().f2166g) {
            return -1;
        }
        return i5;
    }

    public final void x(F0.m mVar, I0 i02) {
        int[] iArr = AbstractC1005j.f11571a;
        m.q qVar = new m.q();
        List h5 = F0.m.h(mVar, true, 4);
        int size = h5.size();
        int i5 = 0;
        while (true) {
            y0.D d5 = mVar.f2162c;
            if (i5 >= size) {
                m.q qVar2 = i02.f17376b;
                int[] iArr2 = qVar2.f11595b;
                long[] jArr = qVar2.f11594a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i6 = 0;
                    while (true) {
                        long j5 = jArr[i6];
                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i7 = 8 - ((~(i6 - length)) >>> 31);
                            for (int i8 = 0; i8 < i7; i8++) {
                                if ((j5 & 255) < 128 && !qVar.c(iArr2[(i6 << 3) + i8])) {
                                    s(d5);
                                    return;
                                }
                                j5 >>= 8;
                            }
                            if (i7 != 8) {
                                break;
                            }
                        }
                        if (i6 == length) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                }
                List h6 = F0.m.h(mVar, true, 4);
                int size2 = h6.size();
                for (int i9 = 0; i9 < size2; i9++) {
                    F0.m mVar2 = (F0.m) h6.get(i9);
                    if (l().b(mVar2.f2166g)) {
                        Object f5 = this.H.f(mVar2.f2166g);
                        C3.l.c(f5);
                        x(mVar2, (I0) f5);
                    }
                }
                return;
            }
            F0.m mVar3 = (F0.m) h5.get(i5);
            if (l().b(mVar3.f2166g)) {
                m.q qVar3 = i02.f17376b;
                int i10 = mVar3.f2166g;
                if (!qVar3.c(i10)) {
                    s(d5);
                    return;
                }
                qVar.a(i10);
            }
            i5++;
        }
    }

    public final boolean y(AccessibilityEvent accessibilityEvent) {
        if (!q()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.f17337p = true;
        }
        try {
            return ((Boolean) this.f17327f.invoke(accessibilityEvent)).booleanValue();
        } finally {
            this.f17337p = false;
        }
    }

    public final boolean z(int i5, int i6, Integer num, List list) {
        if (i5 == Integer.MIN_VALUE || !q()) {
            return false;
        }
        AccessibilityEvent g5 = g(i5, i6);
        if (num != null) {
            g5.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            g5.setContentDescription(q0.c.r(",", list));
        }
        Trace.beginSection("sendEvent");
        try {
            return y(g5);
        } finally {
            Trace.endSection();
        }
    }
}
