package androidx.lifecycle;

/* loaded from: classes.dex */
public interface Q {
    default O a(Class cls) {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    default O b(Class cls, r1.d dVar) {
        return a(cls);
    }

    default O c(C3.f fVar, r1.d dVar) {
        return b(m4.l.u(fVar), dVar);
    }
}
