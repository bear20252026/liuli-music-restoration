package y0;

import java.util.Map;
import w0.AbstractC1624S;
import w0.C1613G;
import w0.C1634d;
import w0.C1646p;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import w0.InterfaceC1650t;

/* loaded from: classes.dex */
public abstract class M extends AbstractC1624S implements InterfaceC1618L, S {

    /* renamed from: s, reason: collision with root package name */
    public boolean f17059s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f17060t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f17061u;

    /* renamed from: v, reason: collision with root package name */
    public final C1613G f17062v = new C1613G(0, this);

    /* renamed from: w, reason: collision with root package name */
    public m.t f17063w;

    /* renamed from: x, reason: collision with root package name */
    public m.t f17064x;

    public static void J0(Y y2) {
        E e5;
        Y y4 = y2.f17111A;
        D d5 = y4 != null ? y4.f17128y : null;
        D d6 = y2.f17128y;
        if (!C3.l.a(d5, d6)) {
            d6.f16955J.f17054r.f17017G.g();
            return;
        }
        InterfaceC1748a q5 = d6.f16955J.f17054r.q();
        if (q5 == null || (e5 = ((J) q5).f17017G) == null) {
            return;
        }
        e5.g();
    }

    public abstract InterfaceC1650t D0();

    public abstract boolean E0();

    public abstract D F0();

    public abstract InterfaceC1617K G0();

    public abstract M H0();

    public abstract long I0();

    public abstract void K0();

    @Override // y0.S
    public final void U(boolean z4) {
        this.f17059s = z4;
    }

    public abstract int q0(C1646p c1646p);

