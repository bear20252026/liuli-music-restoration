package z0;

import H0.C0203d;
import H0.C0205f;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Parcel;
import android.text.Annotation;
import android.text.SpannableString;
import android.util.Base64;
import f0.C0699c;
import g0.C0743u;
import java.util.List;

/* renamed from: z0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1820h implements InterfaceC1811c0 {

    /* renamed from: a, reason: collision with root package name */
    public final ClipboardManager f17551a;

    public C1820h(Context context) {
        Object systemService = context.getSystemService("clipboard");
        C3.l.d(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        this.f17551a = (ClipboardManager) systemService;
    }

    /* JADX WARN: Code restructure failed: missing block: B:150:0x00c0, code lost:
    
        r16 = r1;
     */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object, z0.h0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final H0.C0205f a() {
        /*
            Method dump skipped, instructions count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.C1820h.a():H0.f");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, z0.h0] */
    public final void b(C0205f c0205f) {
        boolean isEmpty = c0205f.a().isEmpty();
        String str = c0205f.f2873a;
        if (!isEmpty) {
            SpannableString spannableString = new SpannableString(str);
            ?? obj = new Object();
            obj.f17552a = Parcel.obtain();
            List a5 = c0205f.a();
            int size = a5.size();
            for (int i5 = 0; i5 < size; i5++) {
                C0203d c0203d = (C0203d) a5.get(i5);
                H0.C c5 = (H0.C) c0203d.f2869a;
                obj.f17552a.recycle();
                obj.f17552a = Parcel.obtain();
                long b5 = c5.f2804a.b();
                long j5 = C0743u.f9687g;
                if (!C0743u.d(b5, j5)) {
                    obj.b((byte) 1);
                    obj.f17552a.writeLong(c5.f2804a.b());
                }
                long j6 = T0.m.f7210c;
                long j7 = c5.f2805b;
                byte b6 = 2;
                if (!T0.m.a(j7, j6)) {
                    obj.b((byte) 2);
                    obj.d(j7);
                }
                M0.k kVar = c5.f2806c;
                if (kVar != null) {
                    obj.b((byte) 3);
                    obj.f17552a.writeInt(kVar.f5266n);
                }
                M0.i iVar = c5.f2807d;
                if (iVar != null) {
                    obj.b((byte) 4);
                    int i6 = iVar.f5256a;
                    obj.b((!M0.i.a(i6, 0) && M0.i.a(i6, 1)) ? (byte) 1 : (byte) 0);
                }
                M0.j jVar = c5.f2808e;
                if (jVar != null) {
                    obj.b((byte) 5);
                    int i7 = jVar.f5257a;
                    if (!M0.j.a(i7, 0)) {
                        if (M0.j.a(i7, 1)) {
                            b6 = 1;
                        } else if (!M0.j.a(i7, 2)) {
                            if (M0.j.a(i7, 3)) {
                                b6 = 3;
                            }
                        }
                        obj.b(b6);
                    }
                    b6 = 0;
                    obj.b(b6);
                }
                String str2 = c5.f2810g;
                if (str2 != null) {
                    obj.b((byte) 6);
                    obj.f17552a.writeString(str2);
                }
                long j8 = c5.f2811h;
                if (!T0.m.a(j8, j6)) {
                    obj.b((byte) 7);
                    obj.d(j8);
                }
                S0.a aVar = c5.f2812i;
                if (aVar != null) {
                    obj.b((byte) 8);
                    obj.c(aVar.f7058a);
                }
                S0.n nVar = c5.f2813j;
                if (nVar != null) {
                    obj.b((byte) 9);
                    obj.c(nVar.f7082a);
                    obj.c(nVar.f7083b);
                }
                long j9 = c5.f2815l;
                if (!C0743u.d(j9, j5)) {
                    obj.b((byte) 10);
                    obj.f17552a.writeLong(j9);
                }
                S0.j jVar2 = c5.f2816m;
                if (jVar2 != null) {
                    obj.b((byte) 11);
                    obj.f17552a.writeInt(jVar2.f7078a);
                }
                g0.Q q5 = c5.f2817n;
                if (q5 != null) {
                    obj.b((byte) 12);
                    obj.f17552a.writeLong(q5.f9628a);
                    long j10 = q5.f9629b;
                    obj.c(C0699c.d(j10));
                    obj.c(C0699c.e(j10));
                    obj.c(q5.f9630c);
                }
                spannableString.setSpan(new Annotation("androidx.compose.text.SpanStyle", Base64.encodeToString(obj.f17552a.marshall(), 0)), c0203d.f2870b, c0203d.f2871c, 33);
            }
            str = spannableString;
        }
        this.f17551a.setPrimaryClip(ClipData.newPlainText("plain text", str));
    }
}
