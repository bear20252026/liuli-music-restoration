package androidx.lifecycle;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class U {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f8559a = new LinkedHashMap();

    public final void a() {
        LinkedHashMap linkedHashMap = this.f8559a;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((O) it.next()).b();
        }
        linkedHashMap.clear();
    }
}
