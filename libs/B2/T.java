package B2;

import android.net.Uri;
import android.os.Bundle;

/* loaded from: classes.dex */
public final class T extends Z {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f546k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ T(int i5, boolean z4) {
        super(z4);
        this.f546k = i5;
    }

    @Override // B2.Z
    public final Object a(String str, Bundle bundle) {
        switch (this.f546k) {
            case 0:
                return (Boolean) B1.s.d(bundle, "bundle", str, "key", str);
            case 1:
                Object d5 = B1.s.d(bundle, "bundle", str, "key", str);
                C3.l.d(d5, "null cannot be cast to non-null type kotlin.Float");
                return (Float) d5;
            case 2:
                Object d6 = B1.s.d(bundle, "bundle", str, "key", str);
                C3.l.d(d6, "null cannot be cast to non-null type kotlin.Int");
                return (Integer) d6;
            case 3:
                Object d7 = B1.s.d(bundle, "bundle", str, "key", str);
                C3.l.d(d7, "null cannot be cast to non-null type kotlin.Long");
                return (Long) d7;
            default:
                return (String) B1.s.d(bundle, "bundle", str, "key", str);
        }
    }

    @Override // B2.Z
    public final String b() {
        switch (this.f546k) {
            case 0:
                return "boolean";
            case 1:
                return "float";
            case 2:
                return "integer";
            case 3:
                return "long";
            default:
                return "string";
        }
    }

    @Override // B2.Z
    public final Object d(String str) {
        boolean z4;
        int parseInt;
        String str2;
        long parseLong;
        switch (this.f546k) {
            case 0:
                if (str.equals("true")) {
                    z4 = true;
                } else {
                    if (!str.equals("false")) {
                        throw new IllegalArgumentException("A boolean NavType only accepts \"true\" or \"false\" values.");
                    }
                    z4 = false;
                }
                return Boolean.valueOf(z4);
            case 1:
                return Float.valueOf(Float.parseFloat(str));
            case 2:
                if (K3.v.g0(false, str, "0x")) {
                    String substring = str.substring(2);
                    C3.l.e(substring, "substring(...)");
                    android.support.v4.media.session.b.h(16);
                    parseInt = Integer.parseInt(substring, 16);
                } else {
                    parseInt = Integer.parseInt(str);
                }
                return Integer.valueOf(parseInt);
            case 3:
                if (K3.v.Y(false, str, "L")) {
                    str2 = str.substring(0, str.length() - 1);
                    C3.l.e(str2, "substring(...)");
                } else {
                    str2 = str;
                }
                if (K3.v.g0(false, str, "0x")) {
                    String substring2 = str2.substring(2);
                    C3.l.e(substring2, "substring(...)");
                    android.support.v4.media.session.b.h(16);
                    parseLong = Long.parseLong(substring2, 16);
                } else {
                    parseLong = Long.parseLong(str2);
                }
                return Long.valueOf(parseLong);
            default:
                if (str.equals("null")) {
                    return null;
                }
                return str;
        }
    }

    @Override // B2.Z
    public final void e(Bundle bundle, String str, Object obj) {
        switch (this.f546k) {
            case 0:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                C3.l.f(str, "key");
                bundle.putBoolean(str, booleanValue);
                return;
            case 1:
                float floatValue = ((Number) obj).floatValue();
                C3.l.f(str, "key");
                bundle.putFloat(str, floatValue);
                return;
            case 2:
                int intValue = ((Number) obj).intValue();
                C3.l.f(str, "key");
                bundle.putInt(str, intValue);
                return;
            case 3:
                long longValue = ((Number) obj).longValue();
                C3.l.f(str, "key");
                bundle.putLong(str, longValue);
                return;
            default:
                C3.l.f(str, "key");
                bundle.putString(str, (String) obj);
                return;
        }
    }

    @Override // B2.Z
    public String f(Object obj) {
        switch (this.f546k) {
            case 4:
                String str = (String) obj;
                String encode = str != null ? Uri.encode(str) : null;
                return encode == null ? "null" : encode;
            default:
                return super.f(obj);
        }
    }
}
