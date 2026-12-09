package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import d1.AbstractC0640a;
import d1.AbstractC0642c;
import java.lang.reflect.InvocationTargetException;
import v.AbstractC1557c;

/* loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f8505k = PorterDuff.Mode.SRC_IN;

    /* renamed from: a, reason: collision with root package name */
    public int f8506a;

    /* renamed from: b, reason: collision with root package name */
    public Object f8507b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f8508c;

    /* renamed from: d, reason: collision with root package name */
    public Parcelable f8509d;

    /* renamed from: e, reason: collision with root package name */
    public int f8510e;

    /* renamed from: f, reason: collision with root package name */
    public int f8511f;

    /* renamed from: g, reason: collision with root package name */
    public ColorStateList f8512g;

    /* renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f8513h;

    /* renamed from: i, reason: collision with root package name */
    public String f8514i;

    /* renamed from: j, reason: collision with root package name */
    public String f8515j;

    public IconCompat() {
        this.f8506a = -1;
        this.f8508c = null;
        this.f8509d = null;
        this.f8510e = 0;
        this.f8511f = 0;
        this.f8512g = null;
        this.f8513h = f8505k;
        this.f8514i = null;
    }

    public static IconCompat a(Context context, int i5) {
        context.getClass();
        return b(context.getResources(), context.getPackageName(), i5);
    }

    public static IconCompat b(Resources resources, String str, int i5) {
        str.getClass();
        if (i5 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f8510e = i5;
        if (resources != null) {
            try {
                iconCompat.f8507b = resources.getResourceName(i5);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f8507b = str;
        }
        iconCompat.f8515j = str;
        return iconCompat;
    }

    public final int c() {
        int i5 = this.f8506a;
        if (i5 != -1) {
            if (i5 == 2) {
                return this.f8510e;
            }
            throw new IllegalStateException("called getResId() on " + this);
        }
        int i6 = Build.VERSION.SDK_INT;
        Object obj = this.f8507b;
        if (i6 >= 28) {
            return AbstractC0642c.a(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
        } catch (IllegalAccessException e5) {
            Log.e("IconCompat", "Unable to get icon resource", e5);
            return 0;
        } catch (NoSuchMethodException e6) {
            Log.e("IconCompat", "Unable to get icon resource", e6);
            return 0;
        } catch (InvocationTargetException e7) {
            Log.e("IconCompat", "Unable to get icon resource", e7);
            return 0;
        }
    }

    public final String d() {
        int i5 = this.f8506a;
        if (i5 != -1) {
            if (i5 == 2) {
                String str = this.f8515j;
                return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f8507b).split(":", -1)[0] : this.f8515j;
            }
            throw new IllegalStateException("called getResPackage() on " + this);
        }
        int i6 = Build.VERSION.SDK_INT;
        Object obj = this.f8507b;
        if (i6 >= 28) {
            return AbstractC0642c.b(obj);
        }
        try {
            return (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
        } catch (IllegalAccessException e5) {
            Log.e("IconCompat", "Unable to get icon package", e5);
            return null;
        } catch (NoSuchMethodException e6) {
            Log.e("IconCompat", "Unable to get icon package", e6);
            return null;
        } catch (InvocationTargetException e7) {
            Log.e("IconCompat", "Unable to get icon package", e7);
            return null;
        }
    }

    public final Uri e() {
        int i5 = this.f8506a;
        if (i5 == -1) {
            return AbstractC0640a.a(this.f8507b);
        }
        if (i5 == 4 || i5 == 6) {
            return Uri.parse((String) this.f8507b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    public final String toString() {
        String str;
        if (this.f8506a == -1) {
            return String.valueOf(this.f8507b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f8506a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case AbstractC1557c.f15657f /* 5 */:
                str = "BITMAP_MASKABLE";
                break;
            case AbstractC1557c.f15655d /* 6 */:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f8506a) {
            case 1:
            case AbstractC1557c.f15657f /* 5 */:
                sb.append(" size=");
                sb.append(((Bitmap) this.f8507b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f8507b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f8515j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(c())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f8510e);
                if (this.f8511f != 0) {
                    sb.append(" off=");
                    sb.append(this.f8511f);
                    break;
                }
                break;
            case 4:
            case AbstractC1557c.f15655d /* 6 */:
                sb.append(" uri=");
                sb.append(this.f8507b);
                break;
        }
        if (this.f8512g != null) {
            sb.append(" tint=");
            sb.append(this.f8512g);
        }
        if (this.f8513h != f8505k) {
            sb.append(" mode=");
            sb.append(this.f8513h);
        }
        sb.append(")");
        return sb.toString();
    }

    public IconCompat(int i5) {
        this.f8508c = null;
        this.f8509d = null;
        this.f8510e = 0;
        this.f8511f = 0;
        this.f8512g = null;
        this.f8513h = f8505k;
        this.f8514i = null;
        this.f8506a = i5;
    }
}
