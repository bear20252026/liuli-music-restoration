package N1;

import A1.J;
import D1.A;
import F1.RunnableC0165t;
import android.content.Context;
import android.os.Handler;
import c3.AbstractC0582K;
import c3.AbstractC0584M;
import c3.f0;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import x1.q;
import x1.t;

/* loaded from: classes.dex */
public final class g implements d, J {

    /* renamed from: n, reason: collision with root package name */
    public static final f0 f5924n = AbstractC0582K.o(4300000L, 3200000L, 2400000L, 1700000L, 860000L);

    /* renamed from: o, reason: collision with root package name */
    public static final f0 f5925o = AbstractC0582K.o(1500000L, 980000L, 750000L, 520000L, 290000L);

    /* renamed from: p, reason: collision with root package name */
    public static final f0 f5926p = AbstractC0582K.o(2000000L, 1300000L, 1000000L, 860000L, 610000L);

    /* renamed from: q, reason: collision with root package name */
    public static final f0 f5927q = AbstractC0582K.o(2500000L, 1700000L, 1200000L, 970000L, 680000L);

    /* renamed from: r, reason: collision with root package name */
    public static final f0 f5928r = AbstractC0582K.o(4700000L, 2800000L, 2100000L, 1700000L, 980000L);

    /* renamed from: s, reason: collision with root package name */
    public static final f0 f5929s = AbstractC0582K.o(2700000L, 2000000L, 1600000L, 1300000L, 1000000L);

    /* renamed from: t, reason: collision with root package name */
    public static g f5930t;

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0584M f5931a;

    /* renamed from: b, reason: collision with root package name */
    public final c f5932b = new c(0);

    /* renamed from: c, reason: collision with root package name */
    public final t f5933c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f5934d;

    /* renamed from: e, reason: collision with root package name */
    public final p f5935e;

    /* renamed from: f, reason: collision with root package name */
    public int f5936f;

    /* renamed from: g, reason: collision with root package name */
    public long f5937g;

    /* renamed from: h, reason: collision with root package name */
    public long f5938h;

    /* renamed from: i, reason: collision with root package name */
    public long f5939i;

    /* renamed from: j, reason: collision with root package name */
    public long f5940j;

    /* renamed from: k, reason: collision with root package name */
    public long f5941k;

    /* renamed from: l, reason: collision with root package name */
    public long f5942l;

    /* renamed from: m, reason: collision with root package name */
    public int f5943m;

    public g(Context context, HashMap hashMap, int i5, t tVar, boolean z4) {
        this.f5931a = AbstractC0584M.a(hashMap);
        this.f5935e = new p(i5);
        this.f5933c = tVar;
        this.f5934d = z4;
        if (context == null) {
            this.f5943m = 0;
            this.f5941k = c(0);
            return;
        }
        q d5 = q.d(context);
        int e5 = d5.e();
        this.f5943m = e5;
        this.f5941k = c(e5);
        f fVar = new f(this);
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) d5.f16701p;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference.get() == null) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        copyOnWriteArrayList.add(new WeakReference(fVar));
        ((Handler) d5.f16700o).post(new A(d5, 12, fVar));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:1041:0x0cd7, code lost:
    
        if (r8.equals("AI") == false) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int[] a(java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 8584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: N1.g.a(java.lang.String):int[]");
    }

    public final void b(Handler handler, E1.f fVar) {
        fVar.getClass();
        c cVar = this.f5932b;
        cVar.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = cVar.f5916a;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.f5914b == fVar) {
                bVar.f5915c = true;
                copyOnWriteArrayList.remove(bVar);
            }
        }
        copyOnWriteArrayList.add(new b(handler, fVar));
    }

    public final long c(int i5) {
        Integer valueOf = Integer.valueOf(i5);
        AbstractC0584M abstractC0584M = this.f5931a;
        Long l5 = (Long) abstractC0584M.get(valueOf);
        if (l5 == null) {
            l5 = (Long) abstractC0584M.get(0);
        }
        if (l5 == null) {
            l5 = 1000000L;
        }
        return l5.longValue();
    }

    public final void d(int i5, long j5, long j6) {
        if (i5 == 0 && j5 == 0 && j6 == this.f5942l) {
            return;
        }
        this.f5942l = j6;
        Iterator it = this.f5932b.f5916a.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (!bVar.f5915c) {
                bVar.f5913a.post(new RunnableC0165t(bVar, i5, j5, j6, 1));
            }
        }
    }
}
