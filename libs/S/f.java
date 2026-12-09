package S;

import C3.z;
import a.AbstractC0474a;
import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public class f extends d {

    /* renamed from: q, reason: collision with root package name */
    public final e f7035q;

    /* renamed from: r, reason: collision with root package name */
    public Object f7036r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f7037s;

    /* renamed from: t, reason: collision with root package name */
    public int f7038t;

    public f(e eVar, o[] oVarArr) {
        super(eVar.f7031p, oVarArr);
        this.f7035q = eVar;
        this.f7038t = eVar.f7033r;
    }

    public final void d(int i5, n nVar, Object obj, int i6) {
        int i7 = i6 * 5;
        o[] oVarArr = this.f7026n;
        if (i7 <= 30) {
            int C4 = 1 << AbstractC0474a.C(i5, i7);
            if (nVar.h(C4)) {
                oVarArr[i6].a(nVar.f7052d, Integer.bitCount(nVar.f7049a) * 2, nVar.f(C4));
                this.f7027o = i6;
                return;
            } else {
                int t4 = nVar.t(C4);
                n s5 = nVar.s(t4);
                oVarArr[i6].a(nVar.f7052d, Integer.bitCount(nVar.f7049a) * 2, t4);
                d(i5, s5, obj, i6 + 1);
                return;
            }
        }
        o oVar = oVarArr[i6];
        Object[] objArr = nVar.f7052d;
        oVar.a(objArr, objArr.length, 0);
        while (true) {
            o oVar2 = oVarArr[i6];
            if (C3.l.a(oVar2.f7053n[oVar2.f7055p], obj)) {
                this.f7027o = i6;
                return;
            } else {
                oVarArr[i6].f7055p += 2;
            }
        }
    }

    @Override // S.d, java.util.Iterator
    public final Object next() {
        if (this.f7035q.f7033r != this.f7038t) {
            throw new ConcurrentModificationException();
        }
        if (!this.f7028p) {
            throw new NoSuchElementException();
        }
        o oVar = this.f7026n[this.f7027o];
        this.f7036r = oVar.f7053n[oVar.f7055p];
        this.f7037s = true;
        return super.next();
    }

    @Override // S.d, java.util.Iterator
    public final void remove() {
        if (!this.f7037s) {
            throw new IllegalStateException();
        }
        boolean z4 = this.f7028p;
        e eVar = this.f7035q;
        if (!z4) {
            z.c(eVar).remove(this.f7036r);
        } else {
            if (!z4) {
                throw new NoSuchElementException();
            }
            o oVar = this.f7026n[this.f7027o];
            Object obj = oVar.f7053n[oVar.f7055p];
            z.c(eVar).remove(this.f7036r);
            d(obj != null ? obj.hashCode() : 0, eVar.f7031p, obj, 0);
        }
        this.f7036r = null;
        this.f7037s = false;
        this.f7038t = eVar.f7033r;
    }
}
