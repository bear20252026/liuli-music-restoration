package Q2;

import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import V2.m;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import f1.AbstractC0703a;
import java.util.List;
import o3.z;
import p3.AbstractC1304l;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class h extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public List f6729n;

    /* renamed from: o, reason: collision with root package name */
    public m f6730o;

    /* renamed from: p, reason: collision with root package name */
    public int f6731p;

    /* renamed from: q, reason: collision with root package name */
    public int f6732q;

    /* renamed from: r, reason: collision with root package name */
    public int f6733r;

    /* renamed from: s, reason: collision with root package name */
    public /* synthetic */ Object f6734s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ i f6735t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ a f6736u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ m f6737v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ List f6738w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ K2.c f6739x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ V2.i f6740y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, a aVar, m mVar, List list, K2.c cVar, V2.i iVar2, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f6735t = iVar;
        this.f6736u = aVar;
        this.f6737v = mVar;
        this.f6738w = list;
        this.f6739x = cVar;
        this.f6740y = iVar2;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        h hVar = new h(this.f6735t, this.f6736u, this.f6737v, this.f6738w, this.f6739x, this.f6740y, interfaceC1488d);
        hVar.f6734s = obj;
        return hVar;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((h) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        InterfaceC0417w interfaceC0417w;
        m mVar;
        Bitmap o5;
        List list;
        int size;
        int i5;
        t3.a aVar = t3.a.f14864n;
        int i6 = this.f6733r;
        K2.c cVar = this.f6739x;
        a aVar2 = this.f6736u;
        if (i6 == 0) {
            e3.d.a0(obj);
            interfaceC0417w = (InterfaceC0417w) this.f6734s;
            Drawable drawable = aVar2.f6672a;
            this.f6735t.getClass();
            boolean z4 = drawable instanceof BitmapDrawable;
            mVar = this.f6737v;
            if (z4) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                Bitmap.Config config = bitmap.getConfig();
                if (config == null) {
                    config = Bitmap.Config.ARGB_8888;
                }
                if (AbstractC1304l.E(Z2.e.f8010a, config)) {
                    o5 = bitmap;
                    cVar.getClass();
                    list = this.f6738w;
                    size = list.size();
                    i5 = 0;
                }
            }
            o5 = q0.c.o(drawable, mVar.f7469b, mVar.f7471d, mVar.f7472e, mVar.f7473f);
            cVar.getClass();
            list = this.f6738w;
            size = list.size();
            i5 = 0;
        } else {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            size = this.f6732q;
            int i7 = this.f6731p;
            mVar = this.f6730o;
            list = this.f6729n;
            interfaceC0417w = (InterfaceC0417w) this.f6734s;
            e3.d.a0(obj);
            o5 = (Bitmap) obj;
            AbstractC0419y.h(interfaceC0417w.o());
            i5 = i7 + 1;
        }
        if (i5 >= size) {
            cVar.getClass();
            return new a(new BitmapDrawable(this.f6740y.f7441a.getResources(), o5), aVar2.f6673b, aVar2.f6674c, aVar2.f6675d);
        }
        AbstractC0703a.p(list.get(i5));
        W2.g gVar = mVar.f7471d;
        this.f6734s = interfaceC0417w;
        this.f6729n = list;
        this.f6730o = mVar;
        this.f6731p = i5;
        this.f6732q = size;
        this.f6733r = 1;
        throw null;
    }
}
