package J3;

import java.util.Iterator;
import java.util.NoSuchElementException;
import o3.z;
import s3.C1494j;
import s3.InterfaceC1488d;
import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public final class l implements Iterator, InterfaceC1488d, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public int f3411n;

    /* renamed from: o, reason: collision with root package name */
    public Object f3412o;

    /* renamed from: p, reason: collision with root package name */
    public InterfaceC1488d f3413p;

    public final RuntimeException a() {
        int i5 = this.f3411n;
        if (i5 == 4) {
            return new NoSuchElementException();
        }
        if (i5 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f3411n);
    }

    public final void d(Object obj, InterfaceC1488d interfaceC1488d) {
        this.f3412o = obj;
        this.f3411n = 3;
        this.f3413p = interfaceC1488d;
        t3.a aVar = t3.a.f14864n;
        C3.l.f(interfaceC1488d, "frame");
    }

    @Override // s3.InterfaceC1488d
    public final InterfaceC1493i getContext() {
        return C1494j.f14697n;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i5;
        while (true) {
            i5 = this.f3411n;
            if (i5 != 0) {
                break;
            }
            this.f3411n = 5;
            InterfaceC1488d interfaceC1488d = this.f3413p;
            C3.l.c(interfaceC1488d);
            this.f3413p = null;
            interfaceC1488d.resumeWith(z.f13166a);
        }
        if (i5 == 1) {
            C3.l.c(null);
            throw null;
        }
        if (i5 == 2 || i5 == 3) {
            return true;
        }
        if (i5 == 4) {
            return false;
        }
        throw a();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i5 = this.f3411n;
        if (i5 == 0 || i5 == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i5 == 2) {
            this.f3411n = 1;
            C3.l.c(null);
            throw null;
        }
        if (i5 != 3) {
            throw a();
        }
        this.f3411n = 0;
        Object obj = this.f3412o;
        this.f3412o = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // s3.InterfaceC1488d
    public final void resumeWith(Object obj) {
        e3.d.a0(obj);
        this.f3411n = 4;
    }
}
