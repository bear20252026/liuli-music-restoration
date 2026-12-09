package Q;

import java.util.List;
import p3.AbstractC1293a;
import p3.AbstractC1297e;

/* loaded from: classes.dex */
public final class a extends AbstractC1297e implements b {

    /* renamed from: n, reason: collision with root package name */
    public final b f6508n;

    /* renamed from: o, reason: collision with root package name */
    public final int f6509o;

    /* renamed from: p, reason: collision with root package name */
    public final int f6510p;

    /* JADX WARN: Multi-variable type inference failed */
    public a(b bVar, int i5, int i6) {
        this.f6508n = bVar;
        this.f6509o = i5;
        android.support.v4.media.session.b.i(i5, i6, ((AbstractC1293a) bVar).a());
        this.f6510p = i6 - i5;
    }

    @Override // p3.AbstractC1293a
    public final int a() {
        return this.f6510p;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        android.support.v4.media.session.b.f(i5, this.f6510p);
        return this.f6508n.get(this.f6509o + i5);
    }

    @Override // p3.AbstractC1297e, java.util.List
    public final List subList(int i5, int i6) {
        android.support.v4.media.session.b.i(i5, i6, this.f6510p);
        int i7 = this.f6509o;
        return new a(this.f6508n, i5 + i7, i7 + i6);
    }
}
