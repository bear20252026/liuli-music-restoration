package A1;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import u1.InterfaceC1523j;

/* renamed from: A1.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC0007h extends InterfaceC1523j {
    void c(J j5);

    void close();

    default Map d() {
        return Collections.emptyMap();
    }

    long g(o oVar);

    Uri h();
}
