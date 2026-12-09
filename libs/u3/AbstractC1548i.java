package u3;

import C3.l;
import C3.x;
import C3.y;
import s3.InterfaceC1488d;

/* renamed from: u3.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1548i extends AbstractC1542c implements C3.i {
    private final int arity;

    public AbstractC1548i(int i5, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.arity = i5;
    }

    @Override // C3.i
    public int getArity() {
        return this.arity;
    }

    @Override // u3.AbstractC1540a
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        x.f1302a.getClass();
        String a5 = y.a(this);
        l.e(a5, "renderLambdaToString(...)");
        return a5;
    }
}
