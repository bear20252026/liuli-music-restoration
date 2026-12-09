package b0;

import A2.M;
import C0.d;
import C0.e;
import C0.i;
import C3.l;
import F0.m;
import F1.I;
import P3.g;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import androidx.lifecycle.InterfaceC0510e;
import androidx.lifecycle.InterfaceC0524t;
import d.C0624B;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m.AbstractC1004i;
import m.C1001f;
import m.C1011p;
import m.q;
import o3.z;
import y0.D;
import z0.AbstractC1798K;
import z0.C1842s;
import z0.I0;

/* loaded from: classes.dex */
public final class c implements InterfaceC0510e, View.OnAttachStateChangeListener {

    /* renamed from: A, reason: collision with root package name */
    public final C1011p f8615A;

    /* renamed from: B, reason: collision with root package name */
    public I0 f8616B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f8617C;

    /* renamed from: D, reason: collision with root package name */
    public final I f8618D;

    /* renamed from: n, reason: collision with root package name */
    public final C1842s f8619n;

    /* renamed from: o, reason: collision with root package name */
    public final B3.a f8620o;

    /* renamed from: p, reason: collision with root package name */
    public d f8621p;

    /* renamed from: q, reason: collision with root package name */
    public final C1011p f8622q = new C1011p();

    /* renamed from: r, reason: collision with root package name */
    public final q f8623r = new q();

    /* renamed from: s, reason: collision with root package name */
    public final long f8624s = 100;

    /* renamed from: t, reason: collision with root package name */
    public int f8625t = 1;

    /* renamed from: u, reason: collision with root package name */
    public boolean f8626u = true;

    /* renamed from: v, reason: collision with root package name */
    public final C1001f f8627v = new C1001f(0);

    /* renamed from: w, reason: collision with root package name */
    public final g f8628w = q0.c.a(1, 6, null);

    /* renamed from: x, reason: collision with root package name */
    public final Handler f8629x = new Handler(Looper.getMainLooper());

    /* renamed from: y, reason: collision with root package name */
    public C1011p f8630y;

    /* renamed from: z, reason: collision with root package name */
    public long f8631z;

