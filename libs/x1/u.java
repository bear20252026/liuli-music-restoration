package x1;

import android.os.Message;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public Message f16713a;

    public final void a() {
        this.f16713a = null;
        ArrayList arrayList = v.f16714b;
        synchronized (arrayList) {
            if (arrayList.size() < 50) {
                arrayList.add(this);
            }
        }
    }

    public final void b() {
        Message message = this.f16713a;
        message.getClass();
        message.sendToTarget();
        a();
    }
}
