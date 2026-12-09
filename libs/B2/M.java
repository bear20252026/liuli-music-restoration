package B2;

import Q3.AbstractC0448i;
import a.AbstractC0474a;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.lifecycle.EnumC0520o;
import androidx.lifecycle.InterfaceC0524t;
import f1.AbstractC0703a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p3.AbstractC1291E;
import p3.AbstractC1306n;
import p3.AbstractC1307o;
import p3.AbstractC1312t;
import p3.C1303k;
import p3.C1314v;

/* loaded from: classes.dex */
public final class M {

    /* renamed from: A, reason: collision with root package name */
    public int f490A;

    /* renamed from: B, reason: collision with root package name */
    public final ArrayList f491B;

    /* renamed from: C, reason: collision with root package name */
    public final Q3.F f492C;

    /* renamed from: D, reason: collision with root package name */
    public final Q3.A f493D;

    /* renamed from: a, reason: collision with root package name */
    public final Context f494a;

    /* renamed from: b, reason: collision with root package name */
    public final Activity f495b;

    /* renamed from: c, reason: collision with root package name */
    public I f496c;

    /* renamed from: d, reason: collision with root package name */
    public Bundle f497d;

    /* renamed from: e, reason: collision with root package name */
    public Parcelable[] f498e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f499f;

    /* renamed from: g, reason: collision with root package name */
    public final C1303k f500g;

    /* renamed from: h, reason: collision with root package name */
    public final Q3.T f501h;

    /* renamed from: i, reason: collision with root package name */
    public final Q3.T f502i;

    /* renamed from: j, reason: collision with root package name */
    public final Q3.B f503j;

    /* renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f504k;

    /* renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f505l;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedHashMap f506m;

    /* renamed from: n, reason: collision with root package name */
    public final LinkedHashMap f507n;

    /* renamed from: o, reason: collision with root package name */
    public InterfaceC0524t f508o;

    /* renamed from: p, reason: collision with root package name */
    public C0059x f509p;

    /* renamed from: q, reason: collision with root package name */
    public final CopyOnWriteArrayList f510q;

    /* renamed from: r, reason: collision with root package name */
    public EnumC0520o f511r;

    /* renamed from: s, reason: collision with root package name */
    public final C0051o f512s;

    /* renamed from: t, reason: collision with root package name */
    public final C0057v f513t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f514u;

    /* renamed from: v, reason: collision with root package name */
    public final d0 f515v;

    /* renamed from: w, reason: collision with root package name */
    public final LinkedHashMap f516w;

    /* renamed from: x, reason: collision with root package name */
    public B3.c f517x;

    /* renamed from: y, reason: collision with root package name */
    public B3.c f518y;

    /* renamed from: z, reason: collision with root package name */
    public final LinkedHashMap f519z;

