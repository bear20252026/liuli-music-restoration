package C;

import H0.C0205f;
import K.C0240f1;
import K.EnumC0243g1;
import N0.C0390a;
import p3.AbstractC1307o;

/* loaded from: classes.dex */
public final class F extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f704o = 1;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f705p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f706q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f707r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f708s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(boolean z4, T0.b bVar, B3.c cVar, boolean z5) {
        super(1);
        this.f705p = z4;
        this.f707r = bVar;
        this.f708s = cVar;
        this.f706q = z5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // B3.c
    public final Object invoke(Object obj) {
        Object obj2 = this.f708s;
        Object obj3 = this.f707r;
        switch (this.f704o) {
            case 0:
                C0205f c0205f = (C0205f) obj;
                if (this.f705p || !this.f706q) {
                    return Boolean.FALSE;
                }
                C0081j0 c0081j0 = (C0081j0) obj3;
                N0.D d5 = c0081j0.f919e;
                C0107z c0107z = c0081j0.f934t;
                o3.z zVar = null;
                if (d5 != null) {
                    N0.y n5 = c0081j0.f918d.n(AbstractC1307o.W(new Object(), new C0390a(c0205f, 1)));
                    d5.a(null, n5);
                    c0107z.invoke(n5);
                    zVar = o3.z.f13166a;
                }
                if (zVar == null) {
                    N0.y yVar = (N0.y) obj2;
                    String str = yVar.f5906a.f2873a;
                    int i5 = H0.I.f2847c;
                    long j5 = yVar.f5907b;
                    int i6 = (int) (j5 >> 32);
                    int i7 = (int) (j5 & 4294967295L);
                    C3.l.f(str, "<this>");
                    C3.l.f(c0205f, "replacement");
                    if (i7 < i6) {
                        throw new IndexOutOfBoundsException("End index (" + i7 + ") is less than start index (" + i6 + ").");
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append((CharSequence) str, 0, i6);
                    sb.append((CharSequence) c0205f);
                    sb.append((CharSequence) str, i7, str.length());
                    String obj4 = sb.toString();
                    int length = c0205f.f2873a.length() + i6;
                    c0107z.invoke(new N0.y(obj4, J2.a.w(length, length), 4));
                }
                return Boolean.TRUE;
            default:
                return new C0240f1(this.f705p, (T0.b) obj3, (EnumC0243g1) obj, (B3.c) obj2, this.f706q);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(boolean z4, boolean z5, C0081j0 c0081j0, F0.i iVar, N0.y yVar) {
        super(1);
        this.f705p = z4;
        this.f706q = z5;
        this.f707r = c0081j0;
        this.f708s = yVar;
    }
}
