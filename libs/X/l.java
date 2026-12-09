package X;

import java.util.ArrayList;
import java.util.Iterator;
import p3.AbstractC1304l;
import p3.AbstractC1306n;
import p3.AbstractC1308p;

/* loaded from: classes.dex */
public final class l implements Iterable, D3.a {

    /* renamed from: r, reason: collision with root package name */
    public static final l f7740r = new l(0, 0, 0, null);

    /* renamed from: n, reason: collision with root package name */
    public final long f7741n;

    /* renamed from: o, reason: collision with root package name */
    public final long f7742o;

    /* renamed from: p, reason: collision with root package name */
    public final int f7743p;

    /* renamed from: q, reason: collision with root package name */
    public final int[] f7744q;

    public l(long j5, long j6, int i5, int[] iArr) {
        this.f7741n = j5;
        this.f7742o = j6;
        this.f7743p = i5;
        this.f7744q = iArr;
    }

    public final l a(l lVar) {
        l lVar2;
        int[] iArr;
        l lVar3 = f7740r;
        if (lVar == lVar3) {
            return this;
        }
        if (this == lVar3) {
            return lVar3;
        }
        int i5 = lVar.f7743p;
        int[] iArr2 = lVar.f7744q;
        long j5 = lVar.f7742o;
        long j6 = lVar.f7741n;
        int i6 = this.f7743p;
        if (i5 == i6 && iArr2 == (iArr = this.f7744q)) {
            return new l(this.f7741n & (~j6), this.f7742o & (~j5), i6, iArr);
        }
        if (iArr2 != null) {
            lVar2 = this;
            for (int i7 : iArr2) {
                lVar2 = lVar2.d(i7);
            }
        } else {
            lVar2 = this;
        }
        int i8 = lVar.f7743p;
        if (j5 != 0) {
            for (int i9 = 0; i9 < 64; i9++) {
                if (((1 << i9) & j5) != 0) {
                    lVar2 = lVar2.d(i9 + i8);
                }
            }
        }
        if (j6 != 0) {
            for (int i10 = 0; i10 < 64; i10++) {
                if (((1 << i10) & j6) != 0) {
                    lVar2 = lVar2.d(i10 + 64 + i8);
                }
            }
        }
        return lVar2;
    }

    public final l d(int i5) {
        int[] iArr;
        int b5;
        int i6 = this.f7743p;
        int i7 = i5 - i6;
        if (i7 >= 0 && i7 < 64) {
            long j5 = 1 << i7;
            long j6 = this.f7742o;
            if ((j6 & j5) != 0) {
                return new l(this.f7741n, j6 & (~j5), i6, this.f7744q);
            }
        } else if (i7 >= 64 && i7 < 128) {
            long j7 = 1 << (i7 - 64);
            long j8 = this.f7741n;
            if ((j8 & j7) != 0) {
                return new l(j8 & (~j7), this.f7742o, i6, this.f7744q);
            }
        } else if (i7 < 0 && (iArr = this.f7744q) != null && (b5 = t.b(iArr, i5)) >= 0) {
            int length = iArr.length;
            int i8 = length - 1;
            if (i8 == 0) {
                return new l(this.f7741n, this.f7742o, this.f7743p, null);
            }
            int[] iArr2 = new int[i8];
            if (b5 > 0) {
                AbstractC1304l.H(0, 0, b5, iArr, iArr2);
            }
            if (b5 < i8) {
                AbstractC1304l.H(b5, b5 + 1, length, iArr, iArr2);
            }
            return new l(this.f7741n, this.f7742o, this.f7743p, iArr2);
        }
        return this;
    }

    public final boolean e(int i5) {
        int[] iArr;
        int i6 = i5 - this.f7743p;
        if (i6 >= 0 && i6 < 64) {
            return ((1 << i6) & this.f7742o) != 0;
        }
        if (i6 >= 64 && i6 < 128) {
            return ((1 << (i6 - 64)) & this.f7741n) != 0;
        }
        if (i6 <= 0 && (iArr = this.f7744q) != null) {
            return t.b(iArr, i5) >= 0;
        }
        return false;
    }

