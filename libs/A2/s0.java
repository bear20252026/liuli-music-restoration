package A2;

import android.media.Rating;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import v.AbstractC1557c;

/* loaded from: classes.dex */
public final class s0 implements Parcelable {
    public static final Parcelable.Creator<s0> CREATOR = new C0021j(9);

    /* renamed from: n, reason: collision with root package name */
    public final int f305n;

    /* renamed from: o, reason: collision with root package name */
    public final float f306o;

    /* renamed from: p, reason: collision with root package name */
    public Object f307p;

    public s0(float f5, int i5) {
        this.f305n = i5;
        this.f306o = f5;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0013. Please report as an issue. */
    public static s0 a(Object obj) {
        s0 s0Var;
        s0 s0Var2 = null;
        if (obj != null) {
            Rating rating = (Rating) obj;
            int ratingStyle = rating.getRatingStyle();
            if (!rating.isRated()) {
                switch (ratingStyle) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case AbstractC1557c.f15657f /* 5 */:
                    case AbstractC1557c.f15655d /* 6 */:
                        s0Var2 = new s0(-1.0f, ratingStyle);
                        break;
                }
            } else {
                switch (ratingStyle) {
                    case 1:
                        s0Var = new s0(rating.hasHeart() ? 1.0f : 0.0f, 1);
                        s0Var2 = s0Var;
                        break;
                    case 2:
                        s0Var = new s0(rating.isThumbUp() ? 1.0f : 0.0f, 2);
                        s0Var2 = s0Var;
                        break;
                    case 3:
                    case 4:
                    case AbstractC1557c.f15657f /* 5 */:
                        s0Var2 = h(rating.getStarRating(), ratingStyle);
                        break;
                    case AbstractC1557c.f15655d /* 6 */:
                        s0Var2 = g(rating.getPercentRating());
                        break;
                    default:
                        return null;
                }
            }
            s0Var2.getClass();
            s0Var2.f307p = obj;
        }
        return s0Var2;
    }

    public static s0 g(float f5) {
        if (f5 >= 0.0f && f5 <= 100.0f) {
            return new s0(f5, 6);
        }
        Log.e("Rating", "Invalid percentage-based rating value");
        return null;
    }

    public static s0 h(float f5, int i5) {
        float f6;
        if (i5 == 3) {
            f6 = 3.0f;
        } else if (i5 == 4) {
            f6 = 4.0f;
        } else {
            if (i5 != 5) {
                Log.e("Rating", "Invalid rating style (" + i5 + ") for a star rating");
                return null;
            }
            f6 = 5.0f;
        }
        if (f5 >= 0.0f && f5 <= f6) {
            return new s0(f5, i5);
        }
        Log.e("Rating", "Trying to set out of range star-based rating");
        return null;
    }

    public final float d() {
        int i5 = this.f305n;
        if ((i5 == 3 || i5 == 4 || i5 == 5) && e()) {
            return this.f306o;
        }
        return -1.0f;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.f305n;
    }

    public final boolean e() {
        return this.f306o >= 0.0f;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rating:style=");
        sb.append(this.f305n);
        sb.append(" rating=");
        float f5 = this.f306o;
        sb.append(f5 < 0.0f ? "unrated" : String.valueOf(f5));
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f305n);
        parcel.writeFloat(this.f306o);
    }
}
