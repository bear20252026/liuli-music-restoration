package L1;

import C3.l;
import K3.o;
import c3.AbstractC0582K;
import c3.AbstractC0614r;
import c3.C0580I;
import c3.f0;
import e4.q;
import java.util.ArrayList;
import java.util.Iterator;
import m0.C1029i;
import m0.C1030j;
import m0.C1031k;
import m0.C1032l;
import m0.C1033m;
import m0.C1035o;
import m0.C1037q;
import m0.C1038r;
import m0.C1039s;
import m0.t;
import m0.w;
import m0.y;
import m0.z;
import n2.C1146a;
import p.C1235D;
import p.InterfaceC1234C;
import p.InterfaceC1267s;
import p.r;
import p3.AbstractC1287A;
import p3.AbstractC1308p;

/* loaded from: classes.dex */
public final class c implements a, InterfaceC1267s {

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f4874n;

    public c(int i5) {
        switch (i5) {
            case 1:
                this.f4874n = new ArrayList();
                return;
            case 2:
                this.f4874n = new ArrayList(20);
                return;
            case 3:
                this.f4874n = new ArrayList(32);
                return;
            default:
                this.f4874n = new ArrayList();
                return;
        }
    }

    @Override // L1.a
    public AbstractC0582K a(long j5) {
        int m2 = m(j5);
        if (m2 == 0) {
            C0580I c0580i = AbstractC0582K.f8806o;
            return f0.f8859r;
        }
        C1146a c1146a = (C1146a) this.f4874n.get(m2 - 1);
        long j6 = c1146a.f12721d;
        if (j6 == -9223372036854775807L || j5 < j6) {
            return c1146a.f12718a;
        }
        C0580I c0580i2 = AbstractC0582K.f8806o;
        return f0.f8859r;
    }

    @Override // L1.a
    public long b(long j5) {
        ArrayList arrayList = this.f4874n;
        if (arrayList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j5 < ((C1146a) arrayList.get(0)).f12719b) {
            return ((C1146a) arrayList.get(0)).f12719b;
        }
        for (int i5 = 1; i5 < arrayList.size(); i5++) {
            C1146a c1146a = (C1146a) arrayList.get(i5);
            if (j5 < c1146a.f12719b) {
                long j6 = ((C1146a) arrayList.get(i5 - 1)).f12721d;
                long j7 = c1146a.f12719b;
                return (j6 == -9223372036854775807L || j6 <= j5 || j6 >= j7) ? j7 : j6;
            }
        }
        long j8 = ((C1146a) AbstractC0614r.m(arrayList)).f12721d;
        if (j8 == -9223372036854775807L || j5 >= j8) {
            return Long.MIN_VALUE;
        }
        return j8;
    }

    @Override // L1.a
    public long c(long j5) {
        ArrayList arrayList = this.f4874n;
        if (arrayList.isEmpty() || j5 < ((C1146a) arrayList.get(0)).f12719b) {
            return -9223372036854775807L;
        }
        for (int i5 = 1; i5 < arrayList.size(); i5++) {
            long j6 = ((C1146a) arrayList.get(i5)).f12719b;
            if (j5 == j6) {
                return j6;
            }
            if (j5 < j6) {
                C1146a c1146a = (C1146a) arrayList.get(i5 - 1);
                long j7 = c1146a.f12721d;
                return (j7 == -9223372036854775807L || j7 > j5) ? c1146a.f12719b : j7;
            }
        }
        C1146a c1146a2 = (C1146a) AbstractC0614r.m(arrayList);
        long j8 = c1146a2.f12721d;
        return (j8 == -9223372036854775807L || j5 < j8) ? c1146a2.f12719b : j8;
    }

