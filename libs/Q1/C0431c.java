package Q1;

import java.util.ArrayList;
import java.util.List;
import u1.N;

/* renamed from: Q1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0431c {

    /* renamed from: a, reason: collision with root package name */
    public final List f6575a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6576b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6577c;

    /* renamed from: d, reason: collision with root package name */
    public final int f6578d;

    /* renamed from: e, reason: collision with root package name */
    public final int f6579e;

    /* renamed from: f, reason: collision with root package name */
    public final int f6580f;

    /* renamed from: g, reason: collision with root package name */
    public final int f6581g;

    /* renamed from: h, reason: collision with root package name */
    public final int f6582h;

    /* renamed from: i, reason: collision with root package name */
    public final int f6583i;

    /* renamed from: j, reason: collision with root package name */
    public final int f6584j;

    /* renamed from: k, reason: collision with root package name */
    public final float f6585k;

    /* renamed from: l, reason: collision with root package name */
    public final String f6586l;

    public C0431c(ArrayList arrayList, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, float f5, String str) {
        this.f6575a = arrayList;
        this.f6576b = i5;
        this.f6577c = i6;
        this.f6578d = i7;
        this.f6579e = i8;
        this.f6580f = i9;
        this.f6581g = i10;
        this.f6582h = i11;
        this.f6583i = i12;
        this.f6584j = i13;
        this.f6585k = f5;
        this.f6586l = str;
    }

    public static C0431c a(x1.r rVar) {
        byte[] bArr;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        float f5;
        String str;
        int i12;
        try {
            rVar.H(4);
            int u4 = (rVar.u() & 3) + 1;
            if (u4 == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int u5 = rVar.u() & 31;
            int i13 = 0;
            while (true) {
                bArr = x1.c.f16664a;
                if (i13 >= u5) {
                    break;
                }
                int A4 = rVar.A();
                int i14 = rVar.f16707b;
                rVar.H(A4);
                byte[] bArr2 = rVar.f16706a;
                byte[] bArr3 = new byte[A4 + 4];
                System.arraycopy(bArr, 0, bArr3, 0, 4);
                System.arraycopy(bArr2, i14, bArr3, 4, A4);
                arrayList.add(bArr3);
                i13++;
            }
            int u6 = rVar.u();
            for (int i15 = 0; i15 < u6; i15++) {
                int A5 = rVar.A();
                int i16 = rVar.f16707b;
                rVar.H(A5);
                byte[] bArr4 = rVar.f16706a;
                byte[] bArr5 = new byte[A5 + 4];
                System.arraycopy(bArr, 0, bArr5, 0, 4);
                System.arraycopy(bArr4, i16, bArr5, 4, A5);
                arrayList.add(bArr5);
            }
            if (u5 > 0) {
                y1.f d5 = y1.g.d((byte[]) arrayList.get(0), u4, ((byte[]) arrayList.get(0)).length);
                int i17 = d5.f17247e;
                int i18 = d5.f17248f;
                int i19 = d5.f17250h + 8;
                int i20 = d5.f17251i + 8;
                int i21 = d5.f17258p;
                int i22 = d5.f17259q;
                int i23 = d5.f17260r;
                int i24 = d5.f17261s;
                float f6 = d5.f17249g;
                str = String.format("avc1.%02X%02X%02X", Integer.valueOf(d5.f17243a), Integer.valueOf(d5.f17244b), Integer.valueOf(d5.f17245c));
                i10 = i22;
                i11 = i23;
                i12 = i24;
                f5 = f6;
                i6 = i18;
                i7 = i19;
                i8 = i20;
                i9 = i21;
                i5 = i17;
            } else {
                i5 = -1;
                i6 = -1;
                i7 = -1;
                i8 = -1;
                i9 = -1;
                i10 = -1;
                i11 = -1;
                f5 = 1.0f;
                str = null;
                i12 = 16;
            }
            return new C0431c(arrayList, u4, i5, i6, i7, i8, i9, i10, i11, i12, f5, str);
        } catch (ArrayIndexOutOfBoundsException e5) {
            throw N.a(e5, "Error parsing AVC config");
        }
    }
}
