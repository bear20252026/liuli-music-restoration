package H0;

import android.text.Layout;
import f0.C0700d;
import g0.C0730g;
import g0.C0735l;
import h1.C0792h;
import i0.C0809b;
import i0.InterfaceC0811d;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class m extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f2891o = 0;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f2892p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f2893q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Serializable f2894r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f2895s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(long j5, float[] fArr, C3.u uVar, C3.t tVar) {
        super(1);
        this.f2892p = j5;
        this.f2893q = fArr;
        this.f2894r = uVar;
        this.f2895s = tVar;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        I0.z zVar;
        boolean z4;
        boolean z5;
        float a5;
        float a6;
        float f5;
        switch (this.f2891o) {
            case 0:
                q qVar = (q) obj;
                int i5 = qVar.f2912b;
                long j5 = this.f2892p;
                int e5 = i5 > I.e(j5) ? qVar.f2912b : I.e(j5);
                int d5 = I.d(j5);
                int i6 = qVar.f2913c;
                if (i6 >= d5) {
                    i6 = I.d(j5);
                }
                long w4 = J2.a.w(qVar.b(e5), qVar.b(i6));
                C3.u uVar = (C3.u) this.f2894r;
                int i7 = uVar.f1299n;
                C0200a c0200a = qVar.f2911a;
                c0200a.getClass();
                int e6 = I.e(w4);
                int d6 = I.d(w4);
                I0.z zVar2 = c0200a.f2858d;
                Layout layout = zVar2.f3087f;
                int length = layout.getText().length();
                if (e6 < 0) {
                    throw new IllegalArgumentException("startOffset must be > 0".toString());
                }
                if (e6 >= length) {
                    throw new IllegalArgumentException("startOffset must be less than text length".toString());
                }
                if (d6 <= e6) {
                    throw new IllegalArgumentException("endOffset must be greater than startOffset".toString());
                }
                if (d6 > length) {
                    throw new IllegalArgumentException("endOffset must be smaller or equal to text length".toString());
                }
                int i8 = (d6 - e6) * 4;
                float[] fArr = (float[]) this.f2893q;
                if (fArr.length - i7 < i8) {
                    throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4".toString());
                }
                int lineForOffset = layout.getLineForOffset(e6);
                int lineForOffset2 = layout.getLineForOffset(d6 - 1);
                E0.i iVar = new E0.i(zVar2);
                if (lineForOffset <= lineForOffset2) {
                    while (true) {
                        int lineStart = layout.getLineStart(lineForOffset);
                        int f6 = zVar2.f(lineForOffset);
                        int max = Math.max(e6, lineStart);
                        int min = Math.min(d6, f6);
                        float g5 = zVar2.g(lineForOffset);
                        float e7 = zVar2.e(lineForOffset);
                        int i9 = i7;
                        int i10 = e6;
                        int i11 = d6;
                        boolean z6 = false;
                        boolean z7 = layout.getParagraphDirection(lineForOffset) == 1;
                        boolean z8 = !z7;
                        int i12 = max;
                        int i13 = i9;
                        while (i12 < min) {
                            boolean isRtlCharAt = layout.isRtlCharAt(i12);
                            if (!z7 || isRtlCharAt) {
                                zVar = zVar2;
                                if (z7 && isRtlCharAt) {
                                    float a7 = iVar.a(i12, false, false, false);
                                    z4 = z7;
                                    a5 = iVar.a(i12 + 1, true, true, false);
                                    z5 = false;
                                    a6 = a7;
                                } else {
                                    z4 = z7;
                                    if (z8 && isRtlCharAt) {
                                        float a8 = iVar.a(i12, false, false, true);
                                        a5 = iVar.a(i12 + 1, true, true, true);
                                        a6 = a8;
                                        z5 = false;
                                    } else {
                                        z5 = false;
                                        a5 = iVar.a(i12, false, false, false);
                                        a6 = iVar.a(i12 + 1, true, true, false);
                                    }
                                }
                            } else {
                                zVar = zVar2;
                                a5 = iVar.a(i12, z6, z6, true);
                                a6 = iVar.a(i12 + 1, true, true, true);
                                z4 = z7;
                                z5 = false;
                            }
                            fArr[i13] = a5;
                            fArr[i13 + 1] = g5;
                            fArr[i13 + 2] = a6;
                            fArr[i13 + 3] = e7;
                            i13 += 4;
                            i12++;
                            z6 = z5;
                            zVar2 = zVar;
                            z7 = z4;
                        }
                        I0.z zVar3 = zVar2;
                        if (lineForOffset != lineForOffset2) {
                            lineForOffset++;
                            i7 = i13;
                            e6 = i10;
                            d6 = i11;
                            zVar2 = zVar3;
                        }
                    }
                }
                int c5 = (I.c(w4) * 4) + uVar.f1299n;
                int i14 = uVar.f1299n;
                while (true) {
                    C3.t tVar = (C3.t) this.f2895s;
                    if (i14 >= c5) {
                        uVar.f1299n = c5;
                        tVar.f1298n = c0200a.b() + tVar.f1298n;
                        return o3.z.f13166a;
                    }
                    int i15 = i14 + 1;
                    float f7 = fArr[i15];
                    float f8 = tVar.f1298n;
                    fArr[i15] = f7 + f8;
                    int i16 = i14 + 3;
                    fArr[i16] = fArr[i16] + f8;
                    i14 += 4;
                }
            default:
                y0.F f9 = (y0.F) obj;
                f9.b();
                C0700d c0700d = (C0700d) this.f2893q;
                float f10 = c0700d.f9517a;
                C3.w wVar = (C3.w) this.f2894r;
                long j6 = this.f2892p;
                C0735l c0735l = (C0735l) this.f2895s;
                C0809b c0809b = f9.f16988n;
                C0792h c0792h = (C0792h) c0809b.f9974o.f450o;
                float f11 = c0700d.f9518b;
                c0792h.y(f10, f11);
                try {
                    f5 = f11;
                    try {
                        InterfaceC0811d.A0(f9, (C0730g) wVar.f1301n, 0L, j6, 0L, 0.0f, c0735l, 0, 890);
                        ((C0792h) c0809b.f9974o.f450o).y(-f10, -f5);
                        return o3.z.f13166a;
                    } catch (Throwable th) {
                        th = th;
                        ((C0792h) c0809b.f9974o.f450o).y(-f10, -f5);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    f5 = f11;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(C0700d c0700d, C3.w wVar, long j5, C0735l c0735l) {
        super(1);
        this.f2893q = c0700d;
        this.f2894r = wVar;
        this.f2892p = j5;
        this.f2895s = c0735l;
    }
}