    public c(C1842s c1842s, C0624B c0624b) {
        this.f8619n = c1842s;
        this.f8620o = c0624b;
        C1011p c1011p = AbstractC1004i.f11570a;
        l.d(c1011p, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f8630y = c1011p;
        this.f8615A = new C1011p();
        m a5 = c1842s.getSemanticsOwner().a();
        l.d(c1011p, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f8616B = new I0(a5, c1011p);
        this.f8618D = new I(8, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0063 A[Catch: all -> 0x002e, TryCatch #1 {all -> 0x002e, blocks: (B:12:0x002a, B:13:0x004e, B:17:0x005b, B:19:0x0063, B:21:0x006c, B:22:0x006f, B:24:0x0073, B:25:0x007c, B:34:0x003c), top: B:7:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x008d -> B:13:0x004e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(s3.InterfaceC1488d r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof b0.C0532b
            if (r0 == 0) goto L13
            r0 = r9
            b0.b r0 = (b0.C0532b) r0
            int r1 = r0.f8614r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f8614r = r1
            goto L18
        L13:
            b0.b r0 = new b0.b
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f8612p
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f8614r
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            P3.c r2 = r0.f8611o
            b0.c r5 = r0.f8610n
            e3.d.a0(r9)     // Catch: java.lang.Throwable -> L2e
            goto L4e
        L2e:
            r9 = move-exception
            goto L9c
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L38:
            P3.c r2 = r0.f8611o
            b0.c r5 = r0.f8610n
            e3.d.a0(r9)     // Catch: java.lang.Throwable -> L2e
            goto L5b
        L40:
            e3.d.a0(r9)
            P3.g r9 = r8.f8628w     // Catch: java.lang.Throwable -> L9a
            r9.getClass()     // Catch: java.lang.Throwable -> L9a
            P3.c r2 = new P3.c     // Catch: java.lang.Throwable -> L9a
            r2.<init>(r9)     // Catch: java.lang.Throwable -> L9a
            r5 = r8
        L4e:
            r0.f8610n = r5     // Catch: java.lang.Throwable -> L2e
            r0.f8611o = r2     // Catch: java.lang.Throwable -> L2e
            r0.f8614r = r4     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r9 = r2.b(r0)     // Catch: java.lang.Throwable -> L2e
            if (r9 != r1) goto L5b
            return r1
        L5b:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L2e
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L2e
            if (r9 == 0) goto L90
            r2.c()     // Catch: java.lang.Throwable -> L2e
            boolean r9 = r5.e()     // Catch: java.lang.Throwable -> L2e
            if (r9 == 0) goto L6f
            r5.h()     // Catch: java.lang.Throwable -> L2e
        L6f:
            boolean r9 = r5.f8617C     // Catch: java.lang.Throwable -> L2e
            if (r9 != 0) goto L7c
            r5.f8617C = r4     // Catch: java.lang.Throwable -> L2e
            android.os.Handler r9 = r5.f8629x     // Catch: java.lang.Throwable -> L2e
            F1.I r6 = r5.f8618D     // Catch: java.lang.Throwable -> L2e
            r9.post(r6)     // Catch: java.lang.Throwable -> L2e
        L7c:
            m.f r9 = r5.f8627v     // Catch: java.lang.Throwable -> L2e
            r9.clear()     // Catch: java.lang.Throwable -> L2e
            long r6 = r5.f8624s     // Catch: java.lang.Throwable -> L2e
            r0.f8610n = r5     // Catch: java.lang.Throwable -> L2e
            r0.f8611o = r2     // Catch: java.lang.Throwable -> L2e
            r0.f8614r = r3     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r9 = N3.AbstractC0419y.g(r6, r0)     // Catch: java.lang.Throwable -> L2e
            if (r9 != r1) goto L4e
            return r1
        L90:
            m.f r9 = r5.f8627v
            r9.clear()
            o3.z r9 = o3.z.f13166a
            return r9
        L98:
            r5 = r8
            goto L9c
        L9a:
            r9 = move-exception
            goto L98
        L9c:
            m.f r0 = r5.f8627v
            r0.clear()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: b0.c.a(s3.d):java.lang.Object");
    }

    public final C1011p d() {
        if (this.f8626u) {
            this.f8626u = false;
            this.f8630y = AbstractC1798K.n(this.f8619n.getSemanticsOwner());
            this.f8631z = System.currentTimeMillis();
        }
        return this.f8630y;
    }

    public final boolean e() {
        return this.f8621p != null;
    }

    @Override // androidx.lifecycle.InterfaceC0510e
    public final void g(InterfaceC0524t interfaceC0524t) {
        this.f8621p = (d) this.f8620o.a();
        m(this.f8619n.getSemanticsOwner().a());
        h();
    }

    public final void h() {
        String str;
        String str2;
        d dVar = this.f8621p;
        if (dVar != null && Build.VERSION.SDK_INT >= 29) {
            C1011p c1011p = this.f8622q;
            int i5 = c1011p.f11592e;
            Object obj = dVar.f1125a;
            String str3 = "TREAT_AS_VIEW_TREE_APPEARED";
            char c5 = 7;
            long j5 = -9187201950435737472L;
            View view = dVar.f1126b;
            if (i5 != 0) {
                ArrayList arrayList = new ArrayList();
                Object[] objArr = c1011p.f11590c;
                long[] jArr = c1011p.f11588a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i6 = 0;
                    while (true) {
                        long j6 = jArr[i6];
                        str2 = str3;
                        if ((((~j6) << 7) & j6 & j5) != j5) {
                            int i7 = 8 - ((~(i6 - length)) >>> 31);
                            for (int i8 = 0; i8 < i7; i8++) {
                                if ((j6 & 255) < 128) {
                                    arrayList.add((i) objArr[(i6 << 3) + i8]);
                                }
                                j6 >>= 8;
                            }
                            if (i7 != 8) {
                                break;
                            }
                        }
                        if (i6 == length) {
                            break;
                        }
                        i6++;
                        str3 = str2;
                        j5 = -9187201950435737472L;
                    }
                } else {
                    str2 = "TREAT_AS_VIEW_TREE_APPEARED";
                }
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i9 = 0; i9 < size; i9++) {
                    arrayList2.add(((i) arrayList.get(i9)).f1127a);
                }
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 34) {
                    C0.c.a(M.f(obj), arrayList2);
                } else if (i10 >= 29) {
                    ViewStructure b5 = C0.b.b(M.f(obj), view);
                    C0.a.a(b5).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
                    C0.b.d(M.f(obj), b5);
                    for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                        C0.b.d(M.f(obj), (ViewStructure) arrayList2.get(i11));
                    }
                    ViewStructure b6 = C0.b.b(M.f(obj), view);
                    str3 = str2;
                    C0.a.a(b6).putBoolean(str3, true);
                    C0.b.d(M.f(obj), b6);
                    c1011p.a();
                }
                str3 = str2;
                c1011p.a();
            }
            q qVar = this.f8623r;
            if (qVar.f11597d != 0) {
                ArrayList arrayList3 = new ArrayList();
                int[] iArr = qVar.f11595b;
                long[] jArr2 = qVar.f11594a;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i12 = 0;
                    while (true) {
                        long j7 = jArr2[i12];
                        long[] jArr3 = jArr2;
                        str = str3;
                        if ((((~j7) << c5) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i13 = 8 - ((~(i12 - length2)) >>> 31);
                            for (int i14 = 0; i14 < i13; i14++) {
                                if ((j7 & 255) < 128) {
                                    arrayList3.add(Integer.valueOf(iArr[(i12 << 3) + i14]));
                                }
                                j7 >>= 8;
                            }
                            if (i13 != 8) {
                                break;
                            }
                        }
                        if (i12 == length2) {
                            break;
                        }
                        i12++;
                        jArr2 = jArr3;
                        str3 = str;
                        c5 = 7;
                    }
                } else {
                    str = str3;
                }
                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                int size2 = arrayList3.size();
                for (int i15 = 0; i15 < size2; i15++) {
                    arrayList4.add(Long.valueOf(((Number) arrayList3.get(i15)).intValue()));
                }
                l.f(arrayList4, "<this>");
                long[] jArr4 = new long[arrayList4.size()];
                Iterator it = arrayList4.iterator();
                int i16 = 0;
                while (it.hasNext()) {
                    jArr4[i16] = ((Number) it.next()).longValue();
                    i16++;
                }
                int i17 = Build.VERSION.SDK_INT;
                if (i17 >= 34) {
                    C0.b.f(M.f(obj), e.a(view), jArr4);
                } else if (i17 >= 29) {
                    ViewStructure b7 = C0.b.b(M.f(obj), view);
                    C0.a.a(b7).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
                    C0.b.d(M.f(obj), b7);
                    C0.b.f(M.f(obj), e.a(view), jArr4);
                    ViewStructure b8 = C0.b.b(M.f(obj), view);
                    C0.a.a(b8).putBoolean(str, true);
                    C0.b.d(M.f(obj), b8);
                }
                qVar.b();
            }
        }
    }

