package androidx.media;

import f1.AbstractC0703a;
import java.util.Arrays;
import v.AbstractC1557c;

/* loaded from: classes.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {

    /* renamed from: a, reason: collision with root package name */
    public int f8601a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f8602b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f8603c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f8604d = -1;

    public final boolean equals(Object obj) {
        int i5;
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        if (this.f8602b == audioAttributesImplBase.f8602b) {
            int i6 = this.f8603c;
            int i7 = audioAttributesImplBase.f8603c;
            int i8 = audioAttributesImplBase.f8604d;
            if (i8 == -1) {
                int i9 = audioAttributesImplBase.f8601a;
                int i10 = AudioAttributesCompat.f8597b;
                if ((i7 & 1) != 1) {
                    if ((i7 & 4) != 4) {
                        switch (i9) {
                            case 2:
                                i5 = 0;
                                break;
                            case 3:
                                i5 = 8;
                                break;
                            case 4:
                                i5 = 4;
                                break;
                            case AbstractC1557c.f15657f /* 5 */:
                            case 7:
                            case 8:
                            case AbstractC1557c.f15654c /* 9 */:
                            case AbstractC1557c.f15656e /* 10 */:
                                i5 = 5;
                                break;
                            case AbstractC1557c.f15655d /* 6 */:
                                i5 = 2;
                                break;
                            case 11:
                                i5 = 10;
                                break;
                            case 12:
                            default:
                                i5 = 3;
                                break;
                            case 13:
                                i5 = 1;
                                break;
                        }
                    } else {
                        i5 = 6;
                    }
                } else {
                    i5 = 7;
                }
            } else {
                i5 = i8;
            }
            if (i5 == 6) {
                i7 |= 4;
            } else if (i5 == 7) {
                i7 |= 1;
            }
            if (i6 == (i7 & 273) && this.f8601a == audioAttributesImplBase.f8601a && this.f8604d == i8) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f8602b), Integer.valueOf(this.f8603c), Integer.valueOf(this.f8601a), Integer.valueOf(this.f8604d)});
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f8604d != -1) {
            sb.append(" stream=");
            sb.append(this.f8604d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        int i5 = this.f8601a;
        int i6 = AudioAttributesCompat.f8597b;
        switch (i5) {
            case 0:
                str = "USAGE_UNKNOWN";
                break;
            case 1:
                str = "USAGE_MEDIA";
                break;
            case 2:
                str = "USAGE_VOICE_COMMUNICATION";
                break;
            case 3:
                str = "USAGE_VOICE_COMMUNICATION_SIGNALLING";
                break;
            case 4:
                str = "USAGE_ALARM";
                break;
            case AbstractC1557c.f15657f /* 5 */:
                str = "USAGE_NOTIFICATION";
                break;
            case AbstractC1557c.f15655d /* 6 */:
                str = "USAGE_NOTIFICATION_RINGTONE";
                break;
            case 7:
                str = "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
                break;
            case 8:
                str = "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
                break;
            case AbstractC1557c.f15654c /* 9 */:
                str = "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
                break;
            case AbstractC1557c.f15656e /* 10 */:
                str = "USAGE_NOTIFICATION_EVENT";
                break;
            case 11:
                str = "USAGE_ASSISTANCE_ACCESSIBILITY";
                break;
            case 12:
                str = "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
                break;
            case 13:
                str = "USAGE_ASSISTANCE_SONIFICATION";
                break;
            case 14:
                str = "USAGE_GAME";
                break;
            case 15:
            default:
                str = AbstractC0703a.g("unknown usage ", i5);
                break;
            case 16:
                str = "USAGE_ASSISTANT";
                break;
        }
        sb.append(str);
        sb.append(" content=");
        sb.append(this.f8602b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f8603c).toUpperCase());
        return sb.toString();
    }
}
