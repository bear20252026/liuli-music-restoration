package q;

import p.InterfaceC1260l;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class k0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public InterfaceC1260l f13815n;

    /* renamed from: o, reason: collision with root package name */
    public int f13816o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f13817p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ m0 f13818q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(m0 m0Var, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f13818q = m0Var;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        k0 k0Var = new k0(this.f13818q, interfaceC1488d);
        k0Var.f13817p = obj;
        return k0Var;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((k0) create((Float) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00da A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00d9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00f1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q.k0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
