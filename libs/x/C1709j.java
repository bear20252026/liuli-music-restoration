package x;

import s.InterfaceC1426g0;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: x.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1709j extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public C3.s f16608n;

    /* renamed from: o, reason: collision with root package name */
    public C3.w f16609o;

    /* renamed from: p, reason: collision with root package name */
    public C3.u f16610p;

    /* renamed from: q, reason: collision with root package name */
    public float f16611q;

    /* renamed from: r, reason: collision with root package name */
    public float f16612r;

    /* renamed from: s, reason: collision with root package name */
    public float f16613s;

    /* renamed from: t, reason: collision with root package name */
    public int f16614t;

    /* renamed from: u, reason: collision with root package name */
    public int f16615u;

    /* renamed from: v, reason: collision with root package name */
    public /* synthetic */ Object f16616v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ int f16617w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ T0.b f16618x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1711l f16619y;

    /* renamed from: z, reason: collision with root package name */
    public final /* synthetic */ int f16620z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1709j(int i5, T0.b bVar, InterfaceC1711l interfaceC1711l, int i6, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f16617w = i5;
        this.f16618x = bVar;
        this.f16619y = interfaceC1711l;
        this.f16620z = i6;
    }

    public static final boolean j(boolean z4, InterfaceC1711l interfaceC1711l, int i5, int i6) {
        if (z4) {
            if (interfaceC1711l.m() <= i5 && (interfaceC1711l.m() != i5 || interfaceC1711l.h() <= i6)) {
                return false;
            }
        } else if (interfaceC1711l.m() >= i5 && (interfaceC1711l.m() != i5 || interfaceC1711l.h() >= i6)) {
            return false;
        }
        return true;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1709j c1709j = new C1709j(this.f16617w, this.f16618x, this.f16619y, this.f16620z, interfaceC1488d);
        c1709j.f16616v = obj;
        return c1709j;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1709j) create((InterfaceC1426g0) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:96)
        */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0175 -> B:16:0x017c). Please report as a decompilation issue!!! */
    @Override // u3.AbstractC1540a
    public final java.lang.Object invokeSuspend(java.lang.Object r36) {
        /*
            Method dump skipped, instructions count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x.C1709j.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
