package d;

import java.util.ListIterator;
import p3.C1303k;

/* loaded from: classes.dex */
public final class u extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f9129o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0625C f9130p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(C0625C c0625c, int i5) {
        super(1);
        this.f9129o = i5;
        this.f9130p = c0625c;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        Object obj2;
        Object obj3;
        switch (this.f9129o) {
            case 0:
                C0629b c0629b = (C0629b) obj;
                C3.l.f(c0629b, "backEvent");
                C0625C c0625c = this.f9130p;
                C1303k c1303k = c0625c.f9058b;
                ListIterator listIterator = c1303k.listIterator(c1303k.a());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        obj2 = listIterator.previous();
                        if (((t) obj2).f9126a) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                t tVar = (t) obj2;
                if (c0625c.f9059c != null) {
                    c0625c.c();
                }
                c0625c.f9059c = tVar;
                if (tVar != null) {
                    tVar.d(c0629b);
                }
                return o3.z.f13166a;
            default:
                C0629b c0629b2 = (C0629b) obj;
                C3.l.f(c0629b2, "backEvent");
                C0625C c0625c2 = this.f9130p;
                t tVar2 = c0625c2.f9059c;
                if (tVar2 == null) {
                    C1303k c1303k2 = c0625c2.f9058b;
                    ListIterator listIterator2 = c1303k2.listIterator(c1303k2.a());
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj3 = listIterator2.previous();
                            if (((t) obj3).f9126a) {
                            }
                        } else {
                            obj3 = null;
                        }
                    }
                    tVar2 = (t) obj3;
                }
                if (tVar2 != null) {
                    tVar2.c(c0629b2);
                }
                return o3.z.f13166a;
        }
    }
}
