package C3;

import java.io.Serializable;

/* loaded from: classes.dex */
public abstract class m implements i, Serializable {

    /* renamed from: n, reason: collision with root package name */
    public final int f1294n;

    public m(int i5) {
        this.f1294n = i5;
    }

    @Override // C3.i
    public final int getArity() {
        return this.f1294n;
    }

    public final String toString() {
        x.f1302a.getClass();
        String a5 = y.a(this);
        l.e(a5, "renderLambdaToString(...)");
        return a5;
    }
}
