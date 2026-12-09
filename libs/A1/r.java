package A1;

import b3.InterfaceC0547f;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class r implements InterfaceC0547f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f109n;

    @Override // b3.InterfaceC0547f
    public final boolean apply(Object obj) {
        switch (this.f109n) {
            case 0:
                return ((Map.Entry) obj).getKey() != null;
            default:
                return ((String) obj) != null;
        }
    }
}
