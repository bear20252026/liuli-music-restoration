package Z;

/* loaded from: classes.dex */
public interface m extends o {
    @Override // Z.o
    default Object a(Object obj, B3.e eVar) {
        return eVar.invoke(obj, this);
    }

    @Override // Z.o
    default boolean d(B3.c cVar) {
        return ((Boolean) cVar.invoke(this)).booleanValue();
    }
}
