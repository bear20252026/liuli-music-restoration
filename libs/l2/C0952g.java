package l2;

import Q1.AbstractC0430b;
import c3.AbstractC0582K;
import j3.C0853D;
import java.util.ArrayList;
import java.util.Arrays;
import u1.C1529p;
import u1.C1530q;
import u1.L;
import u1.M;
import x1.r;

/* renamed from: l2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0952g extends AbstractC0953h {

    /* renamed from: o, reason: collision with root package name */
    public static final byte[] f11051o = {79, 112, 117, 115, 72, 101, 97, 100};

    /* renamed from: p, reason: collision with root package name */
    public static final byte[] f11052p = {79, 112, 117, 115, 84, 97, 103, 115};

    /* renamed from: n, reason: collision with root package name */
    public boolean f11053n;

    public static boolean e(r rVar, byte[] bArr) {
        if (rVar.a() < bArr.length) {
            return false;
        }
        int i5 = rVar.f16707b;
        byte[] bArr2 = new byte[bArr.length];
        rVar.e(bArr2, 0, bArr.length);
        rVar.G(i5);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // l2.AbstractC0953h
    public final long b(r rVar) {
        byte[] bArr = rVar.f16706a;
        return (this.f11062i * AbstractC0430b.j(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0)) / 1000000;
    }

    @Override // l2.AbstractC0953h
    public final boolean c(r rVar, long j5, C0853D c0853d) {
        if (e(rVar, f11051o)) {
            byte[] copyOf = Arrays.copyOf(rVar.f16706a, rVar.f16708c);
            int i5 = copyOf[9] & 255;
            ArrayList a5 = AbstractC0430b.a(copyOf);
            if (((C1530q) c0853d.f10393n) != null) {
                return true;
            }
            C1529p c1529p = new C1529p();
            c1529p.f15406m = M.i("audio/opus");
            c1529p.f15386A = i5;
            c1529p.f15387B = 48000;
            c1529p.f15409p = a5;
            c0853d.f10393n = new C1530q(c1529p);
            return true;
        }
        if (!e(rVar, f11052p)) {
            x1.c.j((C1530q) c0853d.f10393n);
            return false;
        }
        x1.c.j((C1530q) c0853d.f10393n);
        if (this.f11053n) {
            return true;
        }
        this.f11053n = true;
        rVar.H(8);
        L p4 = AbstractC0430b.p(AbstractC0582K.l((String[]) AbstractC0430b.s(rVar, false, false).f311n));
        if (p4 == null) {
            return true;
        }
        C1529p a6 = ((C1530q) c0853d.f10393n).a();
        a6.f15403j = p4.d(((C1530q) c0853d.f10393n).f15475k);
        c0853d.f10393n = new C1530q(a6);
        return true;
    }

    @Override // l2.AbstractC0953h
    public final void d(boolean z4) {
        super.d(z4);
        if (z4) {
            this.f11053n = false;
        }
    }
}