    @Override // androidx.lifecycle.InterfaceC0510e
    public final void i(InterfaceC0524t interfaceC0524t) {
        n(this.f8619n.getSemanticsOwner().a());
        h();
        this.f8621p = null;
    }

    public final void j(m mVar, I0 i02) {
        List h5 = m.h(mVar, true, 4);
        int size = h5.size();
        for (int i5 = 0; i5 < size; i5++) {
            m mVar2 = (m) h5.get(i5);
            if (d().b(mVar2.f2166g) && !i02.f17376b.c(mVar2.f2166g)) {
                m(mVar2);
            }
        }
        C1011p c1011p = this.f8615A;
        int[] iArr = c1011p.f11589b;
        long[] jArr = c1011p.f11588a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i6 = 0;
            while (true) {
                long j5 = jArr[i6];
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                    for (int i8 = 0; i8 < i7; i8++) {
                        if ((255 & j5) < 128) {
                            int i9 = iArr[(i6 << 3) + i8];
                            if (!d().b(i9)) {
                                C1011p c1011p2 = this.f8622q;
                                if (c1011p2.c(i9)) {
                                    c1011p2.h(i9);
                                } else {
                                    this.f8623r.a(i9);
                                }
                            }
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
        List h6 = m.h(mVar, true, 4);
        int size2 = h6.size();
        for (int i10 = 0; i10 < size2; i10++) {
            m mVar3 = (m) h6.get(i10);
            if (d().b(mVar3.f2166g)) {
                int i11 = mVar3.f2166g;
                if (c1011p.b(i11)) {
                    Object f5 = c1011p.f(i11);
                    if (f5 == null) {
                        e3.d.Z("node not present in pruned tree before this change");
                        throw null;
                    }
                    j(mVar3, (I0) f5);
                } else {
                    continue;
                }
            }
        }
    }

    public final void k(int i5, String str) {
        d dVar;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29 && (dVar = this.f8621p) != null) {
            long j5 = i5;
            Object obj = dVar.f1125a;
            AutofillId a5 = i6 >= 29 ? C0.b.a(M.f(obj), e.a(dVar.f1126b), j5) : null;
            if (a5 == null) {
                e3.d.Z("Invalid content capture ID");
                throw null;
            }
            if (i6 >= 29) {
                C0.b.e(M.f(obj), a5, str);
            }
        }
    }

    public final void l(m mVar, I0 i02) {
        q qVar = new q();
        List h5 = m.h(mVar, true, 4);
        int size = h5.size();
        int i5 = 0;
        while (true) {
            g gVar = this.f8628w;
            z zVar = z.f13166a;
            C1001f c1001f = this.f8627v;
            D d5 = mVar.f2162c;
            if (i5 >= size) {
                q qVar2 = i02.f17376b;
                int[] iArr = qVar2.f11595b;
                long[] jArr = qVar2.f11594a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i6 = 0;
                    while (true) {
                        long j5 = jArr[i6];
                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i7 = 8;
                            int i8 = 8 - ((~(i6 - length)) >>> 31);
                            for (int i9 = 0; i9 < i8; i9++) {
                                if ((j5 & 255) < 128) {
                                    if (!qVar.c(iArr[(i6 << 3) + i9])) {
                                        if (c1001f.add(d5)) {
                                            gVar.p(zVar);
                                            return;
                                        }
                                        return;
                                    }
                                    i7 = 8;
                                }
                                j5 >>= i7;
                            }
                            if (i8 != i7) {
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
                List h6 = m.h(mVar, true, 4);
                int size2 = h6.size();
                for (int i10 = 0; i10 < size2; i10++) {
                    m mVar2 = (m) h6.get(i10);
                    if (d().b(mVar2.f2166g)) {
                        Object f5 = this.f8615A.f(mVar2.f2166g);
                        if (f5 == null) {
                            e3.d.Z("node not present in pruned tree before this change");
                            throw null;
                        }
                        l(mVar2, (I0) f5);
                    }
                }
                return;
            }
            m mVar3 = (m) h5.get(i5);
            if (d().b(mVar3.f2166g)) {
                q qVar3 = i02.f17376b;
                int i11 = mVar3.f2166g;
                if (!qVar3.c(i11)) {
                    if (c1001f.add(d5)) {
                        gVar.p(zVar);
                        return;
                    }
                    return;
                }
                qVar.a(i11);
            }
            i5++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0216, code lost:
    
        r15 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a0, code lost:
    
        if (r10 == null) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0214, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L118;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m(F0.m r21) {
        /*
            Method dump skipped, instructions count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b0.c.m(F0.m):void");
    }

    public final void n(m mVar) {
        if (e()) {
            int i5 = mVar.f2166g;
            C1011p c1011p = this.f8622q;
            if (c1011p.c(i5)) {
                c1011p.h(i5);
            } else {
                this.f8623r.a(i5);
            }
            List h5 = m.h(mVar, true, 4);
            int size = h5.size();
            for (int i6 = 0; i6 < size; i6++) {
                n((m) h5.get(i6));
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f8629x.removeCallbacks(this.f8618D);
        this.f8621p = null;
    }
}
