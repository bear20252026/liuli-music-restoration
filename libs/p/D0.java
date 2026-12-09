package p;

/* loaded from: classes.dex */
public interface D0 {
    boolean b();

    long c(r rVar, r rVar2, r rVar3);

    default r e(r rVar, r rVar2, r rVar3) {
        return f(c(rVar, rVar2, rVar3), rVar, rVar2, rVar3);
    }

    r f(long j5, r rVar, r rVar2, r rVar3);

    r g(long j5, r rVar, r rVar2, r rVar3);
}
