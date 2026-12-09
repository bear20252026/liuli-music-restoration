package R;

import C3.l;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class k extends a {

    /* renamed from: p, reason: collision with root package name */
    public int f6917p;

    /* renamed from: q, reason: collision with root package name */
    public Object[] f6918q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f6919r;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public k(Object[] objArr, int i5, int i6, int i7) {
        super(i5, i6);
        this.f6917p = i7;
        Object[] objArr2 = new Object[i7];
        this.f6918q = objArr2;
        ?? r5 = i5 == i6 ? 1 : 0;
        this.f6919r = r5;
        objArr2[0] = objArr;
        b(i5 - r5, 1);
    }

    public final Object a() {
        int i5 = this.f6890n & 31;
        Object obj = this.f6918q[this.f6917p - 1];
        l.d(obj, "null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>");
        return ((Object[]) obj)[i5];
    }

    public final void b(int i5, int i6) {
        int i7 = (this.f6917p - i6) * 5;
        while (i6 < this.f6917p) {
            Object[] objArr = this.f6918q;
            Object obj = objArr[i6 - 1];
            l.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr[i6] = ((Object[]) obj)[J2.a.g0(i5, i7)];
            i7 -= 5;
            i6++;
        }
    }

    public final void d(int i5) {
        int i6 = 0;
        while (J2.a.g0(this.f6890n, i6) == i5) {
            i6 += 5;
        }
        if (i6 > 0) {
            b(this.f6890n, ((this.f6917p - 1) - (i6 / 5)) + 1);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object a5 = a();
        int i5 = this.f6890n + 1;
        this.f6890n = i5;
        if (i5 == this.f6891o) {
            this.f6919r = true;
            return a5;
        }
        d(0);
        return a5;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.f6890n--;
        if (this.f6919r) {
            this.f6919r = false;
            return a();
        }
        d(31);
        return a();
    }
}
