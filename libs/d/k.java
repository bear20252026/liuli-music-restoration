package d;

import F1.I;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.M;

/* loaded from: classes.dex */
public final class k extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f9096o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ l f9097p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(l lVar, int i5) {
        super(0);
        this.f9096o = i5;
        this.f9097p = lVar;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f9096o) {
            case 0:
                l lVar = this.f9097p;
                return new M(lVar.getApplication(), lVar, lVar.getIntent() != null ? lVar.getIntent().getExtras() : null);
            case 1:
                this.f9097p.reportFullyDrawn();
                return o3.z.f13166a;
            case 2:
                l lVar2 = this.f9097p;
                return new s(lVar2.f9110s, new k(lVar2, 1));
            default:
                l lVar3 = this.f9097p;
                C0625C c0625c = new C0625C(new I(10, lVar3));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (C3.l.a(Looper.myLooper(), Looper.getMainLooper())) {
                        lVar3.getClass();
                        lVar3.f9105n.a(new C0633f(c0625c, lVar3));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new D1.A(lVar3, 11, c0625c));
                    }
                }
                return c0625c;
        }
    }
}
