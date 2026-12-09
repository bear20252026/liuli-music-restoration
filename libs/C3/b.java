package C3;

import java.util.Iterator;
import java.util.NoSuchElementException;
import m.C0994H;
import p3.AbstractC1297e;
import v.AbstractC1557c;

/* loaded from: classes.dex */
public class b implements Iterator, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f1277n;

    /* renamed from: o, reason: collision with root package name */
    public int f1278o;

    /* renamed from: p, reason: collision with root package name */
    public final Object f1279p;

    public /* synthetic */ b(int i5, Object obj) {
        this.f1277n = i5;
        this.f1279p = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f1277n) {
            case 0:
                return this.f1278o < ((Object[]) this.f1279p).length;
            case 1:
                return this.f1278o < ((C0994H) this.f1279p).f();
            case 2:
                return this.f1278o < ((byte[]) this.f1279p).length;
            case 3:
                return this.f1278o < ((int[]) this.f1279p).length;
            case 4:
                return this.f1278o < ((long[]) this.f1279p).length;
            case AbstractC1557c.f15657f /* 5 */:
                return this.f1278o < ((short[]) this.f1279p).length;
            default:
                return this.f1278o < ((AbstractC1297e) this.f1279p).a();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f1277n) {
            case 0:
                try {
                    Object[] objArr = (Object[]) this.f1279p;
                    int i5 = this.f1278o;
                    this.f1278o = i5 + 1;
                    return objArr[i5];
                } catch (ArrayIndexOutOfBoundsException e5) {
                    this.f1278o--;
                    throw new NoSuchElementException(e5.getMessage());
                }
            case 1:
                int i6 = this.f1278o;
                this.f1278o = i6 + 1;
                return ((C0994H) this.f1279p).g(i6);
            case 2:
                int i7 = this.f1278o;
                byte[] bArr = (byte[]) this.f1279p;
                if (i7 >= bArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f1278o));
                }
                this.f1278o = i7 + 1;
                return new o3.q(bArr[i7]);
            case 3:
                int i8 = this.f1278o;
                int[] iArr = (int[]) this.f1279p;
                if (i8 >= iArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f1278o));
                }
                this.f1278o = i8 + 1;
                return new o3.s(iArr[i8]);
            case 4:
                int i9 = this.f1278o;
                long[] jArr = (long[]) this.f1279p;
                if (i9 >= jArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f1278o));
                }
                this.f1278o = i9 + 1;
                return new o3.u(jArr[i9]);
            case AbstractC1557c.f15657f /* 5 */:
                int i10 = this.f1278o;
                short[] sArr = (short[]) this.f1279p;
                if (i10 >= sArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f1278o));
                }
                this.f1278o = i10 + 1;
                return new o3.x(sArr[i10]);
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i11 = this.f1278o;
                this.f1278o = i11 + 1;
                return ((AbstractC1297e) this.f1279p).get(i11);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f1277n) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 4:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case AbstractC1557c.f15657f /* 5 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public b(Object[] objArr) {
        this.f1277n = 0;
        l.f(objArr, "array");
        this.f1279p = objArr;
    }
}
