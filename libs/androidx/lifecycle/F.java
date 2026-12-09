package androidx.lifecycle;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class F implements F2.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8527a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8528b;

    public /* synthetic */ F(int i5, Object obj) {
        this.f8527a = i5;
        this.f8528b = obj;
    }

    @Override // F2.d
    public final Bundle a() {
        switch (this.f8527a) {
            case 0:
                return G.a((G) this.f8528b);
            case 1:
                d.l lVar = (d.l) this.f8528b;
                C3.l.f(lVar, "this$0");
                Bundle bundle = new Bundle();
                d.j jVar = lVar.f9113v;
                jVar.getClass();
                LinkedHashMap linkedHashMap = jVar.f9089b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(jVar.f9091d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(jVar.f9094g));
                return bundle;
            default:
                Map c5 = ((W.i) this.f8528b).c();
                Bundle bundle2 = new Bundle();
                for (Map.Entry entry : c5.entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    bundle2.putParcelableArrayList(str, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
                }
                return bundle2;
        }
    }
}
