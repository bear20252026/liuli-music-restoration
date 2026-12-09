package a4;

import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class X extends AbstractC0494n {

    /* renamed from: b, reason: collision with root package name */
    public final W f8102b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X(W3.a aVar) {
        super(aVar);
        C3.l.f(aVar, "primitiveSerializer");
        this.f8102b = new W(aVar.getDescriptor());
    }

    @Override // a4.AbstractC0481a
    public final Object a() {
        return (V) g(j());
    }

    @Override // a4.AbstractC0481a
    public final int b(Object obj) {
        V v4 = (V) obj;
        C3.l.f(v4, "<this>");
        return v4.d();
    }

    @Override // a4.AbstractC0481a
    public final Iterator c(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead".toString());
    }

    @Override // a4.AbstractC0481a, W3.a
    public final Object deserialize(Z3.c cVar) {
        C3.l.f(cVar, "decoder");
        return e(cVar);
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return this.f8102b;
    }

    @Override // a4.AbstractC0481a
    public final Object h(Object obj) {
        V v4 = (V) obj;
        C3.l.f(v4, "<this>");
        return v4.a();
    }

    @Override // a4.AbstractC0494n
    public final void i(Object obj, int i5, Object obj2) {
        C3.l.f((V) obj, "<this>");
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead".toString());
    }

    public abstract Object j();

    public abstract void k(Z3.b bVar, Object obj, int i5);

    @Override // a4.AbstractC0494n, W3.a
    public final void serialize(Z3.d dVar, Object obj) {
        C3.l.f(dVar, "encoder");
        int d5 = d(obj);
        W w4 = this.f8102b;
        C3.l.f(w4, "descriptor");
        Z3.b c5 = ((J2.a) dVar).c(w4);
        k(c5, obj, d5);
        c5.a(w4);
    }
}
