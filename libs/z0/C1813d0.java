package z0;

import N.C0372q;
import android.graphics.Matrix;
import android.view.View;

/* renamed from: z0.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1813d0 extends C3.m implements B3.e {

    /* renamed from: p, reason: collision with root package name */
    public static final C1813d0 f17508p = new C1813d0(2, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final C1813d0 f17509q = new C1813d0(2, 1);

    /* renamed from: r, reason: collision with root package name */
    public static final C1813d0 f17510r = new C1813d0(2, 2);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f17511o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1813d0(int i5, int i6) {
        super(i5);
        this.f17511o = i6;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f17511o) {
            case 0:
                C0372q c0372q = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
                    c0372q.S();
                }
                return o3.z.f13166a;
            case 1:
                ((InterfaceC1825j0) obj).K((Matrix) obj2);
                return o3.z.f13166a;
            default:
                ((Matrix) obj2).set(((View) obj).getMatrix());
                return o3.z.f13166a;
        }
    }
}
