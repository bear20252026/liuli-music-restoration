package j3;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class w extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public long f10477n;

    /* renamed from: o, reason: collision with root package name */
    public int f10478o;

    /* renamed from: p, reason: collision with root package name */
    public int f10479p;

    /* renamed from: q, reason: collision with root package name */
    public /* synthetic */ Object f10480q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ x f10481r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(x xVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f10481r = xVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        w wVar = new w(this.f10481r, interfaceC1488d);
        wVar.f10480q = obj;
        return wVar;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((w) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0051  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0040 -> B:5:0x0043). Please report as a decompilation issue!!! */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j3.w.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
