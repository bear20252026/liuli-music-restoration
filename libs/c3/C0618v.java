package c3;

import java.util.Map;

/* renamed from: c3.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0618v extends AbstractC0610n {

    /* renamed from: n, reason: collision with root package name */
    public final Object f8918n;

    /* renamed from: o, reason: collision with root package name */
    public int f8919o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0619w f8920p;

    public C0618v(C0619w c0619w, int i5) {
        this.f8920p = c0619w;
        Object obj = C0619w.f8921w;
        this.f8918n = c0619w.k()[i5];
        this.f8919o = i5;
    }

    public final void a() {
        int i5 = this.f8919o;
        Object obj = this.f8918n;
        C0619w c0619w = this.f8920p;
        if (i5 != -1 && i5 < c0619w.size()) {
            if (m4.d.y(obj, c0619w.k()[this.f8919o])) {
                return;
            }
        }
        Object obj2 = C0619w.f8921w;
        this.f8919o = c0619w.e(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f8918n;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        C0619w c0619w = this.f8920p;
        Map b5 = c0619w.b();
        if (b5 != null) {
            return b5.get(this.f8918n);
        }
        a();
        int i5 = this.f8919o;
        if (i5 == -1) {
            return null;
        }
        return c0619w.l()[i5];
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        C0619w c0619w = this.f8920p;
        Map b5 = c0619w.b();
        Object obj2 = this.f8918n;
        if (b5 != null) {
            return b5.put(obj2, obj);
        }
        a();
        int i5 = this.f8919o;
        if (i5 == -1) {
            c0619w.put(obj2, obj);
            return null;
        }
        Object obj3 = c0619w.l()[i5];
        c0619w.l()[this.f8919o] = obj;
        return obj3;
    }
}
