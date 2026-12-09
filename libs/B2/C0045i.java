package B2;

import G1.C0199d;
import Q1.InterfaceC0434f;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaDrmException;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import androidx.lifecycle.EnumC0520o;
import c3.AbstractC0582K;
import c3.C0579H;
import c3.C0595Y;
import c3.C0611o;
import c3.f0;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import u1.h0;
import v.AbstractC1557c;

/* renamed from: B2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0045i implements E2.d, G1.v, I1.z, I1.j, K1.X, O1.y, InterfaceC0434f, Q1.q, T2.i, U2.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f589n;

    public /* synthetic */ C0045i(int i5) {
        this.f589n = i5;
    }

    public static final float L(float f5, float[] fArr, float[] fArr2) {
        float f6;
        float f7;
        float f8;
        float f9;
        float max;
        float abs = Math.abs(f5);
        float signum = Math.signum(f5);
        int binarySearch = Arrays.binarySearch(fArr, abs);
        if (binarySearch >= 0) {
            max = signum * fArr2[binarySearch];
        } else {
            int i5 = -(binarySearch + 1);
            int i6 = i5 - 1;
            if (i6 >= fArr.length - 1) {
                float f10 = fArr[fArr.length - 1];
                float f11 = fArr2[fArr.length - 1];
                if (f10 == 0.0f) {
                    return 0.0f;
                }
                return (f11 / f10) * f5;
            }
            if (i6 == -1) {
                float f12 = fArr[0];
                f8 = fArr2[0];
                f9 = f12;
                f7 = 0.0f;
                f6 = 0.0f;
            } else {
                float f13 = fArr[i6];
                float f14 = fArr[i5];
                f6 = fArr2[i6];
                f7 = f13;
                f8 = fArr2[i5];
                f9 = f14;
            }
            max = signum * (((f8 - f6) * Math.max(0.0f, Math.min(1.0f, f7 == f9 ? 0.0f : (abs - f7) / (f9 - f7)))) + f6);
        }
        return max;
    }

    public static C0049m M(Context context, F f5, Bundle bundle, EnumC0520o enumC0520o, C0059x c0059x) {
        String uuid = UUID.randomUUID().toString();
        C3.l.e(uuid, "randomUUID().toString()");
        C3.l.f(f5, "destination");
        C3.l.f(enumC0520o, "hostLifecycleState");
        return new C0049m(context, f5, bundle, enumC0520o, c0059x, uuid, null);
    }

    public static Typeface N(String str, M0.k kVar, int i5) {
        Typeface create;
        if (M0.i.a(i5, 0) && C3.l.a(kVar, M0.k.f5261r) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        create = Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), kVar.f5266n, M0.i.a(i5, 1));
        return create;
    }

    public static Typeface O(String str, M0.k kVar, int i5) {
        if (M0.i.a(i5, 0) && C3.l.a(kVar, M0.k.f5261r) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int p4 = android.support.v4.media.session.b.p(kVar, i5);
        return (str == null || str.length() == 0) ? Typeface.defaultFromStyle(p4) : Typeface.create(str, p4);
    }

    public static MediaCodec P(I1.i iVar) {
        iVar.f3148a.getClass();
        String str = iVar.f3148a.f3154a;
        Trace.beginSection("createCodec:" + str);
        MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
        Trace.endSection();
        return createByCodecName;
    }

    private final void T() {
    }

    private final void V() {
    }

    private final void W(int i5, Serializable serializable) {
    }

    private final void X(Q1.C c5) {
    }

    @Override // G1.v
    public void A(C0199d c0199d) {
    }

    @Override // I1.z
    public boolean C(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "secure-playback".equals(str) && "video/avc".equals(str2);
    }

    @Override // K1.X
    public void D() {
    }

    @Override // K1.X
    public int E(long j5) {
        return 0;
    }

    @Override // G1.v
    public C1.b F(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // K1.X
    public int G(E.v vVar, C1.g gVar, int i5) {
        gVar.f1129o = 4;
        return -4;
    }

    @Override // I1.z
    public boolean H() {
        return false;
    }

    @Override // G1.v
    public boolean I(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // G1.v
    public byte[] J() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // Q1.q
    public void K(Q1.C c5) {
        switch (this.f589n) {
            case 19:
                throw new UnsupportedOperationException();
            default:
                return;
        }
    }

    public Typeface Q(M0.k kVar, int i5) {
        switch (this.f589n) {
            case 12:
                return N(null, kVar, i5);
            default:
                return O(null, kVar, i5);
        }
    }

    public Typeface R(M0.m mVar, M0.k kVar, int i5) {
        switch (this.f589n) {
            case 12:
                return N(mVar.f5268e, kVar, i5);
            default:
                String str = mVar.f5268e;
                int i6 = kVar.f5266n / 100;
                if (i6 >= 0 && i6 < 2) {
                    str = B1.s.h(str, "-thin");
                } else if (2 <= i6 && i6 < 4) {
                    str = B1.s.h(str, "-light");
                } else if (i6 != 4) {
                    if (i6 == 5) {
                        str = B1.s.h(str, "-medium");
                    } else if ((6 > i6 || i6 >= 8) && 8 <= i6 && i6 < 11) {
                        str = B1.s.h(str, "-black");
                    }
                }
                Typeface typeface = null;
                if (str.length() != 0) {
                    Typeface O4 = O(str, kVar, i5);
                    if (!C3.l.a(O4, Typeface.create(Typeface.DEFAULT, android.support.v4.media.session.b.p(kVar, i5))) && !C3.l.a(O4, O(null, kVar, i5))) {
                        typeface = O4;
                    }
                }
                return typeface == null ? O(mVar.f5268e, kVar, i5) : typeface;
        }
    }

    public M1.r[] S(M1.q[] qVarArr) {
        int i5;
        M1.b bVar;
        int i6;
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            i5 = 1;
            if (i8 >= qVarArr.length) {
                break;
            }
            M1.q qVar = qVarArr[i8];
            if (qVar == null || qVar.f5403b.length <= 1) {
                arrayList.add(null);
            } else {
                C0579H j5 = AbstractC0582K.j();
                j5.c(new M1.a(0L, 0L));
                arrayList.add(j5);
            }
            i8++;
        }
        int length = qVarArr.length;
        long[][] jArr = new long[length];
        for (int i9 = 0; i9 < qVarArr.length; i9++) {
            M1.q qVar2 = qVarArr[i9];
            if (qVar2 == null) {
                jArr[i9] = new long[0];
            } else {
                int[] iArr = qVar2.f5403b;
                jArr[i9] = new long[iArr.length];
                for (int i10 = 0; i10 < iArr.length; i10++) {
                    long j6 = qVar2.f5402a.f15238d[iArr[i10]].f15473i;
                    long[] jArr2 = jArr[i9];
                    if (j6 == -1) {
                        j6 = 0;
                    }
                    jArr2[i10] = j6;
                }
                Arrays.sort(jArr[i9]);
            }
        }
        int[] iArr2 = new int[length];
        long[] jArr3 = new long[length];
        for (int i11 = 0; i11 < length; i11++) {
            long[] jArr4 = jArr[i11];
            jArr3[i11] = jArr4.length == 0 ? 0L : jArr4[0];
        }
        M1.b.m(arrayList, jArr3);
        c3.c0 c0Var = c3.c0.f8845n;
        c0Var.getClass();
        c3.a0 e5 = new C0595Y(c0Var).b().e();
        int i12 = 0;
        while (i12 < length) {
            long[] jArr5 = jArr[i12];
            if (jArr5.length <= i5) {
                i6 = length;
            } else {
                int length2 = jArr5.length;
                double[] dArr = new double[length2];
                int i13 = i7;
                while (true) {
                    long[] jArr6 = jArr[i12];
                    double d5 = 0.0d;
                    if (i13 >= jArr6.length) {
                        break;
                    }
                    int i14 = length;
                    long j7 = jArr6[i13];
                    if (j7 != -1) {
                        d5 = Math.log(j7);
                    }
                    dArr[i13] = d5;
                    i13++;
                    length = i14;
                }
                i6 = length;
                int i15 = length2 - 1;
                double d6 = dArr[i15] - dArr[0];
                int i16 = 0;
                while (i16 < i15) {
                    double d7 = dArr[i16];
                    i16++;
                    e5.c(Double.valueOf(d6 == 0.0d ? 1.0d : (((d7 + dArr[i16]) * 0.5d) - dArr[0]) / d6), Integer.valueOf(i12));
                }
            }
            i12++;
            length = i6;
            i7 = 0;
            i5 = 1;
        }
        C0611o c0611o = e5.f8901o;
        if (c0611o == null) {
            c0611o = new C0611o(0, e5);
            e5.f8901o = c0611o;
        }
        AbstractC0582K k5 = AbstractC0582K.k(c0611o);
        for (int i17 = 0; i17 < k5.size(); i17++) {
            int intValue = ((Integer) k5.get(i17)).intValue();
            int i18 = iArr2[intValue] + 1;
            iArr2[intValue] = i18;
            jArr3[intValue] = jArr[intValue][i18];
            M1.b.m(arrayList, jArr3);
        }
        for (int i19 = 0; i19 < qVarArr.length; i19++) {
            if (arrayList.get(i19) != null) {
                jArr3[i19] = jArr3[i19] * 2;
            }
        }
        M1.b.m(arrayList, jArr3);
        C0579H j8 = AbstractC0582K.j();
        for (int i20 = 0; i20 < arrayList.size(); i20++) {
            C0579H c0579h = (C0579H) arrayList.get(i20);
            j8.c(c0579h == null ? AbstractC0582K.n() : c0579h.h());
        }
        f0 h5 = j8.h();
        M1.r[] rVarArr = new M1.r[qVarArr.length];
        for (int i21 = 0; i21 < qVarArr.length; i21++) {
            M1.q qVar3 = qVarArr[i21];
            if (qVar3 != null) {
                int[] iArr3 = qVar3.f5403b;
                if (iArr3.length != 0) {
                    int length3 = iArr3.length;
                    h0 h0Var = qVar3.f5402a;
                    if (length3 == 1) {
                        bVar = new M1.b(h0Var, iArr3[0]);
                    } else {
                        AbstractC0582K abstractC0582K = (AbstractC0582K) h5.get(i21);
                        long j9 = 10000;
                        long j10 = 25000;
                        M1.b bVar2 = new M1.b(h0Var, iArr3);
                        if (j10 < j9) {
                            x1.c.x("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
                        }
                        AbstractC0582K.k(abstractC0582K);
                        bVar = bVar2;
                    }
                    rVarArr[i21] = bVar;
                }
            }
        }
        return rVarArr;
    }

    public int U(int i5) {
        return i5 == 7 ? 6 : 3;
    }

    @Override // G1.v
    public void a() {
    }

    @Override // I1.z
    public MediaCodecInfo b(int i5) {
        return MediaCodecList.getCodecInfoAt(i5);
    }

    @Override // T2.i
    public void c(int i5) {
    }

    @Override // T2.i
    public T2.c d(T2.b bVar) {
        return null;
    }

    @Override // G1.v
    public void e(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // G1.v
    public Map f(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // T2.i
    public void g() {
    }

    @Override // E2.d
    public void h(int i5, Serializable serializable) {
        String str;
        switch (this.f589n) {
            case 1:
                return;
            default:
                switch (i5) {
                    case 1:
                        str = "RESULT_INSTALL_SUCCESS";
                        break;
                    case 2:
                        str = "RESULT_ALREADY_INSTALLED";
                        break;
                    case 3:
                        str = "RESULT_UNSUPPORTED_ART_VERSION";
                        break;
                    case 4:
                        str = "RESULT_NOT_WRITABLE";
                        break;
                    case AbstractC1557c.f15657f /* 5 */:
                        str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                        break;
                    case AbstractC1557c.f15655d /* 6 */:
                        str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                        break;
                    case 7:
                        str = "RESULT_IO_EXCEPTION";
                        break;
                    case 8:
                        str = "RESULT_PARSE_EXCEPTION";
                        break;
                    case AbstractC1557c.f15654c /* 9 */:
                    default:
                        str = "";
                        break;
                    case AbstractC1557c.f15656e /* 10 */:
                        str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                        break;
                    case 11:
                        str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                        break;
                }
                if (i5 == 6 || i5 == 7 || i5 == 8) {
                    Log.e("ProfileInstaller", str, (Throwable) serializable);
                    return;
                } else {
                    Log.d("ProfileInstaller", str);
                    return;
                }
        }
    }

    @Override // O1.y
    public void i() {
    }

    @Override // G1.v
    public void j(byte[] bArr) {
    }

    @Override // Q1.q
    public void k() {
        switch (this.f589n) {
            case 19:
                throw new UnsupportedOperationException();
            default:
                return;
        }
    }

    @Override // T2.i
    public void l(T2.b bVar, Bitmap bitmap, Map map, int i5) {
    }

    @Override // O1.y
    public void m() {
    }

    @Override // U2.e
    public boolean n() {
        return true;
    }

    @Override // G1.v
    public byte[] o(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // Q1.InterfaceC0434f
    public long p(long j5) {
        return j5;
    }

    @Override // I1.z
    public boolean q(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override // I1.z
    public int r() {
        return MediaCodecList.getCodecCount();
    }

    @Override // G1.v
    public G1.u s() {
        throw new IllegalStateException();
    }

    @Override // U2.e
    public void shutdown() {
    }

    @Override // G1.v
    public void t(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // K1.X
    public boolean u() {
        return true;
    }

    @Override // G1.v
    public G1.t v(byte[] bArr, List list, int i5, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override // I1.j
    public I1.k w(I1.i iVar) {
        MediaCodec mediaCodec = null;
        try {
            mediaCodec = P(iVar);
            Trace.beginSection("configureCodec");
            mediaCodec.configure(iVar.f3149b, iVar.f3151d, iVar.f3152e, 0);
            Trace.endSection();
            Trace.beginSection("startCodec");
            mediaCodec.start();
            Trace.endSection();
            return new C(mediaCodec);
        } catch (IOException | RuntimeException e5) {
            if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e5;
        }
    }

    @Override // E2.d
    public void x() {
        switch (this.f589n) {
            case 1:
                return;
            default:
                Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
                return;
        }
    }

    @Override // G1.v
    public int y() {
        return 1;
    }

    @Override // Q1.q
    public Q1.I z(int i5, int i6) {
        switch (this.f589n) {
            case 19:
                throw new UnsupportedOperationException();
            default:
                return new Q1.m();
        }
    }

    public C0045i(Context context) {
        this.f589n = 10;
        context.getApplicationContext();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, L0.c] */
    public C0045i() {
        this.f589n = 11;
        new L0.b();
        ?? obj = new Object();
        obj.f4869a = L0.a.f4861a;
        obj.f4870b = L0.a.f4862b;
        obj.f4871c = 0;
    }
}
