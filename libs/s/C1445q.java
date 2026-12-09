package s;

/* renamed from: s.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1445q implements InterfaceC1426g0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f14529a;

    public C1445q(r rVar) {
        this.f14529a = rVar;
    }

    @Override // s.InterfaceC1426g0
    public final float a(float f5) {
        if (Float.isNaN(f5)) {
            return 0.0f;
        }
        r rVar = this.f14529a;
        float floatValue = ((Number) rVar.f14533a.invoke(Float.valueOf(f5))).floatValue();
        rVar.f14537e.setValue(Boolean.valueOf(floatValue > 0.0f));
        rVar.f14538f.setValue(Boolean.valueOf(floatValue < 0.0f));
        return floatValue;
    }
}
