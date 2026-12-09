package Z;

/* loaded from: classes.dex */
public interface o {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f7946a = 0;

    Object a(Object obj, B3.e eVar);

    boolean d(B3.c cVar);

    default o i(o oVar) {
        return oVar == l.f7932b ? this : new i(this, oVar);
    }
}
