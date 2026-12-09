package e0;

/* renamed from: e0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0666i extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f9215o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f9216p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0666i(int i5, int i6) {
        super(1);
        this.f9215o = i6;
        this.f9216p = i5;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f9215o) {
            case 0:
                Boolean C4 = AbstractC0661d.C((s) obj, this.f9216p);
                return Boolean.valueOf(C4 != null ? C4.booleanValue() : false);
            default:
                Boolean C5 = AbstractC0661d.C((s) obj, this.f9216p);
                return Boolean.valueOf(C5 != null ? C5.booleanValue() : false);
        }
    }
}
