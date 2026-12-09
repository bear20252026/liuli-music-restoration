package Q1;

import java.util.Collections;
import java.util.List;
import u1.N;
import y1.C1776d;

/* loaded from: classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final List f6657a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6658b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6659c;

    /* renamed from: d, reason: collision with root package name */
    public final int f6660d;

    /* renamed from: e, reason: collision with root package name */
    public final int f6661e;

    /* renamed from: f, reason: collision with root package name */
    public final int f6662f;

    /* renamed from: g, reason: collision with root package name */
    public final int f6663g;

    /* renamed from: h, reason: collision with root package name */
    public final float f6664h;

    /* renamed from: i, reason: collision with root package name */
    public final int f6665i;

    /* renamed from: j, reason: collision with root package name */
    public final String f6666j;

    public x(List list, int i5, int i6, int i7, int i8, int i9, int i10, float f5, int i11, String str) {
        this.f6657a = list;
        this.f6658b = i5;
        this.f6659c = i6;
        this.f6660d = i7;
        this.f6661e = i8;
        this.f6662f = i9;
        this.f6663g = i10;
        this.f6664h = f5;
        this.f6665i = i11;
        this.f6666j = str;
    }

    public static x a(x1.r rVar) {
        int i5;
        int i6;
        try {
            rVar.H(21);
            int u4 = rVar.u() & 3;
            int u5 = rVar.u();
            int i7 = rVar.f16707b;
            int i8 = 0;
            int i9 = 0;
            for (int i10 = 0; i10 < u5; i10++) {
                rVar.H(1);
                int A4 = rVar.A();
                for (int i11 = 0; i11 < A4; i11++) {
                    int A5 = rVar.A();
                    i9 += A5 + 4;
                    rVar.H(A5);
                }
            }
            rVar.G(i7);
            byte[] bArr = new byte[i9];
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            float f5 = 1.0f;
            String str = null;
            int i18 = 0;
            int i19 = 0;
            while (i18 < u5) {
                int u6 = rVar.u() & 63;
                int A6 = rVar.A();
                int i20 = i8;
                while (i20 < A6) {
                    int A7 = rVar.A();
                    int i21 = u5;
                    System.arraycopy(y1.g.f17262a, i8, bArr, i19, 4);
                    int i22 = i19 + 4;
                    System.arraycopy(rVar.f16706a, rVar.f16707b, bArr, i22, A7);
                    if (u6 == 33 && i20 == 0) {
                        C1776d c5 = y1.g.c(bArr, i22, i22 + A7);
                        int i23 = c5.f17230e + 8;
                        i13 = c5.f17231f + 8;
                        i14 = c5.f17238m;
                        int i24 = c5.f17239n;
                        int i25 = c5.f17240o;
                        float f6 = c5.f17236k;
                        int i26 = c5.f17237l;
                        i5 = u6;
                        i6 = A6;
                        i12 = i23;
                        str = x1.c.b(c5.f17226a, c5.f17227b, c5.f17228c, c5.f17229d, c5.f17232g, c5.f17233h);
                        i16 = i25;
                        i15 = i24;
                        i17 = i26;
                        f5 = f6;
                    } else {
                        i5 = u6;
                        i6 = A6;
                    }
                    i19 = i22 + A7;
                    rVar.H(A7);
                    i20++;
                    u5 = i21;
                    u6 = i5;
                    A6 = i6;
                    i8 = 0;
                }
                i18++;
                i8 = 0;
            }
            return new x(i9 == 0 ? Collections.emptyList() : Collections.singletonList(bArr), u4 + 1, i12, i13, i14, i15, i16, f5, i17, str);
        } catch (ArrayIndexOutOfBoundsException e5) {
            throw N.a(e5, "Error parsing HEVC config");
        }
    }
}
