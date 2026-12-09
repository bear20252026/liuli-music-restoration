package Q1;

import G.C0188q;
import b3.AbstractC0545d;
import e2.C0682h;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;
import n2.C1146a;
import u1.L;
import v2.AbstractC1589h;
import v2.C1588g;
import w1.C1657a;
import w1.C1658b;

/* loaded from: classes.dex */
public final class y implements n2.m {

    /* renamed from: n, reason: collision with root package name */
    public final x1.r f6667n;

    public y(int i5) {
        switch (i5) {
            case 1:
                this.f6667n = new x1.r();
                return;
            default:
                this.f6667n = new x1.r(10);
                return;
        }
    }

    public L b(C0439k c0439k, C0188q c0188q) {
        x1.r rVar = this.f6667n;
        L l5 = null;
        int i5 = 0;
        while (true) {
            try {
                c0439k.i(rVar.f16706a, 0, 10, false);
                rVar.G(0);
                if (rVar.x() != 4801587) {
                    break;
                }
                rVar.H(3);
                int t4 = rVar.t();
                int i6 = t4 + 10;
                if (l5 == null) {
                    byte[] bArr = new byte[i6];
                    System.arraycopy(rVar.f16706a, 0, bArr, 0, 10);
                    c0439k.i(bArr, 10, t4, false);
                    l5 = new C0682h(c0188q).o0(bArr, i6);
                } else {
                    c0439k.k(t4, false);
                }
                i5 += i6;
            } catch (EOFException unused) {
            }
        }
        c0439k.f6624s = 0;
        c0439k.k(i5, false);
        return l5;
    }

    @Override // n2.m
    public void k(byte[] bArr, int i5, int i6, n2.l lVar, x1.e eVar) {
        C1658b a5;
        x1.r rVar = this.f6667n;
        rVar.E(bArr, i5 + i6);
        rVar.G(i5);
        ArrayList arrayList = new ArrayList();
        while (rVar.a() > 0) {
            x1.c.c("Incomplete Mp4Webvtt Top Level box header found.", rVar.a() >= 8);
            int g5 = rVar.g();
            if (rVar.g() == 1987343459) {
                int i7 = g5 - 8;
                CharSequence charSequence = null;
                C1657a c1657a = null;
                while (i7 > 0) {
                    x1.c.c("Incomplete vtt cue box header found.", i7 >= 8);
                    int g6 = rVar.g();
                    int g7 = rVar.g();
                    int i8 = g6 - 8;
                    byte[] bArr2 = rVar.f16706a;
                    int i9 = rVar.f16707b;
                    int i10 = x1.y.f16720a;
                    String str = new String(bArr2, i9, i8, AbstractC0545d.f8670c);
                    rVar.H(i8);
                    i7 = (i7 - 8) - i8;
                    if (g7 == 1937011815) {
                        C1588g c1588g = new C1588g();
                        AbstractC1589h.e(str, c1588g);
                        c1657a = c1588g.a();
                    } else if (g7 == 1885436268) {
                        charSequence = AbstractC1589h.f(null, Collections.emptyList(), str.trim());
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (c1657a != null) {
                    c1657a.f16107a = charSequence;
                    a5 = c1657a.a();
                } else {
                    Pattern pattern = AbstractC1589h.f15821a;
                    C1588g c1588g2 = new C1588g();
                    c1588g2.f15812c = charSequence;
                    a5 = c1588g2.a().a();
                }
                arrayList.add(a5);
            } else {
                rVar.H(g5 - 8);
            }
        }
        eVar.b(new C1146a(arrayList, -9223372036854775807L, -9223372036854775807L));
    }

    @Override // n2.m
    public int m() {
        return 2;
    }
}
