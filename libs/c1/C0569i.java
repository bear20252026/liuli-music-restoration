package c1;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.ParcelFileDescriptor;
import f1.C0705c;
import java.io.IOException;

/* renamed from: c1.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0569i extends m4.d {
    public static int T(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // m4.d
    public final C0705c A(C0705c[] c0705cArr) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @Override // m4.d
    public final Typeface w(Context context, C0705c[] c0705cArr) {
        int i5;
        ParcelFileDescriptor openFileDescriptor;
        ContentResolver contentResolver = context.getContentResolver();
        try {
            int length = c0705cArr.length;
            FontFamily.Builder builder = null;
            while (i5 < length) {
                C0705c c0705c = c0705cArr[i5];
                try {
                    openFileDescriptor = contentResolver.openFileDescriptor(c0705c.f9531a, "r", null);
                } catch (IOException unused) {
                }
                if (openFileDescriptor != null) {
                    try {
                        Font build = new Font.Builder(openFileDescriptor).setWeight(c0705c.f9533c).setSlant(c0705c.f9534d ? 1 : 0).setTtcIndex(c0705c.f9532b).build();
                        if (builder == null) {
                            builder = new FontFamily.Builder(build);
                        } else {
                            builder.addFont(build);
                        }
                    } catch (Throwable th) {
                        try {
                            openFileDescriptor.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                        break;
                    }
                } else {
                    i5 = openFileDescriptor == null ? i5 + 1 : 0;
                }
                openFileDescriptor.close();
            }
            if (builder == null) {
                return null;
            }
            FontFamily build2 = builder.build();
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(build2);
            FontStyle fontStyle = new FontStyle(400, 0);
            Font font = build2.getFont(0);
            int T3 = T(fontStyle, font.getStyle());
            for (int i6 = 1; i6 < build2.getSize(); i6++) {
                Font font2 = build2.getFont(i6);
                int T4 = T(fontStyle, font2.getStyle());
                if (T4 < T3) {
                    font = font2;
                    T3 = T4;
                }
            }
            return customFallbackBuilder.setStyle(font.getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }
}
