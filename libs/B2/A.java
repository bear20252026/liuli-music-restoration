package B2;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class A extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f433o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Bundle f434p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A(int i5, Bundle bundle) {
        super(1);
        this.f433o = i5;
        this.f434p = bundle;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f433o) {
            case 0:
                C3.l.f((String) obj, "argName");
                return Boolean.valueOf(!this.f434p.containsKey(r2));
            default:
                C3.l.f((String) obj, "key");
                return Boolean.valueOf(!this.f434p.containsKey(r2));
        }
    }
}
