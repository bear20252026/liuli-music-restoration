package m0;

import android.graphics.PathMeasure;
import g0.C0733j;

/* renamed from: m0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1026f extends C3.m implements B3.a {

    /* renamed from: p, reason: collision with root package name */
    public static final C1026f f11751p = new C1026f(0, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final C1026f f11752q = new C1026f(0, 1);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f11753o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1026f(int i5, int i6) {
        super(i5);
        this.f11753o = i6;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f11753o) {
            case 0:
                return new C0733j(new PathMeasure());
            default:
                return o3.z.f13166a;
        }
    }
}
