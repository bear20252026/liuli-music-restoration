package a4;

import java.util.Iterator;

/* renamed from: a4.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0494n extends AbstractC0481a {

    /* renamed from: a, reason: collision with root package name */
    public final W3.a f8144a;

    public AbstractC0494n(W3.a aVar) {
        this.f8144a = aVar;
    }

    @Override // a4.AbstractC0481a
    public void f(Z3.a aVar, int i5, Object obj, boolean z4) {
        i(obj, i5, aVar.r(getDescriptor(), i5, this.f8144a, null));
    }

    public abstract void i(Object obj, int i5, Object obj2);

    @Override // W3.a
    public void serialize(Z3.d dVar, Object obj) {
        C3.l.f(dVar, "encoder");
        int d5 = d(obj);
        Y3.g descriptor = getDescriptor();
        C3.l.f(descriptor, "descriptor");
        Z3.b c5 = ((J2.a) dVar).c(descriptor);
        Iterator c6 = c(obj);
        for (int i5 = 0; i5 < d5; i5++) {
            ((J2.a) c5).Y(getDescriptor(), i5, this.f8144a, c6.next());
        }
        c5.a(descriptor);
    }
}
