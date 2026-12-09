package o;

import java.util.Map;
import p.AbstractC1244d;
import p.L0;

/* renamed from: o.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1194h extends C3.m implements B3.e {

    /* renamed from: p, reason: collision with root package name */
    public static final C1194h f12926p = new C1194h(2, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final C1194h f12927q = new C1194h(2, 1);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f12928o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1194h(int i5, int i6) {
        super(i5);
        this.f12928o = i6;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f12928o) {
            case 0:
                long j5 = ((T0.j) obj).f7204a;
                long j6 = ((T0.j) obj2).f7204a;
                Map map = L0.f13250a;
                return AbstractC1244d.q(0.0f, 400.0f, new T0.j(q0.c.d(1, 1)), 1);
            default:
                EnumC1162A enumC1162A = (EnumC1162A) obj2;
                return Boolean.valueOf(((EnumC1162A) obj) == enumC1162A && enumC1162A == EnumC1162A.f12803p);
        }
    }
}
