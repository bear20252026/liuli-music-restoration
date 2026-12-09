package s;

import N.C0346d;
import N.InterfaceC0365m0;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import f0.C0699c;
import s0.AbstractC1480o;

/* renamed from: s.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1423f extends C3.m implements B3.c {

    /* renamed from: p, reason: collision with root package name */
    public static final C1423f f14445p = new C1423f(1, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final C1423f f14446q = new C1423f(1, 1);

    /* renamed from: r, reason: collision with root package name */
    public static final C1423f f14447r = new C1423f(1, 2);

    /* renamed from: s, reason: collision with root package name */
    public static final C1423f f14448s = new C1423f(1, 3);

    /* renamed from: t, reason: collision with root package name */
    public static final C1423f f14449t = new C1423f(1, 4);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f14450o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1423f(int i5, int i6) {
        super(i5);
        this.f14450o = i6;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f14450o) {
            case 0:
                InterfaceC0365m0 interfaceC0365m0 = (InterfaceC0365m0) obj;
                N.V0 v0 = AndroidCompositionLocals_androidKt.f8490b;
                interfaceC0365m0.getClass();
                if (((Context) C0346d.S(interfaceC0365m0, v0)).getPackageManager().hasSystemFeature("android.software.leanback")) {
                    return AbstractC1427h.f14470b;
                }
                InterfaceC1421e.f14439a.getClass();
                return C1419d.f14430c;
            case 1:
                long j5 = ((C0699c) obj).f9515a;
                return o3.z.f13166a;
            case 2:
                return Boolean.TRUE;
            case 3:
                return Boolean.valueOf(!AbstractC1480o.e(((s0.q) obj).f14646i, 2));
            default:
                ((Number) obj).floatValue();
                return o3.z.f13166a;
        }
    }
}
