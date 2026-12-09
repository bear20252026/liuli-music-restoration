package u3;

import s3.C1494j;
import s3.InterfaceC1488d;
import s3.InterfaceC1493i;

/* renamed from: u3.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1546g extends AbstractC1540a {
    public AbstractC1546g(InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        if (interfaceC1488d != null && interfaceC1488d.getContext() != C1494j.f14697n) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext".toString());
        }
    }

    @Override // s3.InterfaceC1488d
    public final InterfaceC1493i getContext() {
        return C1494j.f14697n;
    }
}
