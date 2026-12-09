package l2;

import E.v;
import K1.S;
import Q1.AbstractC0430b;
import Q1.u;
import j3.C0853D;
import java.util.Arrays;
import u1.C1530q;
import x1.r;

/* renamed from: l2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0948c extends AbstractC0953h {

    /* renamed from: n, reason: collision with root package name */
    public u f11039n;

    /* renamed from: o, reason: collision with root package name */
    public S f11040o;

    @Override // l2.AbstractC0953h
    public final long b(r rVar) {
        byte[] bArr = rVar.f16706a;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i5 = (bArr[2] & 255) >> 4;
        if (i5 == 6 || i5 == 7) {
            rVar.H(4);
            rVar.B();
        }
        int q5 = AbstractC0430b.q(i5, rVar);
        rVar.G(0);
        return q5;
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [K1.S, java.lang.Object] */
    @Override // l2.AbstractC0953h
    public final boolean c(r rVar, long j5, C0853D c0853d) {
        byte[] bArr = rVar.f16706a;
        u uVar = this.f11039n;
        if (uVar == null) {
            u uVar2 = new u(bArr, 17);
            this.f11039n = uVar2;
            c0853d.f10393n = uVar2.c(Arrays.copyOfRange(bArr, 9, rVar.f16708c), null);
            return true;
        }
        byte b5 = bArr[0];
        if ((b5 & Byte.MAX_VALUE) != 3) {
            if (b5 != -1) {
                return true;
            }
            S s5 = this.f11040o;
            if (s5 != null) {
                s5.f4439n = j5;
                c0853d.f10394o = s5;
            }
            ((C1530q) c0853d.f10393n).getClass();
            return false;
        }
        v r5 = AbstractC0430b.r(rVar);
        u uVar3 = new u(uVar.f6641a, uVar.f6642b, uVar.f6643c, uVar.f6644d, uVar.f6645e, uVar.f6647g, uVar.f6648h, uVar.f6650j, r5, uVar.f6652l);
        this.f11039n = uVar3;
        ?? obj = new Object();
        obj.f4441p = uVar3;
        obj.f4442q = r5;
        obj.f4439n = -1L;
        obj.f4440o = -1L;
        this.f11040o = obj;
        return true;
    }

    @Override // l2.AbstractC0953h
    public final void d(boolean z4) {
        super.d(z4);
        if (z4) {
            this.f11039n = null;
            this.f11040o = null;
        }
    }
}
