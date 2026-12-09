package t3;

import C3.l;
import C3.z;
import s3.InterfaceC1488d;
import s3.InterfaceC1493i;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class c extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public int f14871n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ B3.e f14872o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f14873p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(InterfaceC1488d interfaceC1488d, InterfaceC1493i interfaceC1493i, B3.e eVar, Object obj) {
        super(interfaceC1488d, interfaceC1493i);
        this.f14872o = eVar;
        this.f14873p = obj;
        l.d(interfaceC1488d, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        int i5 = this.f14871n;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.f14871n = 2;
            e3.d.a0(obj);
            return obj;
        }
        this.f14871n = 1;
        e3.d.a0(obj);
        B3.e eVar = this.f14872o;
        l.d(eVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
        z.d(2, eVar);
        return eVar.invoke(this.f14873p, this);
    }
}
