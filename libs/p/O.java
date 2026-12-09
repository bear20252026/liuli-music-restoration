package p;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class O extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public V3.a f13255n;

    /* renamed from: o, reason: collision with root package name */
    public Object f13256o;

    /* renamed from: p, reason: collision with root package name */
    public P f13257p;

    /* renamed from: q, reason: collision with root package name */
    public int f13258q;

    /* renamed from: r, reason: collision with root package name */
    public /* synthetic */ Object f13259r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f13260s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ P f13261t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ B3.c f13262u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(int i5, P p4, B3.c cVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f13260s = i5;
        this.f13261t = p4;
        this.f13262u = cVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        O o5 = new O(this.f13260s, this.f13261t, this.f13262u, interfaceC1488d);
        o5.f13259r = obj;
        return o5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((O) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0077, code lost:
    
        throw null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v6, types: [V3.a] */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p.O.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
