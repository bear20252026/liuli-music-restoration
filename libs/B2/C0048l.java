package B2;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.C0526v;
import androidx.lifecycle.EnumC0520o;

/* renamed from: B2.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0048l extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f594o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0049m f595p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0048l(C0049m c0049m, int i5) {
        super(0);
        this.f594o = i5;
        this.f595p = c0049m;
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [B2.j, androidx.lifecycle.Q, java.lang.Object] */
    @Override // B3.a
    public final Object a() {
        switch (this.f594o) {
            case 0:
                C0049m c0049m = this.f595p;
                Context context = c0049m.f596n;
                Context applicationContext = context != null ? context.getApplicationContext() : null;
                return new androidx.lifecycle.M(applicationContext instanceof Application ? (Application) applicationContext : null, c0049m, c0049m.g());
            default:
                C0049m c0049m2 = this.f595p;
                if (!c0049m2.f605w) {
                    throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).".toString());
                }
                C0526v c0526v = c0049m2.f603u;
                if (c0526v.f8588g == EnumC0520o.f8577n) {
                    throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.".toString());
                }
                ?? obj = new Object();
                obj.f590a = (F2.e) c0049m2.f604v.f583q;
                obj.f591b = c0526v;
                obj.f592c = null;
                C c5 = new C(c0049m2.e(), obj, c0049m2.d());
                C3.f a5 = C3.x.a(C0047k.class);
                String D4 = e3.g.D(a5);
                if (D4 != null) {
                    return ((C0047k) c5.Q(a5, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(D4))).f593b;
                }
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels".toString());
        }
    }
}
