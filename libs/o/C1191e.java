package o;

/* renamed from: o.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1191e extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f12910o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f12911p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1191e(int i5, Object obj) {
        super(1);
        this.f12910o = i5;
        this.f12911p = obj;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f12910o) {
            case 0:
                return Boolean.valueOf(C3.l.a(obj, this.f12911p));
            case 1:
                ((Number) obj).intValue();
                return this.f12911p;
            default:
                ((Number) obj).intValue();
                return this.f12911p;
        }
    }
}
