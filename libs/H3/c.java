package H3;

import java.util.NoSuchElementException;
import p3.AbstractC1287A;

/* loaded from: classes.dex */
public final class c extends AbstractC1287A {

    /* renamed from: n, reason: collision with root package name */
    public final int f3027n;

    /* renamed from: o, reason: collision with root package name */
    public final int f3028o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f3029p;

    /* renamed from: q, reason: collision with root package name */
    public int f3030q;

    public c(int i5, int i6, int i7) {
        this.f3027n = i7;
        this.f3028o = i6;
        boolean z4 = false;
        if (i7 <= 0 ? i5 >= i6 : i5 <= i6) {
            z4 = true;
        }
        this.f3029p = z4;
        this.f3030q = z4 ? i5 : i6;
    }

    @Override // p3.AbstractC1287A
    public final int a() {
        int i5 = this.f3030q;
        if (i5 != this.f3028o) {
            this.f3030q = this.f3027n + i5;
        } else {
            if (!this.f3029p) {
                throw new NoSuchElementException();
            }
            this.f3029p = false;
        }
        return i5;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3029p;
    }
}
