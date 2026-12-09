package t3;

import C3.l;
import C3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1546g;

/* loaded from: classes.dex */
public final class b extends AbstractC1546g {

    /* renamed from: n, reason: collision with root package name */
    public int f14868n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ B3.e f14869o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f14870p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(B3.e eVar, Object obj, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f14869o = eVar;
        this.f14870p = obj;
        l.d(interfaceC1488d, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        int i5 = this.f14868n;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.f14868n = 2;
            e3.d.a0(obj);
            return obj;
        }
        this.f14868n = 1;
        e3.d.a0(obj);
        B3.e eVar = this.f14869o;
        l.d(eVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
        z.d(2, eVar);
        return eVar.invoke(this.f14870p, this);
    }
}
