package y0;

import java.util.Comparator;

/* loaded from: classes.dex */
public final class c0 implements Comparator {

    /* renamed from: o, reason: collision with root package name */
    public static final c0 f17137o = new c0(0);

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f17138n;

    public /* synthetic */ c0(int i5) {
        this.f17138n = i5;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f17138n) {
            case 0:
                D d5 = (D) obj;
                D d6 = (D) obj2;
                int g5 = C3.l.g(d6.f16974w, d5.f16974w);
                return g5 != 0 ? g5 : C3.l.g(d5.hashCode(), d6.hashCode());
            default:
                D d7 = (D) obj;
                D d8 = (D) obj2;
                int g6 = C3.l.g(d7.f16974w, d8.f16974w);
                return g6 != 0 ? g6 : C3.l.g(d7.hashCode(), d8.hashCode());
        }
    }
}
