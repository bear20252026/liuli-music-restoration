package v1;

import c3.AbstractC0582K;
import c3.f0;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* renamed from: v1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1580a {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0582K f15723a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f15724b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public ByteBuffer[] f15725c = new ByteBuffer[0];

    /* renamed from: d, reason: collision with root package name */
    public boolean f15726d;

    public C1580a(f0 f0Var) {
        this.f15723a = f0Var;
        C1581b c1581b = C1581b.f15727e;
        this.f15726d = false;
    }

    public final C1581b a(C1581b c1581b) {
        if (c1581b.equals(C1581b.f15727e)) {
            throw new c(c1581b);
        }
        int i5 = 0;
        while (true) {
            AbstractC0582K abstractC0582K = this.f15723a;
            if (i5 >= abstractC0582K.size()) {
                return c1581b;
            }
            d dVar = (d) abstractC0582K.get(i5);
            C1581b g5 = dVar.g(c1581b);
            if (dVar.b()) {
                x1.c.i(!g5.equals(C1581b.f15727e));
                c1581b = g5;
            }
            i5++;
        }
    }

    public final void b() {
        ArrayList arrayList = this.f15724b;
        arrayList.clear();
        this.f15726d = false;
        int i5 = 0;
        while (true) {
            AbstractC0582K abstractC0582K = this.f15723a;
            if (i5 >= abstractC0582K.size()) {
                break;
            }
            d dVar = (d) abstractC0582K.get(i5);
            dVar.flush();
            if (dVar.b()) {
                arrayList.add(dVar);
            }
            i5++;
        }
        this.f15725c = new ByteBuffer[arrayList.size()];
        for (int i6 = 0; i6 <= c(); i6++) {
            this.f15725c[i6] = ((d) arrayList.get(i6)).c();
        }
    }

    public final int c() {
        return this.f15725c.length - 1;
    }

    public final boolean d() {
        return this.f15726d && ((d) this.f15724b.get(c())).e() && !this.f15725c[c()].hasRemaining();
    }

    public final boolean e() {
        return !this.f15724b.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1580a)) {
            return false;
        }
        C1580a c1580a = (C1580a) obj;
        AbstractC0582K abstractC0582K = this.f15723a;
        if (abstractC0582K.size() != c1580a.f15723a.size()) {
            return false;
        }
        for (int i5 = 0; i5 < abstractC0582K.size(); i5++) {
            if (abstractC0582K.get(i5) != c1580a.f15723a.get(i5)) {
                return false;
            }
        }
        return true;
    }

    public final void f(ByteBuffer byteBuffer) {
        boolean z4;
        for (boolean z5 = true; z5; z5 = z4) {
            z4 = false;
            int i5 = 0;
            while (i5 <= c()) {
                if (!this.f15725c[i5].hasRemaining()) {
                    ArrayList arrayList = this.f15724b;
                    d dVar = (d) arrayList.get(i5);
                    if (!dVar.e()) {
                        ByteBuffer byteBuffer2 = i5 > 0 ? this.f15725c[i5 - 1] : byteBuffer.hasRemaining() ? byteBuffer : d.f15732a;
                        long remaining = byteBuffer2.remaining();
                        dVar.f(byteBuffer2);
                        this.f15725c[i5] = dVar.c();
                        z4 |= remaining - ((long) byteBuffer2.remaining()) > 0 || this.f15725c[i5].hasRemaining();
                    } else if (!this.f15725c[i5].hasRemaining() && i5 < c()) {
                        ((d) arrayList.get(i5 + 1)).d();
                    }
                }
                i5++;
            }
        }
    }

    public final void g() {
        int i5 = 0;
        while (true) {
            AbstractC0582K abstractC0582K = this.f15723a;
            if (i5 >= abstractC0582K.size()) {
                this.f15725c = new ByteBuffer[0];
                C1581b c1581b = C1581b.f15727e;
                this.f15726d = false;
                return;
            } else {
                d dVar = (d) abstractC0582K.get(i5);
                dVar.flush();
                dVar.a();
                i5++;
            }
        }
    }

    public final int hashCode() {
        return this.f15723a.hashCode();
    }
}