    public M(Context context) {
        Object obj;
        C3.l.f(context, "context");
        this.f494a = context;
        Iterator it = J3.m.v0(context, C0038b.f563q).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((Context) obj) instanceof Activity) {
                    break;
                }
            }
        }
        this.f495b = (Activity) obj;
        this.f500g = new C1303k();
        C1314v c1314v = C1314v.f13647n;
        this.f501h = AbstractC0448i.b(c1314v);
        Q3.T b5 = AbstractC0448i.b(c1314v);
        this.f502i = b5;
        this.f503j = new Q3.B(b5);
        this.f504k = new LinkedHashMap();
        this.f505l = new LinkedHashMap();
        this.f506m = new LinkedHashMap();
        this.f507n = new LinkedHashMap();
        this.f510q = new CopyOnWriteArrayList();
        this.f511r = EnumC0520o.f8578o;
        this.f512s = new C0051o(0, this);
        this.f513t = new C0057v(this);
        this.f514u = true;
        d0 d0Var = new d0();
        this.f515v = d0Var;
        this.f516w = new LinkedHashMap();
        this.f519z = new LinkedHashMap();
        d0Var.a(new L(d0Var));
        d0Var.a(new C0039c(this.f494a));
        this.f491B = new ArrayList();
        AbstractC1291E.u(new A.b(1, this));
        Q3.F a5 = AbstractC0448i.a(1, 0, P3.a.f6449o, 2);
        this.f492C = a5;
        this.f493D = new Q3.A(a5);
    }

    public static F e(int i5, F f5, boolean z4) {
        I i6;
        if (f5.f467t == i5) {
            return f5;
        }
        if (f5 instanceof I) {
            i6 = (I) f5;
        } else {
            I i7 = f5.f462o;
            C3.l.c(i7);
            i6 = i7;
        }
        return i6.h(i5, i6, z4);
    }

    public static /* synthetic */ void q(M m2, C0049m c0049m) {
        m2.p(c0049m, false, new C1303k());
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x016c, code lost:
    
        if (r15.hasPrevious() == false) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x016e, code lost:
    
        r0 = r15.previous();
        r2 = ((B2.C0049m) r0).f597o;
        r4 = r11.f496c;
        C3.l.c(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0180, code lost:
    
        if (C3.l.a(r2, r4) == false) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0182, code lost:
    
        r6 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0183, code lost:
    
        r6 = (B2.C0049m) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0185, code lost:
    
        if (r6 != null) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0187, code lost:
    
        r15 = r11.f496c;
        C3.l.c(r15);
        r0 = r11.f496c;
        C3.l.c(r0);
        r6 = B2.C0045i.M(r5, r15, r0.a(r13), h(), r11.f509p);
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x019f, code lost:
    
        r1.e(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01a2, code lost:
    
        r13 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01aa, code lost:
    
        if (r13.hasNext() == false) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01ac, code lost:
    
        r15 = (B2.C0049m) r13.next();
        r0 = r11.f516w.get(r11.f515v.b(r15.f597o.f461n));
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01c2, code lost:
    
        if (r0 == null) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01c4, code lost:
    
        ((B2.C0052p) r0).a(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x01e2, code lost:
    
        throw new java.lang.IllegalStateException(B1.s.l(new java.lang.StringBuilder("NavigatorBackStack for "), r12.f461n, " should already be created").toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x01e3, code lost:
    
        r3.addAll(r1);
        r3.g(r14);
        r12 = p3.AbstractC1306n.y0(r1, r14).iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x01f5, code lost:
    
        if (r12.hasNext() == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x01f7, code lost:
    
        r13 = (B2.C0049m) r12.next();
        r14 = r13.f597o.f462o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0201, code lost:
    
        if (r14 == null) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0203, code lost:
    
        j(r13, f(r14.f467t));
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x020d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0157, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0138, code lost:
    
        r0 = r3.f13642o[r3.f13641n];
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0096, code lost:
    
        r4 = ((B2.C0049m) r1.first()).f597o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        r1 = new p3.C1303k();
        r4 = r12 instanceof B2.I;
        r5 = r11.f494a;
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r4 == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
    
        r4 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
    
        C3.l.c(r4);
        r4 = r4.f462o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003e, code lost:
    
        if (r4 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0040, code lost:
    
        r7 = r15.listIterator(r15.size());
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
    
        if (r7.hasPrevious() == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004e, code lost:
    
        r8 = r7.previous();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
    
        if (C3.l.a(((B2.C0049m) r8).f597o, r4) == false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005f, code lost:
    
        r8 = (B2.C0049m) r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0061, code lost:
    
        if (r8 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0063, code lost:
    
        r8 = B2.C0045i.M(r5, r4, r13, h(), r11.f509p);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006d, code lost:
    
        r1.e(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0075, code lost:
    
        if ((!r3.isEmpty()) == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2:0x0007, code lost:
    
        if (r1 == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007f, code lost:
    
        if (((B2.C0049m) r3.last()).f597o != r4) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0081, code lost:
    
        q(r11, (B2.C0049m) r3.last());
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x005e, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008a, code lost:
    
        if (r4 == null) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008c, code lost:
    
        if (r4 != r12) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0092, code lost:
    
        if (r1.isEmpty() == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0094, code lost:
    
        r4 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009e, code lost:
    
        if (r4 == null) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a6, code lost:
    
        if (d(r4.f467t) == r4) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a8, code lost:
    
        r4 = r4.f462o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00aa, code lost:
    
        if (r4 == null) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000d, code lost:
    
        if (r3.isEmpty() != false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ac, code lost:
    
        if (r13 == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b2, code lost:
    
        if (r13.isEmpty() != true) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b4, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00b7, code lost:
    
        r8 = r15.listIterator(r15.size());
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c3, code lost:
    
        if (r8.hasPrevious() == false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00c5, code lost:
    
        r9 = r8.previous();
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00d2, code lost:
    
        if (C3.l.a(((B2.C0049m) r9).f597o, r4) == false) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00d6, code lost:
    
        r9 = (B2.C0049m) r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00d8, code lost:
    
        if (r9 != null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00da, code lost:
    
        r9 = B2.C0045i.M(r5, r4, r4.a(r7), h(), r11.f509p);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00e8, code lost:
    
        r1.e(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00d5, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00b6, code lost:
    
        r7 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0019, code lost:
    
        if ((((B2.C0049m) r3.last()).f597o instanceof B2.InterfaceC0040d) == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00f0, code lost:
    
        if (r1.isEmpty() == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00f3, code lost:
    
        r0 = ((B2.C0049m) r1.first()).f597o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00ff, code lost:
    
        if (r3.isEmpty() != false) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x010b, code lost:
    
        if ((((B2.C0049m) r3.last()).f597o instanceof B2.I) == false) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x010d, code lost:
    
        r2 = ((B2.C0049m) r3.last()).f597o;
        C3.l.d(r2, "null cannot be cast to non-null type androidx.navigation.NavGraph");
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0124, code lost:
    
        if (((B2.I) r2).f481x.c(r0.f467t) != null) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0126, code lost:
    
        q(r11, (B2.C0049m) r3.last());
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0134, code lost:
    
        if (r3.isEmpty() == false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0136, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x013e, code lost:
    
        r0 = (B2.C0049m) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0140, code lost:
    
        if (r0 != null) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002a, code lost:
    
        if (n(((B2.C0049m) r3.last()).f597o.f467t, true, false) != false) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0146, code lost:
    
        if (r1.isEmpty() == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0148, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0150, code lost:
    
        r0 = (B2.C0049m) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x014a, code lost:
    
        r0 = r1.f13642o[r1.f13641n];
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0152, code lost:
    
        if (r0 == null) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0154, code lost:
    
        r0 = r0.f597o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x015e, code lost:
    
        if (C3.l.a(r0, r11.f496c) != false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0160, code lost:
    
        r15 = r15.listIterator(r15.size());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(B2.F r12, android.os.Bundle r13, B2.C0049m r14, java.util.List r15) {
        /*
            Method dump skipped, instructions count: 526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.M.a(B2.F, android.os.Bundle, B2.m, java.util.List):void");
    }

    public final boolean b() {
        C1303k c1303k;
        while (true) {
            c1303k = this.f500g;
            if (c1303k.isEmpty() || !(((C0049m) c1303k.last()).f597o instanceof I)) {
                break;
            }
            q(this, (C0049m) c1303k.last());
        }
        C0049m c0049m = (C0049m) c1303k.k();
        ArrayList arrayList = this.f491B;
        if (c0049m != null) {
            arrayList.add(c0049m);
        }
        this.f490A++;
        v();
        int i5 = this.f490A - 1;
        this.f490A = i5;
        if (i5 == 0) {
            ArrayList G02 = AbstractC1306n.G0(arrayList);
            arrayList.clear();
            Iterator it = G02.iterator();
            while (it.hasNext()) {
                C0049m c0049m2 = (C0049m) it.next();
                Iterator it2 = this.f510q.iterator();
                if (it2.hasNext()) {
                    AbstractC0703a.p(it2.next());
                    F f5 = c0049m2.f597o;
                    c0049m2.g();
                    throw null;
                }
                this.f492C.f(c0049m2);
            }
            ArrayList G03 = AbstractC1306n.G0(c1303k);
            Q3.T t4 = this.f501h;
            t4.getClass();
            t4.m(null, G03);
            ArrayList r5 = r();
            Q3.T t5 = this.f502i;
            t5.getClass();
            t5.m(null, r5);
        }
        return c0049m != null;
    }

    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object, C3.s] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, C3.s] */
    public final boolean c(ArrayList arrayList, F f5, boolean z4, boolean z5) {
        String str;
        ?? obj = new Object();
        C1303k c1303k = new C1303k();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            c0 c0Var = (c0) it.next();
            ?? obj2 = new Object();
            C0049m c0049m = (C0049m) this.f500g.last();
            this.f518y = new C0053q(obj2, obj, this, z5, c1303k);
            c0Var.e(c0049m, z5);
            this.f518y = null;
            if (!obj2.f1297n) {
                break;
            }
        }
        if (z5) {
            LinkedHashMap linkedHashMap = this.f506m;
            if (!z4) {
                J3.g gVar = new J3.g(new J3.r(J3.m.v0(f5, C0038b.f564r), new r(this, 0), 0));
                while (gVar.hasNext()) {
                    Integer valueOf = Integer.valueOf(((F) gVar.next()).f467t);
                    C0050n c0050n = (C0050n) (c1303k.isEmpty() ? null : c1303k.f13642o[c1303k.f13641n]);
                    linkedHashMap.put(valueOf, c0050n != null ? c0050n.f608n : null);
                }
            }
            if (!c1303k.isEmpty()) {
                C0050n c0050n2 = (C0050n) c1303k.first();
                J3.g gVar2 = new J3.g(new J3.r(J3.m.v0(d(c0050n2.f609o), C0038b.f565s), new r(this, 1), 0));
                while (true) {
                    boolean hasNext = gVar2.hasNext();
                    str = c0050n2.f608n;
                    if (!hasNext) {
                        break;
                    }
                    linkedHashMap.put(Integer.valueOf(((F) gVar2.next()).f467t), str);
                }
                if (linkedHashMap.values().contains(str)) {
                    this.f507n.put(str, c1303k);
                }
            }
        }
        w();
        return obj.f1297n;
    }

    public final F d(int i5) {
        F f5;
        I i6 = this.f496c;
        if (i6 == null) {
            return null;
        }
        if (i6.f467t == i5) {
            return i6;
        }
        C0049m c0049m = (C0049m) this.f500g.k();
        if (c0049m == null || (f5 = c0049m.f597o) == null) {
            f5 = this.f496c;
            C3.l.c(f5);
        }
        return e(i5, f5, false);
    }

    public final C0049m f(int i5) {
        Object obj;
        C1303k c1303k = this.f500g;
        ListIterator listIterator = c1303k.listIterator(c1303k.a());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            if (((C0049m) obj).f597o.f467t == i5) {
                break;
            }
        }
        C0049m c0049m = (C0049m) obj;
        if (c0049m != null) {
            return c0049m;
        }
        StringBuilder j5 = AbstractC0703a.j("No destination with ID ", i5, " is on the NavController's back stack. The current destination is ");
        C0049m c0049m2 = (C0049m) c1303k.k();
        j5.append(c0049m2 != null ? c0049m2.f597o : null);
        throw new IllegalArgumentException(j5.toString().toString());
    }

    public final I g() {
        I i5 = this.f496c;
        if (i5 == null) {
            throw new IllegalStateException("You must call setGraph() before calling getGraph()".toString());
        }
        C3.l.d(i5, "null cannot be cast to non-null type androidx.navigation.NavGraph");
        return i5;
    }

    public final EnumC0520o h() {
        return this.f508o == null ? EnumC0520o.f8579p : this.f511r;
    }

    public final I i(C1303k c1303k) {
        F f5;
        C0049m c0049m = (C0049m) c1303k.k();
        if (c0049m == null || (f5 = c0049m.f597o) == null) {
            f5 = this.f496c;
            C3.l.c(f5);
        }
        if (f5 instanceof I) {
            return (I) f5;
        }
        I i5 = f5.f462o;
        C3.l.c(i5);
        return i5;
    }

    public final void j(C0049m c0049m, C0049m c0049m2) {
        this.f504k.put(c0049m, c0049m2);
        LinkedHashMap linkedHashMap = this.f505l;
        if (linkedHashMap.get(c0049m2) == null) {
            linkedHashMap.put(c0049m2, new AtomicInteger(0));
        }
        Object obj = linkedHashMap.get(c0049m2);
        C3.l.c(obj);
        ((AtomicInteger) obj).incrementAndGet();
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x021f, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0105, code lost:
    
        if (r28.f467t == r2.f467t) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f7, code lost:
    
        if (r15.equals(r2) == false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0107, code lost:
    
        r2 = new p3.C1303k();
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0110, code lost:
    
        if (p3.AbstractC1307o.V(r4) < r14) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0112, code lost:
    
        r6 = (B2.C0049m) p3.AbstractC1312t.g0(r4);
        u(r6);
        r11 = new B2.C0049m(r6.f596n, r6.f597o, r6.f597o.a(r29), r6.f599q, r6.f600r, r6.f601s, r6.f602t);
        r11.f599q = r6.f599q;
        r11.h(r6.f606x);
        r2.e(r11);
        r14 = r14;
        r12 = r12;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x015c, code lost:
    
        r26 = r9;
        r25 = r12;
        r1 = r2.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0168, code lost:
    
        if (r1.hasNext() == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x016a, code lost:
    
        r6 = (B2.C0049m) r1.next();
        r9 = r6.f597o.f462o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0174, code lost:
    
        if (r9 == null) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0176, code lost:
    
        j(r6, f(r9.f467t));
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x017f, code lost:
    
        r4.g(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0183, code lost:
    
        r1 = r2.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x018b, code lost:
    
        if (r1.hasNext() == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x018d, code lost:
    
        r2 = (B2.C0049m) r1.next();
        r4 = r3.b(r2.f597o.f461n);
        r6 = r2.f597o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x019f, code lost:
    
        if ((r6 instanceof B2.F) == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01a2, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01a3, code lost:
    
        if (r6 != null) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01a7, code lost:
    
        r9 = new B2.Q();
        r9.f541b = true;
        r12 = r9.f541b;
        r13 = r9.f540a;
        r13.f520a = r12;
        r13.f521b = r9.f542c;
        r12 = r9.f543d;
        r9 = r9.f544e;
        r13.f522c = r12;
        r13.f523d = null;
        r13.f524e = false;
        r13.f525f = r9;
        r13.a();
        r4.c(r6);
        r4 = r4.b();
        r6 = r4.f614a;
        r6.lock();
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01d6, code lost:
    
        r9 = p3.AbstractC1306n.G0((java.util.Collection) r4.f618e.f6758n.getValue());
        r12 = r9.listIterator(r9.size());
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01f0, code lost:
    
        if (r12.hasPrevious() == false) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0200, code lost:
    
        if (C3.l.a(((B2.C0049m) r12.previous()).f601s, r2.f601s) == false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0202, code lost:
    
        r12 = r12.nextIndex();
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x020a, code lost:
    
        r9.set(r12, r2);
        r2 = r4.f615b;
        r2.getClass();
        r2.m(null, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0216, code lost:
    
        r6.unlock();
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0209, code lost:
    
        r12 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0207, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x021b, code lost:
    
        r6.unlock();
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x021e, code lost:
    
        throw r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x009c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0266 A[LOOP:1: B:20:0x0260->B:22:0x0266, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a1  */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, C3.s] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k(B2.F r28, android.os.Bundle r29, B2.P r30) {
        /*
            Method dump skipped, instructions count: 641
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.M.k(B2.F, android.os.Bundle, B2.P):void");
    }

    public final void l(String str, B3.c cVar) {
        C3.l.f(str, "route");
        P M4 = m4.d.M(cVar);
        if (this.f496c == null) {
            throw new IllegalArgumentException(("Cannot navigate to " + str + ". Navigation graph has not been set for NavController " + this + '.').toString());
        }
        I i5 = i(this.f500g);
        D j5 = i5.j(str, true, i5);
        if (j5 == null) {
            throw new IllegalArgumentException("Navigation destination that matches route " + str + " cannot be found in the navigation graph " + this.f496c);
        }
        Bundle bundle = j5.f454o;
        F f5 = j5.f453n;
        Bundle a5 = f5.a(bundle);
        if (a5 == null) {
            a5 = new Bundle();
        }
        Intent intent = new Intent();
        int i6 = F.f460w;
        String str2 = f5.f468u;
        Uri parse = Uri.parse(str2 != null ? "android-app://androidx.navigation/".concat(str2) : "");
        C3.l.b(parse);
        intent.setDataAndType(parse, null);
        intent.setAction(null);
        a5.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
        k(f5, a5, M4);
    }

    public final void m() {
        C1303k c1303k = this.f500g;
        if (c1303k.isEmpty()) {
            return;
        }
        C0049m c0049m = (C0049m) c1303k.k();
        F f5 = c0049m != null ? c0049m.f597o : null;
        C3.l.c(f5);
        if (n(f5.f467t, true, false)) {
            b();
        }
    }

    public final boolean n(int i5, boolean z4, boolean z5) {
        F f5;
        C1303k c1303k = this.f500g;
        if (c1303k.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = AbstractC1306n.z0(c1303k).iterator();
        while (true) {
            if (!it.hasNext()) {
                f5 = null;
                break;
            }
            f5 = ((C0049m) it.next()).f597o;
            c0 b5 = this.f515v.b(f5.f461n);
            if (z4 || f5.f467t != i5) {
                arrayList.add(b5);
            }
            if (f5.f467t == i5) {
                break;
            }
        }
        if (f5 != null) {
            return c(arrayList, f5, z4, z5);
        }
        int i6 = F.f460w;
        Log.i("NavController", "Ignoring popBackStack to destination " + AbstractC0474a.v(this.f494a, i5) + " as it was not found on the current back stack");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00ca A[EDGE_INSN: B:15:0x00ca->B:16:0x00ca BREAK  A[LOOP:0: B:6:0x001d->B:25:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[LOOP:0: B:6:0x001d->B:25:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean o(java.lang.String r18, boolean r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.M.o(java.lang.String, boolean, boolean):boolean");
    }

    public final void p(C0049m c0049m, boolean z4, C1303k c1303k) {
        C0059x c0059x;
        Q3.B b5;
        Set set;
        C1303k c1303k2 = this.f500g;
        C0049m c0049m2 = (C0049m) c1303k2.last();
        if (!C3.l.a(c0049m2, c0049m)) {
            throw new IllegalStateException(("Attempted to pop " + c0049m.f597o + ", which is not the top of the back stack (" + c0049m2.f597o + ')').toString());
        }
        AbstractC1312t.g0(c1303k2);
        C0052p c0052p = (C0052p) this.f516w.get(this.f515v.b(c0049m2.f597o.f461n));
        boolean z5 = true;
        if ((c0052p == null || (b5 = c0052p.f619f) == null || (set = (Set) b5.f6758n.getValue()) == null || !set.contains(c0049m2)) && !this.f505l.containsKey(c0049m2)) {
            z5 = false;
        }
        EnumC0520o enumC0520o = c0049m2.f603u.f8588g;
        EnumC0520o enumC0520o2 = EnumC0520o.f8579p;
        if (enumC0520o.compareTo(enumC0520o2) >= 0) {
            if (z4) {
                c0049m2.h(enumC0520o2);
                c1303k.e(new C0050n(c0049m2));
            }
            if (z5) {
                c0049m2.h(enumC0520o2);
            } else {
                c0049m2.h(EnumC0520o.f8577n);
                u(c0049m2);
            }
        }
        if (z4 || z5 || (c0059x = this.f509p) == null) {
            return;
        }
        String str = c0049m2.f601s;
        C3.l.f(str, "backStackEntryId");
        androidx.lifecycle.U u4 = (androidx.lifecycle.U) c0059x.f646b.remove(str);
        if (u4 != null) {
            u4.a();
        }
    }

    public final ArrayList r() {
        EnumC0520o enumC0520o;
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f516w.values().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            enumC0520o = EnumC0520o.f8580q;
            if (!hasNext) {
                break;
            }
            Iterable iterable = (Iterable) ((C0052p) it.next()).f619f.f6758n.getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : iterable) {
                C0049m c0049m = (C0049m) obj;
                if (!arrayList.contains(c0049m) && c0049m.f606x.compareTo(enumC0520o) < 0) {
                    arrayList2.add(obj);
                }
            }
            AbstractC1312t.e0(arrayList, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = this.f500g.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            C0049m c0049m2 = (C0049m) next;
            if (!arrayList.contains(c0049m2) && c0049m2.f606x.compareTo(enumC0520o) >= 0) {
                arrayList3.add(next);
            }
        }
        AbstractC1312t.e0(arrayList, arrayList3);
        ArrayList arrayList4 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object next2 = it3.next();
            if (!(((C0049m) next2).f597o instanceof I)) {
                arrayList4.add(next2);
            }
        }
        return arrayList4;
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, C3.s] */
    public final boolean s(int i5, Bundle bundle, P p4) {
        F g5;
        C0049m c0049m;
        F f5;
        LinkedHashMap linkedHashMap = this.f506m;
        if (!linkedHashMap.containsKey(Integer.valueOf(i5))) {
            return false;
        }
        String str = (String) linkedHashMap.get(Integer.valueOf(i5));
        Collection values = linkedHashMap.values();
        C3.l.f(values, "<this>");
        Iterator it = values.iterator();
        while (it.hasNext()) {
            if (Boolean.valueOf(C3.l.a((String) it.next(), str)).booleanValue()) {
                it.remove();
            }
        }
        C1303k c1303k = (C1303k) C3.z.c(this.f507n).remove(str);
        ArrayList arrayList = new ArrayList();
        C0049m c0049m2 = (C0049m) this.f500g.k();
        if (c0049m2 == null || (g5 = c0049m2.f597o) == null) {
            g5 = g();
        }
        if (c1303k != null) {
            Iterator it2 = c1303k.iterator();
            while (it2.hasNext()) {
                C0050n c0050n = (C0050n) it2.next();
                F e5 = e(c0050n.f609o, g5, true);
                Context context = this.f494a;
                if (e5 == null) {
                    int i6 = F.f460w;
                    throw new IllegalStateException(("Restore State failed: destination " + AbstractC0474a.v(context, c0050n.f609o) + " cannot be found from the current destination " + g5).toString());
                }
                arrayList.add(c0050n.a(context, e5, h(), this.f509p));
                g5 = e5;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object next = it3.next();
            if (!(((C0049m) next).f597o instanceof I)) {
                arrayList3.add(next);
            }
        }
        Iterator it4 = arrayList3.iterator();
        while (true) {
            String str2 = null;
            if (!it4.hasNext()) {
                break;
            }
            C0049m c0049m3 = (C0049m) it4.next();
            List list = (List) AbstractC1306n.u0(arrayList2);
            if (list != null && (c0049m = (C0049m) AbstractC1306n.t0(list)) != null && (f5 = c0049m.f597o) != null) {
                str2 = f5.f461n;
            }
            if (C3.l.a(str2, c0049m3.f597o.f461n)) {
                list.add(c0049m3);
            } else {
                arrayList2.add(AbstractC1307o.Y(c0049m3));
            }
        }
        ?? obj = new Object();
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            List list2 = (List) it5.next();
            c0 b5 = this.f515v.b(((C0049m) AbstractC1306n.m0(list2)).f597o.f461n);
            this.f517x = new C0054s(obj, arrayList, new Object(), this, bundle, 0);
            b5.d(list2, p4);
            this.f517x = null;
        }
        return obj.f1297n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02ed A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x026d A[LOOP:15: B:238:0x0267->B:240:0x026d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x020a  */
    /* JADX WARN: Type inference failed for: r12v8, types: [B2.I, B2.F, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v13, types: [B2.I, B2.F, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r24v0, types: [B2.M, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12, types: [B2.I, B2.F, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v19, types: [B2.I, B2.F, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v61 */
    /* JADX WARN: Type inference failed for: r3v62 */
    /* JADX WARN: Type inference failed for: r4v8, types: [B2.I, B2.F] */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v15, types: [B2.I, B2.F] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t(B2.I r25) {
        /*
            Method dump skipped, instructions count: 1392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.M.t(B2.I):void");
    }

    public final void u(C0049m c0049m) {
        C3.l.f(c0049m, "child");
        C0049m c0049m2 = (C0049m) this.f504k.remove(c0049m);
        if (c0049m2 == null) {
            return;
        }
        LinkedHashMap linkedHashMap = this.f505l;
        AtomicInteger atomicInteger = (AtomicInteger) linkedHashMap.get(c0049m2);
        Integer valueOf = atomicInteger != null ? Integer.valueOf(atomicInteger.decrementAndGet()) : null;
        if (valueOf != null && valueOf.intValue() == 0) {
            C0052p c0052p = (C0052p) this.f516w.get(this.f515v.b(c0049m2.f597o.f461n));
            if (c0052p != null) {
                c0052p.b(c0049m2);
            }
            linkedHashMap.remove(c0049m2);
        }
    }

    public final void v() {
        AtomicInteger atomicInteger;
        Q3.B b5;
        Set set;
        ArrayList G02 = AbstractC1306n.G0(this.f500g);
        if (G02.isEmpty()) {
            return;
        }
        F f5 = ((C0049m) AbstractC1306n.t0(G02)).f597o;
        ArrayList arrayList = new ArrayList();
        if (f5 instanceof InterfaceC0040d) {
            Iterator it = AbstractC1306n.z0(G02).iterator();
            while (it.hasNext()) {
                F f6 = ((C0049m) it.next()).f597o;
                arrayList.add(f6);
                if (!(f6 instanceof InterfaceC0040d) && !(f6 instanceof I)) {
                    break;
                }
            }
        }
        HashMap hashMap = new HashMap();
        for (C0049m c0049m : AbstractC1306n.z0(G02)) {
            EnumC0520o enumC0520o = c0049m.f606x;
            F f7 = c0049m.f597o;
            EnumC0520o enumC0520o2 = EnumC0520o.f8581r;
            EnumC0520o enumC0520o3 = EnumC0520o.f8580q;
            if (f5 != null && f7.f467t == f5.f467t) {
                if (enumC0520o != enumC0520o2) {
                    C0052p c0052p = (C0052p) this.f516w.get(this.f515v.b(f7.f461n));
                    if (C3.l.a((c0052p == null || (b5 = c0052p.f619f) == null || (set = (Set) b5.f6758n.getValue()) == null) ? null : Boolean.valueOf(set.contains(c0049m)), Boolean.TRUE) || ((atomicInteger = (AtomicInteger) this.f505l.get(c0049m)) != null && atomicInteger.get() == 0)) {
                        hashMap.put(c0049m, enumC0520o3);
                    } else {
                        hashMap.put(c0049m, enumC0520o2);
                    }
                }
                F f8 = (F) AbstractC1306n.n0(arrayList);
                if (f8 != null && f8.f467t == f7.f467t) {
                    AbstractC1312t.f0(arrayList);
                }
                f5 = f5.f462o;
            } else if ((!arrayList.isEmpty()) && f7.f467t == ((F) AbstractC1306n.m0(arrayList)).f467t) {
                F f9 = (F) AbstractC1312t.f0(arrayList);
                if (enumC0520o == enumC0520o2) {
                    c0049m.h(enumC0520o3);
                } else if (enumC0520o != enumC0520o3) {
                    hashMap.put(c0049m, enumC0520o3);
                }
                I i5 = f9.f462o;
                if (i5 != null && !arrayList.contains(i5)) {
                    arrayList.add(i5);
                }
            } else {
                c0049m.h(EnumC0520o.f8579p);
            }
        }
        Iterator it2 = G02.iterator();
        while (it2.hasNext()) {
            C0049m c0049m2 = (C0049m) it2.next();
            EnumC0520o enumC0520o4 = (EnumC0520o) hashMap.get(c0049m2);
            if (enumC0520o4 != null) {
                c0049m2.h(enumC0520o4);
            } else {
                c0049m2.i();
            }
        }
    }

    public final void w() {
        int i5;
        boolean z4 = false;
        if (this.f514u) {
            C1303k c1303k = this.f500g;
            if ((c1303k instanceof Collection) && c1303k.isEmpty()) {
                i5 = 0;
            } else {
                Iterator it = c1303k.iterator();
                i5 = 0;
                while (it.hasNext()) {
                    if ((!(((C0049m) it.next()).f597o instanceof I)) && (i5 = i5 + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
            }
            if (i5 > 1) {
                z4 = true;
            }
        }
        C0057v c0057v = this.f513t;
        c0057v.f9126a = z4;
        B3.a aVar = c0057v.f9128c;
        if (aVar != null) {
            aVar.a();
        }
    }
}
