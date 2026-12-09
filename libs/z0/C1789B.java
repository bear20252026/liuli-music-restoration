package z0;

import C.C0074g;
import android.view.accessibility.AccessibilityEvent;

/* renamed from: z0.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1789B extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f17308o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1791D f17309p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1789B(C1791D c1791d, int i5) {
        super(1);
        this.f17308o = i5;
        this.f17309p = c1791d;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f17308o) {
            case 0:
                C1791D c1791d = this.f17309p;
                return Boolean.valueOf(c1791d.f17325d.getParent().requestSendAccessibilityEvent(c1791d.f17325d, (AccessibilityEvent) obj));
            default:
                H0 h02 = (H0) obj;
                C1791D c1791d2 = this.f17309p;
                c1791d2.getClass();
                if (h02.f17369o.contains(h02)) {
                    c1791d2.f17325d.getSnapshotObserver().a(h02, c1791d2.f17324M, new C0074g(h02, 17, c1791d2));
                }
                return o3.z.f13166a;
        }
    }
}
