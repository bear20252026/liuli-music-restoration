package g4;

import C3.l;
import E.v;
import K3.o;
import M2.n;
import e4.A;
import e4.C;
import e4.C0690b;
import e4.D;
import e4.q;
import e4.t;
import e4.u;
import e4.y;
import i4.h;
import j4.f;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class b implements u {
    @Override // e4.u
    public final D intercept(t tVar) {
        String str;
        q qVar;
        String str2;
        f fVar = (f) tVar;
        System.currentTimeMillis();
        A a5 = fVar.f10532e;
        l.f(a5, "request");
        Object obj = null;
        v vVar = new v(a5, 28, obj);
        if (a5.a().f9370j) {
            vVar = new v(obj, 28, obj);
        }
        h hVar = fVar.f10528a;
        h hVar2 = hVar instanceof h ? hVar : null;
        if (hVar2 != null) {
            C0690b c0690b = hVar2.f10181r;
        }
        A a6 = (A) vVar.f1834o;
        D d5 = (D) vVar.f1835p;
        if (a6 == null && d5 == null) {
            C c5 = new C();
            c5.f9304a = a5;
            c5.f9305b = y.HTTP_1_1;
            c5.f9306c = 504;
            c5.f9307d = "Unsatisfiable Request (only-if-cached)";
            c5.f9310g = f4.b.f9558c;
            c5.f9314k = -1L;
            c5.f9315l = System.currentTimeMillis();
            D a7 = c5.a();
            l.f(hVar, "call");
            return a7;
        }
        if (a6 == null) {
            l.c(d5);
            C g5 = d5.g();
            D a8 = a.a(d5);
            C.b(a8, "cacheResponse");
            g5.f9312i = a8;
            D a9 = g5.a();
            l.f(hVar, "call");
            return a9;
        }
        if (d5 != null) {
            l.f(hVar, "call");
        }
        D b5 = fVar.b(a6);
        String str3 = "networkResponse";
        if (d5 == null) {
            str = "networkResponse";
        } else {
            if (b5.f9321q == 304) {
                C g6 = d5.g();
                ArrayList arrayList = new ArrayList(20);
                q qVar2 = d5.f9323s;
                int size = qVar2.size();
                int i5 = 0;
                while (true) {
                    qVar = b5.f9323s;
                    if (i5 >= size) {
                        break;
                    }
                    String d6 = qVar2.d(i5);
                    int i6 = size;
                    String g7 = qVar2.g(i5);
                    q qVar3 = qVar2;
                    if ("Warning".equalsIgnoreCase(d6)) {
                        str2 = str3;
                        if (K3.v.g0(false, g7, "1")) {
                            i5++;
                            size = i6;
                            qVar2 = qVar3;
                            str3 = str2;
                        }
                    } else {
                        str2 = str3;
                    }
                    if ("Content-Length".equalsIgnoreCase(d6) || "Content-Encoding".equalsIgnoreCase(d6) || "Content-Type".equalsIgnoreCase(d6) || !a.b(d6) || qVar.a(d6) == null) {
                        l.f(d6, "name");
                        l.f(g7, "value");
                        arrayList.add(d6);
                        arrayList.add(o.N0(g7).toString());
                    }
                    i5++;
                    size = i6;
                    qVar2 = qVar3;
                    str3 = str2;
                }
                String str4 = str3;
                int size2 = qVar.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    String d7 = qVar.d(i7);
                    if (!"Content-Length".equalsIgnoreCase(d7) && !"Content-Encoding".equalsIgnoreCase(d7) && !"Content-Type".equalsIgnoreCase(d7) && a.b(d7)) {
                        String g8 = qVar.g(i7);
                        l.f(d7, "name");
                        l.f(g8, "value");
                        arrayList.add(d7);
                        arrayList.add(o.N0(g8).toString());
                    }
                }
                g6.f9309f = new q((String[]) arrayList.toArray(new String[0])).e();
                g6.f9314k = b5.f9328x;
                g6.f9315l = b5.f9329y;
                D a10 = a.a(d5);
                C.b(a10, "cacheResponse");
                g6.f9312i = a10;
                D a11 = a.a(b5);
                C.b(a11, str4);
                g6.f9311h = a11;
                g6.a();
                n nVar = b5.f9324t;
                l.c(nVar);
                nVar.close();
                l.c(null);
                throw null;
            }
            str = "networkResponse";
            n nVar2 = d5.f9324t;
            if (nVar2 != null) {
                f4.b.d(nVar2);
            }
        }
        C g9 = b5.g();
        D a12 = a.a(d5);
        C.b(a12, "cacheResponse");
        g9.f9312i = a12;
        D a13 = a.a(b5);
        C.b(a13, str);
        g9.f9311h = a13;
        return g9.a();
    }
}
