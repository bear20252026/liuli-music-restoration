package u3;

import C3.l;
import C3.x;
import C3.y;
import s3.InterfaceC1488d;

/* renamed from: u3.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1547h extends AbstractC1546g implements C3.i {

    /* renamed from: n, reason: collision with root package name */
    public final int f15564n;

    public AbstractC1547h(int i5, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f15564n = i5;
    }

    @Override // C3.i
    public final int getArity() {
        return this.f15564n;
    }

    @Override // u3.AbstractC1540a
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        x.f1302a.getClass();
        String a5 = y.a(this);
        l.e(a5, "renderLambdaToString(...)");
        return a5;
    }
}
