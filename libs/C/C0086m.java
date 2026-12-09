package C;

import K.O1;
import N.C0346d;
import N.C0372q;
import N.C0373q0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import r.C1368b;
import r.C1375i;
import v.AbstractC1557c;
import x.InterfaceC1725z;
import z0.C1842s;

/* renamed from: C.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0086m extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f958o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f959p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f960q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f961r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0086m(int i5, Object obj, InterfaceC1725z interfaceC1725z) {
        super(2);
        this.f958o = 10;
        this.f960q = interfaceC1725z;
        this.f959p = i5;
        this.f961r = obj;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f958o) {
            case 0:
                ((Number) obj2).intValue();
                int c02 = C0346d.c0(this.f959p | 1);
                V.a aVar = (V.a) ((B3.e) this.f961r);
                AbstractC0073f0.b((G.P) this.f960q, aVar, (C0372q) obj, c02);
                return o3.z.f13166a;
            case 1:
                ((Number) obj2).intValue();
                int c03 = C0346d.c0(this.f959p | 1);
                q0.c.f((X.s) ((List) this.f960q), (List) ((Collection) this.f961r), (C0372q) obj, c03);
                return o3.z.f13166a;
            case 2:
                ((Number) obj2).intValue();
                int c04 = C0346d.c0(this.f959p | 1);
                V.a aVar2 = (V.a) ((B3.e) this.f961r);
                E3.a.G((W.c) this.f960q, aVar2, (C0372q) obj, c04);
                return o3.z.f13166a;
            case 3:
                ((Number) obj2).intValue();
                int c05 = C0346d.c0(this.f959p | 1);
                V.a aVar3 = (V.a) ((B3.e) this.f961r);
                O1.a((H0.J) this.f960q, aVar3, (C0372q) obj, c05);
                return o3.z.f13166a;
            case 4:
                ((Number) obj2).intValue();
                C0373q0[] c0373q0Arr = (C0373q0[]) this.f960q;
                C0373q0[] c0373q0Arr2 = (C0373q0[]) Arrays.copyOf(c0373q0Arr, c0373q0Arr.length);
                int c06 = C0346d.c0(this.f959p | 1);
                C0346d.b(c0373q0Arr2, (B3.e) this.f961r, (C0372q) obj, c06);
                return o3.z.f13166a;
            case AbstractC1557c.f15657f /* 5 */:
                ((Number) obj2).intValue();
                int c07 = C0346d.c0(this.f959p | 1);
                C0346d.a((C0373q0) this.f960q, (B3.e) this.f961r, (C0372q) obj, c07);
                return o3.z.f13166a;
            case AbstractC1557c.f15655d /* 6 */:
                ((Number) obj2).intValue();
                int c08 = C0346d.c0(this.f959p) | 1;
                ((V.a) this.f960q).b(this.f961r, (C0372q) obj, c08);
                return o3.z.f13166a;
            case 7:
                ((Number) obj2).intValue();
                int c09 = C0346d.c0(this.f959p | 1);
                ((p.v0) this.f960q).a(this.f961r, (C0372q) obj, c09);
                return o3.z.f13166a;
            case 8:
                ((Number) obj2).intValue();
                int c010 = C0346d.c0(this.f959p | 1);
                e3.f.a((Z.o) this.f960q, (B3.c) this.f961r, (C0372q) obj, c010);
                return o3.z.f13166a;
            case AbstractC1557c.f15654c /* 9 */:
                ((Number) obj2).intValue();
                int c011 = C0346d.c0(this.f959p | 1);
                ((C1375i) this.f960q).a((C1368b) this.f961r, (C0372q) obj, c011);
                return o3.z.f13166a;
            case AbstractC1557c.f15656e /* 10 */:
                C0372q c0372q = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
                    c0372q.S();
                } else {
                    ((InterfaceC1725z) this.f960q).e(this.f959p, this.f961r, c0372q, 0);
                }
                return o3.z.f13166a;
            default:
                ((Number) obj2).intValue();
                int c012 = C0346d.c0(this.f959p | 1);
                AndroidCompositionLocals_androidKt.a((C1842s) this.f960q, (B3.e) this.f961r, (C0372q) obj, c012);
                return o3.z.f13166a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0086m(Object obj, Object obj2, int i5, int i6) {
        super(2);
        this.f958o = i6;
        this.f960q = obj;
        this.f961r = obj2;
        this.f959p = i5;
    }
}