    /* JADX WARN: Code restructure failed: missing block: B:100:0x02c6, code lost:
    
        r12 = r3[r11];
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x02c8, code lost:
    
        if (r12 == null) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x02ca, code lost:
    
        r13 = r12.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x02d0, code lost:
    
        r13 = r13 * (-862048943);
        r13 = r13 ^ (r13 << 16);
        r15 = r1.b(r13 >>> 7);
        r24 = r8;
        r7 = r13 & 127;
        r13 = r15 >> 3;
        r29 = (r15 & 7) << 3;
        r36 = r2;
        r39 = r3;
        r2 = (r0[r13] & (~(255 << r29))) | (r7 << r29);
        r0[r13] = r2;
        r0[(((r15 - 7) & r10) + (r10 & 7)) >> 3] = r2;
        r6[r15] = r12;
        r24[r15] = r4[r11];
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0310, code lost:
    
        r11 = r11 + 1;
        r8 = r24;
        r2 = r36;
        r3 = r39;
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x02cf, code lost:
    
        r13 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x030a, code lost:
    
        r36 = r2;
        r39 = r3;
        r24 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x011e, code lost:
    
        r49 = r0;
        r1 = r2;
        r37 = r3;
        r42 = r7;
        r14 = r10;
        r47 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0462, code lost:
    
        if (r9 == null) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0464, code lost:
    
        r10 = r9.f17063w;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0466, code lost:
    
        if (r10 == null) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x046c, code lost:
    
        if (r10.c(null) < 0) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x046f, code lost:
    
        r9 = r9.H0();
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0473, code lost:
    
        if (r9 != null) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f1, code lost:
    
        r36 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ff, code lost:
    
        if (((r5 & ((~r5) << 6)) & (-9187201950435737472L)) == 0) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0101, code lost:
    
        r4 = r2.b(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0107, code lost:
    
        if (r2.f11615f != 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x011c, code lost:
    
        if (((r2.f11610a[r4 >> 3] >> ((r4 & 7) << 3)) & 255) != 254) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x012a, code lost:
    
        r4 = r2.f11613d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x012e, code lost:
    
        if (r4 <= 8) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0140, code lost:
    
        if (java.lang.Long.compareUnsigned(r2.f11614e * 32, r4 * 25) > 0) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0142, code lost:
    
        r4 = r2.f11610a;
        r5 = r2.f11613d;
        r6 = r2.f11611b;
        r13 = r2.f11612c;
        m.AbstractC0990D.a(r4, r5);
        r37 = r3;
        r3 = -1;
        r15 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0151, code lost:
    
        if (r15 == r5) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0153, code lost:
    
        r24 = r15 >> 3;
        r29 = (r15 & 7) << 3;
        r39 = (r4[r24] >> r29) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0165, code lost:
    
        if (r39 != 128) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0173, code lost:
    
        if (r39 == 254) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0178, code lost:
    
        r36 = r6[r15];
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x017a, code lost:
    
        if (r36 == null) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x017c, code lost:
    
        r36 = r36.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0183, code lost:
    
        r36 = r36 * (-862048943);
        r14 = (r36 ^ (r36 << 16)) >>> 7;
        r40 = r2.b(r14);
        r14 = r14 & r5;
        r42 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01a6, code lost:
    
        if ((((r40 - r14) & r5) / 8) != (((r15 - r14) & r5) / 8)) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01d5, code lost:
    
        r49 = r0;
        r14 = r10;
        r47 = r11;
        r0 = r40 >> 3;
        r10 = r4[r0];
        r1 = (r40 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01ec, code lost:
    
        if (((r10 >> r1) & 255) != 128) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01ee, code lost:
    
        r41 = r2;
        r4[r0] = ((~(255 << r1)) & r10) | ((r36 & 127) << r1);
        r4[r24] = (r4[r24] & (~(255 << r29))) | (128 << r29);
        r6[r40] = r6[r15];
        r6[r15] = null;
        r13[r40] = r13[r15];
        r13[r15] = 0.0f;
        r51 = r8;
        r2 = r13;
        r3 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0254, code lost:
    
        r4[r4.length - 1] = (r4[0] & 72057594037927935L) | Long.MIN_VALUE;
        r15 = r15 + 1;
        r13 = r2;
        r10 = r14;
        r2 = r41;
        r7 = r42;
        r11 = r47;
        r0 = r49;
        r8 = r51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x021e, code lost:
    
        r41 = r2;
        r51 = r8;
        r2 = r13;
        r4[r0] = ((r36 & 127) << r1) | (r10 & (~(255 << r1)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0232, code lost:
    
        if (r3 != (-1)) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0234, code lost:
    
        r3 = m.AbstractC0990D.b(r4, r15 + 1, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x023a, code lost:
    
        r6[r3] = r6[r40];
        r6[r40] = r6[r15];
        r6[r15] = r6[r3];
        r2[r3] = r2[r40];
        r2[r40] = r2[r15];
        r2[r15] = r2[r3];
        r15 = r15 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01a8, code lost:
    
        r4[r24] = (r4[r24] & (~(255 << r29))) | ((r36 & 127) << r29);
        r4[r4.length - 1] = (r4[0] & 72057594037927935L) | Long.MIN_VALUE;
        r15 = r15 + 1;
        r10 = r10;
        r7 = r42;
        r11 = r11;
        r0 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0181, code lost:
    
        r36 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0175, code lost:
    
        r15 = r15 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0167, code lost:
    
        r53 = r15;
        r15 = r15 + 1;
        r3 = r53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0270, code lost:
    
        r49 = r0;
        r1 = r2;
        r42 = r7;
        r51 = r8;
        r14 = r10;
        r47 = r11;
        r1.f11615f = m.AbstractC0990D.c(r1.f11613d) - r1.f11614e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x031a, code lost:
    
        r4 = r1.b(r51);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x031e, code lost:
    
        r1.f11614e++;
        r0 = r1.f11615f;
        r2 = r1.f11610a;
        r3 = r4 >> 3;
        r5 = r2[r3];
        r7 = (r4 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0339, code lost:
    
        if (((r5 >> r7) & 255) != 128) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x033c, code lost:
    
        r32 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x033e, code lost:
    
        r1.f11615f = r0 - r32;
        r0 = r1.f11613d;
        r5 = (r5 & (~(255 << r7))) | (r49 << r7);
        r2[r3] = r5;
        r2[(((r4 - 7) & r0) + (r0 & 7)) >> 3] = r5;
        r0 = ~r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x028a, code lost:
    
        r49 = r0;
        r1 = r2;
        r37 = r3;
        r42 = r7;
        r51 = r8;
        r14 = r10;
        r47 = r11;
        r7 = 0;
        r0 = m.AbstractC0990D.e(r1.f11613d);
        r2 = r1.f11610a;
        r3 = r1.f11611b;
        r4 = r1.f11612c;
        r5 = r1.f11613d;
        r1.d(r0);
        r0 = r1.f11610a;
        r6 = r1.f11611b;
        r8 = r1.f11612c;
        r10 = r1.f11613d;
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x02b1, code lost:
    
        if (r11 >= r5) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x02c4, code lost:
    
        if (((r2[r11 >> 3] >> ((r11 & 7) << 3)) & 255) >= 128) goto L80;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u0(y0.i0 r55) {
        /*
            Method dump skipped, instructions count: 1177
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.M.u0(y0.i0):void");
    }

    public final int v0(C1646p c1646p) {
        int q02;
        if (E0() && (q02 = q0(c1646p)) != Integer.MIN_VALUE) {
            return q02 + ((int) (this.f16038r & 4294967295L));
        }
        return Integer.MIN_VALUE;
    }

    @Override // w0.InterfaceC1618L
    public final InterfaceC1617K w0(int i5, int i6, Map map, B3.c cVar) {
        if ((i5 & (-16777216)) == 0 && ((-16777216) & i6) == 0) {
            return new C1634d(i5, i6, map, cVar, this, 1);
        }
        e3.d.Y("Size(" + i5 + " x " + i6 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }

    @Override // w0.InterfaceC1647q
    public boolean x() {
        return false;
    }

    public abstract M x0();
}
