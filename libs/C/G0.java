package C;

import f0.C0699c;

/* loaded from: classes.dex */
public final class G0 extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f721o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ N.U0 f722p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G0(N.U0 u02, int i5) {
        super(1);
        this.f721o = i5;
        this.f722p = u02;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f721o) {
            case 0:
                ((B3.c) this.f722p.getValue()).invoke(new C0699c(((C0699c) obj).f9515a));
                return o3.z.f13166a;
            case 1:
                ((g0.O) obj).b(((Number) this.f722p.getValue()).floatValue());
                return o3.z.f13166a;
            case 2:
                ((g0.O) obj).b(((Number) this.f722p.getValue()).floatValue());
                return o3.z.f13166a;
            case 3:
                ((g0.O) obj).b(((Number) this.f722p.getValue()).floatValue());
                return o3.z.f13166a;
            case 4:
                ((g0.O) obj).b(((Number) this.f722p.getValue()).floatValue());
                return o3.z.f13166a;
            default:
                return (Float) ((B3.c) this.f722p.getValue()).invoke(Float.valueOf(((Number) obj).floatValue()));
        }
    }
}
