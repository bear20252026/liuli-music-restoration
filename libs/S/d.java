package S;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public abstract class d implements Iterator, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public final o[] f7026n;

    /* renamed from: o, reason: collision with root package name */
    public int f7027o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f7028p = true;

    public d(n nVar, o[] oVarArr) {
        this.f7026n = oVarArr;
        oVarArr[0].a(nVar.f7052d, Integer.bitCount(nVar.f7049a) * 2, 0);
        this.f7027o = 0;
        a();
    }

    public final void a() {
        int i5 = this.f7027o;
        o[] oVarArr = this.f7026n;
        o oVar = oVarArr[i5];
        if (oVar.f7055p < oVar.f7054o) {
            return;
        }
        while (-1 < i5) {
            int b5 = b(i5);
            if (b5 == -1) {
                o oVar2 = oVarArr[i5];
                int i6 = oVar2.f7055p;
                Object[] objArr = oVar2.f7053n;
                if (i6 < objArr.length) {
                    int length = objArr.length;
                    oVar2.f7055p = i6 + 1;
                    b5 = b(i5);
                }
            }
            if (b5 != -1) {
                this.f7027o = b5;
                return;
            }
            if (i5 > 0) {
                o oVar3 = oVarArr[i5 - 1];
                int i7 = oVar3.f7055p;
                int length2 = oVar3.f7053n.length;
                oVar3.f7055p = i7 + 1;
            }
            oVarArr[i5].a(n.f7048e.f7052d, 0, 0);
            i5--;
        }
        this.f7028p = false;
    }

    public final int b(int i5) {
        o[] oVarArr = this.f7026n;
        o oVar = oVarArr[i5];
        int i6 = oVar.f7055p;
        if (i6 < oVar.f7054o) {
            return i5;
        }
        Object[] objArr = oVar.f7053n;
        if (i6 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i6];
        C3.l.d(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        n nVar = (n) obj;
        if (i5 == 6) {
            o oVar2 = oVarArr[i5 + 1];
            Object[] objArr2 = nVar.f7052d;
            oVar2.a(objArr2, objArr2.length, 0);
        } else {
            oVarArr[i5 + 1].a(nVar.f7052d, Integer.bitCount(nVar.f7049a) * 2, 0);
        }
        return b(i5 + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7028p;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.f7028p) {
            throw new NoSuchElementException();
        }
        Object next = this.f7026n[this.f7027o].next();
        a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
