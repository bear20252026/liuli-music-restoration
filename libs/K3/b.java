package K3;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class b implements Iterator, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public int f4669n = -1;

    /* renamed from: o, reason: collision with root package name */
    public int f4670o;

    /* renamed from: p, reason: collision with root package name */
    public int f4671p;

    /* renamed from: q, reason: collision with root package name */
    public H3.d f4672q;

    /* renamed from: r, reason: collision with root package name */
    public int f4673r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ c f4674s;

    public b(c cVar) {
        this.f4674s = cVar;
        int q5 = m4.d.q(cVar.f4676b, 0, cVar.f4675a.length());
        this.f4670o = q5;
        this.f4671p = q5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
    
        if (r6 < r3) goto L9;
     */
    /* JADX WARN: Type inference failed for: r0v7, types: [H3.d, H3.b] */
    /* JADX WARN: Type inference failed for: r0v8, types: [H3.d, H3.b] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            r7 = this;
            int r0 = r7.f4671p
            r1 = 0
            if (r0 >= 0) goto Lb
            r7.f4669n = r1
            r0 = 0
            r7.f4672q = r0
            goto L7b
        Lb:
            K3.c r2 = r7.f4674s
            int r3 = r2.f4677c
            r4 = -1
            r5 = 1
            if (r3 <= 0) goto L1a
            int r6 = r7.f4673r
            int r6 = r6 + r5
            r7.f4673r = r6
            if (r6 >= r3) goto L22
        L1a:
            java.lang.CharSequence r3 = r2.f4675a
            int r3 = r3.length()
            if (r0 <= r3) goto L34
        L22:
            H3.d r0 = new H3.d
            int r1 = r7.f4670o
            java.lang.CharSequence r2 = r2.f4675a
            int r2 = K3.o.p0(r2)
            r0.<init>(r1, r2, r5)
            r7.f4672q = r0
            r7.f4671p = r4
            goto L79
        L34:
            B3.e r0 = r2.f4678d
            java.lang.CharSequence r3 = r2.f4675a
            int r6 = r7.f4671p
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object r0 = r0.invoke(r3, r6)
            o3.j r0 = (o3.j) r0
            if (r0 != 0) goto L58
            H3.d r0 = new H3.d
            int r1 = r7.f4670o
            java.lang.CharSequence r2 = r2.f4675a
            int r2 = K3.o.p0(r2)
            r0.<init>(r1, r2, r5)
            r7.f4672q = r0
            r7.f4671p = r4
            goto L79
        L58:
            java.lang.Object r2 = r0.f13145n
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Object r0 = r0.f13146o
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r3 = r7.f4670o
            H3.d r3 = m4.d.S(r3, r2)
            r7.f4672q = r3
            int r2 = r2 + r0
            r7.f4670o = r2
            if (r0 != 0) goto L76
            r1 = r5
        L76:
            int r2 = r2 + r1
            r7.f4671p = r2
        L79:
            r7.f4669n = r5
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: K3.b.a():void");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f4669n == -1) {
            a();
        }
        return this.f4669n == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f4669n == -1) {
            a();
        }
        if (this.f4669n == 0) {
            throw new NoSuchElementException();
        }
        H3.d dVar = this.f4672q;
        C3.l.d(dVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.f4672q = null;
        this.f4669n = -1;
        return dVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
