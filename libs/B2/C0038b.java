package B2;

import android.content.Context;
import android.content.ContextWrapper;
import v.AbstractC1557c;

/* renamed from: B2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0038b extends C3.m implements B3.c {

    /* renamed from: p, reason: collision with root package name */
    public static final C0038b f562p = new C0038b(1, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final C0038b f563q = new C0038b(1, 1);

    /* renamed from: r, reason: collision with root package name */
    public static final C0038b f564r = new C0038b(1, 2);

    /* renamed from: s, reason: collision with root package name */
    public static final C0038b f565s = new C0038b(1, 3);

    /* renamed from: t, reason: collision with root package name */
    public static final C0038b f566t = new C0038b(1, 4);

    /* renamed from: u, reason: collision with root package name */
    public static final C0038b f567u = new C0038b(1, 5);

    /* renamed from: v, reason: collision with root package name */
    public static final C0038b f568v = new C0038b(1, 6);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f569o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0038b(int i5, int i6) {
        super(i5);
        this.f569o = i6;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f569o) {
            case 0:
                Context context = (Context) obj;
                C3.l.f(context, "it");
                if (context instanceof ContextWrapper) {
                    return ((ContextWrapper) context).getBaseContext();
                }
                return null;
            case 1:
                Context context2 = (Context) obj;
                C3.l.f(context2, "it");
                if (context2 instanceof ContextWrapper) {
                    return ((ContextWrapper) context2).getBaseContext();
                }
                return null;
            case 2:
                F f5 = (F) obj;
                C3.l.f(f5, "destination");
                I i5 = f5.f462o;
                if (i5 == null || i5.f482y != f5.f467t) {
                    return null;
                }
                return i5;
            case 3:
                F f6 = (F) obj;
                C3.l.f(f6, "destination");
                I i6 = f6.f462o;
                if (i6 == null || i6.f482y != f6.f467t) {
                    return null;
                }
                return i6;
            case 4:
                F f7 = (F) obj;
                C3.l.f(f7, "it");
                return Integer.valueOf(f7.f467t);
            case AbstractC1557c.f15657f /* 5 */:
                F f8 = (F) obj;
                C3.l.f(f8, "it");
                return f8.f462o;
            default:
                F f9 = (F) obj;
                C3.l.f(f9, "it");
                if (!(f9 instanceof I)) {
                    return null;
                }
                I i7 = (I) f9;
                return i7.h(i7.f482y, i7, false);
        }
    }
}
