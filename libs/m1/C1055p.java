package m1;

import java.nio.ByteBuffer;
import java.util.Arrays;
import n1.C1143a;
import p.AbstractC1254i;
import t0.C1498a;

/* renamed from: m1.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1055p {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f11860a;

    /* renamed from: b, reason: collision with root package name */
    public int f11861b;

    /* renamed from: c, reason: collision with root package name */
    public int f11862c;

    /* renamed from: d, reason: collision with root package name */
    public int f11863d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f11864e;

    /* renamed from: f, reason: collision with root package name */
    public Object f11865f;

    /* renamed from: g, reason: collision with root package name */
    public Object f11866g;

    /* renamed from: h, reason: collision with root package name */
    public final Object f11867h;

    public C1055p() {
        int i5;
        this.f11860a = false;
        this.f11861b = 1;
        int c5 = AbstractC1254i.c(1);
        if (c5 == 0) {
            i5 = 3;
        } else {
            if (c5 != 1) {
                throw new RuntimeException();
            }
            i5 = 2;
        }
        this.f11862c = i5;
        this.f11864e = new C1498a[20];
        this.f11865f = new float[20];
        this.f11866g = new float[20];
        this.f11867h = new float[3];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, t0.a] */
    public void a(float f5, long j5) {
        int i5 = (this.f11863d + 1) % 20;
        this.f11863d = i5;
        C1498a[] c1498aArr = (C1498a[]) this.f11864e;
        C1498a c1498a = c1498aArr[i5];
        if (c1498a != 0) {
            c1498a.f14788a = j5;
            c1498a.f14789b = f5;
        } else {
            ?? obj = new Object();
            obj.f14788a = j5;
            obj.f14789b = f5;
            c1498aArr[i5] = obj;
        }
    }

    public float b(float f5) {
        int i5;
        float[] fArr;
        float[] fArr2;
        boolean z4;
        float f6;
        float f7;
        float f8 = 0.0f;
        if (f5 <= 0.0f) {
            e3.d.Y("maximumVelocity should be a positive value. You specified=" + f5);
            throw null;
        }
        int i6 = this.f11863d;
        C1498a[] c1498aArr = (C1498a[]) this.f11864e;
        C1498a c1498a = c1498aArr[i6];
        if (c1498a == null) {
            f6 = 0.0f;
        } else {
            int i7 = 0;
            C1498a c1498a2 = c1498a;
            while (true) {
                C1498a c1498a3 = c1498aArr[i6];
                boolean z5 = this.f11860a;
                i5 = this.f11861b;
                fArr = (float[]) this.f11865f;
                fArr2 = (float[]) this.f11866g;
                if (c1498a3 != null) {
                    long j5 = c1498a.f14788a;
                    int i8 = i6;
                    long j6 = c1498a3.f14788a;
                    float f9 = (float) (j5 - j6);
                    z4 = z5;
                    float abs = (float) Math.abs(j6 - c1498a2.f14788a);
                    c1498a2 = (i5 == 1 || z4) ? c1498a3 : c1498a;
                    if (f9 > 100.0f || abs > 40.0f) {
                        break;
                    }
                    fArr[i7] = c1498a3.f14789b;
                    fArr2[i7] = -f9;
                    i6 = (i8 == 0 ? 20 : i8) - 1;
                    i7++;
                    if (i7 >= 20) {
                        break;
                    }
                } else {
                    z4 = z5;
                    break;
                }
            }
            if (i7 >= this.f11862c) {
                int c5 = AbstractC1254i.c(i5);
                if (c5 == 0) {
                    try {
                        float[] fArr3 = (float[]) this.f11867h;
                        e3.d.U(fArr2, fArr, i7, fArr3);
                        f7 = fArr3[1];
                    } catch (IllegalArgumentException unused) {
                        f7 = 0.0f;
                    }
                } else {
                    if (c5 != 1) {
                        throw new RuntimeException();
                    }
                    int i9 = i7 - 1;
                    float f10 = fArr2[i9];
                    int i10 = i9;
                    float f11 = 0.0f;
                    while (i10 > 0) {
                        int i11 = i10 - 1;
                        float f12 = fArr2[i11];
                        if (f10 != f12) {
                            float f13 = (z4 ? -fArr[i11] : fArr[i10] - fArr[i11]) / (f10 - f12);
                            f11 += Math.abs(f13) * (f13 - (Math.signum(f11) * ((float) Math.sqrt(Math.abs(f11) * 2))));
                            if (i10 == i9) {
                                f11 *= 0.5f;
                            }
                        }
                        i10--;
                        f10 = f12;
                    }
                    f7 = Math.signum(f11) * ((float) Math.sqrt(Math.abs(f11) * 2));
                }
                f8 = f7 * 1000;
            } else {
                f8 = 0.0f;
            }
            f6 = 0.0f;
        }
        return (f8 == f6 || Float.isNaN(f8)) ? f6 : f8 > f6 ? m4.d.n(f8, f5) : m4.d.k(f8, -f5);
    }

    public void c() {
        this.f11861b = 1;
        this.f11865f = (C1058s) this.f11864e;
        this.f11863d = 0;
    }

    public boolean d() {
        int[] iArr;
        C1143a c5 = ((C1058s) this.f11865f).f11881b.c();
        int a5 = c5.a(6);
        if ((a5 == 0 || ((ByteBuffer) c5.f12717q).get(a5 + c5.f12714n) == 0) && this.f11862c != 65039) {
            return this.f11860a && ((iArr = (int[]) this.f11867h) == null || Arrays.binarySearch(iArr, ((C1058s) this.f11865f).f11881b.a(0)) < 0);
        }
        return true;
    }

    public C1055p(C1058s c1058s, boolean z4, int[] iArr) {
        this.f11861b = 1;
        this.f11864e = c1058s;
        this.f11865f = c1058s;
        this.f11860a = z4;
        this.f11867h = iArr;
    }
}
