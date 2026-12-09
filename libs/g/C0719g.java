package g;

import e4.l;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* renamed from: g.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0719g extends e3.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9574a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d.j f9575b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f9576c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f9577d;

    public /* synthetic */ C0719g(d.j jVar, String str, l lVar, int i5) {
        this.f9574a = i5;
        this.f9575b = jVar;
        this.f9576c = str;
        this.f9577d = lVar;
    }

    @Override // e3.d
    public final void R(Object obj) {
        switch (this.f9574a) {
            case 0:
                d.j jVar = this.f9575b;
                LinkedHashMap linkedHashMap = jVar.f9089b;
                String str = this.f9576c;
                Object obj2 = linkedHashMap.get(str);
                l lVar = this.f9577d;
                if (obj2 == null) {
                    throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + lVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
                }
                int intValue = ((Number) obj2).intValue();
                ArrayList arrayList = jVar.f9091d;
                arrayList.add(str);
                try {
                    jVar.b(intValue, lVar, obj);
                    return;
                } catch (Exception e5) {
                    arrayList.remove(str);
                    throw e5;
                }
            default:
                d.j jVar2 = this.f9575b;
                LinkedHashMap linkedHashMap2 = jVar2.f9089b;
                String str2 = this.f9576c;
                Object obj3 = linkedHashMap2.get(str2);
                l lVar2 = this.f9577d;
                if (obj3 == null) {
                    throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + lVar2 + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
                }
                int intValue2 = ((Number) obj3).intValue();
                ArrayList arrayList2 = jVar2.f9091d;
                arrayList2.add(str2);
                try {
                    jVar2.b(intValue2, lVar2, obj);
                    return;
                } catch (Exception e6) {
                    arrayList2.remove(str2);
                    throw e6;
                }
        }
    }

    @Override // e3.d
    public final void c0() {
        switch (this.f9574a) {
            case 0:
                this.f9575b.d(this.f9576c);
                return;
            default:
                this.f9575b.d(this.f9576c);
                return;
        }
    }
}
