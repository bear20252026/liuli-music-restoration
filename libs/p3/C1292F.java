package p3;

import java.util.Iterator;
import s3.InterfaceC1488d;
import u3.AbstractC1547h;

/* renamed from: p3.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1292F extends AbstractC1547h implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public Object f13622o;

    /* renamed from: p, reason: collision with root package name */
    public Iterator f13623p;

    /* renamed from: q, reason: collision with root package name */
    public int f13624q;

    /* renamed from: r, reason: collision with root package name */
    public int f13625r;

    /* renamed from: s, reason: collision with root package name */
    public /* synthetic */ Object f13626s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f13627t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f13628u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Iterator f13629v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ boolean f13630w = false;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ boolean f13631x = true;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1292F(int i5, int i6, Iterator it, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f13627t = i5;
        this.f13628u = i6;
        this.f13629v = it;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1292F c1292f = new C1292F(this.f13627t, this.f13628u, this.f13629v, interfaceC1488d);
        c1292f.f13626s = obj;
        return c1292f;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1292F) create((J3.l) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x008d  */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p3.C1292F.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
