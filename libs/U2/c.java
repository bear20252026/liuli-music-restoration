package U2;

import K3.v;
import android.graphics.Bitmap;
import e4.A;
import e4.q;
import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final A f7259a;

    /* renamed from: b, reason: collision with root package name */
    public final b f7260b;

    /* renamed from: c, reason: collision with root package name */
    public final Date f7261c;

    /* renamed from: d, reason: collision with root package name */
    public final String f7262d;

    /* renamed from: e, reason: collision with root package name */
    public final Date f7263e;

    /* renamed from: f, reason: collision with root package name */
    public final String f7264f;

    /* renamed from: g, reason: collision with root package name */
    public final Date f7265g;

    /* renamed from: h, reason: collision with root package name */
    public final long f7266h;

    /* renamed from: i, reason: collision with root package name */
    public final long f7267i;

    /* renamed from: j, reason: collision with root package name */
    public final String f7268j;

    /* renamed from: k, reason: collision with root package name */
    public final int f7269k;

    public c(A a5, b bVar) {
        int i5;
        this.f7259a = a5;
        this.f7260b = bVar;
        this.f7269k = -1;
        if (bVar != null) {
            this.f7266h = bVar.f7255c;
            this.f7267i = bVar.f7256d;
            q qVar = bVar.f7258f;
            int size = qVar.size();
            for (int i6 = 0; i6 < size; i6++) {
                String d5 = qVar.d(i6);
                Date date = null;
                if (v.Z(true, d5, "Date")) {
                    String a6 = qVar.a("Date");
                    if (a6 != null) {
                        F3.b bVar2 = j4.c.f10525a;
                        if (a6.length() != 0) {
                            ParsePosition parsePosition = new ParsePosition(0);
                            Date parse = ((DateFormat) j4.c.f10525a.get()).parse(a6, parsePosition);
                            if (parsePosition.getIndex() == a6.length()) {
                                date = parse;
                            } else {
                                String[] strArr = j4.c.f10526b;
                                synchronized (strArr) {
                                    try {
                                        int length = strArr.length;
                                        int i7 = 0;
                                        while (true) {
                                            if (i7 >= length) {
                                                break;
                                            }
                                            DateFormat[] dateFormatArr = j4.c.f10527c;
                                            DateFormat dateFormat = dateFormatArr[i7];
                                            if (dateFormat == null) {
                                                dateFormat = new SimpleDateFormat(j4.c.f10526b[i7], Locale.US);
                                                dateFormat.setTimeZone(f4.b.f9560e);
                                                dateFormatArr[i7] = dateFormat;
                                            }
                                            parsePosition.setIndex(0);
                                            Date parse2 = dateFormat.parse(a6, parsePosition);
                                            if (parsePosition.getIndex() != 0) {
                                                date = parse2;
                                                break;
                                            }
                                            i7++;
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            }
                        }
                    }
                    this.f7261c = date;
                    this.f7262d = qVar.g(i6);
                } else if (v.Z(true, d5, "Expires")) {
                    String a7 = qVar.a("Expires");
                    if (a7 != null) {
                        F3.b bVar3 = j4.c.f10525a;
                        if (a7.length() != 0) {
                            ParsePosition parsePosition2 = new ParsePosition(0);
                            Date parse3 = ((DateFormat) j4.c.f10525a.get()).parse(a7, parsePosition2);
                            if (parsePosition2.getIndex() == a7.length()) {
                                date = parse3;
                            } else {
                                String[] strArr2 = j4.c.f10526b;
                                synchronized (strArr2) {
                                    try {
                                        int length2 = strArr2.length;
                                        int i8 = 0;
                                        while (true) {
                                            if (i8 >= length2) {
                                                break;
                                            }
                                            DateFormat[] dateFormatArr2 = j4.c.f10527c;
                                            DateFormat dateFormat2 = dateFormatArr2[i8];
                                            if (dateFormat2 == null) {
                                                dateFormat2 = new SimpleDateFormat(j4.c.f10526b[i8], Locale.US);
                                                dateFormat2.setTimeZone(f4.b.f9560e);
                                                dateFormatArr2[i8] = dateFormat2;
                                            }
                                            parsePosition2.setIndex(0);
                                            Date parse4 = dateFormat2.parse(a7, parsePosition2);
                                            if (parsePosition2.getIndex() != 0) {
                                                date = parse4;
                                                break;
                                            }
                                            i8++;
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            }
                        }
                    }
                    this.f7265g = date;
                } else if (v.Z(true, d5, "Last-Modified")) {
                    String a8 = qVar.a("Last-Modified");
                    if (a8 != null) {
                        F3.b bVar4 = j4.c.f10525a;
                        if (a8.length() != 0) {
                            ParsePosition parsePosition3 = new ParsePosition(0);
                            Date parse5 = ((DateFormat) j4.c.f10525a.get()).parse(a8, parsePosition3);
                            if (parsePosition3.getIndex() == a8.length()) {
                                date = parse5;
                            } else {
                                String[] strArr3 = j4.c.f10526b;
                                synchronized (strArr3) {
                                    try {
                                        int length3 = strArr3.length;
                                        int i9 = 0;
                                        while (true) {
                                            if (i9 >= length3) {
                                                break;
                                            }
                                            DateFormat[] dateFormatArr3 = j4.c.f10527c;
                                            DateFormat dateFormat3 = dateFormatArr3[i9];
                                            if (dateFormat3 == null) {
                                                dateFormat3 = new SimpleDateFormat(j4.c.f10526b[i9], Locale.US);
                                                dateFormat3.setTimeZone(f4.b.f9560e);
                                                dateFormatArr3[i9] = dateFormat3;
                                            }
                                            parsePosition3.setIndex(0);
                                            Date parse6 = dateFormat3.parse(a8, parsePosition3);
                                            if (parsePosition3.getIndex() != 0) {
                                                date = parse6;
                                                break;
                                            }
                                            i9++;
                                        }
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                }
                            }
                        }
                    }
                    this.f7263e = date;
                    this.f7264f = qVar.g(i6);
                } else if (v.Z(true, d5, "ETag")) {
                    this.f7268j = qVar.g(i6);
                } else if (v.Z(true, d5, "Age")) {
                    String g5 = qVar.g(i6);
                    Bitmap.Config[] configArr = Z2.e.f8010a;
                    Long j02 = v.j0(g5);
                    if (j02 != null) {
                        long longValue = j02.longValue();
                        i5 = longValue > 2147483647L ? Integer.MAX_VALUE : longValue < 0 ? 0 : (int) longValue;
                    } else {
                        i5 = -1;
                    }
                    this.f7269k = i5;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x00cf, code lost:
    
        if (r8 > 0) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final U2.d a() {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: U2.c.a():U2.d");
    }
}