    public final l g(l lVar) {
        l lVar2;
        int[] iArr;
        l lVar3 = lVar;
        l lVar4 = f7740r;
        if (lVar3 == lVar4) {
            return this;
        }
        if (this == lVar4) {
            return lVar3;
        }
        int i5 = lVar3.f7743p;
        long j5 = this.f7742o;
        long j6 = this.f7741n;
        int[] iArr2 = lVar3.f7744q;
        long j7 = lVar3.f7742o;
        long j8 = lVar3.f7741n;
        int i6 = this.f7743p;
        if (i5 == i6 && iArr2 == (iArr = this.f7744q)) {
            return new l(j6 | j8, j5 | j7, i6, iArr);
        }
        int[] iArr3 = this.f7744q;
        if (iArr3 == null) {
            if (iArr3 != null) {
                for (int i7 : iArr3) {
                    lVar3 = lVar3.h(i7);
                }
            }
            int i8 = this.f7743p;
            if (j5 != 0) {
                for (int i9 = 0; i9 < 64; i9++) {
                    if (((1 << i9) & j5) != 0) {
                        lVar3 = lVar3.h(i9 + i8);
                    }
                }
            }
            if (j6 == 0) {
                return lVar3;
            }
            for (int i10 = 0; i10 < 64; i10++) {
                if (((1 << i10) & j6) != 0) {
                    lVar3 = lVar3.h(i10 + 64 + i8);
                }
            }
            return lVar3;
        }
        if (iArr2 != null) {
            lVar2 = this;
            for (int i11 : iArr2) {
                lVar2 = lVar2.h(i11);
            }
        } else {
            lVar2 = this;
        }
        int i12 = lVar3.f7743p;
        if (j7 != 0) {
            for (int i13 = 0; i13 < 64; i13++) {
                if (((1 << i13) & j7) != 0) {
                    lVar2 = lVar2.h(i13 + i12);
                }
            }
        }
        if (j8 != 0) {
            for (int i14 = 0; i14 < 64; i14++) {
                if (((1 << i14) & j8) != 0) {
                    lVar2 = lVar2.h(i14 + 64 + i12);
                }
            }
        }
        return lVar2;
    }

    public final l h(int i5) {
        long j5;
        int i6;
        int i7 = this.f7743p;
        int i8 = i5 - i7;
        long j6 = this.f7742o;
        if (i8 < 0 || i8 >= 64) {
            long j7 = this.f7741n;
            if (i8 < 64 || i8 >= 128) {
                int[] iArr = this.f7744q;
                if (i8 < 128) {
                    if (iArr == null) {
                        return new l(j7, j6, i7, new int[]{i5});
                    }
                    int b5 = t.b(iArr, i5);
                    if (b5 < 0) {
                        int i9 = -(b5 + 1);
                        int length = iArr.length;
                        int[] iArr2 = new int[length + 1];
                        AbstractC1304l.H(0, 0, i9, iArr, iArr2);
                        AbstractC1304l.H(i9 + 1, i9, length, iArr, iArr2);
                        iArr2[i9] = i5;
                        return new l(this.f7741n, this.f7742o, this.f7743p, iArr2);
                    }
                } else if (!e(i5)) {
                    int i10 = ((i5 + 1) / 64) * 64;
                    int i11 = this.f7743p;
                    ArrayList arrayList = null;
                    long j8 = j7;
                    while (true) {
                        if (i11 >= i10) {
                            j5 = j6;
                            i6 = i11;
                            break;
                        }
                        if (j6 != 0) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                if (iArr != null) {
                                    for (int i12 : iArr) {
                                        arrayList.add(Integer.valueOf(i12));
                                    }
                                }
                            }
                            for (int i13 = 0; i13 < 64; i13++) {
                                if (((1 << i13) & j6) != 0) {
                                    arrayList.add(Integer.valueOf(i13 + i11));
                                }
                            }
                        }
                        if (j8 == 0) {
                            i6 = i10;
                            j5 = 0;
                            break;
                        }
                        i11 += 64;
                        j6 = j8;
                        j8 = 0;
                    }
                    if (arrayList != null) {
                        iArr = AbstractC1306n.E0(arrayList);
                    }
                    return new l(j8, j5, i6, iArr).h(i5);
                }
            } else {
                long j9 = 1 << (i8 - 64);
                if ((j7 & j9) == 0) {
                    return new l(j7 | j9, j6, i7, this.f7744q);
                }
            }
        } else {
            long j10 = 1 << i8;
            if ((j6 & j10) == 0) {
                return new l(this.f7741n, j6 | j10, i7, this.f7744q);
            }
        }
        return this;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return J2.a.i0(new k(this, null));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(AbstractC1308p.c0(this, 10));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int size = arrayList.size();
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            Object obj = arrayList.get(i6);
            i5++;
            if (i5 > 1) {
                sb2.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb2.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb2.append(((Character) obj).charValue());
            } else {
                sb2.append((CharSequence) String.valueOf(obj));
            }
        }
        sb2.append((CharSequence) "");
        sb.append(sb2.toString());
        sb.append(']');
        return sb.toString();
    }
}
