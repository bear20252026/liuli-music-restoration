package W1;

import K1.i0;
import Q1.AbstractC0430b;
import Q1.C0429a;
import Q1.I;
import Q1.K;
import java.util.Collections;
import u1.C1529p;
import u1.C1530q;
import u1.M;
import x1.r;

/* loaded from: classes.dex */
public final class a extends d {

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f7631e = {5512, 11025, 22050, 44100};

    /* renamed from: b, reason: collision with root package name */
    public boolean f7632b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f7633c;

    /* renamed from: d, reason: collision with root package name */
    public int f7634d;

    public final boolean b1(r rVar) {
        if (this.f7632b) {
            rVar.H(1);
        } else {
            int u4 = rVar.u();
            int i5 = (u4 >> 4) & 15;
            this.f7634d = i5;
            I i6 = (I) this.f7654a;
            if (i5 == 2) {
                int i7 = f7631e[(u4 >> 2) & 3];
                C1529p c1529p = new C1529p();
                c1529p.f15406m = M.i("audio/mpeg");
                c1529p.f15386A = 1;
                c1529p.f15387B = i7;
                i6.d(c1529p.a());
                this.f7633c = true;
            } else if (i5 == 7 || i5 == 8) {
                String str = i5 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw";
                C1529p c1529p2 = new C1529p();
                c1529p2.f15406m = M.i(str);
                c1529p2.f15386A = 1;
                c1529p2.f15387B = 8000;
                i6.d(c1529p2.a());
                this.f7633c = true;
            } else if (i5 != 10) {
                throw new i0("Audio format not supported: " + this.f7634d);
            }
            this.f7632b = true;
        }
        return true;
    }

    public final boolean c1(long j5, r rVar) {
        int i5 = this.f7634d;
        I i6 = (I) this.f7654a;
        if (i5 == 2) {
            int a5 = rVar.a();
            i6.c(rVar, a5, 0);
            ((I) this.f7654a).b(j5, 1, a5, 0, null);
            return true;
        }
        int u4 = rVar.u();
        if (u4 != 0 || this.f7633c) {
            if (this.f7634d == 10 && u4 != 1) {
                return false;
            }
            int a6 = rVar.a();
            i6.c(rVar, a6, 0);
            ((I) this.f7654a).b(j5, 1, a6, 0, null);
            return true;
        }
        int a7 = rVar.a();
        byte[] bArr = new byte[a7];
        rVar.e(bArr, 0, a7);
        C0429a n5 = AbstractC0430b.n(new K(bArr, a7), false);
        C1529p c1529p = new C1529p();
        c1529p.f15406m = M.i("audio/mp4a-latm");
        c1529p.f15402i = n5.f6547a;
        c1529p.f15386A = n5.f6549c;
        c1529p.f15387B = n5.f6548b;
        c1529p.f15409p = Collections.singletonList(bArr);
        i6.d(new C1530q(c1529p));
        this.f7633c = true;
        return false;
    }
}
