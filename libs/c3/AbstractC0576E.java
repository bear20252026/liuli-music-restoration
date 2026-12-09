package c3;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: c3.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0576E {

    /* renamed from: a, reason: collision with root package name */
    public Object[] f8794a;

    /* renamed from: b, reason: collision with root package name */
    public int f8795b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f8796c;

    public AbstractC0576E(int i5) {
        AbstractC0614r.e(i5, "initialCapacity");
        this.f8794a = new Object[i5];
        this.f8795b = 0;
    }

    public static int f(int i5, int i6) {
        if (i6 < 0) {
            throw new AssertionError("cannot store more than MAX_VALUE elements");
        }
        int i7 = i5 + (i5 >> 1) + 1;
        if (i7 < i6) {
            i7 = Integer.highestOneBit(i6 - 1) << 1;
        }
        if (i7 < 0) {
            return Integer.MAX_VALUE;
        }
        return i7;
    }

    public final void a(Object obj) {
        obj.getClass();
        g(this.f8795b + 1);
        Object[] objArr = this.f8794a;
        int i5 = this.f8795b;
        this.f8795b = i5 + 1;
        objArr[i5] = obj;
    }

    public abstract AbstractC0576E b(Object obj);

    public void c(Object obj) {
        a(obj);
    }

    public final void d(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            g(collection.size() + this.f8795b);
            if (collection instanceof AbstractC0577F) {
                this.f8795b = ((AbstractC0577F) collection).c(this.f8795b, this.f8794a);
                return;
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            b(it.next());
        }
    }

    public void e(Iterable iterable) {
        d(iterable);
    }

    public final void g(int i5) {
        Object[] objArr = this.f8794a;
        if (objArr.length < i5) {
            this.f8794a = Arrays.copyOf(objArr, f(objArr.length, i5));
            this.f8796c = false;
        } else if (this.f8796c) {
            this.f8794a = (Object[]) objArr.clone();
            this.f8796c = false;
        }
    }
}
