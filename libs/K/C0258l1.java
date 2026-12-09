package K;

import f0.C0699c;
import i0.C0814g;
import i0.InterfaceC0811d;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: K.l1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0258l1 extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f4040o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f4041p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f4042q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0258l1(int i5, Object obj, boolean z4) {
        super(2);
        this.f4040o = i5;
        this.f4042q = obj;
        this.f4041p = z4;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        o3.j jVar;
        Object obj4;
        boolean z4 = this.f4041p;
        Object obj5 = this.f4042q;
        switch (this.f4040o) {
            case 0:
                InterfaceC0811d interfaceC0811d = (InterfaceC0811d) obj;
                long j5 = ((C0699c) obj2).f9515a;
                C0267o1 c0267o1 = C0267o1.f4082a;
                interfaceC0811d.R(((C0246h1) obj5).a(z4, true), interfaceC0811d.B(C0267o1.f4083b) / 2.0f, (r19 & 4) != 0 ? interfaceC0811d.Y() : j5, 1.0f, (r19 & 16) != 0 ? C0814g.f9978a : null, null, 3);
                return o3.z.f13166a;
            case 1:
                CharSequence charSequence = (CharSequence) obj;
                int intValue = ((Number) obj2).intValue();
                C3.l.f(charSequence, "$this$$receiver");
                int t02 = K3.o.t0(charSequence, (char[]) obj5, intValue, z4);
                if (t02 < 0) {
                    return null;
                }
                return new o3.j(Integer.valueOf(t02), 1);
            default:
                CharSequence charSequence2 = (CharSequence) obj;
                int intValue2 = ((Number) obj2).intValue();
                C3.l.f(charSequence2, "$this$$receiver");
                List list = (List) obj5;
                boolean z5 = this.f4041p;
                if (z5 || list.size() != 1) {
                    if (intValue2 < 0) {
                        intValue2 = 0;
                    }
                    H3.b bVar = new H3.b(intValue2, charSequence2.length(), 1);
                    boolean z6 = charSequence2 instanceof String;
                    int i5 = bVar.f3026p;
                    int i6 = bVar.f3025o;
                    if (z6) {
                        if ((i5 > 0 && intValue2 <= i6) || (i5 < 0 && i6 <= intValue2)) {
                            while (true) {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        obj4 = it.next();
                                        String str = (String) obj4;
                                        if (K3.v.b0(str, 0, (String) charSequence2, intValue2, str.length(), z5)) {
                                        }
                                    } else {
                                        obj4 = null;
                                    }
                                }
                                String str2 = (String) obj4;
                                if (str2 != null) {
                                    jVar = new o3.j(Integer.valueOf(intValue2), str2);
                                } else if (intValue2 != i6) {
                                    intValue2 += i5;
                                }
                            }
                        }
                        jVar = null;
                    } else {
                        if ((i5 > 0 && intValue2 <= i6) || (i5 < 0 && i6 <= intValue2)) {
                            while (true) {
                                Iterator it2 = list.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        obj3 = it2.next();
                                        String str3 = (String) obj3;
                                        if (K3.o.A0(str3, 0, charSequence2, intValue2, str3.length(), z5)) {
                                        }
                                    } else {
                                        obj3 = null;
                                    }
                                }
                                String str4 = (String) obj3;
                                if (str4 != null) {
                                    jVar = new o3.j(Integer.valueOf(intValue2), str4);
                                } else if (intValue2 != i6) {
                                    intValue2 += i5;
                                }
                            }
                        }
                        jVar = null;
                    }
                } else {
                    int size = list.size();
                    if (size == 0) {
                        throw new NoSuchElementException("List is empty.");
                    }
                    if (size != 1) {
                        throw new IllegalArgumentException("List has more than one element.");
                    }
                    String str5 = (String) list.get(0);
                    int s02 = K3.o.s0(charSequence2, str5, intValue2, false, 4);
                    if (s02 >= 0) {
                        jVar = new o3.j(Integer.valueOf(s02), str5);
                    }
                    jVar = null;
                }
                if (jVar == null) {
                    return null;
                }
                return new o3.j(jVar.f13145n, Integer.valueOf(((String) jVar.f13146o).length()));
        }
    }
}
