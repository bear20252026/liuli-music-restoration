package N2;

import C3.l;
import C3.x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p3.C1303k;
import r4.F;
import r4.H;
import r4.m;
import r4.n;
import r4.t;
import r4.y;

/* loaded from: classes.dex */
public final class e extends n {

    /* renamed from: b, reason: collision with root package name */
    public final n f5993b;

    public e(n nVar) {
        l.f(nVar, "delegate");
        this.f5993b = nVar;
    }

    @Override // r4.n
    public final F a(y yVar) {
        l.f(yVar, "file");
        return this.f5993b.a(yVar);
    }

    @Override // r4.n
    public final void b(y yVar, y yVar2) {
        l.f(yVar, "source");
        l.f(yVar2, "target");
        this.f5993b.b(yVar, yVar2);
    }

    @Override // r4.n
    public final void c(y yVar) {
        this.f5993b.c(yVar);
    }

    @Override // r4.n
    public final void d(y yVar) {
        l.f(yVar, "path");
        this.f5993b.d(yVar);
    }

    @Override // r4.n
    public final List g(y yVar) {
        l.f(yVar, "dir");
        List<y> g5 = this.f5993b.g(yVar);
        ArrayList arrayList = new ArrayList();
        for (y yVar2 : g5) {
            l.f(yVar2, "path");
            arrayList.add(yVar2);
        }
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        return arrayList;
    }

    @Override // r4.n
    public final m i(y yVar) {
        l.f(yVar, "path");
        m i5 = this.f5993b.i(yVar);
        if (i5 == null) {
            return null;
        }
        y yVar2 = i5.f14164c;
        if (yVar2 == null) {
            return i5;
        }
        Map map = i5.f14169h;
        l.f(map, "extras");
        return new m(i5.f14162a, i5.f14163b, yVar2, i5.f14165d, i5.f14166e, i5.f14167f, i5.f14168g, map);
    }

    @Override // r4.n
    public final t j(y yVar) {
        l.f(yVar, "file");
        return this.f5993b.j(yVar);
    }

    @Override // r4.n
    public final F k(y yVar) {
        y b5 = yVar.b();
        n nVar = this.f5993b;
        if (b5 != null) {
            C1303k c1303k = new C1303k();
            while (b5 != null && !f(b5)) {
                c1303k.e(b5);
                b5 = b5.b();
            }
            Iterator<E> it = c1303k.iterator();
            while (it.hasNext()) {
                y yVar2 = (y) it.next();
                l.f(yVar2, "dir");
                nVar.c(yVar2);
            }
        }
        return nVar.k(yVar);
    }

    @Override // r4.n
    public final H l(y yVar) {
        l.f(yVar, "file");
        return this.f5993b.l(yVar);
    }

    public final String toString() {
        return x.a(e.class).b() + '(' + this.f5993b + ')';
    }
}
