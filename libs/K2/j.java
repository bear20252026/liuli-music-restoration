package K2;

import N3.InterfaceC0417w;
import android.graphics.Bitmap;
import java.util.ArrayList;
import o3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class j extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f4650n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ V2.i f4651o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ l f4652p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ W2.g f4653q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ c f4654r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Bitmap f4655s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(V2.i iVar, l lVar, W2.g gVar, c cVar, Bitmap bitmap, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f4651o = iVar;
        this.f4652p = lVar;
        this.f4653q = gVar;
        this.f4654r = cVar;
        this.f4655s = bitmap;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new j(this.f4651o, this.f4652p, this.f4653q, this.f4654r, this.f4655s, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((j) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f4650n;
        if (i5 == 0) {
            e3.d.a0(obj);
            ArrayList arrayList = this.f4652p.f4665i;
            boolean z4 = this.f4655s != null;
            W2.g gVar = this.f4653q;
            c cVar = this.f4654r;
            V2.i iVar = this.f4651o;
            Q2.k kVar = new Q2.k(iVar, arrayList, 0, iVar, gVar, cVar, z4);
            this.f4650n = 1;
            obj = kVar.b(iVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        return obj;
    }
}
