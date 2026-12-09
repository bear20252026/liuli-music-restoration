package k2;

import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: k2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0878a extends C1.a {

    /* renamed from: p, reason: collision with root package name */
    public final long f10540p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f10541q;

    /* renamed from: r, reason: collision with root package name */
    public final ArrayList f10542r;

    public C0878a(long j5, int i5) {
        super(i5);
        this.f10540p = j5;
        this.f10541q = new ArrayList();
        this.f10542r = new ArrayList();
    }

    public final C0878a e(int i5) {
        ArrayList arrayList = this.f10542r;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            C0878a c0878a = (C0878a) arrayList.get(i6);
            if (c0878a.f1129o == i5) {
                return c0878a;
            }
        }
        return null;
    }

    public final C0879b f(int i5) {
        ArrayList arrayList = this.f10541q;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            C0879b c0879b = (C0879b) arrayList.get(i6);
            if (c0879b.f1129o == i5) {
                return c0879b;
            }
        }
        return null;
    }

    @Override // C1.a
    public final String toString() {
        return C1.a.b(this.f1129o) + " leaves: " + Arrays.toString(this.f10541q.toArray()) + " containers: " + Arrays.toString(this.f10542r.toArray());
    }
}
