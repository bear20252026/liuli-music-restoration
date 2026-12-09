package c3;

import java.util.NoSuchElementException;

/* renamed from: c3.S, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0589S extends u0 {

    /* renamed from: o, reason: collision with root package name */
    public static final Object f8822o = new Object();

    /* renamed from: n, reason: collision with root package name */
    public Object f8823n;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8823n != f8822o;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj = this.f8823n;
        Object obj2 = f8822o;
        if (obj == obj2) {
            throw new NoSuchElementException();
        }
        this.f8823n = obj2;
        return obj;
    }
}
