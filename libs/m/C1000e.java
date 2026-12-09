package m;

import c3.C0616t;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: m.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1000e extends C0993G implements Map {

    /* renamed from: q, reason: collision with root package name */
    public C0616t f11562q;

    /* renamed from: r, reason: collision with root package name */
    public C0997b f11563r;

    /* renamed from: s, reason: collision with root package name */
    public C0999d f11564s;

    @Override // java.util.Map
    public final Set entrySet() {
        C0616t c0616t = this.f11562q;
        if (c0616t != null) {
            return c0616t;
        }
        C0616t c0616t2 = new C0616t(this, 2);
        this.f11562q = c0616t2;
        return c0616t2;
    }

    public final boolean k(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C0997b c0997b = this.f11563r;
        if (c0997b != null) {
            return c0997b;
        }
        C0997b c0997b2 = new C0997b(this);
        this.f11563r = c0997b2;
        return c0997b2;
    }

    public final boolean l(Collection collection) {
        int i5 = this.f11544p;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i5 != this.f11544p;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        int size = map.size() + this.f11544p;
        int i5 = this.f11544p;
        int[] iArr = this.f11542n;
        if (iArr.length < size) {
            int[] copyOf = Arrays.copyOf(iArr, size);
            C3.l.e(copyOf, "copyOf(this, newSize)");
            this.f11542n = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f11543o, size * 2);
            C3.l.e(copyOf2, "copyOf(this, newSize)");
            this.f11543o = copyOf2;
        }
        if (this.f11544p != i5) {
            throw new ConcurrentModificationException();
        }
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        C0999d c0999d = this.f11564s;
        if (c0999d != null) {
            return c0999d;
        }
        C0999d c0999d2 = new C0999d(this);
        this.f11564s = c0999d2;
        return c0999d2;
    }
}
