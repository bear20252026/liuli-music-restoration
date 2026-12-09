package androidx.core.graphics.drawable;

import J2.b;
import J2.c;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;
import v.AbstractC1557c;

/* loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x0088. Please report as an issue. */
    public static IconCompat read(b bVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f8506a = bVar.f(iconCompat.f8506a, 1);
        byte[] bArr = iconCompat.f8508c;
        if (bVar.e(2)) {
            Parcel parcel = ((c) bVar).f3379e;
            int readInt = parcel.readInt();
            if (readInt < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[readInt];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f8508c = bArr;
        iconCompat.f8509d = bVar.g(iconCompat.f8509d, 3);
        iconCompat.f8510e = bVar.f(iconCompat.f8510e, 4);
        iconCompat.f8511f = bVar.f(iconCompat.f8511f, 5);
        iconCompat.f8512g = (ColorStateList) bVar.g(iconCompat.f8512g, 6);
        String str = iconCompat.f8514i;
        if (bVar.e(7)) {
            str = ((c) bVar).f3379e.readString();
        }
        iconCompat.f8514i = str;
        String str2 = iconCompat.f8515j;
        if (bVar.e(8)) {
            str2 = ((c) bVar).f3379e.readString();
        }
        iconCompat.f8515j = str2;
        iconCompat.f8513h = PorterDuff.Mode.valueOf(iconCompat.f8514i);
        switch (iconCompat.f8506a) {
            case -1:
                Parcelable parcelable = iconCompat.f8509d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f8507b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case AbstractC1557c.f15657f /* 5 */:
                Parcelable parcelable2 = iconCompat.f8509d;
                if (parcelable2 != null) {
                    iconCompat.f8507b = parcelable2;
                } else {
                    byte[] bArr3 = iconCompat.f8508c;
                    iconCompat.f8507b = bArr3;
                    iconCompat.f8506a = 3;
                    iconCompat.f8510e = 0;
                    iconCompat.f8511f = bArr3.length;
                }
                return iconCompat;
            case 2:
            case 4:
            case AbstractC1557c.f15655d /* 6 */:
                String str3 = new String(iconCompat.f8508c, Charset.forName("UTF-16"));
                iconCompat.f8507b = str3;
                if (iconCompat.f8506a == 2 && iconCompat.f8515j == null) {
                    iconCompat.f8515j = str3.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f8507b = iconCompat.f8508c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, b bVar) {
        bVar.getClass();
        iconCompat.f8514i = iconCompat.f8513h.name();
        switch (iconCompat.f8506a) {
            case -1:
                iconCompat.f8509d = (Parcelable) iconCompat.f8507b;
                break;
            case 1:
            case AbstractC1557c.f15657f /* 5 */:
                iconCompat.f8509d = (Parcelable) iconCompat.f8507b;
                break;
            case 2:
                iconCompat.f8508c = ((String) iconCompat.f8507b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f8508c = (byte[]) iconCompat.f8507b;
                break;
            case 4:
            case AbstractC1557c.f15655d /* 6 */:
                iconCompat.f8508c = iconCompat.f8507b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i5 = iconCompat.f8506a;
        if (-1 != i5) {
            bVar.j(i5, 1);
        }
        byte[] bArr = iconCompat.f8508c;
        if (bArr != null) {
            bVar.i(2);
            int length = bArr.length;
            Parcel parcel = ((c) bVar).f3379e;
            parcel.writeInt(length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f8509d;
        if (parcelable != null) {
            bVar.k(parcelable, 3);
        }
        int i6 = iconCompat.f8510e;
        if (i6 != 0) {
            bVar.j(i6, 4);
        }
        int i7 = iconCompat.f8511f;
        if (i7 != 0) {
            bVar.j(i7, 5);
        }
        ColorStateList colorStateList = iconCompat.f8512g;
        if (colorStateList != null) {
            bVar.k(colorStateList, 6);
        }
        String str = iconCompat.f8514i;
        if (str != null) {
            bVar.i(7);
            ((c) bVar).f3379e.writeString(str);
        }
        String str2 = iconCompat.f8515j;
        if (str2 != null) {
            bVar.i(8);
            ((c) bVar).f3379e.writeString(str2);
        }
    }
}
