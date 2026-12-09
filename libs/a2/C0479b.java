package a2;

import Q1.K;
import b2.C0541a;
import b3.AbstractC0545d;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import u1.L;
import x1.r;

/* renamed from: a2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0479b extends E3.a {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f8053j;

    @Override // E3.a
    public final L L(Z1.a aVar, ByteBuffer byteBuffer) {
        switch (this.f8053j) {
            case 0:
                if (byteBuffer.get() == 116) {
                    K k5 = new K(byteBuffer.array(), byteBuffer.limit());
                    int i5 = 12;
                    k5.t(12);
                    int f5 = (k5.f() + k5.i(12)) - 4;
                    k5.t(44);
                    k5.u(k5.i(12));
                    k5.t(16);
                    ArrayList arrayList = new ArrayList();
                    while (k5.f() < f5) {
                        k5.t(48);
                        int i6 = k5.i(8);
                        k5.t(4);
                        int f6 = k5.f() + k5.i(i5);
                        String str = null;
                        String str2 = null;
                        while (k5.f() < f6) {
                            int i7 = k5.i(8);
                            int i8 = k5.i(8);
                            int f7 = k5.f() + i8;
                            if (i7 == 2) {
                                int i9 = k5.i(16);
                                k5.t(8);
                                if (i9 == 3) {
                                    while (k5.f() < f7) {
                                        int i10 = k5.i(8);
                                        Charset charset = AbstractC0545d.f8668a;
                                        byte[] bArr = new byte[i10];
                                        k5.l(bArr, i10);
                                        String str3 = new String(bArr, charset);
                                        int i11 = k5.i(8);
                                        for (int i12 = 0; i12 < i11; i12++) {
                                            k5.u(k5.i(8));
                                        }
                                        str = str3;
                                    }
                                }
                            } else if (i7 == 21) {
                                Charset charset2 = AbstractC0545d.f8668a;
                                byte[] bArr2 = new byte[i8];
                                k5.l(bArr2, i8);
                                str2 = new String(bArr2, charset2);
                            }
                            k5.q(f7 * 8);
                        }
                        k5.q(f6 * 8);
                        if (str != null && str2 != null) {
                            arrayList.add(new C0478a(i6, str.concat(str2)));
                        }
                        i5 = 12;
                    }
                    if (!arrayList.isEmpty()) {
                        return new L(arrayList);
                    }
                }
                return null;
            default:
                r rVar = new r(byteBuffer.array(), byteBuffer.limit());
                String p4 = rVar.p();
                p4.getClass();
                String p5 = rVar.p();
                p5.getClass();
                return new L(new C0541a(p4, p5, rVar.o(), rVar.o(), Arrays.copyOfRange(rVar.f16706a, rVar.f16707b, rVar.f16708c)));
        }
    }
}