    @Override // L1.a
    public void clear() {
        this.f4874n.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    @Override // L1.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean d(n2.C1146a r10, long r11) {
        /*
            r9 = this;
            long r0 = r10.f12719b
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r5 = 0
            r6 = 1
            if (r4 == 0) goto Lf
            r4 = r6
            goto L10
        Lf:
            r4 = r5
        L10:
            x1.c.d(r4)
            int r4 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r4 > 0) goto L23
            long r7 = r10.f12721d
            int r2 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r2 == 0) goto L21
            int r2 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            if (r2 >= 0) goto L23
        L21:
            r2 = r6
            goto L24
        L23:
            r2 = r5
        L24:
            java.util.ArrayList r3 = r9.f4874n
            int r4 = r3.size()
            int r4 = r4 - r6
        L2b:
            if (r4 < 0) goto L4e
            java.lang.Object r7 = r3.get(r4)
            n2.a r7 = (n2.C1146a) r7
            long r7 = r7.f12719b
            int r7 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r7 < 0) goto L3e
            int r4 = r4 + r6
            r3.add(r4, r10)
            return r2
        L3e:
            java.lang.Object r7 = r3.get(r4)
            n2.a r7 = (n2.C1146a) r7
            long r7 = r7.f12719b
            int r7 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r7 > 0) goto L4b
            r2 = r5
        L4b:
            int r4 = r4 + (-1)
            goto L2b
        L4e:
            r3.add(r5, r10)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: L1.c.d(n2.a, long):boolean");
    }

    @Override // L1.a
    public void e(long j5) {
        int m2 = m(j5);
        if (m2 > 0) {
            this.f4874n.subList(0, m2).clear();
        }
    }

    public void f(String str, String str2) {
        l.f(str, "name");
        l.f(str2, "value");
        ArrayList arrayList = this.f4874n;
        arrayList.add(str);
        arrayList.add(o.N0(str2).toString());
    }

    public void g(String str, String str2) {
        l.f(str, "name");
        l.f(str2, "value");
        if (str.length() <= 0) {
            throw new IllegalArgumentException("name is empty".toString());
        }
        int length = str.length();
        for (int i5 = 0; i5 < length; i5++) {
            char charAt = str.charAt(i5);
            if ('!' > charAt || charAt >= 127) {
                throw new IllegalArgumentException(f4.b.i("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i5), str).toString());
            }
        }
        f(str, str2);
    }

    @Override // p.InterfaceC1267s
    public InterfaceC1234C get(int i5) {
        return (C1235D) this.f4874n.get(i5);
    }

    public void h(float f5, float f6, float f7, float f8, boolean z4) {
        this.f4874n.add(new C1037q(f5, f6, 0.0f, false, z4, f7, f8));
    }

    public q i() {
        return new q((String[]) this.f4874n.toArray(new String[0]));
    }

    public void j() {
        this.f4874n.add(C1029i.f11780c);
    }

    public void k(float f5, float f6, float f7, float f8, float f9, float f10) {
        this.f4874n.add(new C1030j(f5, f6, f7, f8, f9, f10));
    }

    public void l(float f5, float f6, float f7, float f8, float f9, float f10) {
        this.f4874n.add(new C1038r(f5, f6, f7, f8, f9, f10));
    }

    public int m(long j5) {
        int i5 = 0;
        while (true) {
            ArrayList arrayList = this.f4874n;
            if (i5 >= arrayList.size()) {
                return arrayList.size();
            }
            if (j5 < ((C1146a) arrayList.get(i5)).f12719b) {
                return i5;
            }
            i5++;
        }
    }

    public void n(float f5) {
        this.f4874n.add(new C1031k(f5));
    }

    public void o(float f5) {
        this.f4874n.add(new C1039s(f5));
    }

    public void p(float f5, float f6) {
        this.f4874n.add(new C1032l(f5, f6));
    }

    public void q(float f5, float f6) {
        this.f4874n.add(new t(f5, f6));
    }

    public void r(float f5, float f6) {
        this.f4874n.add(new C1033m(f5, f6));
    }

    public void s(float f5, float f6, float f7, float f8) {
        this.f4874n.add(new C1035o(f5, f6, f7, f8));
    }

    public void t(float f5, float f6, float f7, float f8) {
        this.f4874n.add(new w(f5, f6, f7, f8));
    }

    public void u(String str) {
        l.f(str, "name");
        int i5 = 0;
        while (true) {
            ArrayList arrayList = this.f4874n;
            if (i5 >= arrayList.size()) {
                return;
            }
            if (str.equalsIgnoreCase((String) arrayList.get(i5))) {
                arrayList.remove(i5);
                arrayList.remove(i5);
                i5 -= 2;
            }
            i5 += 2;
        }
    }

    public void v(float f5) {
        this.f4874n.add(new z(f5));
    }

    public void w(float f5) {
        this.f4874n.add(new y(f5));
    }

    public c(float f5, float f6, r rVar) {
        H3.d S4 = m4.d.S(0, rVar.b());
        ArrayList arrayList = new ArrayList(AbstractC1308p.c0(S4, 10));
        Iterator it = S4.iterator();
        while (((H3.c) it).f3029p) {
            arrayList.add(new C1235D(f5, f6, rVar.a(((AbstractC1287A) it).a())));
        }
        this.f4874n = arrayList;
    }
}
