package o2;

import D1.G;
import N.C0367n0;
import java.util.ArrayDeque;
import java.util.PriorityQueue;
import n2.C1148c;
import n2.C1154i;
import n2.InterfaceC1150e;
import x1.y;

/* loaded from: classes.dex */
public abstract class h implements InterfaceC1150e {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayDeque f13125a = new ArrayDeque();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayDeque f13126b;

    /* renamed from: c, reason: collision with root package name */
    public final PriorityQueue f13127c;

    /* renamed from: d, reason: collision with root package name */
    public g f13128d;

    /* renamed from: e, reason: collision with root package name */
    public long f13129e;

    /* renamed from: f, reason: collision with root package name */
    public long f13130f;

    /* renamed from: g, reason: collision with root package name */
    public long f13131g;

    public h() {
        for (int i5 = 0; i5 < 10; i5++) {
            this.f13125a.add(new C1.g(1));
        }
        this.f13126b = new ArrayDeque();
        for (int i6 = 0; i6 < 2; i6++) {
            ArrayDeque arrayDeque = this.f13126b;
            G g5 = new G(19, this);
            C1148c c1148c = new C1148c();
            c1148c.f12726u = g5;
            arrayDeque.add(c1148c);
        }
        this.f13127c = new PriorityQueue();
        this.f13131g = -9223372036854775807L;
    }

    @Override // C1.d
    public void a() {
    }

    @Override // C1.d
    public final void b(C1154i c1154i) {
        x1.c.d(c1154i == this.f13128d);
        g gVar = (g) c1154i;
        long j5 = this.f13131g;
        if (j5 == -9223372036854775807L || gVar.f1144t >= j5) {
            long j6 = this.f13130f;
            this.f13130f = 1 + j6;
            gVar.f13124y = j6;
            this.f13127c.add(gVar);
        } else {
            gVar.e();
            this.f13125a.add(gVar);
        }
        this.f13128d = null;
    }

    @Override // C1.d
    public final void c(long j5) {
        this.f13131g = j5;
    }

    @Override // n2.InterfaceC1150e
    public final void d(long j5) {
        this.f13129e = j5;
    }

    @Override // C1.d
    public final Object f() {
        x1.c.i(this.f13128d == null);
        ArrayDeque arrayDeque = this.f13125a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        g gVar = (g) arrayDeque.pollFirst();
        this.f13128d = gVar;
        return gVar;
    }

    @Override // C1.d
    public void flush() {
        ArrayDeque arrayDeque;
        this.f13130f = 0L;
        this.f13129e = 0L;
        while (true) {
            PriorityQueue priorityQueue = this.f13127c;
            boolean isEmpty = priorityQueue.isEmpty();
            arrayDeque = this.f13125a;
            if (isEmpty) {
                break;
            }
            g gVar = (g) priorityQueue.poll();
            int i5 = y.f16720a;
            gVar.e();
            arrayDeque.add(gVar);
        }
        g gVar2 = this.f13128d;
        if (gVar2 != null) {
            gVar2.e();
            arrayDeque.add(gVar2);
            this.f13128d = null;
        }
    }

    public abstract C0367n0 g();

    public abstract void h(g gVar);

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006a, code lost:
    
        return null;
     */
    @Override // C1.d
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public n2.AbstractC1155j e() {
        /*
            r7 = this;
            java.util.ArrayDeque r0 = r7.f13126b
            boolean r1 = r0.isEmpty()
            r2 = 0
            if (r1 == 0) goto La
            return r2
        La:
            java.util.PriorityQueue r1 = r7.f13127c
            boolean r3 = r1.isEmpty()
            if (r3 != 0) goto L6a
            java.lang.Object r3 = r1.peek()
            o2.g r3 = (o2.g) r3
            int r4 = x1.y.f16720a
            long r3 = r3.f1144t
            long r5 = r7.f13129e
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 > 0) goto L6a
            java.lang.Object r1 = r1.poll()
            o2.g r1 = (o2.g) r1
            r3 = 4
            boolean r4 = r1.c(r3)
            java.util.ArrayDeque r5 = r7.f13125a
            if (r4 == 0) goto L41
            java.lang.Object r0 = r0.pollFirst()
            n2.j r0 = (n2.AbstractC1155j) r0
            r0.a(r3)
            r1.e()
            r5.add(r1)
            return r0
        L41:
            r7.h(r1)
            boolean r3 = r7.j()
            if (r3 == 0) goto L63
            N.n0 r2 = r7.g()
            java.lang.Object r0 = r0.pollFirst()
            n2.j r0 = (n2.AbstractC1155j) r0
            long r3 = r1.f1144t
            r0.f1148p = r3
            r0.f12741r = r2
            r0.f12742s = r3
            r1.e()
            r5.add(r1)
            return r0
        L63:
            r1.e()
            r5.add(r1)
            goto La
        L6a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: o2.h.e():n2.j");
    }

    public abstract boolean j();
}
