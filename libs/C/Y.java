package C;

import e0.AbstractC0661d;
import f0.C0700d;
import java.io.Serializable;
import s.EnumC1418c0;
import v.C1577x;
import w0.AbstractC1623Q;
import w0.AbstractC1624S;
import w0.InterfaceC1618L;
import w0.InterfaceC1636f;

/* loaded from: classes.dex */
public final class Y extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f831o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f832p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f833q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f834r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f835s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Y(int i5, int i6, Object obj, Object obj2, Object obj3) {
        super(1);
        this.f831o = i6;
        this.f832p = obj;
        this.f835s = obj2;
        this.f833q = obj3;
        this.f834r = i5;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f831o) {
            case 0:
                AbstractC1623Q abstractC1623Q = (AbstractC1623Q) obj;
                Z z4 = (Z) this.f835s;
                int i5 = z4.f837c;
                R0 r02 = (R0) z4.f839e.a();
                H0.G g5 = r02 != null ? r02.f800a : null;
                boolean z5 = ((InterfaceC1618L) this.f832p).getLayoutDirection() == T0.k.f7206o;
                AbstractC1624S abstractC1624S = (AbstractC1624S) this.f833q;
                C0700d h5 = AbstractC0073f0.h((InterfaceC1618L) this.f832p, i5, z4.f838d, g5, z5, abstractC1624S.f16034n);
                EnumC1418c0 enumC1418c0 = EnumC1418c0.f14419o;
                int i6 = abstractC1624S.f16034n;
                N0 n02 = z4.f836b;
                n02.b(enumC1418c0, h5, this.f834r, i6);
                AbstractC1623Q.f(abstractC1623Q, abstractC1624S, Math.round(-n02.f774a.j()), 0);
                return o3.z.f13166a;
            case 1:
                AbstractC1623Q abstractC1623Q2 = (AbstractC1623Q) obj;
                U0 u02 = (U0) this.f835s;
                int i7 = u02.f817c;
                R0 r03 = (R0) u02.f819e.a();
                H0.G g6 = r03 != null ? r03.f800a : null;
                AbstractC1624S abstractC1624S2 = (AbstractC1624S) this.f833q;
                C0700d h6 = AbstractC0073f0.h((InterfaceC1618L) this.f832p, i7, u02.f818d, g6, false, abstractC1624S2.f16034n);
                EnumC1418c0 enumC1418c02 = EnumC1418c0.f14418n;
                int i8 = abstractC1624S2.f16035o;
                N0 n03 = u02.f816b;
                n03.b(enumC1418c02, h6, this.f834r, i8);
                AbstractC1623Q.f(abstractC1623Q2, abstractC1624S2, 0, Math.round(-n03.f774a.j()));
                return o3.z.f13166a;
            case 2:
                if (obj == ((N.F) this.f832p)) {
                    throw new IllegalStateException("A derived state calculation cannot read itself".toString());
                }
                if (obj instanceof X.B) {
                    int i9 = ((V.b) this.f835s).f7324a - this.f834r;
                    m.u uVar = (m.u) this.f833q;
                    int c5 = uVar.c(obj);
                    uVar.f(Math.min(i9, c5 >= 0 ? uVar.f11618c[c5] : Integer.MAX_VALUE), obj);
                }
                return o3.z.f13166a;
            case 3:
                InterfaceC1636f interfaceC1636f = (InterfaceC1636f) obj;
                boolean I = AbstractC0661d.I((e0.s) this.f832p, (e0.s) this.f835s, this.f834r, (C0076h) ((B3.c) this.f833q));
                Boolean valueOf = Boolean.valueOf(I);
                if (I || !interfaceC1636f.a()) {
                    return valueOf;
                }
                return null;
            case 4:
                InterfaceC1636f interfaceC1636f2 = (InterfaceC1636f) obj;
                boolean H = AbstractC0661d.H(this.f834r, (C0076h) ((B3.c) this.f833q), (e0.s) this.f832p, (C0700d) this.f835s);
                Boolean valueOf2 = Boolean.valueOf(H);
                if (H || !interfaceC1636f2.a()) {
                    return valueOf2;
                }
                return null;
            default:
                AbstractC1623Q abstractC1623Q3 = (AbstractC1623Q) obj;
                AbstractC1624S[] abstractC1624SArr = (AbstractC1624S[]) this.f832p;
                int length = abstractC1624SArr.length;
                int i10 = 0;
                int i11 = 0;
                while (i10 < length) {
                    AbstractC1624S abstractC1624S3 = abstractC1624SArr[i10];
                    int i12 = i11 + 1;
                    C3.l.c(abstractC1624S3);
                    Object h7 = abstractC1624S3.h();
                    v.O o5 = h7 instanceof v.O ? (v.O) h7 : null;
                    v.Q q5 = (v.Q) this.f835s;
                    q5.getClass();
                    C1577x c1577x = o5 != null ? o5.f15606c : null;
                    int i13 = this.f834r;
                    AbstractC1623Q.d(abstractC1623Q3, abstractC1624S3, ((int[]) this.f833q)[i11], c1577x != null ? c1577x.a(i13 - abstractC1624S3.f16035o, T0.k.f7205n) : q5.f15609b.a(0, i13 - abstractC1624S3.f16035o));
                    i10++;
                    i11 = i12;
                }
                return o3.z.f13166a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Y(Object obj, Object obj2, int i5, Serializable serializable, int i6) {
        super(1);
        this.f831o = i6;
        this.f832p = obj;
        this.f835s = obj2;
        this.f834r = i5;
        this.f833q = serializable;
    }
}
