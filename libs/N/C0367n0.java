package N;

import G.C0182k;
import b3.AbstractC0545d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import n2.InterfaceC1149d;
import p3.AbstractC1306n;
import u1.C1529p;
import u1.C1530q;

/* renamed from: N.n0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0367n0 implements InterfaceC1149d {

    /* renamed from: n, reason: collision with root package name */
    public final List f5653n;

    public /* synthetic */ C0367n0(List list) {
        this.f5653n = list;
    }

    public void a(int i5) {
        List list = this.f5653n;
        if ((!list.isEmpty()) && (((Number) list.get(0)).intValue() == i5 || ((Number) list.get(list.size() - 1)).intValue() == i5)) {
            return;
        }
        int size = list.size();
        list.add(Integer.valueOf(i5));
        while (size > 0) {
            int i6 = ((size + 1) >>> 1) - 1;
            int intValue = ((Number) list.get(i6)).intValue();
            if (i5 <= intValue) {
                break;
            }
            list.set(size, Integer.valueOf(intValue));
            size = i6;
        }
        list.set(size, Integer.valueOf(i5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5 */
    public List b(C0182k c0182k) {
        String str;
        int i5;
        x1.r rVar = new x1.r((byte[]) c0182k.f2632q);
        ArrayList arrayList = this.f5653n;
        while (rVar.a() > 0) {
            int u4 = rVar.u();
            int u5 = rVar.f16707b + rVar.u();
            if (u4 == 134) {
                arrayList = new ArrayList();
                int u6 = rVar.u() & 31;
                for (int i6 = 0; i6 < u6; i6++) {
                    String s5 = rVar.s(3, AbstractC0545d.f8670c);
                    int u7 = rVar.u();
                    boolean z4 = (u7 & 128) != 0;
                    if (z4) {
                        i5 = u7 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i5 = 1;
                    }
                    byte u8 = (byte) rVar.u();
                    rVar.H(1);
                    List singletonList = z4 ? Collections.singletonList((u8 & 64) != 0 ? new byte[]{1} : new byte[]{0}) : null;
                    C1529p c1529p = new C1529p();
                    c1529p.f15406m = u1.M.i(str);
                    c1529p.f15397d = s5;
                    c1529p.f15391F = i5;
                    c1529p.f15409p = singletonList;
                    arrayList.add(new C1530q(c1529p));
                }
            }
            rVar.G(u5);
            arrayList = arrayList;
        }
        return arrayList;
    }

    public int c() {
        int intValue;
        List list = this.f5653n;
        if (!(list.size() > 0)) {
            C0346d.y("Set is empty");
            throw null;
        }
        int intValue2 = ((Number) list.get(0)).intValue();
        while ((!list.isEmpty()) && ((Number) list.get(0)).intValue() == intValue2) {
            list.set(0, AbstractC1306n.t0(list));
            list.remove(list.size() - 1);
            int size = list.size();
            int size2 = list.size() >>> 1;
            int i5 = 0;
            while (i5 < size2) {
                int intValue3 = ((Number) list.get(i5)).intValue();
                int i6 = (i5 + 1) * 2;
                int i7 = i6 - 1;
                int intValue4 = ((Number) list.get(i7)).intValue();
                if (i6 >= size || (intValue = ((Number) list.get(i6)).intValue()) <= intValue4) {
                    if (intValue4 > intValue3) {
                        list.set(i5, Integer.valueOf(intValue4));
                        list.set(i7, Integer.valueOf(intValue3));
                        i5 = i7;
                    }
                } else if (intValue > intValue3) {
                    list.set(i5, Integer.valueOf(intValue));
                    list.set(i6, Integer.valueOf(intValue3));
                    i5 = i6;
                }
            }
        }
        return intValue2;
    }

    @Override // n2.InterfaceC1149d
    public int h(long j5) {
        return j5 < 0 ? 0 : -1;
    }

    @Override // n2.InterfaceC1149d
    public long m(int i5) {
        x1.c.d(i5 == 0);
        return 0L;
    }

    @Override // n2.InterfaceC1149d
    public List t(long j5) {
        return j5 >= 0 ? this.f5653n : Collections.emptyList();
    }

    @Override // n2.InterfaceC1149d
    public int w() {
        return 1;
    }

    public C0367n0() {
        this.f5653n = new ArrayList();
    }
}
