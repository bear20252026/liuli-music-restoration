package c3;

import java.util.Comparator;

/* renamed from: c3.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0621y extends AbstractC0572A {
    public static AbstractC0572A f(int i5) {
        return i5 < 0 ? AbstractC0572A.f8791b : i5 > 0 ? AbstractC0572A.f8792c : AbstractC0572A.f8790a;
    }

    @Override // c3.AbstractC0572A
    public final AbstractC0572A a(int i5, int i6) {
        return f(i5 < i6 ? -1 : i5 > i6 ? 1 : 0);
    }

    @Override // c3.AbstractC0572A
    public final AbstractC0572A b(Object obj, Object obj2, Comparator comparator) {
        return f(comparator.compare(obj, obj2));
    }

    @Override // c3.AbstractC0572A
    public final AbstractC0572A c(boolean z4, boolean z5) {
        return f(z4 == z5 ? 0 : z4 ? 1 : -1);
    }

    @Override // c3.AbstractC0572A
    public final AbstractC0572A d(boolean z4, boolean z5) {
        return f(z5 == z4 ? 0 : z5 ? 1 : -1);
    }

    @Override // c3.AbstractC0572A
    public final int e() {
        return 0;
    }
}
