package F0;

import f0.C0699c;
import g.C0718f;
import java.util.List;
import o3.z;
import v.AbstractC1557c;

/* loaded from: classes.dex */
public final class r extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f2216o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.a f2217p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r() {
        super(1);
        this.f2216o = 2;
        this.f2217p = C0718f.f9573o;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        boolean z4;
        switch (this.f2216o) {
            case 0:
                List list = (List) obj;
                Float f5 = (Float) this.f2217p.a();
                if (f5 == null) {
                    z4 = false;
                } else {
                    list.add(f5);
                    z4 = true;
                }
                return Boolean.valueOf(z4);
            case 1:
                return new C0699c(((C0699c) this.f2217p.a()).f9515a);
            case 2:
                C3.l.f(obj, "it");
                return this.f2217p.a();
            case 3:
                this.f2217p.a();
                return z.f13166a;
            case 4:
                long j5 = ((C0699c) obj).f9515a;
                this.f2217p.a();
                return z.f13166a;
            case AbstractC1557c.f15657f /* 5 */:
                s.e((i) obj, new e(((Number) this.f2217p.a()).floatValue(), new H3.a(0.0f, 1.0f), 0));
                return z.f13166a;
            case AbstractC1557c.f15655d /* 6 */:
                s.e((i) obj, new e(((Number) this.f2217p.a()).floatValue(), new H3.a(0.0f, 1.0f), 0));
                return z.f13166a;
            default:
                this.f2217p.a();
                return z.f13166a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(B3.a aVar, int i5) {
        super(1);
        this.f2216o = i5;
        this.f2217p = aVar;
    }
}
