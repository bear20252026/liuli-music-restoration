package N1;

import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: h, reason: collision with root package name */
    public static final I0.o f5963h = new I0.o(10);

    /* renamed from: i, reason: collision with root package name */
    public static final I0.o f5964i = new I0.o(11);

    /* renamed from: a, reason: collision with root package name */
    public final int f5965a;

    /* renamed from: e, reason: collision with root package name */
    public int f5969e;

    /* renamed from: f, reason: collision with root package name */
    public int f5970f;

    /* renamed from: g, reason: collision with root package name */
    public int f5971g;

    /* renamed from: c, reason: collision with root package name */
    public final o[] f5967c = new o[5];

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f5966b = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public int f5968d = -1;

    public p(int i5) {
        this.f5965a = i5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(float f5, int i5) {
        o oVar;
        int i6 = this.f5968d;
        ArrayList arrayList = this.f5966b;
        if (i6 != 1) {
            Collections.sort(arrayList, f5963h);
            this.f5968d = 1;
        }
        int i7 = this.f5971g;
        o[] oVarArr = this.f5967c;
        if (i7 > 0) {
            int i8 = i7 - 1;
            this.f5971g = i8;
            oVar = oVarArr[i8];
        } else {
            oVar = new Object();
        }
        int i9 = this.f5969e;
        this.f5969e = i9 + 1;
        oVar.f5960a = i9;
        oVar.f5961b = i5;
        oVar.f5962c = f5;
        arrayList.add(oVar);
        this.f5970f += i5;
        while (true) {
            int i10 = this.f5970f;
            int i11 = this.f5965a;
            if (i10 <= i11) {
                return;
            }
            int i12 = i10 - i11;
            o oVar2 = (o) arrayList.get(0);
            int i13 = oVar2.f5961b;
            if (i13 <= i12) {
                this.f5970f -= i13;
                arrayList.remove(0);
                int i14 = this.f5971g;
                if (i14 < 5) {
                    this.f5971g = i14 + 1;
                    oVarArr[i14] = oVar2;
                }
            } else {
                oVar2.f5961b = i13 - i12;
                this.f5970f -= i12;
            }
        }
    }

    public final float b() {
        int i5 = this.f5968d;
        ArrayList arrayList = this.f5966b;
        if (i5 != 0) {
            Collections.sort(arrayList, f5964i);
            this.f5968d = 0;
        }
        float f5 = 0.5f * this.f5970f;
        int i6 = 0;
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            o oVar = (o) arrayList.get(i7);
            i6 += oVar.f5961b;
            if (i6 >= f5) {
                return oVar.f5962c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((o) arrayList.get(arrayList.size() - 1)).f5962c;
    }
}
