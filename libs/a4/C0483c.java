package a4;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: a4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0483c extends AbstractC0494n {

    /* renamed from: b, reason: collision with root package name */
    public final C0482b f8109b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [a4.I, a4.b] */
    public C0483c(W3.a aVar) {
        super(aVar);
        C3.l.f(aVar, "element");
        Y3.g descriptor = aVar.getDescriptor();
        C3.l.f(descriptor, "elementDesc");
        this.f8109b = new I(descriptor);
    }

    @Override // a4.AbstractC0481a
    public final Object a() {
        return new ArrayList();
    }

    @Override // a4.AbstractC0481a
    public final int b(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        C3.l.f(arrayList, "<this>");
        return arrayList.size();
    }

    @Override // a4.AbstractC0481a
    public final Iterator c(Object obj) {
        Collection collection = (Collection) obj;
        C3.l.f(collection, "<this>");
        return collection.iterator();
    }

    @Override // a4.AbstractC0481a
    public final int d(Object obj) {
        Collection collection = (Collection) obj;
        C3.l.f(collection, "<this>");
        return collection.size();
    }

    @Override // a4.AbstractC0481a
    public final Object g(Object obj) {
        C3.l.f(null, "<this>");
        return new ArrayList((Collection) null);
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return this.f8109b;
    }

    @Override // a4.AbstractC0481a
    public final Object h(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        C3.l.f(arrayList, "<this>");
        return arrayList;
    }

    @Override // a4.AbstractC0494n
    public final void i(Object obj, int i5, Object obj2) {
        ArrayList arrayList = (ArrayList) obj;
        C3.l.f(arrayList, "<this>");
        arrayList.add(i5, obj2);
    }
}
