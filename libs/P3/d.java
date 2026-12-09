package P3;

import o3.z;
import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public final /* synthetic */ class d extends C3.j implements B3.f {

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ int f6458v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i5, Object obj, Class cls, String str, String str2, int i6, int i7) {
        super(i5, i6, cls, obj, str, str2);
        this.f6458v = i7;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        switch (this.f6458v) {
            case 0:
                B3.c cVar = ((g) this.f1282o).f6475o;
                C3.l.c(cVar);
                S3.a.a(cVar, obj2, (InterfaceC1493i) obj3);
                return z.f13166a;
            default:
                Object obj4 = ((n) obj2).f6501a;
                InterfaceC1493i interfaceC1493i = (InterfaceC1493i) obj3;
                B3.c cVar2 = ((g) this.f1282o).f6475o;
                C3.l.c(cVar2);
                if (obj4 instanceof m) {
                    obj4 = null;
                }
                C3.l.c(obj4);
                S3.a.a(cVar2, obj4, interfaceC1493i);
                return z.f13166a;
        }
    }
}
