package L0;

import B2.C0045i;
import C3.l;
import C3.z;
import java.util.HashMap;
import java.util.LinkedHashSet;
import p3.AbstractC1306n;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final C0045i f4863a = new C0045i(17);

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f4864b = new HashMap(0, 0.75f);

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f4865c = new LinkedHashSet();

    /* renamed from: d, reason: collision with root package name */
    public int f4866d;

    /* renamed from: e, reason: collision with root package name */
    public int f4867e;

    /* renamed from: f, reason: collision with root package name */
    public int f4868f;

    public final Object a(Object obj) {
        synchronized (this.f4863a) {
            Object obj2 = this.f4864b.get(obj);
            if (obj2 == null) {
                this.f4868f++;
                return null;
            }
            this.f4865c.remove(obj);
            this.f4865c.add(obj);
            this.f4867e++;
            return obj2;
        }
    }

    public final Object b(Object obj, Object obj2) {
        Object put;
        Object obj3;
        Object obj4;
        if (obj == null) {
            throw null;
        }
        if (obj2 == null) {
            throw null;
        }
        synchronized (this.f4863a) {
            try {
                this.f4866d = d() + 1;
                put = this.f4864b.put(obj, obj2);
                if (put != null) {
                    this.f4866d = d() - 1;
                }
                if (this.f4865c.contains(obj)) {
                    this.f4865c.remove(obj);
                }
                this.f4865c.add(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        while (true) {
            synchronized (this.f4863a) {
                try {
                    if (d() >= 0) {
                        if (this.f4864b.isEmpty() && d() != 0) {
                            break;
                        }
                        if (this.f4864b.isEmpty() != this.f4865c.isEmpty()) {
                            break;
                        }
                        if (d() <= 16 || this.f4864b.isEmpty()) {
                            obj3 = null;
                            obj4 = null;
                        } else {
                            obj3 = AbstractC1306n.l0(this.f4865c);
                            obj4 = this.f4864b.get(obj3);
                            if (obj4 == null) {
                                throw new IllegalStateException("inconsistent state");
                            }
                            z.c(this.f4864b).remove(obj3);
                            z.a(this.f4865c).remove(obj3);
                            int d5 = d();
                            l.c(obj3);
                            this.f4866d = d5 - 1;
                        }
                    } else {
                        break;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (obj3 == null && obj4 == null) {
                return put;
            }
            l.c(obj3);
            l.c(obj4);
        }
        throw new IllegalStateException("map/keySet size inconsistency");
    }

    public final Object c(Object obj) {
        Object remove;
        synchronized (this.f4863a) {
            remove = this.f4864b.remove(obj);
            this.f4865c.remove(obj);
            if (remove != null) {
                this.f4866d = d() - 1;
            }
        }
        return remove;
    }

    public final int d() {
        int i5;
        synchronized (this.f4863a) {
            i5 = this.f4866d;
        }
        return i5;
    }

    public final String toString() {
        String str;
        synchronized (this.f4863a) {
            try {
                int i5 = this.f4867e;
                int i6 = this.f4868f + i5;
                str = "LruCache[maxSize=16,hits=" + this.f4867e + ",misses=" + this.f4868f + ",hitRate=" + (i6 != 0 ? (i5 * 100) / i6 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
