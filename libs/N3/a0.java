package N3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public class a0 extends f0 {

    /* renamed from: p, reason: collision with root package name */
    public final boolean f6047p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(Y y2) {
        super(true);
        boolean z4 = true;
        S(y2);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f0.f6065o;
        InterfaceC0406k interfaceC0406k = (InterfaceC0406k) atomicReferenceFieldUpdater.get(this);
        C0407l c0407l = interfaceC0406k instanceof C0407l ? (C0407l) interfaceC0406k : null;
        if (c0407l != null) {
            f0 j5 = c0407l.j();
            while (!j5.M()) {
                InterfaceC0406k interfaceC0406k2 = (InterfaceC0406k) atomicReferenceFieldUpdater.get(j5);
                C0407l c0407l2 = interfaceC0406k2 instanceof C0407l ? (C0407l) interfaceC0406k2 : null;
                if (c0407l2 != null) {
                    j5 = c0407l2.j();
                }
            }
            this.f6047p = z4;
        }
        z4 = false;
        this.f6047p = z4;
    }

    @Override // N3.f0
    public final boolean M() {
        return this.f6047p;
    }

    @Override // N3.f0
    public final boolean N() {
        return true;
    }
}
